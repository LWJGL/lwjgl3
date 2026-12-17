/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.mapping.*;

import java.lang.annotation.Annotation;
import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.nio.charset.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

import static java.lang.Math.*;
import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static java.lang.invoke.MethodHandles.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;
import static org.lwjgl.system.ffm.BCUtil.*;

/**
 * This class is the entry point for the Runtime Bindings Generator API.
 *
 * <p>Global configuration options:</p>
 * <ul>
 *     <li>{@link Configuration#FFM_DEFAULT_NULLABLE_ANNOTATION}</li>
 *     <li>{@link Configuration#FFM_CLANG_SMALLINT_ABI_COMPAT}</li>
 *     <li>{@link Configuration#FFM_MSVC_HFA_ABI_COMPAT}</li>
 *     <li>{@link Configuration#FFM_UPCALL_ARENA}</li>
 *     <li>{@link Configuration#FFM_UPCALL_EXCEPTION_CATCH}</li>
 *     <li>{@link Configuration#FFM_UPCALL_EXCEPTION_HANDLER}</li>
 * </ul>
 *
 * <p>Configuration methods:</p>
 * <ul>
 *     <li>{@link #ffmConfigBuilder}</li>
 *     <li>{@link #ffmConfig}</li>
 * </ul>
 *
 * <p>Bootstrapping methods:</p>
 * <ul>
 *     <li>{@link #ffmGenerate}</li>
 *     <li>{@link #ffmGenerateFactory}</li>
 *     <li>{@link #ffmUpcall}</li>
 *     <li>{@link #ffmStruct}</li>
 *     <li>{@link #ffmUnion}</li>
 * </ul>
 *
 * <p>GraalVM Native Image discovers class literals passed to {@link #ffmGenerate} and {@link #ffmGenerateFactory} at build time.
 * For interfaces selected dynamically, see {@link FFMPrelink}.</p>
 *
 * <p>Use {@link #ffmStruct()} and {@link #ffmUnion()} to define group mappings without generating classes. Call {@code build()} for an anonymous
 * mapping or {@code build(name)} for a named type.</p>
 *
 * <h2 id="lookups">Configurations and lookups</h2>
 *
 * <p>The bootstrapping methods generate hidden classes, which they define with a {@link MethodHandles.Lookup}. A hidden class belongs to the package, module
 * and class loader of the lookup class, so it can implement the interfaces that this package can access. The lookup must have full privilege access, e.g.
 * the result of {@link MethodHandles#lookup()} in the class that bootstraps the bindings.</p>
 *
 * <p>Each {@link FFMConfig} is created with such a lookup, see {@link #ffmConfigBuilder}. All bootstrapping methods are overloaded the same way:</p>
 * <ul>
 *     <li>{@code (Class)}: uses the configuration registered for the interface with {@link #ffmConfig}, and its lookup.</li>
 *     <li>{@code (Class, Lookup)}: uses a default configuration, created with the specified lookup.</li>
 *     <li>{@code (Class, FFMConfig)}: uses the specified configuration, and its lookup.</li>
 *     <li>{@code (Class, FFMConfig, Lookup)}: uses the specified configuration, but defines the generated classes with the specified lookup. Use it only
 *     when the configuration is shared with interfaces that its lookup cannot access, e.g. non-public interfaces in another package.</li>
 * </ul>
 *
 * <p>Share a configuration across related bindings to reuse its lookup and binder registry. If library loading must be deferred, create the configuration
 * independently of the library and supply the symbols with {@link FFMConfig#withSymbolLookup} when the library is available. A configuration does not
 * expose its lookup.</p>
 */
public final class FFM {

    static final AddressLayout C_POINTER = ValueLayout.ADDRESS
        .withTargetLayout(MemoryLayout.sequenceLayout(Long.MAX_VALUE, ValueLayout.JAVA_BYTE));

    static final Set<String> STANDARD_CHARSETS = Arrays.stream(StandardCharsets.class.getDeclaredFields())
        .map(Field::getName)
        .collect(Collectors.toUnmodifiableSet());

    // TODO: consider GC issues (the FFMConfig holds expensive resources), make weak maybe?
    // TODO: make external? i.e. the user provides the AnnotatedElement to FFMConfig mapping and is responsible for its lifecycle.
    static final ConcurrentHashMap<AnnotatedElement, FFMConfig> BINDING_CONFIGS = new ConcurrentHashMap<>();

    // LWJGL 3 interop
    static final ScopedValue<Arena> ARENA = ScopedValue.newInstance();

    private FFM() {
    }

    static FFMConfig getConfig(Class<?> bindingInterface) {
        var c = bindingInterface;
        while (c != null) {
            var config = BINDING_CONFIGS.get(c);
            if (config != null) {
                return config;
            }
            c = c.getEnclosingClass();
        }

        var p      = Objects.requireNonNull(bindingInterface.getPackage());
        var config = BINDING_CONFIGS.get(p);

        if (config == null) {
            throw new IllegalStateException("No FFMConfig registered for " + bindingInterface);
        }

        return config;
    }

    private static <T> T generate(Class<T> bindingInterface, FFMConfig config, MethodHandles.Lookup lookup) throws IllegalAccessException {
        if (Prelinked.BINDINGS != null) {
            return Prelinked.create(bindingInterface, config);
        }
        return newInstance(generateClass(bindingInterface, config, lookup, bindingInterface.getMethods(), false));
    }

