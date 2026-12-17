/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.mapping.*;

import java.lang.classfile.*;
import java.lang.classfile.attribute.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.function.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static java.lang.invoke.MethodType.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.BCCall.FeatureFlag.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;
import static org.lwjgl.system.ffm.BCUtil.*;

final class BCGroup {

    private static final MethodTypeDesc MTD_MemoryBackend = MethodTypeDesc.of(CD_MemoryBackend);

    private static final int CDATA_LAYOUT = 0;

    private static final int CDATA_ADDRESS     = 1;
    private static final int CDATA_CONSTRUCTOR = 2;
    private static final int CDATA_MAPPING     = 3;

    private static final int CDATA_IMPL_EQUALS   = 1;
    private static final int CDATA_IMPL_HASHCODE = 2;
    private static final int CDATA_IMPL_TOSTRING = 3;

    private BCGroup() {
    }

    /** Matching MemoryBackend loads and stores for each native storage type. */
    private enum Access {
        BYTE   (ValueLayout.JAVA_BYTE,   "getByte",    MTD_byte_long,   "putByte",    MTD_void_long_byte),
        SHORT  (ValueLayout.JAVA_SHORT,  "getShort",   MTD_short_long,  "putShort",   MTD_void_long_short),
        INT    (ValueLayout.JAVA_INT,    "getInt",     MTD_int_long,    "putInt",     MTD_void_long_int),
        LONG   (ValueLayout.JAVA_LONG,   "getLong",    MTD_long_long,   "putLong",    MTD_void_long_long),
        ADDRESS(ValueLayout.ADDRESS,     "getAddress", MTD_long_long,   "putAddress", MTD_void_long_long),
        FLOAT  (ValueLayout.JAVA_FLOAT,  "getFloat",   MTD_float_long,  "putFloat",   MTD_void_long_float),
        DOUBLE (ValueLayout.JAVA_DOUBLE, "getDouble",  MTD_double_long, "putDouble",  MTD_void_long_double);

        final long           alignment;
        final String         get, put;
        final MethodTypeDesc getType, putType;

        Access(ValueLayout layout, String get, MethodTypeDesc getType, String put, MethodTypeDesc putType) {
            this.alignment = layout.byteAlignment();
            this.get = get;
            this.getType = getType;
            this.put = put;
            this.putType = putType;
        }
    }

    /** A member resolved at generation time, including its enclosing groups' offsets. */
    private static final class Member {
        final String         name;
        final DataMapping<?> mapping;
        final long           offset;

        List<Method> methods = List.of();

        Member(String name, DataMapping<?> mapping, long offset) {
            this.name = name;
            this.mapping = mapping;
            this.offset = offset;
        }

        /** Returns the member layout. Its alignment matches the member layout in the group layout, but it is named after the member type. */
        MemoryLayout layout() {
            return mapping.layout();
        }

        CodeBuilder buildAddress(CodeBuilder cb, ClassDesc thisClass) {
            cb
                .aload(cb.receiverSlot())
                .getfield(thisClass, "address", CD_long);

            if (offset != 0L) {
                cb
                    .loadConstant(offset)
                    .ladd();
            }

            return cb;
        }

        private Access access() {
            return switch (layout()) {
                case ValueLayout.OfBoolean _, ValueLayout.OfByte _ -> Access.BYTE;
                case ValueLayout.OfChar _, ValueLayout.OfShort _ -> Access.SHORT;
                case ValueLayout.OfInt _ -> Access.INT;
                case ValueLayout.OfLong _ -> Access.LONG;
                case AddressLayout _ -> Access.ADDRESS;
                case ValueLayout.OfFloat _ -> Access.FLOAT;
                case ValueLayout.OfDouble _ -> Access.DOUBLE;
                default -> throw new AssertionError(layout());
            };
        }

        private String accessorName(Access access, String name) {
            return access.alignment <= layout().byteAlignment() ? name : name + "Unaligned";
        }

        /** Pushes the memory backend and member address, ready for a load or store. */
        CodeBuilder buildAccess(CodeBuilder cb, ClassDesc thisClass) {
            cb.invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend);
            return buildAddress(cb, thisClass);
        }

        CodeBuilder buildLoad(CodeBuilder cb, ClassDesc thisClass) {
            var access = access();
            return buildAccess(cb, thisClass)
                .invokeinterface(CD_MemoryBackend, accessorName(access, access.get), access.getType);
        }

        void buildStore(CodeBuilder cb) {
            var access = access();
            cb.invokeinterface(CD_MemoryBackend, accessorName(access, access.put), access.putType);
        }

        /** Resolve the carrier before dispatching on the layout. Native integers can share storage with other types. */
        MemoryLayout accessorLayout(Class<?> carrier, Method method) {
            var layout = layout();
            boolean valid;
            if (mapping instanceof Mapping.CLong || mapping instanceof Mapping.Size) {
                valid = carrier == long.class;
            } else if (!carrier.isPrimitive()) {
                return layout;
            } else {
                valid = switch (layout) {
                    case ValueLayout.OfBoolean _ -> carrier == boolean.class;
                    case ValueLayout.OfByte _ -> carrier == byte.class || carrier == boolean.class || carrier == int.class || carrier == long.class;
                    case ValueLayout.OfShort _, ValueLayout.OfChar _ ->
                        carrier == short.class || carrier == boolean.class || carrier == int.class || carrier == long.class ||
                        (carrier == char.class && mapping instanceof IntegerMapping<?> integer && !integer.signed());
                    case ValueLayout.OfInt _ -> carrier == int.class || carrier == boolean.class || carrier == long.class;
                    case ValueLayout.OfLong _, AddressLayout _ -> carrier == long.class;
                    case ValueLayout.OfFloat _ -> carrier == float.class;
                    case ValueLayout.OfDouble _ -> carrier == double.class;
                    default -> false;
                };
            }
            if (!valid) {
                throw methodException("Cannot access member '" + name + "' of type " + layout + " as " + carrier.getName(), method);
            }
            return layout;
        }

        private boolean needsConversion(Class<?> carrier) {
            return switch (layout()) {
                case ValueLayout.OfByte _ -> carrier == int.class || carrier == long.class;
                case ValueLayout.OfShort _, ValueLayout.OfChar _ -> carrier == char.class || carrier == int.class || carrier == long.class;
                case ValueLayout.OfInt _ -> carrier == long.class;
                default -> false;
            };
        }

        /** Size references always interpret the native integer as an unsigned count, regardless of its Java getters. */
        void buildPrimitiveGetter(CodeBuilder cb, ClassDesc thisClass, Class<?> carrier, boolean size) {
            buildLoad(cb, thisClass);
            if (carrier == boolean.class) {
                cb.ifThenElse(Opcode.IFNE, CodeBuilder::iconst_1, CodeBuilder::iconst_0);
            } else if (needsConversion(carrier)) {
                var unsigned = size || mapping instanceof IntegerMapping<?> integer && !integer.signed();
                if (unsigned) {
                    switch (layout()) {
                        case ValueLayout.OfByte _ -> cb.loadConstant(0xFF).iand();
                        case ValueLayout.OfShort _, ValueLayout.OfChar _ -> cb.i2c();
                        default -> { }
                    }
                }
                if (carrier == long.class) {
                    cb.i2l();
                    if (unsigned && layout() instanceof ValueLayout.OfInt) {
                        cb
                            .loadConstant(0xFFFF_FFFFL)
                            .land();
                    }
                }
            }
        }

