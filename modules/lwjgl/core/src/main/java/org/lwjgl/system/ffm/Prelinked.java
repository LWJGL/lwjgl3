/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.Configuration;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.atomic.*;
import java.util.function.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;
import static org.lwjgl.system.ffm.BCUtil.*;

/** Image-heap data shared by bindings. Only Targets may hold process-specific state. */
public final class Prelinked {

    // The Native Image feature initializes this class during image building.
    static final @Nullable Map<Class<?>, Prelinked> BINDINGS =
        "buildtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode")) ? new HashMap<>() : null;

    static final @Nullable Boolean CLANG_COMPAT = BINDINGS == null ? null : Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT.get();
    static final @Nullable Boolean MSVC_COMPAT  = BINDINGS == null ? null : Configuration.FFM_MSVC_HFA_ABI_COMPAT.get();

    // Only binder discovery in the image builder may initialize newly generated classes.
    static final ScopedValue<Consumer<MethodHandles.Lookup>> INITIALIZER = ScopedValue.newInstance();

    static void checkGeneration(Class<?> type) {
        if (BINDINGS != null && !INITIALIZER.isBound()) {
            throw new IllegalStateException("Declare a build-time binder on " + type.getName());
        }
    }

    static MethodHandles.Lookup generated(MethodHandles.Lookup lookup) {
        if (BINDINGS != null) {
            INITIALIZER.get().accept(lookup);
        }
        return lookup;
    }

    static void generateConstructor(ClassBuilder builder, ClassDesc self) {
        var targets = Targets.class.describeConstable().orElseThrow();
        builder.withField("targets", targets, ACC_PRIVATE | ACC_FINAL)
            .withMethod(INIT_NAME, MethodTypeDesc.of(CD_void, targets), ACC_PUBLIC, mb -> mb.withCode(cb -> cb
                .aload(0).invokespecial(CD_Object, INIT_NAME, MTD_void)
                .aload(0).aload(1).putfield(self, "targets", targets)
                .return_()));
    }

    static void generateConstant(ClassBuilder builder, ClassDesc self, Method method, int index) {
        var targets = Targets.class.describeConstable().orElseThrow();
        var type = method.getReturnType();
        var desc = getMethodTypeDesc(method);
        var boxed = MethodType.methodType(type).wrap().returnType().describeConstable().orElseThrow();
        builder.withMethod(method.getName(), desc, ACC_PUBLIC, mb -> mb.withCode(cb -> {
            cb.aload(0).getfield(self, "targets", targets).loadConstant(index)
                .invokevirtual(targets, "constant", MethodTypeDesc.of(CD_Object, CD_int))
                .checkcast(boxed);
            if (type.isPrimitive()) {
                cb.invokevirtual(boxed, type.getName() + "Value", desc);
            }
            cb.return_(TypeKind.from(desc.returnType()));
        }));
    }

    static void loadTarget(CodeBuilder cb, ClassDesc self, Class<?> type, Method method, int index, boolean loadAddress) {
        var bootstrap = ofConstantBootstrap(Prelinked.class.describeConstable().orElseThrow(), "link", CD_MethodHandle, CD_Class, CD_MethodType);
        cb.ldc(DynamicConstantDesc.ofNamed(bootstrap, method.getName(), CD_MethodHandle, type.describeConstable().orElseThrow(), getMethodTypeDesc(method)));
        if (loadAddress) {
            var targets = Targets.class.describeConstable().orElseThrow();
            cb.aload(0).getfield(self, "targets", targets).loadConstant(index)
                .invokevirtual(targets, "address", MethodTypeDesc.of(CD_MemorySegment, CD_int));
        }
    }

    /** Resolved by the image builder only for reachable methods. [INTERNAL API] */
    public static MethodHandle link(MethodHandles.Lookup lookup, String name, Class<?> constantType, Class<?> type, MethodType descriptor) throws ReflectiveOperationException {
        var method = type.getMethod(name, descriptor.parameterArray());
        var config = MethodHandles.classData(lookup, DEFAULT_NAME, FFMConfig.class);
        return new BCCallDown(config, method, lookup, true).bootstrap();
    }

    /** Resolve a generated adapter's class data in the image builder. [INTERNAL API] */
    public static Object data(MethodHandles.Lookup lookup, String name, Class<?> type, int index) throws IllegalAccessException {
        return MethodHandles.classDataAt(lookup, name, type, index);
    }

    private final MethodHandle constructor;
    private final boolean checks;
    private final @Nullable Class<?> nullable;
    private final FFM.ConstantReader[] constants;
    private final String[] symbols;
    private final boolean[] indirect;

    Prelinked(MethodHandles.Lookup implementation, Method[] methods, FFMConfig config) throws ReflectiveOperationException {
        checks = config.checks;
        nullable = config.nullableAnnotation;
        constructor = implementation.findConstructor(implementation.lookupClass(), MethodType.methodType(void.class, Targets.class))
            .asType(MethodType.methodType(Object.class, Targets.class));
        constants = new FFM.ConstantReader[methods.length];
        symbols = new String[methods.length];
        indirect = new boolean[methods.length];
        for (int i = 0; i < methods.length; i++) {
            var method = methods[i];
            if (Modifier.isAbstract(method.getModifiers()) && !hasFunctionAddress(method)) {
                if (method.isAnnotationPresent(FFMConstant.class)) {
                    constants[i] = FFM.constantReader(config, method);
                }
                symbols[i] = getNativeName(method);
                indirect[i] = method.isAnnotationPresent(FFMAddress.class);
            }
        }
    }

    private static Prelinked lookup(Class<?> type, FFMConfig config) {
        var binding = Objects.requireNonNull(BINDINGS).get(type);
        if (binding == null) {
            throw new IllegalStateException("Missing Native Image binding for " + type.getName()
                + ". Pass the interface class literal to ffmGenerate or ffmGenerateFactory, or annotate the reachable interface with @FFMPrelink.");
        }
        if (config.traceConsumer != null || config.criticalOverride != null) {
            throw new IllegalArgumentException("Native Image bindings do not support tracing or critical overrides: " + type.getName());
        }
        if (config.checks != binding.checks) {
            throw mismatch(type, "withChecks", config.checks, binding.checks, Configuration.DISABLE_CHECKS);
        }
        if (config.nullableAnnotation != binding.nullable) {
            var actual = config.nullableAnnotation == null ? "none" : config.nullableAnnotation.getName();
            var expected = binding.nullable == null ? "none" : binding.nullable.getName();
            throw mismatch(type, "withNullableAnnotation", actual, expected, Configuration.FFM_DEFAULT_NULLABLE_ANNOTATION);
        }
        // Ignore changes to compatibility flags on targets where they have no effect.
        if (UnsignedABI.CURRENT != UnsignedABI.current(CLANG_COMPAT)) {
            throw abiMismatch(type, Configuration.FFM_CLANG_SMALLINT_ABI_COMPAT, CLANG_COMPAT);
        }
        if (BCCall.MSVC_HFA_COMPAT != BCCall.msvcHFACompat(MSVC_COMPAT)) {
            throw abiMismatch(type, Configuration.FFM_MSVC_HFA_ABI_COMPAT, MSVC_COMPAT);
        }
        return binding;
    }

    private static IllegalArgumentException abiMismatch(Class<?> type, Configuration<Boolean> option, @Nullable Boolean expected) {
        return new IllegalArgumentException("Native Image binding " + type.getName() + " was built with "
            + option.getProperty() + "=" + (expected == null ? "default" : expected)
            + ". Remove the runtime override or rebuild the image with the desired ABI.");
    }

    private static IllegalArgumentException mismatch(Class<?> type, String method, Object actual, Object expected, Configuration<?> option) {
        return new IllegalArgumentException("Native Image binding " + type.getName() + " requests " + actual + " for " + method
            + "(...), but the image-wide value is " + expected + ". Omit the per-binding override or match the image default."
            + " Also check the runtime setting of " + option.getProperty() + ".");
    }

    static <T> BindingFactory<T> factory(Class<T> type, FFMConfig config) {
        var binding = lookup(type, config);
        for (int i = 0; i < binding.constants.length; i++) {
            if (binding.constants[i] != null) {
                throw new IllegalStateException("Binding factories do not support FFMConstant methods: " + type.getName() + " (symbol " + binding.symbols[i] + ")");
            }
        }
        return new BindingFactory<>(MethodHandles.filterArguments(binding.constructor, 0, Factory.TARGETS), binding.symbols, binding.indirect);
    }

    private static final class Factory {
        static final MethodHandle TARGETS;

        static {
            try {
                TARGETS = MethodHandles.lookup().findConstructor(Targets.class, MethodType.methodType(void.class, MemorySegment[].class));
            } catch (ReflectiveOperationException e) {
                throw new AssertionError(e);
            }
        }
    }

    static <T> T create(Class<T> type, FFMConfig config) {
        var binding = lookup(type, config);
        try {
            return type.cast((Object)binding.constructor.invokeExact(new Targets(binding, config.symbolLookup)));
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable t) {
            throw new RuntimeException(t);
        }
    }

    /** Per-instance, lazy symbol resolution for generated code in the binding's package. [INTERNAL API] */
    public static final class Targets {
        private static final Object NULL = new Object();

        private final @Nullable Prelinked binding;
        private final @Nullable SymbolLookup symbolLookup;
        private final AtomicReferenceArray<Object> values;

        private Targets(Prelinked binding, @Nullable SymbolLookup symbolLookup) {
            this.binding = binding;
            this.symbolLookup = symbolLookup;
            values = new AtomicReferenceArray<>(binding.constants.length);
        }

        private Targets(MemorySegment[] addresses) {
            binding = null;
            symbolLookup = null;
            values = new AtomicReferenceArray<>(addresses);
        }

        public MemorySegment address(int index) {
            var value = values.get(index);
            return (MemorySegment)(value == null ? resolve(index) : value);
        }

        public @Nullable Object constant(int index) {
            var value = values.get(index);
            if (value == null) {
                value = resolve(index);
            }
            return value == NULL ? null : value;
        }

        private synchronized Object resolve(int index) {
            var value = values.get(index);
            if (value == null) {
                var binding = Objects.requireNonNull(this.binding);
                var reader = binding.constants[index];
                value = reader == null
                    ? findSymbol(symbolLookup, binding.symbols[index], binding.indirect[index], "function")
                    : Objects.requireNonNullElse(FFM.readConstant(symbolLookup, binding.symbols[index], binding.indirect[index], reader), NULL);
                values.set(index, value);
            }
            return value;
        }
    }
}