    static MethodHandles.Lookup generateClass(Class<?> bindingInterface, FFMConfig config, MethodHandles.Lookup lookup, Method[] methods, boolean factory) throws IllegalAccessException {
        boolean prelink = Prelinked.BINDINGS != null;
        var thisClass = ClassDesc.of(lookup.lookupClass().getPackageName(), bindingInterface.getSimpleName() + "Impl");
        var bytecode = ClassFile.of().build(thisClass, classBuilder -> {
            startHiddenClass(classBuilder, !factory && !prelink)
                .withInterfaceSymbols(bindingInterface.describeConstable().orElseThrow());

            if (prelink) {
                Prelinked.generateConstructor(classBuilder, thisClass);
            } else if (factory) {
                // Copy targets into trusted final fields; the input array is not retained.
                var methodTypeDesc = MethodTypeDesc.of(CD_void, CD_MemorySegment.arrayType());
                classBuilder.withMethod(INIT_NAME, methodTypeDesc, ACC_PUBLIC, mb -> mb.withCode(cb -> {
                    for (var m = 0; m < methods.length; m++) {
                        var method = methods[m];
                        if (!method.isDefault() && !Modifier.isStatic(method.getModifiers()) && !hasFunctionAddress(method)) {
                            var addressField = "address$" + m;
                            classBuilder.withField(addressField, CD_MemorySegment, ACC_PRIVATE | ACC_FINAL);
                            cb
                                .aload(cb.receiverSlot())
                                .aload(cb.parameterSlot(0))
                                .loadConstant(m)
                                .aaload()
                                .putfield(thisClass, addressField, CD_MemorySegment);
                        }
                    }

                    cb
                        .aload(cb.receiverSlot())
                        .invokespecial(CD_Object, INIT_NAME, MTD_void);

                    cb.return_();
                }));
            }

            for (var m = 0; m < methods.length; m++) {
                var method = methods[m];
                if (method.isDefault() || Modifier.isStatic(method.getModifiers())) {
                    continue;
                }

                var methodTypeDesc = getMethodTypeDesc(method);

                if (method.isAnnotationPresent(FFMConstant.class)) {
                    if (factory) {
                        throw new IllegalStateException("Binding factories do not support FFMConstant methods: " + method);
                    }
                    checkConstant(method);
                    if (prelink) {
                        Prelinked.generateConstant(classBuilder, thisClass, method, m);
                        continue;
                    }

                    // The JVM stores the value of the Condy after the first invocation.
                    var constant = DynamicConstantDesc.ofNamed(DMHD_FFM_bootstrapConstant, method.getName(), methodTypeDesc.returnType(), (Integer)m);
                    classBuilder.withMethod(method.getName(), methodTypeDesc, ACC_PUBLIC, mb -> mb.withCode(cb -> cb
                        .ldc(constant)
                        .return_(TypeKind.from(methodTypeDesc.returnType()))));
                    continue;
                }

                int index = m;
                boolean loadAddress = (factory || prelink) && !hasFunctionAddress(method);
                classBuilder.withMethod(method.getName(), methodTypeDesc, ACC_PUBLIC, mb -> mb.withCode(cb -> {
                    if (prelink) {
                        Prelinked.loadTarget(cb, thisClass, bindingInterface, method, index, loadAddress);
                    } else {
                        cb.ldc(DynamicConstantDesc.ofNamed(DMHD_FFM_bootstrapDowncall, method.getName(), CD_MethodHandle, index));
                        if (loadAddress) {
                            cb.aload(cb.receiverSlot()).getfield(thisClass, "address$" + index, CD_MemorySegment);
                        }
                    }
                    // Pass arguments unmodified
                    for (var p = 0; p < methodTypeDesc.parameterCount(); p++) {
                        cb.loadLocal(TypeKind.from(methodTypeDesc.parameterType(p)), cb.parameterSlot(p));
                    }
                    cb
                        // Invoke the generated method handle
                        .invokevirtual(CD_MethodHandle, "invokeExact", loadAddress
                            ? methodTypeDesc.insertParameterTypes(0, CD_MemorySegment)
                            : methodTypeDesc)
                        // Return result if non-void, also unmodified
                        .return_(TypeKind.from(methodTypeDesc.returnType()));
                }));
            }
        });

        if (prelink) {
            // Prelinked.link uses the image builder's package configuration for every reachable method.
            return lookup.defineHiddenClassWithClassData(bytecode, config, false);
        }
        // Initialize default-method interfaces while the binding configuration is registered, before a factory escapes.
        return lookup.defineHiddenClassWithClassData(bytecode, List.of(config, methods, factory), factory);
    }

    /** The Condy boostrap method for downcalls, called the first time the LDC bytecode is executed. [INTERNAL API] */
    @SuppressWarnings("unused")
    public static MethodHandle bootstrapDowncall(MethodHandles.Lookup lookup, String name, Class<?> bootstrapClass, int methodIndex) throws IllegalAccessException {
        var config  = classDataAt(lookup, DEFAULT_NAME, FFMConfig.class, 0);
        var method  = classDataAt(lookup, DEFAULT_NAME, Method[].class, 1)[methodIndex];
        var factory = classDataAt(lookup, DEFAULT_NAME, Boolean.class, 2);

        if (config.debugGenerator) {
            apiLog("BOOTSTRAPPING DOWNCALL#" + methodIndex + ": " + name);
        }
        return new BCCallDown(config, method, lookup, factory)
            .bootstrap();
    }

    /** The Condy bootstrap method for constants, called the first time the LDC bytecode is executed. [INTERNAL API] */
    @SuppressWarnings("unused")
    public static @Nullable Object bootstrapConstant(MethodHandles.Lookup lookup, String name, Class<?> type, int methodIndex) throws IllegalAccessException {
        var config = classDataAt(lookup, DEFAULT_NAME, FFMConfig.class, 0);
        var method = classDataAt(lookup, DEFAULT_NAME, Method[].class, 1)[methodIndex];

        if (config.debugGenerator) {
            apiLog("BOOTSTRAPPING CONSTANT#" + methodIndex + ": " + name);
        }

        return readConstant(config.symbolLookup, getNativeName(method), method.isAnnotationPresent(FFMAddress.class), constantReader(config, method));
    }

    static @Nullable Object readConstant(@Nullable SymbolLookup symbolLookup, String nativeName, boolean indirect, ConstantReader reader) {
        var data = findSymbol(symbolLookup, nativeName, indirect, "constant");
        if (data.address() == 0L) {
            throw new IllegalStateException("Failed to resolve native constant: " + nativeName);
        }

        return reader.read(data);
    }

    @FunctionalInterface
    interface ConstantReader {
        @Nullable Object read(MemorySegment data);
    }

    // Resolve annotations and binder fields while reflection is available. Only the reader runs in the executable.
    static ConstantReader constantReader(FFMConfig config, Method method) {
        var type = method.getReturnType();
        if (type == String.class) {
            var charset = getCharset(getCharsetType(method));
            return data -> {
                var string = readAddress(data);
                return string.address() == 0L ? null : string.reinterpret(Long.MAX_VALUE).getString(0, charset);
            };
        }
        if (type.isInterface() && type != MemorySegment.class) {
            if (!(lookupBinder(config, type).binder() instanceof GroupBinder<?, ?> binder)) {
                throw new IllegalStateException("Upcall constants must be raw pointer values: " + method);
            }
            var layout = binder.layout();
            if (method.isAnnotationPresent(FFMByValue.class)) {
                return data -> binder.get(Arena.ofAuto().allocate(layout).copyFrom(data.reinterpret(layout.byteSize())));
            }
            return data -> {
                var struct = readAddress(data);
                return struct.address() == 0L ? null : binder.get(struct.reinterpret(layout.byteSize()));
            };
        }

        var layout = BCCall.valueLayout(method, type);
        var unsigned = method.isAnnotationPresent(FFMUnsigned.class);
        return data -> {
            var value = layout.varHandle().get(data.reinterpret(layout.byteSize()), 0L);
            if (type == long.class && value instanceof Integer i) {
                return unsigned ? Integer.toUnsignedLong(i) : i.longValue();
            }
            if (type == boolean.class && value instanceof Number n) {
                return n.intValue() != 0; // FFMBooleanInt
            }
            return value;
        };
    }

    private static void checkConstant(Method method) {
        if (method.getParameterCount() != 0 || hasFunctionAddress(method)) {
            throw new IllegalStateException("FFMConstant methods cannot have parameters: " + method);
        }
        var type = method.getReturnType();
        // Struct and union types are interfaces, their binders are resolved when preparing the constant reader.
        if (type == void.class || type == char.class || !(type.isPrimitive() || type == String.class || type.isInterface())) {
            throw new IllegalStateException("Unsupported FFMConstant type: " + method);
        }
        UnsignedABI.isUnsigned(method, type);
    }