        void buildPrimitiveSetter(CodeBuilder cb, ClassDesc thisClass, Class<?> carrier) {
            buildAccess(cb, thisClass).loadLocal(TypeKind.from(carrier), cb.parameterSlot(0));
            if (needsConversion(carrier)) {
                if (carrier == long.class) {
                    cb.l2i();
                }
                switch (layout()) {
                    case ValueLayout.OfByte _ -> cb.i2b();
                    case ValueLayout.OfShort _, ValueLayout.OfChar _ -> cb.i2s();
                    default -> { }
                }
            }
            buildStore(cb);
        }
    }

    private record Getter(Member member, Method method) { }

    private static RuntimeException memberException(String message, Class<?> groupInterface, String member) {
        return new IllegalStateException(String.format("%s (%s::%s)", message, groupInterface.getSimpleName(), member));
    }

    private static RuntimeException methodException(String message, Method method) {
        return new IllegalStateException(String.format("%s (%s::%s)", message, method.getDeclaringClass(), method.getName()));
    }

    static byte[] generateImplementation(
        FFMConfig config,
        MethodHandles.Lookup lookup,
        GroupMapping<?> group,
        FFM.GroupBinderBuilder<?, ?, ?, ?> builder
    ) {
        var groupInterface = builder.groupInterface;
        // Hidden classes belong to the package of the lookup that defines them
        var thisClass = ClassDesc.of(
            lookup.lookupClass().getPackageName(),
            groupInterface.getSimpleName() + "Impl"
        );
        return of().build(thisClass, classBuilder -> {
            var groupDesc = groupInterface.describeConstable().orElseThrow();

            // Group extends java.lang.Record. Currently this does not add much value,
            // other than making group.getClass().getRecordComponents() work
            classBuilder
                .withVersion(latestMajorVersion(), latestMinorVersion())
                .withFlags(AccessFlag.PUBLIC, AccessFlag.FINAL)
                .withSuperclass(CD_Record)
                .withInterfaceSymbols(groupDesc)
                .withField("address", CD_long, ACC_PRIVATE | ACC_FINAL)
                .withMethod(INIT_NAME, MTD_void_long, 0, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .lload(cb.parameterSlot(0))
                    .putfield(thisClass, "address", CD_long)
                    .aload(cb.receiverSlot())
                    .invokespecial(CD_Record, INIT_NAME, MTD_void, false)
                    .return_()
                ));

            var memberMap = compileMemberAccessors(groupInterface, group);

            // Don't need canonical getters if all of equals, hashCode, toString are provided
            var hasPrivateGetters =
                builder.equals == null ||
                builder.hashCode == null ||
                builder.toString == null;

            // GENERATE GETTERS
            var getters = new ArrayList<Getter>();
            for (var member : memberMap.values()) {
                Method canonical = null;
                int getterCount = 0;
                for (var method : member.methods) {
                    if (method.getParameterCount() != 0) {
                        continue; // setter
                    }
                    if (method.getReturnType() == void.class) {
                        throw methodException("Group getter returns void", method);
                    }

                    getterCount++;
                    if (method.isAnnotationPresent(FFMCanonical.class)) {
                        if (canonical != null && canonical.isAnnotationPresent(FFMCanonical.class)) {
                            throw memberException("Multiple canonical getters found", groupInterface, member.name);
                        }
                        canonical = method;
                    } else if (canonical == null || (member.name.equals(method.getName()) && !canonical.isAnnotationPresent(FFMCanonical.class))) {
                        canonical = method;
                    }

                    var descriptor = getMethodTypeDesc(method);
                    classBuilder.withMethod(method.getName(), descriptor, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                            var returnType   = method.getReturnType();
                            var memberLayout = member.accessorLayout(returnType, method);
                            if (returnType.isPrimitive()) {
                                member.buildPrimitiveGetter(cb, thisClass, returnType, false);
                            } else if (returnType == MemorySegment.class) {
                                var autoSize = method.getAnnotation(FFMSize.class);
                                switch (memberLayout) {
                                    case AddressLayout address -> {
                                        var target   = address.targetLayout();
                                        var nullable = isNullable(config, method);
                                        member.buildLoad(cb, thisClass);
                                        if (nullable || target.isPresent() || autoSize != null) {
                                            // Never give a null pointer a nonzero extent.
                                            cb.dup2().lconst_0().lcmp().ifThen(Opcode.IFEQ, bcb -> {
                                                bcb.pop2();
                                                if (nullable) {
                                                    bcb.aconst_null();
                                                } else {
                                                    bcb.getstatic(CD_MemorySegment, "NULL", CD_MemorySegment);
                                                }
                                                bcb.areturn();
                                            });
                                        }
                                        cb.invokestatic(CD_MemorySegment, "ofAddress", MTD_MemorySegment_long, true);
                                        if (autoSize != null) {
                                            buildAutoSize(cb, thisClass, memberMap, method, autoSize, target.orElse(ValueLayout.JAVA_BYTE))
                                                .invokeinterface(CD_MemorySegment, "reinterpret", MTD_MemorySegment_long);
                                        } else if (target.isPresent()) {
                                            cb.loadConstant(target.get().byteSize())
                                                .invokeinterface(CD_MemorySegment, "reinterpret", MTD_MemorySegment_long);
                                        }
                                    }
                                    case SequenceLayout sequenceLayout -> {
                                        member.buildAddress(cb, thisClass)
                                            .invokestatic(CD_MemorySegment, "ofAddress", MTD_MemorySegment_long, true);
                                        if (autoSize != null) {
                                            buildAutoSize(cb, thisClass, memberMap, method, autoSize, sequenceLayout.elementLayout());
                                        } else {
                                            cb.loadConstant(sequenceLayout.byteSize());
                                        }
                                        cb.invokeinterface(CD_MemorySegment, "reinterpret", MTD_MemorySegment_long);
                                    }
                                    default -> throw methodException("Unsupported MemorySegment getter layout: " + memberLayout, method);
                                }
                            } else if (returnType == String.class) {
                                var charset = getCharsetType(method);

                                switch (memberLayout) {
                                    // pointer to string
                                    case AddressLayout _ -> {
                                        member.buildLoad(cb, thisClass);
                                        if (isNullable(config, method)) {
                                            cb
                                                .dup2()
                                                .lconst_0()
                                                .lcmp()
                                                .ifThenElse(Opcode.IFEQ,
                                                    bcb -> bcb
                                                        .pop2()
                                                        .aconst_null(),
                                                    bcb -> buildStringGetter(bcb, thisClass, memberMap, method, charset)
                                                )
                                                .areturn();
                                        } else {
                                            buildNullPointerCheck(cb);
                                            buildStringGetter(cb, thisClass, memberMap, method, charset);
                                        }
                                    }
                                    // character array
                                    case SequenceLayout _ -> {
                                        member.buildAddress(cb, thisClass);
                                        buildStringGetter(cb, thisClass, memberMap, method, charset);
                                    }
                                    default -> throw methodException("Unsupported String getter layout: " + memberLayout, method);
                                }
                            } else {
                                var field = binderField(config, builder, group, returnType, memberLayout, method);

                                switch (memberLayout) {
                                    case AddressLayout _ -> {
                                        // pointer to group, dereference memory address
                                        loadBinder(cb, field);
                                        member.buildLoad(cb, thisClass)
                                            .invokeinterface(CD_GroupBinder, isNullable(config, method) ? "ofAddressSafe" : "ofAddress", MTD_Object_long)
                                        /*.checkcast(returnType.describeConstable().orElseThrow())*/
                                        ;
                                    }
                                    case GroupLayout _ -> {
                                        if (DEBUG && isNullable(config, method)) {
                                            throw methodException("Nested group members cannot be nullable", method);
                                        }
                                        // nested group, return view of member address
                                        loadBinder(cb, field);
                                        member.buildAddress(cb, thisClass)
                                            .invokeinterface(CD_GroupBinder, "ofAddress", MTD_Object_long)
                                        /*.checkcast(returnType.describeConstable().orElseThrow())*/
                                        ;
                                    }
                                    // TODO: callback binder not allowed here?
                                    default -> throw methodException("Unsupported getter layout: " + memberLayout, method);
                                }
                            }

                            cb.return_(TypeKind.from(descriptor.returnType()));
                        })
                    );
                }
                if (canonical != null) {
                    if (hasPrivateGetters && getterCount > 1 && !member.name.equals(canonical.getName()) && !canonical.isAnnotationPresent(FFMCanonical.class)) {
                        throw memberException("Failed to find canonical getter for layout member", groupInterface, member.name);
                    }
                    getters.add(new Getter(member, canonical));
                }
            }

            classBuilder
                .with(RecordAttribute.of(
                    getters.stream().map(Getter::method)
                        .map(getter -> RecordComponentInfo.of(
                            getter.getName(),
                            getter.getReturnType().describeConstable().orElseThrow()
                        ))
                        .toArray(RecordComponentInfo[]::new)
                ));

            // Generate private getters for pointer members
            if (hasPrivateGetters) {
                for (var getter : getters) {
                    var member = getter.member();

                    var memberLayout = member.layout();
                    if (!(memberLayout instanceof AddressLayout)) {
                        continue;
                    }

                    var method = getter.method();
                    if (method.getReturnType() == long.class) {
                        continue;
                    }

                    if (builder.equals == null || builder.hashCode == null) {
                        classBuilder.withMethod("__address__" + method.getName(), MTD_long, ACC_PRIVATE | ACC_FINAL, mb -> mb.withCode(cb -> {
                                member.buildLoad(cb, thisClass)
                                    .lreturn();
                            })
                        );
                    }

                    if (builder.toString == null) {
                        classBuilder.withMethod("__toString__" + method.getName(), MTD_String, ACC_PRIVATE | ACC_FINAL, mb -> mb.withCode(cb -> {
                                member.buildLoad(cb, thisClass)
                                    .invokestatic(CD_Long, "toHexString", MTD_String_long)
                                    .invokedynamic(DCSD_StringConcatFactory_makeConcatWithConstants_AddressToHexString)
                                    .areturn();
                            })
                        );
                    }
                }
            }

            // GENERATE SETTERS
            for (var member : memberMap.values()) {
                for (var method : member.methods) {
                    if (method.getParameterCount() == 0) {
                        continue; // getter
                    }
                    if (method.getParameterCount() != 1) {
                        throw methodException("Setter must accept a single parameter", method);
                    }
                    if (method.getReturnType() != method.getDeclaringClass()) {
                        throw methodException("Setter return type must be its declaring interface", method);
                    }
                    var descriptor = getMethodTypeDesc(method);
                    classBuilder.withMethod(method.getName(), descriptor, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                            var param0        = cb.parameterSlot(0);
                            var parameter     = method.getParameters()[0];
                            var parameterType = parameter.getType();
                            var memberLayout  = member.accessorLayout(parameterType, method);
                            var autoSize      = parameter.getAnnotation(FFMSize.class);
                            if (autoSize != null) {
                                if (parameterType != String.class) {
                                    throw methodException("FFMSize requires a String setter parameter", method);
                                }
                                sizeMember(memberMap, method, autoSize);
                            }
                            if (parameterType.isPrimitive()) {
                                member.buildPrimitiveSetter(cb, thisClass, parameterType);
                            } else if (parameterType == MemorySegment.class) {
                                if (!(memberLayout instanceof AddressLayout)) {
                                    throw methodException("Unsupported MemorySegment setter layout: " + memberLayout, method);
                                }
                                member.buildAccess(cb, thisClass).aload(param0);
                                var nullable = isNullable(config, parameter);
                                if (nullable && !parameter.isAnnotationPresent(FFMNullable.class)) {
                                    cb.ifThenElse(Opcode.IFNULL,
                                        CodeBuilder::lconst_0,
                                        bcb -> bcb
                                            .aload(param0)
                                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                                    );
                                } else {
                                    cb.invokeinterface(CD_MemorySegment, "address", MTD_long);
                                    if (!nullable) {
                                        buildNullPointerCheck(cb);
                                    }
                                }
                                member.buildStore(cb);
                            } else if (parameterType == String.class) {
                                if (!(memberLayout instanceof SequenceLayout sequenceLayout)) {
                                    throw methodException("Unsupported String setter layout: " + memberLayout, method);
                                }
                                if (Integer.MAX_VALUE < sequenceLayout.byteSize()) {
                                    throw methodException("String setter target is too large: " + memberLayout, method);
                                }

                                var charset = getCharsetType(method);

                                cb
                                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                                    .aload(param0);
                                if (autoSize != null) {
                                    cb.iconst_0();
                                } else {
                                    cb.iconst_1();
                                }
                                member.buildAddress(cb, thisClass)
                                    .loadConstant((int)sequenceLayout.byteSize())
                                    .invokeinterface(CD_MemoryBackend, switch (charset) {
                                        case US_ASCII, ISO_8859_1 -> "putStringASCII";
                                        case UTF8 -> "putStringUTF8";
                                        case UTF16 -> "putStringUTF16";
                                    }, MTD_int_String_boolean_long_int)
                                    .pop();
                            } else {
                                var field = binderField(config, builder, group, parameterType, memberLayout, method);

                                switch (memberLayout) {
                                    case AddressLayout _ -> {
                                        // pointer to group, put memory address
                                        loadBinder(member.buildAccess(cb, thisClass), field)
                                            .aload(param0)
                                            .invokeinterface(CD_GroupBinder, isNullable(config, parameter) ? "addressOfSafe" : "addressOf", MTD_long_Object);
                                        member.buildStore(cb);
                                    }
                                    case GroupLayout _ -> {
                                        if (DEBUG && isNullable(config, parameter)) {
                                            throw methodException("Nested group members cannot be nullable", method);
                                        }
                                        // nested group, copy entire layout
                                        loadBinder(cb, field).dup();
                                        member.buildAddress(cb, thisClass)
                                            .invokestatic(CD_MemorySegment, "ofAddress", MTD_MemorySegment_long, true)
                                            .invokeinterface(CD_GroupBinder, "reinterpret", MTD_MemorySegment_MemorySegment)
                                            .aload(param0)
                                            .invokeinterface(CD_GroupBinder, "set", MTD_GroupBinder_MemorySegment_Object)
                                            .pop();
                                    }
                                    // TODO: callback binder not allowed here?
                                    default -> throw methodException("Unsupported setter layout: " + memberLayout, method);
                                }
                            }

                            cb
                                .aload(cb.receiverSlot())
                                .areturn();
                        })
                    );
                }
            }

            // GENERATE equals, hashCode, toString
            // TODO: consider using MemorySegment::mismatch for equals (i.e. all bytes, instead of going through getters, which may be incomplete too)
            // TODO: consider a custom hashCode loop for hashCode (i.e. all bytes, instead of going through getters, which may be incomplete too)
            var bootstrapArgs = hasPrivateGetters ? getBootstrapArgs(getters) : null;
            classBuilder
                .withMethod("equals", MTD_boolean_Object, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                    var receiverSlot = cb.receiverSlot();
                    var param0Slot   = cb.parameterSlot(0);
                    if (builder.equals == null) {
                        Objects.requireNonNull(bootstrapArgs);
                        cb
                            .aload(receiverSlot)
                            .aload(param0Slot)
                            .invokedynamic(DynamicCallSiteDesc.of(
                                DMHD_GroupBinder_bootstrapRecord,
                                "equals",
                                MethodTypeDesc.of(CD_boolean, groupDesc, CD_Object),
                                bootstrapArgs)
                            );
                    } else {
                        cb
                            .ldc(condyCDataAt(CD_BiPredicate, CDATA_IMPL_EQUALS))
                            .aload(receiverSlot)
                            .aload(param0Slot)
                            .invokeinterface(CD_BiPredicate, "test", MTD_boolean_Object_Object);
                    }
                    cb.ireturn();
                }))
                .withMethod("hashCode", MTD_int, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                    var receiverSlot = cb.receiverSlot();
                    if (builder.hashCode == null) {
                        Objects.requireNonNull(bootstrapArgs);
                        cb
                            .aload(receiverSlot)
                            .invokedynamic(DynamicCallSiteDesc.of(
                                DMHD_GroupBinder_bootstrapRecord,
                                "hashCode",
                                MethodTypeDesc.of(CD_int, groupDesc),
                                bootstrapArgs)
                            );
                    } else {
                        cb
                            .ldc(condyCDataAt(CD_ToIntFunction, CDATA_IMPL_HASHCODE))
                            .aload(receiverSlot)
                            .invokeinterface(CD_ToIntFunction, "applyAsInt", MTD_int_Object);
                    }
                    cb.ireturn();
                }))
                .withMethod("toString", MTD_String, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                    var receiverSlot = cb.receiverSlot();
                    if (builder.toString == null) {
                        Objects.requireNonNull(bootstrapArgs);
                        for (var i = 0; i < bootstrapArgs.length; i++) {
                            if (bootstrapArgs[i].startsWith("__address__")) {
                                bootstrapArgs[i] = "__toString__" + bootstrapArgs[i].substring(11);
                            }
                        }
                        cb
                            .aload(receiverSlot)
                            .invokedynamic(DynamicCallSiteDesc.of(
                                DMHD_GroupBinder_bootstrapRecord,
                                "toString",
                                MethodTypeDesc.of(CD_String, groupDesc),
                                bootstrapArgs)
                            );
                    } else {
                        cb
                            .ldc(condyCDataAt(CD_Function, CDATA_IMPL_TOSTRING))
                            .aload(receiverSlot)
                            .invokeinterface(CD_Function, "apply", MTD_Object_Object)
                            .checkcast(CD_String);
                    }
                    cb.areturn();
                }));

            // GENERATE optional capabilities

            if (Group.class.isAssignableFrom(groupInterface)) {
                var layout = group.layout();
                var layoutDesc = switch (layout) {
                    case StructLayout _ -> CD_StructLayout;
                    case UnionLayout _ -> CD_UnionLayout;
                };

                classBuilder
                    .withMethod("layout", MTD_GroupLayout, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                        .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                        .areturn()))
                    .withMethod("copyFrom", MTD_Group_Group, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildCopy(
                        cb, layout,
                        rcb -> rcb
                            .aload(rcb.parameterSlot(0))
                            //.getfield(thisClass, "address", CD_long)
                            .invokeinterface(CD_Group, "address", MTD_long),
                        rcb -> rcb
                            .aload(rcb.receiverSlot())
                            .getfield(thisClass, "address", CD_long),
                        rcb -> rcb.aload(rcb.receiverSlot())
                    )))
                    .withMethod("clear", MTD_Group, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildClear(
                        cb, layout,
                        rcb -> rcb
                            .aload(rcb.receiverSlot())
                            .getfield(thisClass, "address", CD_long),
                        rcb -> rcb.aload(rcb.receiverSlot())
                    )))
                    .withMethod("get", MTD_Group_MemorySegment, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegment(
                        cb, config, layoutDesc,
                        ccb -> buildGetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long))
                    )))
                    .withMethod("get", MTD_Group_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtOffset(
                        cb, config, layoutDesc,
                        ccb -> buildGetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                            .lload(ccb.parameterSlot(1))
                            .ladd())
                    )))
                    .withMethod("getAtIndex", MTD_Group_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtIndex(
                        cb, config, layoutDesc,
                        ccb -> buildGetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                            .lload(cb.parameterSlot(1))
                            .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                            .invokeinterface(CD_GroupLayout, "byteSize", MTD_long)
                            .lmul()
                            .ladd())
                    )))
                    .withMethod("set", MTD_Group_MemorySegment, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegment(
                        cb, config, layoutDesc,
                        ccb -> buildSetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long))
                    )))
                    .withMethod("set", MTD_Group_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtOffset(
                        cb, config, layoutDesc,
                        ccb -> buildSetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                            .lload(ccb.parameterSlot(1))
                            .ladd())
                    )))
                    .withMethod("setAtIndex", MTD_Group_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtIndex(
                        cb, config, layoutDesc,
                        ccb -> buildSetFromMemorySegment(ccb, thisClass, acb -> acb
                            .aload(ccb.parameterSlot(0))
                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                            .lload(cb.parameterSlot(1))
                            .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                            .invokeinterface(CD_GroupLayout, "byteSize", MTD_long)
                            .lmul()
                            .ladd())
                    )));
            }

            if (Group.class.isAssignableFrom(groupInterface) || Pointer.class.isAssignableFrom(groupInterface)) {
                classBuilder.withMethod("address", MTD_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .getfield(thisClass, "address", CD_long)
                    .lreturn()));
            }

            if (NativeResource.class.isAssignableFrom(groupInterface)) {
                classBuilder.withMethod("free", MTD_void, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .getfield(thisClass, "address", CD_long)
                    .invokestatic(CD_MemoryUtil, "nmemFree", MTD_void_long)
                    .return_()));
            }
        });
    }

    private static MethodHandles.Lookup bootstrapImplementation(
        FFMConfig config,
        MethodHandles.Lookup lookup,
        GroupMapping<?> group,
        FFM.GroupBinderBuilder<?, ?, ?, ?> builder
    ) {
        var bytecode = generateImplementation(config, lookup, group, builder);
        if (config.debugGenerator) {
            printModel(of().parse(bytecode));
        }

        // Store constants as class data in the hidden class.
        try {
            return lookup.defineHiddenClassWithClassData(bytecode, List.of(
                group.layout(),
                builder.equals != null ? builder.equals : EMPTY_SLOT,
                builder.hashCode != null ? builder.hashCode : EMPTY_SLOT,
                builder.toString != null ? builder.toString : EMPTY_SLOT
            ), true);
        } catch (Error | RuntimeException e) {
            printModel(of().parse(bytecode));
            throw e;
        } catch (Exception e) {
            printModel(of().parse(bytecode));
            throw new RuntimeException(e);
        }
    }

    private static Map<String, Member> compileMemberAccessors(Class<?> groupInterface, GroupMapping<?> group) {
        // Generated by-value interfaces are empty. Resolve paths only when the first accessor needs them.
        Map<String, Member> members = null;
        for (var method : groupInterface.getMethods()) {
            if (Modifier.isStatic(method.getModifiers()) || method.isDefault()) {
                continue; // skip static/default interface methods
            }

            var declaringClass = method.getDeclaringClass();
            if (
                declaringClass == Object.class ||
                declaringClass == Group.class ||
                declaringClass == Pointer.class ||
                declaringClass == NativeResource.class
            ) {
                continue; // skip capability methods
            }

            checkAccessorAliasing(groupInterface, method);
            if (method.isAnnotationPresent(FFMSize.class) && (
                method.getParameterCount() != 0 ||
                (method.getReturnType() != MemorySegment.class && method.getReturnType() != String.class)
            )) {
                throw methodException("FFMSize requires a MemorySegment or String getter", method);
            }
            var name = getNativeName(method);

            if (members == null) {
                members = LinkedHashMap.newLinkedHashMap(group.members().size());
                collectLayoutMembers(group, "", 0L, members);
            }
            var member = members.get(name);
            if (member == null) {
                throw memberException("No layout member found with this name", groupInterface, name);
            }
            if (member.methods.isEmpty()) {
                member.methods = new ArrayList<>(2);
            }
            member.methods.add(method);
        }
        return members == null ? Map.of() : members;
    }

    private static void collectLayoutMembers(GroupMapping<?> group, String prefix, long offset, Map<String, Member> map) {
        var struct = group.layout() instanceof StructLayout;
        var layouts = group.layout().memberLayouts();
        var members = group.members();
        for (var i = 0; i < members.size(); i++) {
            switch (members.get(i)) {
                case GroupMapping.Padding _ -> { }
                case GroupMapping.Anonymous(var nested) ->
                    collectLayoutMembers(nested, prefix, offset, map);
                case GroupMapping.Field(var name, var mapping) -> {
                    var path = prefix + name;
                    map.put(path, new Member(path, mapping, offset));
                    if (mapping instanceof GroupMapping<?> nested) {
                        collectLayoutMembers(nested, path + ".", offset, map);
                    }
                }
            }
            // Padding is explicit. All union members start at the same address.
            if (struct) {
                offset += layouts.get(i).byteSize();
            }
        }
    }

    private static void checkAccessorAliasing(Class<?> groupInterface, Method method) {
        if (switch (method.getName()) {
            case "equals", "hashCode", "toString" -> true;
            case "address" -> Group.class.isAssignableFrom(groupInterface) || Pointer.class.isAssignableFrom(groupInterface);
            // TODO: more?
            case "layout", "clear", "sizeof", "alignof", "asSegment" -> Group.class.isAssignableFrom(groupInterface);
            // void methods, should be fine
            //case "close", "free" -> NativeResource.class.isAssignableFrom(groupInterface);
            default -> false;
        }) {
            throw methodException("Group accessor name aliases supertype method and must be changed with @FFMName", method);
        }
    }

    /** Resolves the binder field for a group accessor and validates any layout specified by the member. */
    private static Field binderField(
        FFMConfig config, FFM.GroupBinderBuilder<?, ?, ?, ?> builder, GroupMapping<?> group,
        Class<?> memberType, MemoryLayout memberLayout, Method method
    ) {
        // For a direct self-reference the builder already has the field and the layout.
        var ref = memberType == builder.groupInterface ? null : FFM.lookupBinder(config, memberType);
        var field = ref == null ? builder.binderField : ref.field;
        if (!GroupBinder.class.isAssignableFrom(field.getType())) {
            throw methodException("Expected a group binder, found " + field.getType().getSimpleName(), method);
        }

        var target = memberLayout instanceof AddressLayout address ? address.targetLayout().orElse(null) : memberLayout;
        if (target == null) {
            // Opaque pointers only need the field descriptor. Reading the binder here can cause an initialization cycle.
            return field;
        }

        var layout = ref == null ? group.layout() : ((GroupBinder<?, ?>)ref.binder()).layout();
        if (target instanceof GroupLayout nested) {
            checkNested(layout, nested, method);
        } else if (memberLayout instanceof AddressLayout) {
            throw methodException("Expected a pointer to group " + layout + ", found a pointer to " + target, method);
        }
        return field;
    }

    private static void checkNested(GroupLayout layout, GroupLayout member, Method method) {
        if (member.byteSize() != layout.byteSize() || member.byteAlignment() < layout.byteAlignment()) {
            throw methodException(
                "Nested member has size " + member.byteSize() + " and alignment " + member.byteAlignment() +
                ", but its binder requires size " + layout.byteSize() + " and alignment " + layout.byteAlignment(),
                method
            );
        }
        // The member name and any stronger alignment belong to the enclosing group.
        if ((member instanceof StructLayout) != (layout instanceof StructLayout) || !member.memberLayouts().equals(layout.memberLayouts())) {
            throw methodException("Nested layout " + member + " does not match binder layout " + layout, method);
        }
    }

    private static CodeBuilder loadBinder(CodeBuilder cb, Field field) {
        return cb.getstatic(
            field.getDeclaringClass().describeConstable().orElseThrow(),
            field.getName(),
            field.getType().describeConstable().orElseThrow()
        );
    }

    private static void buildNullPointerCheck(CodeBuilder cb) {
        if (DEBUG) {
            cb
                .dup2()
                .lconst_0()
                .lcmp()
                .ifThen(Opcode.IFEQ, bcb -> bcb
                    .new_(CD_NullPointerException)
                    .dup()
                    .ldc("Pointer value is NULL")
                    .invokespecial(CD_NullPointerException, INIT_NAME, MTD_void_String)
                    .athrow());
        }
    }

    private static Member sizeMember(Map<String, Member> memberMap, Method method, FFMSize autoSize) {
        var count = memberMap.get(autoSize.value());
        if (count == null) {
            throw methodException("Unknown FFMSize member '" + autoSize.value() + "'", method);
        }
        if (!(count.mapping instanceof IntegerMapping<?>)) {
            throw methodException("FFMSize member '" + autoSize.value() + "' must be an integer", method);
        }
        return count;
    }

    private static <T extends CodeBuilder> T buildAutoSize(
        T cb, ClassDesc thisClass, Map<String, Member> memberMap, Method method,
        FFMSize autoSize, MemoryLayout elementLayout
    ) {
        sizeMember(memberMap, method, autoSize).buildPrimitiveGetter(cb, thisClass, long.class, true);
        var byteSize = elementLayout.byteSize();
        if (byteSize != 1L) {
            cb
                .loadConstant(byteSize)
                .lmul();
        }
        return cb;
    }

    private static <T extends CodeBuilder> T buildStringGetter(
        T cb, ClassDesc thisClass, Map<String, Member> memberMap, Method method,
        FFMCharset.Type charset
    ) {
        var accessor = switch (charset) {
            case US_ASCII, ISO_8859_1 -> "getStringASCII";
            case UTF8 -> "getStringUTF8";
            case UTF16 -> "getStringUTF16";
        };

        cb
            .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
            .dup_x2()
            .pop();

        var autoSize = method.getAnnotation(FFMSize.class);
        if (autoSize != null) {
            buildAutoSize(cb, thisClass, memberMap, method, autoSize, ValueLayout.JAVA_BYTE)
                .l2i()
                .invokeinterface(CD_MemoryBackend, accessor, MTD_String_long_int);
        } else {
            cb.invokeinterface(CD_MemoryBackend, accessor, MTD_String_long);
        }
        return cb;
    }

    private static <T extends CodeBuilder> T buildGetFromMemorySegment(T cb, ClassDesc thisClass, Function<T, T> codeAddress) {
        cb
            .aload(cb.receiverSlot())
            .dup()
            .new_(thisClass)
            .dup();
        codeAddress.apply(cb)
            .invokespecial(thisClass, INIT_NAME, MTD_void_long)
            .invokevirtual(thisClass, "copyFrom", MTD_Group_Group)
            .areturn();
        return cb;
    }

    private static <T extends CodeBuilder> T buildSetFromMemorySegment(T cb, ClassDesc thisClass, Function<T, T> codeAddress) {
        cb
            .new_(thisClass)
            .dup();
        codeAddress.apply(cb)
            .invokespecial(thisClass, INIT_NAME, MTD_void_long)
            .aload(cb.receiverSlot())
            .invokevirtual(thisClass, "copyFrom", MTD_Group_Group)
            .areturn();
        return cb;
    }

    static <T, L extends GroupLayout, M extends GroupBinder<L, T>> M bootstrap(FFM.GroupBinderBuilder<T, L, M, ?> builder, GroupMapping<L> group) {
        var groupInterface = builder.groupInterface;

        var kind = builder.kind();

        var config = builder.config == null ? FFM.getConfig(groupInterface) : builder.config;
        var lookup = builder.lookup == null ? config.lookup : builder.lookup;

        // TODO: test each member individually
        var hasTracing   = config.traceConsumer != null/* && (config.tracingFilter == null || config.tracingFilter.test(method))*/;
        var featureFlags = hasTracing ? FF_TRACING.mask : 0;

        if (config.debugGenerator) {
            apiLog("BOOTSTRAPPING " + kind.name() + " " + groupInterface);
            // TODO:
            //printDebug(method, parameters, descriptor);
        }

        var implementationLookup = Prelinked.generated(bootstrapImplementation(config, lookup, group, builder));

        var layout = group.layout();

        MethodHandle implementationConstructor;
        MethodHandle implementationAddress;
        try {
            implementationConstructor = implementationLookup
                .findConstructor(implementationLookup.lookupClass(), methodType(void.class, long.class))
                .asType(methodType(groupInterface, long.class));

            if (DEBUG) {
                // verify that address passed to constructor is not NULL and correctly aligned
                implementationConstructor = MethodHandles
                    .filterArguments(implementationConstructor, 0, MethodHandles
                        .insertArguments(CHECK_ADDRESS, 1, layout.byteAlignment()));
            }

            implementationAddress = implementationLookup
                .findGetter(implementationLookup.lookupClass(), "address", long.class)
                .asType(methodType(long.class, groupInterface));
        } catch (Error | RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        var binderClass = ClassDesc.of(
            lookup.lookupClass().getPackageName(),
            groupInterface.getSimpleName() + "Binder"
        );
        var bytecode = of().build(binderClass, classBuilder -> {
            startHiddenClass(classBuilder, true)
                .withInterfaceSymbols(kind.binderDesc());

            var groupDesc       = groupInterface.describeConstable().orElseThrow();
            var constructorDesc = MethodTypeDesc.of(groupDesc, CD_long);

            classBuilder
                .withMethod("layout", MTD_GroupLayout, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .ldc(condyCDataAt(kind.layoutDesc(), CDATA_LAYOUT))
                    .areturn())
                )
                .withMethod("mapping", MethodTypeDesc.of(kind.mappingDesc()), ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .ldc(condyCDataAt(kind.mappingDesc(), CDATA_MAPPING))
                    .areturn())
                )
                .withMethod("addressOf", MTD_long_Object, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .ldc(condyCDataAt(CD_MethodHandle, CDATA_ADDRESS))
                    .aload(cb.parameterSlot(0))
                    .invokevirtual(CD_MethodHandle, "invokeExact", MethodTypeDesc.of(CD_long, groupDesc))
                    .lreturn()))
                .withMethod("ofAddress", MTD_Object_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildConstructor(
                    cb, constructorDesc,
                    acb -> acb.lload(cb.parameterSlot(0)
                    ))))
                .withMethod("copy", MTD_Object_Object_Object, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildCopy(
                    cb, layout,
                    rcb -> rcb
                        .aload(rcb.receiverSlot())
                        .aload(rcb.parameterSlot(0))
                        .invokevirtual(binderClass, "addressOf", MTD_long_Object),
                    rcb -> rcb
                        .aload(rcb.receiverSlot())
                        .aload(rcb.parameterSlot(1))
                        .invokevirtual(binderClass, "addressOf", MTD_long_Object),
                    rcb -> rcb.aload(rcb.parameterSlot(1))
                )))
                .withMethod("clear", MTD_Object_Object, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildClear(
                    cb, layout,
                    rcb -> rcb
                        .aload(rcb.receiverSlot())
                        .aload(rcb.parameterSlot(0))
                        .invokevirtual(binderClass, "addressOf", MTD_long_Object),
                    rcb -> rcb.aload(rcb.parameterSlot(0)
                    ))))
                .withMethod("get", MTD_Object_MemorySegment, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegment(
                    cb, config, kind.layoutDesc(),
                    ccb -> buildConstructor(ccb, constructorDesc, acb -> acb
                        .aload(cb.parameterSlot(0))
                        .invokeinterface(CD_MemorySegment, "address", MTD_long))
                )))
                .withMethod("get", MTD_Object_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtOffset(
                    cb, config, kind.layoutDesc(),
                    ccb -> buildConstructor(ccb, constructorDesc, acb -> acb
                        .aload(ccb.parameterSlot(0))
                        .invokeinterface(CD_MemorySegment, "address", MTD_long)
                        .lload(ccb.parameterSlot(1))
                        .ladd())
                )))
                .withMethod("getAtIndex", MTD_Object_MemorySegment_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> buildGetMemorySegmentAtIndex(
                    cb, config, kind.layoutDesc(),
                    ccb -> buildConstructor(ccb, constructorDesc, acb -> acb
                        .aload(cb.parameterSlot(0))
                        .invokeinterface(CD_MemorySegment, "address", MTD_long)
                        .lload(cb.parameterSlot(1))
                        .ldc(condyCDataAt(kind.layoutDesc(), CDATA_LAYOUT))
                        .invokeinterface(CD_GroupLayout, "byteSize", MTD_long)
                        .lmul()
                        .ladd())
                )));
        });

        if (config.debugGenerator) {
            printModel(of().parse(bytecode));
        }

        // Store constants as class data in the hidden class.
        try {
            var wrapperLookup = lookup.defineHiddenClassWithClassData(bytecode,
                List.of(
                    layout,
                    implementationAddress,
                    implementationConstructor,
                    group
                ), true);

            return newInstance(Prelinked.generated(wrapperLookup));
        } catch (Error | RuntimeException e) {
            printModel(of().parse(bytecode));
            throw e;
        } catch (Exception e) {
            printModel(of().parse(bytecode));
            throw new RuntimeException(e);
        }
    }

    private static String[] getBootstrapArgs(List<Getter> getters) {
        var names = new StringJoiner(";");
        var args = new String[getters.size() + 1];
        int i = 1;
        for (var getter : getters) {
            var member = getter.member();
            var method = getter.method();
            names.add(member.name);
            args[i++] = member.layout() instanceof AddressLayout && method.getReturnType() != long.class
                ? "__address__" + method.getName()
                : method.getName();
        }
        args[0] = names.toString();
        return args;
    }

    private static <T extends CodeBuilder> T buildConstructor(T cb, MethodTypeDesc constructorDesc, Function<T, T> codeAddress) {
        cb.ldc(condyCDataAt(CD_MethodHandle, CDATA_CONSTRUCTOR));
        codeAddress.apply(cb)
            .invokevirtual(CD_MethodHandle, "invokeExact", constructorDesc)
            .areturn();
        return cb;
    }

    private static <T extends CodeBuilder> void buildCopy(
        T cb,
        GroupLayout layout,
        Function<T, T> codeSrc,
        Function<T, T> codeDst,
        Function<T, T> codeRet
    ) {
        codeDst.apply(cb);

        var byteSize = layout.byteSize();
        // On JDK 26+ the custom loop gets unrolled+vectorized
        if (512L < byteSize || Platform.getJavaVersion() == 25) {
            var dstSlot = cb.allocateLocal(TypeKind.LONG);
            cb
                .lstore(dstSlot)
                .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend);
            codeSrc.apply(cb)
                .lload(dstSlot)
                .loadConstant(byteSize)
                .invokeinterface(CD_MemoryBackend, "memcpy", MTD_void_long_long_long);
        } else {
            // custom memcpy with guaranteed correct alignment
            var dstSlot = cb.allocateLocal(TypeKind.LONG);
            cb.lstore(dstSlot);

            var srcSlot = cb.allocateLocal(TypeKind.LONG);
            codeSrc
                .apply(cb)
                .lstore(srcSlot);

            if (16L <= byteSize) {
                var offsetSlot = cb.allocateLocal(TypeKind.LONG);

                cb
                    .lconst_0()
                    .lstore(offsetSlot);

                var loopStart = cb.newBoundLabel();
                var loopEnd   = cb.newLabel();

                cb
                    .lload(offsetSlot)
                    .loadConstant(byteSize & ~7L)
                    .lcmp()
                    .ifge(loopEnd)
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(dstSlot)
                    .lload(offsetSlot)
                    .ladd()
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(srcSlot)
                    .lload(offsetSlot)
                    .ladd()
                    .invokeinterface(CD_MemoryBackend, "getLongUnaligned", MTD_long_long)
                    .invokeinterface(CD_MemoryBackend, "putLongUnaligned", MTD_void_long_long)
                    .lload(offsetSlot)
                    .loadConstant(8L)
                    .ladd()
                    .lstore(offsetSlot)
                    .goto_(loopStart)
                    .labelBinding(loopEnd);
            } else if (8L <= byteSize) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(dstSlot)
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(srcSlot)
                    .invokeinterface(CD_MemoryBackend, "getLongUnaligned", MTD_long_long)
                    .invokeinterface(CD_MemoryBackend, "putLongUnaligned", MTD_void_long_long);
            }

            var offset = byteSize & ~7L;
            if (offset < (byteSize & ~3L)) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(dstSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(srcSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokeinterface(CD_MemoryBackend, "getIntUnaligned", MTD_int_long)
                    .invokeinterface(CD_MemoryBackend, "putIntUnaligned", MTD_void_long_int);
                offset += 4L;
            }

            if (offset < (byteSize & ~1L)) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(dstSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(srcSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokeinterface(CD_MemoryBackend, "getShortUnaligned", MTD_short_long)
                    .invokeinterface(CD_MemoryBackend, "putShortUnaligned", MTD_void_long_short);
                offset += 2L;
            }

            if (offset < byteSize) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(dstSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(srcSlot)
                    .loadConstant(offset)
                    .ladd()
                    .invokeinterface(CD_MemoryBackend, "getByte", MTD_byte_long)
                    .invokeinterface(CD_MemoryBackend, "putByte", MTD_void_long_byte);
            }
        }
        codeRet.apply(cb)
            .areturn();
    }

    private static <T extends CodeBuilder> void buildClear(
        T cb,
        GroupLayout layout,
        Function<T, T> codeReceiver,
        Function<T, T> codeReturn
    ) {
        codeReceiver.apply(cb);

        var addressSlot = cb.allocateLocal(TypeKind.LONG);
        cb.lstore(addressSlot);

        var byteSize = layout.byteSize();
        // On JDK 26+ the custom loop gets unrolled+vectorized
        if (1024L < byteSize || (Platform.getJavaVersion() == 25 && (byteSize <= NATIVE_THRESHOLD_FILL || 64L < byteSize))) {
            cb
                .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                .lload(addressSlot)
                .iconst_0()
                .loadConstant(byteSize)
                .invokeinterface(CD_MemoryBackend, "memset", MTD_void_long_int_long);
        } else {
            // custom memset with guaranteed correct alignment
            if (16L <= byteSize) {
                var offsetSlot = cb.allocateLocal(TypeKind.LONG);

                cb
                    .lconst_0()
                    .lstore(offsetSlot);

                var loopEnd   = cb.newLabel();
                var loopStart = cb.newBoundLabel();

                cb
                    .lload(offsetSlot)
                    .loadConstant(byteSize & ~7L)
                    .lcmp()
                    .ifge(loopEnd)
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(addressSlot)
                    .lload(offsetSlot)
                    .ladd()
                    .lconst_0()
                    .invokeinterface(CD_MemoryBackend, "putLongUnaligned", MTD_void_long_long)
                    .lload(offsetSlot)
                    .loadConstant(8L)
                    .ladd()
                    .lstore(offsetSlot)
                    .goto_(loopStart)
                    .labelBinding(loopEnd);
            } else if (8L <= byteSize) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(addressSlot)
                    .lconst_0()
                    .invokeinterface(CD_MemoryBackend, "putLongUnaligned", MTD_void_long_long);
            }

            var offset = byteSize & ~7L;
            if (offset < (byteSize & ~3L)) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(addressSlot)
                    .loadConstant(offset)
                    .ladd()
                    .iconst_0()
                    .invokeinterface(CD_MemoryBackend, "putIntUnaligned", MTD_void_long_int);
                offset += 4L;
            }

            if (offset < (byteSize & ~1L)) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(addressSlot)
                    .loadConstant(offset)
                    .ladd()
                    .iconst_0()
                    .invokeinterface(CD_MemoryBackend, "putShortUnaligned", MTD_void_long_short);
                offset += 2L;
            }

            if (offset < byteSize) {
                cb
                    .invokestatic(CD_MemoryUtil, "memBackend", MTD_MemoryBackend)
                    .lload(addressSlot)
                    .loadConstant(offset)
                    .ladd()
                    .iconst_0()
                    .invokeinterface(CD_MemoryBackend, "putByte", MTD_void_long_byte);
            }
        }

        codeReturn
            .apply(cb)
            .areturn();
    }

    public static <T extends CodeBuilder> void buildGetMemorySegment(
        T cb,
        FFMConfig config,
        ClassDesc layoutDesc,
        Function<T, T> constructorCode
    ) {
        // T get(MemorySegment segment);
        if (config.checks) { // TODO: switch to debug?
            // bounds check via: segment.asSlice(0L, layout());
            cb
                .aload(cb.parameterSlot(0))
                .lconst_0()
                .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                .invokeinterface(CD_MemorySegment, "asSlice", MTD_MemorySegment_long_MemoryLayout)
                .pop(); // discard, we only want the bounds check
        }
        constructorCode.apply(cb);
    }

    public static <T extends CodeBuilder> void buildGetMemorySegmentAtOffset(
        T cb,
        FFMConfig config,
        ClassDesc layoutDesc,
        Function<T, T> constructorCode
    ) {
        // T get(MemorySegment segment, long offset);
        if (config.checks) { // TODO: switch to debug?
            // bounds check via: segment.asSlice(offset, layout());
            cb
                .aload(cb.parameterSlot(0))
                .lload(cb.parameterSlot(1))
                .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                .invokeinterface(CD_MemorySegment, "asSlice", MTD_MemorySegment_long_MemoryLayout)
                .pop(); // discard, we only want the bounds check
        }
        constructorCode.apply(cb);
    }

    public static <T extends CodeBuilder> void buildGetMemorySegmentAtIndex(
        T cb,
        FFMConfig config,
        ClassDesc layoutDesc,
        Function<T, T> constructorCode
    ) {
        // T getAtIndex(MemorySegment segment, long index);
        if (config.checks) { // TODO: switch to debug?
            // bounds check via: segment.asSlice(index * layout().byteSize(), layout());
            cb
                .aload(cb.parameterSlot(0))
                .lload(cb.parameterSlot(1))
                .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                .invokeinterface(CD_GroupLayout, "byteSize", MTD_long)
                .lmul()
                .ldc(condyCDataAt(layoutDesc, CDATA_LAYOUT))
                .invokeinterface(CD_MemorySegment, "asSlice", MTD_MemorySegment_long_MemoryLayout)
                .pop(); // discard, we only want the bounds check
        }
        constructorCode.apply(cb);
    }

    private static final MethodHandle CHECK_ADDRESS;
    static {
        try {
            CHECK_ADDRESS = MethodHandles.lookup()
                .findStatic(BCGroup.class, "checkAddress", methodType(long.class, long.class, long.class));
        } catch (NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
    private static long checkAddress(long address, long alignment) {
        if (address == 0L) {
            throw new NullPointerException("Group instance cannot be instantiated with a NULL address");
        }
        if ((address & (alignment - 1L)) != 0L) {
            throw new IllegalArgumentException("Group instance address is not properly aligned to " + alignment + " bytes: 0x" + Long.toHexString(address));
        }
        return address;
    }

    enum Kind {

        STRUCT {
            @Override GroupMapping<?> mapping(@Nullable String name, List<GroupMapping.Member> members, long byteAlignment) { return new Mapping.Struct(name, members, byteAlignment); }
            @Override ClassDesc mappingDesc() { return CD_Mapping$Struct; }
            @Override ClassDesc layoutDesc() { return CD_StructLayout; }
            @Override ClassDesc binderDesc() { return CD_StructBinder; }
            @Override long paddingSize(long sizeof, long sizeOfAligned) { return sizeOfAligned - sizeof; }
        },

        UNION {
            @Override GroupMapping<?> mapping(@Nullable String name, List<GroupMapping.Member> members, long byteAlignment) { return new Mapping.Union(name, members, byteAlignment); }
            @Override ClassDesc mappingDesc() { return CD_Mapping$Union; }
            @Override ClassDesc layoutDesc() { return CD_UnionLayout; }
            @Override ClassDesc binderDesc() { return CD_UnionBinder; }
            @Override long paddingSize(long sizeof, long sizeOfAligned) { return sizeOfAligned; }
        };

        abstract GroupMapping<?> mapping(@Nullable String name, List<GroupMapping.Member> members, long byteAlignment);
        abstract ClassDesc mappingDesc();
        abstract ClassDesc layoutDesc();
        abstract ClassDesc binderDesc();
        abstract long paddingSize(long sizeof, long sizeOfAligned);

    }

}