    static Field findBinderField(Class<?> targetType) {
        // A nested interface may keep its binder on the enclosing class.
        for (var owner = targetType; owner != null; owner = owner.getEnclosingClass()) {
            Field field = null;
            for (var targetField : owner.getDeclaredFields()) {
                var modifiers = targetField.getModifiers();

                if (!(Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers))) {
                    continue;
                }

                var binderType = targetField.getGenericType();
                if (binderType instanceof ParameterizedType binderTypeGeneric) {
                    var binderTypeArguments = binderTypeGeneric.getActualTypeArguments();
                    if (binderTypeArguments.length == 1 && binderTypeArguments[0].equals(targetType)) {
                        var binderClass = (Class<?>)binderTypeGeneric.getRawType();
                        if (GroupBinder.class.isAssignableFrom(binderClass) || UpcallBinder.class.isAssignableFrom(binderClass)) {
                            if (field != null) {
                                throw new IllegalStateException("Multiple binder fields found for " + targetType);
                            }
                            field = targetField;
                        }
                    }
                }
            }
            if (field != null) {
                return field;
            }
        }

        throw new IllegalStateException("No binder field found for " + targetType);
    }

    /** Registers the binder field without initializing its declaring class. Call {@link FFMConfig.BinderField#binder()} to read it. */
    static FFMConfig.BinderField lookupBinder(FFMConfig config, Class<?> targetType) {
        return config.binders.computeIfAbsent(targetType, it -> {
            var field = findBinderField(it);

            // Check access without reading the field. Its declaring class may refer back to the binder being generated.
            MethodHandle getter;
            try {
                getter = config.lookup.unreflectGetter(field);
            } catch (IllegalAccessException e) {
                try {
                    getter = lookup().unreflectGetter(field);
                } catch (IllegalAccessException suppressed) {
                    e.addSuppressed(suppressed);
                    throw new RuntimeException(e);
                }
            }
            return new FFMConfig.BinderField(field, getter);
        });
    }

    // PUBLIC API (DSL)

    /** A mapping that can be used to typedef opaque C types. */
    public static final Mapping.Opaque opaque = Mapping.createOpaque("void");

    /** The Java {@code boolean} mapping. */
    public static final Mapping.Boolean jboolean = Mapping.createBoolean("boolean");
    /** The Java {@code byte} mapping. */
    public static final Mapping.Byte    jbyte    = Mapping.createByte("byte", true);
    /** The Java {@code char} mapping. */
    public static final Mapping.Char    jchar    = Mapping.createChar("char");
    /** The Java {@code short} mapping. */
    public static final Mapping.Short   jshort   = Mapping.createShort("short", true);
    /** The Java {@code int} mapping. */
    public static final Mapping.Int     jint     = Mapping.createInt("int", true);
    /** The Java {@code long} mapping. */
    public static final Mapping.Long    jlong    = Mapping.createLong("long", true);
    /** The Java {@code float} mapping. */
    public static final Mapping.Float   jfloat   = Mapping.createFloat("float");
    /** The Java {@code double} mapping. */
    public static final Mapping.Double  jdouble  = Mapping.createDouble("double");

    /** The C {@code int8_t} type mapping. */
    public static final Mapping.Byte int8_t = jbyte.typedef("int8_t");

    /** The C {@code int16_t} type mapping. */
    public static final Mapping.Short int16_t = jshort.typedef("int16_t");

    /** The C {@code int32_t} type mapping. */
    public static final Mapping.Int int32_t = jint.typedef("int32_t");

    /** The C {@code int64_t} type mapping. */
    public static final Mapping.Long int64_t = jlong.typedef("int64_t");

    /** The C {@code uint8_t} type mapping. */
    public static final Mapping.Byte uint8_t = Mapping.createByte("uint8_t", false);

    /** The C {@code uint16_t} type mapping. */
    public static final Mapping.Short uint16_t = Mapping.createShort("uint16_t", false);

    /** The C {@code uint32_t} type mapping. */
    public static final Mapping.Int uint32_t = Mapping.createInt("uint32_t", false);

    /** The C {@code uint64_t} type mapping. */
    public static final Mapping.Long uint64_t = Mapping.createLong("uint64_t", false);

    /** The C {@code size_t} type mapping. */
    public static final Mapping.Size size_t = Mapping.createSize("size_t", false);

    /** The C {@code ssize_t} type mapping. */
    public static final Mapping.Size ptrdiff_t = Mapping.createSize("ptrdiff_t", true);

    /** The C {@code intptr_t} type mapping. */
    public static final Mapping.Size intptr_t = Mapping.createSize("intptr_t", true);

    /** The C {@code uintptr_t} type mapping. */
    public static final Mapping.Size uintptr_t = Mapping.createSize("uintptr_t", false);

    /** The C {@code bool} type mapping. */
    public static final Mapping.Boolean bool = jboolean.typedef("bool");

    /** The C {@code char} type mapping. */
    public static final Mapping.Byte cchar = (UnsignedABI.unsignedChar() ? uint8_t : int8_t).typedef("char");

    /** The C {@code short} type mapping. */
    public static final Mapping.Short cshort = int16_t.typedef("short");

    /** The C {@code int} type mapping. */
    public static final Mapping.Int cint = int32_t.typedef("int");

    /** The C {@code long} type mapping. */
    public static final Mapping.CLong clong = Mapping.createCLong("long", true);

    /** The C {@code long long} type mapping. */
    public static final Mapping.Long long_long = jlong.typedef("long long");

    /** The C {@code unsigned char} type mapping. */
    public static final Mapping.Byte unsigned_char = uint8_t.typedef("unsigned char");

    /** The C {@code unsigned short} type mapping. */
    public static final Mapping.Short unsigned_short = uint16_t.typedef("unsigned short");

    /** The C {@code unsigned int} type mapping. */
    public static final Mapping.Int unsigned_int = uint32_t.typedef("unsigned int");

    /** The C {@code unsigned long} type mapping. */
    public static final Mapping.CLong unsigned_long = Mapping.createCLong("unsigned long", false);

    /** The C {@code unsigned long long} type mapping. */
    public static final Mapping.Long unsigned_long_long = uint64_t.typedef("unsigned long long");

    /** The C {@code float} type mapping. */
    public static final Mapping.Float float32 = jfloat.typedef("float");

    /** The C {@code double} type mapping. */
    public static final Mapping.Double float64 = jdouble.typedef("double");

    /**
     * Creates a {@link StructBinder} builder for the specified struct interface, using the configuration registered for the interface when the binder is
     * built.
     *
     * @param structInterface the struct interface
     *
     * @return the struct binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> StructBinderBuilder<T> ffmStruct(Class<T> structInterface) {
        return new StructBinderBuilder<>(structInterface, null, null);
    }

    /**
     * Creates a {@link StructBinder} builder for the specified struct interface, using a default configuration created with the specified lookup.
     *
     * @param structInterface the struct interface
     * @param lookup          a lookup with full privilege access, which defines the generated classes
     *
     * @return the struct binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> StructBinderBuilder<T> ffmStruct(Class<T> structInterface, MethodHandles.Lookup lookup) {
        return new StructBinderBuilder<>(structInterface, ffmConfigBuilder(lookup).build(), null);
    }

    /**
     * Creates a {@link StructBinder} builder for the specified struct interface, using the specified configuration.
     *
     * @param structInterface the struct interface
     * @param config          the binding configuration, whose lookup defines the generated classes
     *
     * @return the struct binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> StructBinderBuilder<T> ffmStruct(Class<T> structInterface, FFMConfig config) {
        return new StructBinderBuilder<>(structInterface, config, null);
    }

    /**
     * Creates a {@link StructBinder} builder for the specified struct interface, using a configuration that is shared with interfaces in other packages.
     *
     * @param structInterface the struct interface
     * @param config          the shared binding configuration
     * @param lookup          a lookup with full privilege access, which defines the generated classes instead of the lookup of {@code config}
     *
     * @return the struct binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> StructBinderBuilder<T> ffmStruct(Class<T> structInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        return new StructBinderBuilder<>(structInterface, config, lookup);
    }

    /**
     * Creates a {@link UnionBinder} builder for the specified union interface, using the configuration registered for the interface when the binder is built.
     *
     * @param unionInterface the union interface
     *
     * @return the union binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UnionBinderBuilder<T> ffmUnion(Class<T> unionInterface) {
        return new UnionBinderBuilder<>(unionInterface, null, null);
    }

    /**
     * Creates a {@link UnionBinder} builder for the specified union interface, using a default configuration created with the specified lookup.
     *
     * @param unionInterface the union interface
     * @param lookup         a lookup with full privilege access, which defines the generated classes
     *
     * @return the union binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UnionBinderBuilder<T> ffmUnion(Class<T> unionInterface, MethodHandles.Lookup lookup) {
        return new UnionBinderBuilder<>(unionInterface, ffmConfigBuilder(lookup).build(), null);
    }

    /**
     * Creates a {@link UnionBinder} builder for the specified union interface, using the specified configuration.
     *
     * @param unionInterface the union interface
     * @param config         the binding configuration, whose lookup defines the generated classes
     *
     * @return the union binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UnionBinderBuilder<T> ffmUnion(Class<T> unionInterface, FFMConfig config) {
        return new UnionBinderBuilder<>(unionInterface, config, null);
    }

    /**
     * Creates a {@link UnionBinder} builder for the specified union interface, using a configuration that is shared with interfaces in other packages.
     *
     * @param unionInterface the union interface
     * @param config         the shared binding configuration
     * @param lookup         a lookup with full privilege access, which defines the generated classes instead of the lookup of {@code config}
     *
     * @return the union binder builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UnionBinderBuilder<T> ffmUnion(Class<T> unionInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        return new UnionBinderBuilder<>(unionInterface, config, lookup);
    }

    /** Creates a builder for a struct mapping without generating a struct binder. */
    public static StructMappingBuilder ffmStruct() {
        return new StructMappingBuilder();
    }

    /** Creates a builder for a union mapping without generating a union binder. */
    public static UnionMappingBuilder ffmUnion() {
        return new UnionMappingBuilder();
    }

    /**
     * Base class for struct/union binder builders.
     *
     * <p>Primitive accessors use the member's native type. Integer members may also use a wider {@code int} or {@code long} carrier. Getters extend
     * according to signedness and setters truncate to the member width. Fixed-width 8-, 16- and 32-bit integers also support {@code boolean} accessors, with
     * any nonzero value interpreted as true. Unsigned 16-bit integers support both {@code char} and {@code short}. C {@code long}, its unsigned counterpart,
     * pointer-sized integers and addresses use {@code long}.</p>
     *
     * <p>A nested group accessor requires the same group kind, member layouts and size as its binder, with at least the binder's alignment.
     * A pointer accessed through a group binder must either be opaque or target a group that meets these requirements, independently of the pointer's
     * alignment. For mutually recursive groups, declare the pointers with {@code opaque.p()} and use the group interfaces as accessor types. Generating these
     * accessors does not initialize the referenced binders.</p>
     *
     * <p>A {@link MemorySegment} getter for an opaque pointer returns a zero-length segment unless {@link FFMSize} supplies a byte count.</p>
     *
     * @see StructBinderBuilder
     * @see UnionBinderBuilder
     */
    public abstract static sealed class GroupBinderBuilder<
        T,
        L extends GroupLayout,
        M extends GroupBinder<L, T>,
        SELF extends GroupBinderBuilder<T, L, M, SELF>
        >
        extends GroupMappingBuilder<L, SELF>
        permits StructBinderBuilder, UnionBinderBuilder {

        final Class<T> groupInterface;
        final Field    binderField;

        final @Nullable FFMConfig config;

        final MethodHandles.@Nullable Lookup lookup;

        @Nullable BiPredicate<T, Object> equals;
        @Nullable ToIntFunction<T>       hashCode;
        @Nullable Function<T, String>    toString;

        protected GroupBinderBuilder(Class<T> groupInterface, @Nullable FFMConfig config, MethodHandles.@Nullable Lookup lookup) {
            if (!groupInterface.isInterface()) {
                throw new UnsupportedOperationException("The binder must be parameterized with an interface");
            }

            if (groupInterface.isHidden()) {
                throw new UnsupportedOperationException("The binder must not be parameterized with a hidden interface");
            }

            if (groupInterface.isSealed()) {
                throw new UnsupportedOperationException("The binder must not be parameterized with a sealed interface");
            }

            if (groupInterface.getTypeParameters().length != 0) {
                throw new UnsupportedOperationException("The binder must not be parameterized with a generic interface");
            }

            this.groupInterface = groupInterface;
            this.binderField = FFM.findBinderField(groupInterface); // test binder field to report any errors early
            this.config = config;
            this.lookup = lookup;
        }

        /**
         * Generates a class that implements the {@link GroupBinder} interface for the group type using the current builder state, then returns a new instance
         * of that class.
         *
         * @return the {@code GroupBinder} implementation
         */
        public M build() {
            Prelinked.checkGeneration(groupInterface);
            return BCGroup.bootstrap(this, group(getNativeName(groupInterface)));
        }

        /**
         * Sets a custom {@link Object#equals} implementation for the group.
         *
         * <p>By default, an {@code equals} method will be generated with the same semantics as {@link Record#equals}, where the canonical getters act as
         * components. This means that the default implementation will not consider padding members or members with no corresponding getters.</p>
         *
         * @param equals the {@code equals} implementation
         *
         * @return this builder instance
         *
         * @see FFMCanonical
         */
        public SELF withEquals(BiPredicate<T, Object> equals) {
            this.equals = equals;
            return self();
        }

        /**
         * Sets a custom {@link Object#hashCode} implementation for the group.
         *
         * <p>By default, a {@code hashCode} method will be generated with the same semantics as {@link Record#hashCode}, where the canonical getters act as
         * components. This means that the default implementation will not consider padding members or members with no corresponding getters.</p>
         *
         * @param hashCode the {@code hashCode} implementation
         *
         * @return this builder instance
         *
         * @see FFMCanonical
         */
        public SELF withHashCode(ToIntFunction<T> hashCode) {
            this.hashCode = hashCode;
            return self();
        }

        /**
         * Sets a custom {@link Object#toString} implementation for the group.
         *
         * <p>By default, a {@code toString} method will be generated with the same semantics as {@link Record#toString}, where the canonical getters act as
         * components. This means that the default implementation will not consider padding members or members with no corresponding getters.</p>
         *
         * @param toString the {@code toString} implementation
         *
         * @return this builder instance
         *
         * @see FFMCanonical
         */
        public SELF withToString(Function<T, String> toString) {
            this.toString = toString;
            return self();
        }
    }

    /** A builder for {@link StructBinder} instances. */
    public static final class StructBinderBuilder<T> extends GroupBinderBuilder<T, StructLayout, StructBinder<T>, StructBinderBuilder<T>> {
        StructBinderBuilder(Class<T> structInterface, @Nullable FFMConfig config, MethodHandles.@Nullable Lookup lookup) {
            super(structInterface, config, lookup);
        }

        @Override StructBinderBuilder<T> self() { return this; }
        @Override BCGroup.Kind kind()           { return BCGroup.Kind.STRUCT; }

        /**
         * Generates a class that implements the {@link StructBinder} interface for the struct type using the current builder state, then returns a new instance
         * of that class.
         *
         * @return the {@code StructBinder} implementation
         */
        @Override
        public StructBinder<T> build() {
            return super.build(); // just to override the javadoc
        }
    }

    /** A builder for {@link UnionBinder} instances. */
    public static final class UnionBinderBuilder<T> extends GroupBinderBuilder<T, UnionLayout, UnionBinder<T>, UnionBinderBuilder<T>> {
        UnionBinderBuilder(Class<T> UnionInterface, @Nullable FFMConfig config, MethodHandles.@Nullable Lookup lookup) {
            super(UnionInterface, config, lookup);
        }

        @Override UnionBinderBuilder<T> self() { return this; }
        @Override BCGroup.Kind kind()          { return BCGroup.Kind.UNION; }

        /**
         * Generates a class that implements the {@link UnionBinder} interface for the union type using the current builder state, then returns a new instance
         * of that class.
         *
         * @return the {@code UnionBinder} implementation
         */
        @Override
        public UnionBinder<T> build() {
            return super.build(); // just to override the javadoc
        }
    }

    /**
     * Base class for struct and union mapping construction. Building an invalid group throws {@link IllegalStateException}. This includes duplicate field names
     * (also those promoted from anonymous groups) and missing padding between members.
     */
    public abstract static sealed class GroupMappingBuilder<
        L extends GroupLayout,
        SELF extends GroupMappingBuilder<L, SELF>
        >
        permits GroupBinderBuilder, StructMappingBuilder, UnionMappingBuilder {

        /** The group members, in layout order. The group mapping, and its layout, are created from these members. */
        private final List<GroupMapping.Member> members = new ArrayList<>();

        protected boolean automaticPadding = true;
        protected boolean checkPadding     = true;

        protected long sizeof;
        protected long alignof;

        protected long packAlignment = Long.MAX_VALUE;
        private   long alignas;

        protected GroupMappingBuilder() { }

        abstract SELF self();
        abstract BCGroup.Kind kind();

        /** Enables or disables automatic padding calculation. */
        public SELF automaticPadding(boolean enabled) {
            this.automaticPadding = enabled;
            return self();
        }

        /** Enables or disables validation of the group size with respect to its alignment. */
        public SELF checkPadding(boolean enabled) {
            this.checkPadding = enabled;
            return self();
        }

        /**
         * Limits the alignment of subsequently added members to the specified power of two.
         *
         * <p>Value members with a greater alignment are realigned automatically. Nested groups and arrays must already have an alignment no greater than
         * the pack alignment. Inline struct and union builders have their own packing settings. For a packed array, align the element first, e.g.
         * {@code int32_t.withByteAlignment(1).array(4)}.</p>
         *
         * <p>Packing the enclosing group does not change the offsets or size of a separately declared nested type. When modeling such a type at a lower
         * alignment, preserve its internal and trailing padding explicitly. For example, a byte followed by a naturally aligned 32-bit integer can be placed at
         * an odd address using {@code .struct("inner", s -> s.pack(1).m("tag", int8_t).padding(3).m("x", int32_t))}.</p>
         *
         * @throws IllegalArgumentException if the alignment is not a positive power of two
         */
        public SELF pack(long alignment) {
            this.packAlignment = checkAlignment(alignment);
            return self();
        }

        /**
         * Configures the minimum group alignment.
         *
         * @throws IllegalArgumentException if the alignment is not a positive power of two
         */
        public SELF alignas(long alignment) {
            this.alignas = checkAlignment(alignment);
            return self();
        }

        private static long checkAlignment(long alignment) {
            if (alignment <= 0L || (alignment & (alignment - 1L)) != 0L) {
                throw new IllegalArgumentException("Alignment must be a positive power of two: " + alignment);
            }
            return alignment;
        }

        /**
         * Adds a named member to this group.
         *
         * @throws IllegalArgumentException      if the name is blank or contains a dot
         * @throws UnsupportedOperationException if a nested group or array exceeds the configured {@link #pack pack alignment}
         */
        public SELF m(String name, DataMapping<?> mapping) {
            return add(Objects.requireNonNull(name, "name"), mapping);
        }

        /**
         * Adds a nested group and promotes its members to this scope.
         *
         * @throws UnsupportedOperationException if the group exceeds the configured {@link #pack pack alignment}
         */
        public SELF anonymous(GroupMapping<?> mapping) {
            return add(null, mapping);
        }

        private SELF add(@Nullable String name, DataMapping<?> mapping) {
            var layout = Objects.requireNonNull(mapping, "mapping").layout();
            if (layout.byteAlignment() > packAlignment) {
                // Aggregate alignment is always explicit, even when only the outer layout is over-aligned.
                if (!(layout instanceof ValueLayout)) {
                    var member = name == null ? "Anonymous group" : "Group member '" + name + "'";
                    throw new UnsupportedOperationException(
                        member + " has alignment " + layout.byteAlignment() + ". Nested groups and arrays must be declared with an alignment " +
                        "no greater than the pack alignment (" + packAlignment + "). " +
                        (layout instanceof SequenceLayout
                            ? "Align the element before creating the array, e.g. int32_t.withByteAlignment(1).array(4)"
                            : "Specify pack on the nested group and preserve any required internal and trailing padding")
                    );
                }
                mapping = mapping.withByteAlignment(packAlignment);
                layout = mapping.layout();
            }

            var member = name == null
                ? new GroupMapping.Anonymous((GroupMapping<?>)mapping)
                : new GroupMapping.Field(name, mapping);

            switch (kind()) {
                case STRUCT -> {
                    var layoutAlignment = layout.byteAlignment();
                    if (automaticPadding && sizeof % layoutAlignment != 0) {
                        padding(align(sizeof, layoutAlignment) - sizeof);
                    }

                    alignof = max(alignof, layoutAlignment);
                    sizeof += layout.byteSize();
                }
                case UNION -> {
                    alignof = max(alignof, layout.byteAlignment());
                    sizeof = max(sizeof, layout.byteSize());
                }
            }

            members.add(member);
            return self();
        }

        /** Adds an anonymous struct member. Its members are promoted to the scope of this group. */
        public SELF struct(Consumer<StructMappingBuilder> builder) {
            var nested = ffmStruct();
            builder.accept(nested);
            return anonymous(nested.build());
        }

        /** Adds a named struct member without requiring a Java interface for the nested struct type. */
        public SELF struct(String name, Consumer<StructMappingBuilder> builder) {
            var nested = ffmStruct();
            builder.accept(nested);
            return m(name, nested.build());
        }

        /** Adds an anonymous union member. Its members are promoted to the scope of this group. */
        public SELF union(Consumer<UnionMappingBuilder> builder) {
            var nested = ffmUnion();
            builder.accept(nested);
            return anonymous(nested.build());
        }

        /** Adds a named union member without requiring a Java interface for the nested union type. */
        public SELF union(String name, Consumer<UnionMappingBuilder> builder) {
            var nested = ffmUnion();
            builder.accept(nested);
            return m(name, nested.build());
        }

        /**
         * Adds the specified number of padding bytes. Zero has no effect.
         *
         * @throws IllegalArgumentException if the padding is negative
         */
        public SELF padding(long padding) {
            if (padding == 0L) {
                return self();
            }
            members.add(new GroupMapping.Padding(padding));
            sizeof = kind() == BCGroup.Kind.STRUCT ? sizeof + padding : max(sizeof, padding);
            return self();
        }

        /** Creates a snapshot, including any tail padding, without changing the builder. */
        GroupMapping<L> group(@Nullable String name) {
            var byteAlignment = max(1L, max(alignof, alignas));

            var snapshot = members;
            if (automaticPadding) {
                var sizeofAligned = align(sizeof, byteAlignment);
                if (sizeofAligned != sizeof) {
                    var padded = members.toArray(new GroupMapping.Member[members.size() + 1]);
                    padded[members.size()] = new GroupMapping.Padding(kind().paddingSize(sizeof, sizeofAligned));
                    snapshot = List.of(padded);
                }
            }

            GroupMapping<?> mapping;
            try {
                mapping = kind().mapping(name, snapshot, byteAlignment);
            } catch (IllegalArgumentException e) {
                throw new IllegalStateException(e.getMessage(), e);
            }

            if (checkPadding) {
                var layout = mapping.layout();
                if (!isAligned(layout.byteSize(), layout.byteAlignment())) {
                    throw new IllegalStateException("Group size is not a multiple of its alignment");
                }
            }

            // Each permitted builder fixes both the layout type and the corresponding group kind.
            @SuppressWarnings("unchecked")
            var group = (GroupMapping<L>)mapping;
            return group;
        }
    }

    /** A builder for struct mappings that do not require a Java interface, e.g. nested or anonymous struct members. */
    public static final class StructMappingBuilder extends GroupMappingBuilder<StructLayout, StructMappingBuilder> {
        StructMappingBuilder()                { }
        @Override StructMappingBuilder self() { return this; }
        @Override BCGroup.Kind kind()         { return BCGroup.Kind.STRUCT; }

        /** Builds an anonymous struct mapping. */
        public Mapping.Struct build() { return (Mapping.Struct)group(null); }

        /** Builds a named struct mapping. */
        public Mapping.Struct build(String name) { return (Mapping.Struct)group(Objects.requireNonNull(name)); }
    }

    /** A builder for union mappings that do not require a Java interface, e.g. nested or anonymous union members. */
    public static final class UnionMappingBuilder extends GroupMappingBuilder<UnionLayout, UnionMappingBuilder> {
        UnionMappingBuilder()                { }
        @Override UnionMappingBuilder self() { return this; }
        @Override BCGroup.Kind kind()        { return BCGroup.Kind.UNION; }

        /** Builds an anonymous union mapping. */
        public Mapping.Union build() { return (Mapping.Union)group(null); }

        /** Builds a named union mapping. */
        public Mapping.Union build(String name) { return (Mapping.Union)group(Objects.requireNonNull(name)); }
    }

    /**
     * Generates a class that implements the {@link UpcallBinder} interface for the specified upcall interface, using the configuration registered for the
     * interface, then returns a new instance of that class.
     *
     * @param upcallInterface the upcall interface
     *
     * @return the {@code UpcallBinder} implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UpcallBinder<T> ffmUpcall(Class<T> upcallInterface) {
        var config = getConfig(upcallInterface);
        return upcall(upcallInterface, config, config.lookup);
    }

    /**
     * Generates a class that implements the {@link UpcallBinder} interface for the specified upcall interface, using a default configuration created with the
     * specified lookup, then returns a new instance of that class.
     *
     * @param upcallInterface the upcall interface
     * @param lookup          a lookup with full privilege access, which defines the generated classes
     *
     * @return the {@code UpcallBinder} implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UpcallBinder<T> ffmUpcall(Class<T> upcallInterface, MethodHandles.Lookup lookup) {
        return upcall(upcallInterface, ffmConfigBuilder(lookup).build(), lookup);
    }

    /**
     * Generates a class that implements the {@link UpcallBinder} interface for the specified upcall interface, using the specified configuration, then returns
     * a new instance of that class.
     *
     * @param upcallInterface the upcall interface
     * @param config          the binding configuration, whose lookup defines the generated classes
     *
     * @return the {@code UpcallBinder} implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UpcallBinder<T> ffmUpcall(Class<T> upcallInterface, FFMConfig config) {
        return upcall(upcallInterface, config, config.lookup);
    }

    /**
     * Generates a class that implements the {@link UpcallBinder} interface for the specified upcall interface, using a configuration that is shared with
     * interfaces in other packages, then returns a new instance of that class.
     *
     * @param upcallInterface the upcall interface
     * @param config          the shared binding configuration
     * @param lookup          a lookup with full privilege access, which defines the generated classes instead of the lookup of {@code config}
     *
     * @return the {@code UpcallBinder} implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> UpcallBinder<T> ffmUpcall(Class<T> upcallInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        return upcall(upcallInterface, config, lookup);
    }

    private static <T> UpcallBinder<T> upcall(Class<T> upcallInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        Prelinked.checkGeneration(upcallInterface);
        if (config.debugGenerator) {
            apiLog("BOOTSTRAPPING UPCALL " + upcallInterface);
        }
        return new BCCallUp(config, lookup, upcallInterface).bootstrap();
    }

    /**
     * Returns the scoped arena.
     *
     * <p>This method is used for integration with LWJGL 3 callbacks. It should not be used for custom bindings.</p>
     */
    public static ScopedValue<Arena> ffmScopedArena() {
        // LWJGL 3 interop
        return ARENA;
    }

    /**
     * Runs the specified runnable within the scope of the specified arena. If the bindings generator needs to allocate memory before this method returns, it
     * will use this arena.
     *
     * <p>Explicitly free each {@link Callback} created in this scope after native code has stopped using it and before closing the arena.
     * Closing the arena releases the native stubs but leaves the callbacks registered with LWJGL.</p>
     *
     * <p>This method is used for integration with LWJGL 3 callbacks. It should not be used for custom bindings.</p>
     *
     * @param arena    the arena
     * @param runnable the runnable
     */
    public static void ffmScopedRun(Arena arena, Runnable runnable) {
        // LWJGL 3 interop
        ScopedValue
            .where(ARENA, arena)
            .run(runnable);
    }

    /**
     * Runs the specified operation within the scope of the specified arena. If the bindings generator needs to allocate memory before this method returns, it
     * will use this arena.
     *
     * <p>Explicitly free each {@link Callback} created in this scope after native code has stopped using it and before closing the arena.
     * Closing the arena releases the native stubs but leaves the callbacks registered with LWJGL.</p>
     *
     * <p>This method is used for integration with LWJGL 3 callbacks. It should not be used for custom bindings.</p>
     *
     * @param arena the arena
     * @param op    the operation
     *
     * @return the result of the operation
     */
    public static <R, X extends Throwable> R ffmScopedCall(Arena arena, ScopedValue.CallableOp<? extends R, X> op) throws X {
        // LWJGL 3 interop
        return ScopedValue
            .where(ARENA, arena)
            .call(op);
    }

    /**
     * Generates a class that implements the specified binding interface, using the configuration registered for the interface.
     *
     * @param bindingInterface the binding interface
     *
     * @return the generated binding implementation
     *
     * @throws IllegalStateException if no {@code FFMConfig} is registered for the specified interface
     * @see ##lookups Configurations and lookups
     */
    public static <T> T ffmGenerate(Class<T> bindingInterface) {
        try {
            var config = getConfig(bindingInterface);
            return generate(bindingInterface, config, config.lookup);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    /**
     * Generates a class that implements the specified binding interface, using a default configuration created with the specified lookup.
     *
     * <p>The default configuration has no {@link SymbolLookup}, so all functions must be called through explicit addresses, see
     * {@link FFMFunctionAddress}.</p>
     *
     * @param bindingInterface the binding interface
     * @param lookup           a lookup with full privilege access, which defines the generated classes
     *
     * @return the generated binding implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> T ffmGenerate(Class<T> bindingInterface, MethodHandles.Lookup lookup) {
        return ffmGenerate(bindingInterface, ffmConfigBuilder(lookup).build());
    }

    /**
     * Generates a class that implements the specified binding interface, using the specified configuration.
     *
     * @param bindingInterface the binding interface
     * @param config           the binding configuration, whose lookup defines the generated classes
     *
     * @return the generated binding implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> T ffmGenerate(Class<T> bindingInterface, FFMConfig config) {
        return ffmGenerate(bindingInterface, config, config.lookup);
    }

    /**
     * Generates a class that implements the specified binding interface, using a configuration that is shared with interfaces in other packages.
     *
     * <p>Bindings in different packages or modules may share a configuration, including the binders registered with it. Use this method only for interfaces
     * that the lookup of the configuration cannot access, otherwise use {@link #ffmGenerate(Class, FFMConfig)}.</p>
     *
     * @param bindingInterface the binding interface
     * @param config           the shared binding configuration
     * @param lookup           a lookup with full privilege access, which defines the generated classes instead of the lookup of {@code config}
     *
     * @return the generated binding implementation
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> T ffmGenerate(Class<T> bindingInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        // automatically register binding config
        var previous = BINDING_CONFIGS.put(bindingInterface, config);
        try {
            return generate(bindingInterface, config, lookup);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable t) {
            throw new RuntimeException(t);
        } finally {
            // reset previous binding config
            ffmConfig(bindingInterface, previous);
        }
    }

    /**
     * Generates a reusable binding factory, using the configuration registered for the interface.
     *
     * @param bindingInterface the binding interface
     *
     * @return a factory that reuses one hidden implementation class for all its instances
     *
     * @see #ffmGenerateFactory(Class, FFMConfig, MethodHandles.Lookup)
     * @see ##lookups Configurations and lookups
     */
    public static <T> BindingFactory<T> ffmGenerateFactory(Class<T> bindingInterface) {
        return ffmGenerateFactory(bindingInterface, getConfig(bindingInterface));
    }

    /**
     * Generates a reusable binding factory, using a default configuration created with the specified lookup.
     *
     * @param bindingInterface the binding interface
     * @param lookup           a lookup with full privilege access, which defines the generated classes
     *
     * @return a factory that reuses one hidden implementation class for all its instances
     *
     * @see #ffmGenerateFactory(Class, FFMConfig, MethodHandles.Lookup)
     * @see ##lookups Configurations and lookups
     */
    public static <T> BindingFactory<T> ffmGenerateFactory(Class<T> bindingInterface, MethodHandles.Lookup lookup) {
        return ffmGenerateFactory(bindingInterface, ffmConfigBuilder(lookup).build());
    }

    /**
     * Generates a reusable binding factory, using the specified configuration.
     *
     * @param bindingInterface the binding interface
     * @param config           the fixed binding configuration, whose lookup defines the generated classes
     *
     * @return a factory that reuses one hidden implementation class for all its instances
     *
     * @see #ffmGenerateFactory(Class, FFMConfig, MethodHandles.Lookup)
     * @see ##lookups Configurations and lookups
     */
    public static <T> BindingFactory<T> ffmGenerateFactory(Class<T> bindingInterface, FFMConfig config) {
        return ffmGenerateFactory(bindingInterface, config, config.lookup);
    }

    /**
     * Generates a reusable binding factory, using a configuration that is shared with interfaces in other packages.
     *
     * <p>Only the {@link SymbolLookup} varies between instances created by the factory. Each instance resolves its function addresses eagerly and stores
     * them in final fields of the hidden implementation class. Downcall handles and any argument/return transformations are linked lazily and shared by all
     * instances. Methods annotated with {@link FFMFunctionAddress} continue to receive their target as an explicit argument.</p>
     *
     * <p>Retain and reuse the returned factory: each call to this method defines a new implementation class. The existing {@link #ffmGenerate} methods
     * continue to generate independent implementations with lazy symbol resolution.</p>
     *
     * @param bindingInterface the binding interface
     * @param config           the fixed binding configuration; its {@code symbolLookup} is replaced by the lookup supplied to {@link BindingFactory#create}
     * @param lookup           a lookup with full privilege access, which defines the generated classes instead of the lookup of {@code config}
     *
     * @return the reusable binding factory
     *
     * @see ##lookups Configurations and lookups
     */
    public static <T> BindingFactory<T> ffmGenerateFactory(Class<T> bindingInterface, FFMConfig config, MethodHandles.Lookup lookup) {
        if (Prelinked.BINDINGS != null) {
            return Prelinked.factory(bindingInterface, config);
        }
        var previous = BINDING_CONFIGS.put(bindingInterface, config);
        try {
            var methods  = bindingInterface.getMethods();
            var symbols  = new String[methods.length];
            var indirect = new boolean[methods.length];
            for (var m = 0; m < methods.length; m++) {
                var method = methods[m];
                if (!method.isDefault() && !Modifier.isStatic(method.getModifiers()) && !hasFunctionAddress(method)) {
                    symbols[m] = getNativeName(method);
                    indirect[m] = method.isAnnotationPresent(FFMAddress.class);
                }
            }
            var implementation = generateClass(bindingInterface, config, lookup, methods, true);
            return new BindingFactory<>(implementation.findConstructor(
                implementation.lookupClass(), MethodType.methodType(void.class, MemorySegment[].class)
            ), symbols, indirect);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable t) {
            throw new RuntimeException(t);
        } finally {
            ffmConfig(bindingInterface, previous);
        }
    }

    /** A builder class for {@link FFMConfig}. */
    public static final class FFMConfigBuilder {

        private static final @Nullable Class<? extends Annotation> defaultNullableAnnotation;
        static {
            defaultNullableAnnotation = switch (Configuration.FFM_DEFAULT_NULLABLE_ANNOTATION.get("auto")) {
                case String annotationClassName when "none".equals(annotationClassName) -> null;
                case String annotationClassName -> {
                    Class<? extends Annotation> nullableAnnotation = null;

                    var custom = !"auto".equals(annotationClassName);
                    var popularNullableAnnotationClasses = custom
                        ? List.of(annotationClassName)
                        : List.of(
                            "org.jspecify.annotations.Nullable",
                            "javax.annotation.Nullable",
                            "org.jetbrains.annotations.Nullable",
                            "org.eclipse.jdt.annotation.Nullable",
                            "edu.umd.cs.findbugs.annotations.Nullable",
                            "org.checkerframework.checker.nullness.qual.Nullable"
                        );

                    for (var className : popularNullableAnnotationClasses) {
                        try {
                            var c = Class.forName(className);
                            if (Annotation.class.isAssignableFrom(c)) {
                                @SuppressWarnings("unchecked")
                                var annotationClass = (Class<? extends Annotation>)c;

                                FFMConfig.validateNullableAnnotationClass(annotationClass);
                                nullableAnnotation = annotationClass;
                                apiLog("Default nullable annotation: " + annotationClass);
                                break;
                            }
                        } catch (Exception e) {
                            if (custom) {
                                throw new IllegalStateException(e); // fail here if custom
                            }
                            // ignore
                        }
                    }

                    yield nullableAnnotation;
                }
                case Class<?> annotationClass -> {
                    @SuppressWarnings("unchecked")
                    var nullableAnnotationClass = (Class<? extends Annotation>)annotationClass;
                    FFMConfig.validateNullableAnnotationClass(nullableAnnotationClass); // fail here if invalid
                    yield nullableAnnotationClass;
                }
                default -> null;
            };
        }

        private final MethodHandles.Lookup lookup;

        private @Nullable Class<? extends Annotation>
                                            nullableAnnotation = defaultNullableAnnotation;
        private @Nullable SymbolLookup      symbolLookup;
        private @Nullable TraceConsumer     traceConsumer;
        private @Nullable Predicate<Method> tracingFilter;
        private @Nullable Function<Method, @Nullable Boolean>
                                            criticalOverride;

        private boolean checks         = Checks.CHECKS;
        private boolean debugGenerator = Configuration.DEBUG_GENERATOR.get(false);

        FFMConfigBuilder(MethodHandles.Lookup lookup) {
            this.lookup = lookup;
        }

        public FFMConfigBuilder withNullableAnnotation(Class<? extends Annotation> annotation) {
            this.nullableAnnotation = annotation;
            return this;
        }

        /** Enables function pointer retrieval using a {@link SymbolLookup}. */
        public FFMConfigBuilder withSymbolLookup(SymbolLookup lookup) {
            this.symbolLookup = lookup;
            return this;
        }

        /** Enables function pointer retrieval using a {@link FunctionProvider}. */
        public FFMConfigBuilder withFunctionProvider(FunctionProvider provider) {
            return this.withSymbolLookup(name -> {
                var address = provider.getFunctionAddress(name);
                return address == MemoryUtil.NULL
                    ? Optional.empty()
                    : Optional.of(MemorySegment.ofAddress(address));
            });
        }

        /**
         * Enables function call tracing.
         *
         * @param consumer the trace consumer
         */
        public FFMConfigBuilder withTracing(TraceConsumer consumer) {
            this.traceConsumer = consumer;
            return this;
        }

        /**
         * Enables function call tracing with filtering.
         *
         * @param consumer the trace consumer
         * @param filter   the filter that selects which methods will be instrumented for tracing. Optional.
         */
        public FFMConfigBuilder withTracing(TraceConsumer consumer, Predicate<Method> filter) {
            this.traceConsumer = consumer;
            this.tracingFilter = filter;
            return this;
        }

        /**
         * Enables {@link FFMCritical} annotation overriding.
         *
         * <p>Interfaces and methods may be statically configured with the {@link FFMCritical} annotation. This configuration is respected when no critical
         * override is specified in the {@code FFMConfig}. When an override is specified:</p>
         * <ul>
         *     <li>If the override returns null for a method, the static configuration is respected.</li>
         *     <li>If the override returns {@link Boolean#TRUE} for a method, {@link Linker.Option#critical} is forcibly enabled.</li>
         *     <li>If the override returns {@link Boolean#FALSE} for a method, {@link Linker.Option#critical} is forcibly disabled.</li>
         * </ul>
         *
         * <p>This override is useful when the static configuration is not appropriate in certain execution contexts. For example, when running an application
         * with debug facilities enabled, functions that would normally never call back into Java may start doing so. This violates the critical function
         * requirements. Conversely, functions that were not annotated as critical may be forcibly made critical in release builds of the application.</p>
         */
        public FFMConfigBuilder withCriticalOverride(Function<Method, @Nullable Boolean> criticalOverride) {
            this.criticalOverride = criticalOverride;
            return this;
        }

        /**
         * Enables or disables runtime checks.
         *
         * <p>Defaults to {@link Checks#CHECKS}.</p>
         *
         * @param enabled whether to enable runtime checks
         */
        public FFMConfigBuilder withChecks(boolean enabled) {
            this.checks = enabled;
            return this;
        }

        /**
         * Enables or disables debug output.
         *
         * <p>Defaults to {@link Configuration#DEBUG_GENERATOR}.</p>
         *
         * @param enabled whether to enable debug output
         */
        public FFMConfigBuilder withDebugGenerator(boolean enabled) {
            this.debugGenerator = enabled;
            return this;
        }

        /** Builds the binding configuration instance. */
        public FFMConfig build() {
            return new FFMConfig(
                nullableAnnotation,
                lookup,
                symbolLookup,
                traceConsumer,
                tracingFilter,
                criticalOverride,
                checks,
                debugGenerator
            );
        }
    }

    /**
     * Creates a builder for {@link FFMConfig} instances, with the default state.
     *
     * @param lookup a lookup with full privilege access, usually {@code MethodHandles.lookup()}. It defines the classes generated with the configuration, which
     *               belong to its package.
     *
     * @return the configuration builder
     *
     * @see ##lookups Configurations and lookups
     */
    public static FFMConfigBuilder ffmConfigBuilder(MethodHandles.Lookup lookup) {
        return new FFMConfigBuilder(lookup);
    }

    /**
     * Registers a binding configuration for the specified package.
     *
     * <p>The specified configuration will be used when generating any interface that belongs to this package, for which a more specific configuration does not
     * exist.</p>
     *
     * @param _package the package
     * @param config   the binding configuration, or null to unregister the specified package
     *
     * @see #ffmConfig(Class, FFMConfig)
     */
    public static void ffmConfig(Package _package, @Nullable FFMConfig config) {
        if (config == null) {
            BINDING_CONFIGS.remove(_package);
        } else {
            BINDING_CONFIGS.put(_package, config);
        }
    }

    /**
     * Registers a binding configuration for the specified class.
     *
     * <p>The specified configuration will be used when generating any interface that is this class or is enclosed by it, for which a more specific
     * configuration does not exist.</p>
     *
     * @param _class the class
     * @param config the binding configuration, or null to unregister the specified class
     *
     * @see #ffmConfig(Package, FFMConfig)
     */
    public static void ffmConfig(Class<?> _class, @Nullable FFMConfig config) {
        if (config == null) {
            BINDING_CONFIGS.remove(_class);
        } else {
            BINDING_CONFIGS.put(_class, config);
        }
    }

}
