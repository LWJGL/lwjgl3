/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.util.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCCall.FeatureFlag.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;
import static org.lwjgl.system.ffm.BCUtil.*;

final class BCCallUp extends BCCall {

    private static final int FF_ACCEPTS_STRUCT_BY_VALUE = 1 << 30;
    private static final int FF_RETURNS_STRUCT_BY_VALUE = 1 << 31;

    // Slot 1 holds either the unadapted method handle or the aggregate result layout used by stack() and bind().
    static final DynamicConstantDesc<MemoryLayout> RETURN_LAYOUT = condyCDataAt(CD_MemoryLayout, 1);

    private final Class<?> upcallInterface;

    /** Defines the generated classes. */
    private final MethodHandles.Lookup lookup;

    private final Method      method;
    private final Parameter[] parameters;

    private final boolean promoteResult;

    private final int featureFlags;

    private final LinkedHashMap<Class<?>, Integer> binders;

    final FunctionDescriptor descriptor;

    BCCallUp(FFMConfig config, MethodHandles.Lookup lookup, Class<?> upcallInterface) {
        super(config);

        this.lookup = lookup;

        this.upcallInterface = upcallInterface;

        if (!upcallInterface.isInterface()) {
            throw new UnsupportedOperationException("The binder must be parameterized with an interface");
        }

        if (upcallInterface.getDeclaredAnnotation(FunctionalInterface.class) == null) {
            throw new UnsupportedOperationException("The upcall interface must be annotated with @FunctionalInterface");
        }

        // This is the callback method that the user implements.
        // It may contain high-level types that need to be mapped to FFM types. If true, 2 cases:
        //   - The FFM-compatible method does not exist in the interface.
        //       * Generate the FFM-compatible method and forward to this method
        //   - The FFM-compatible method exists in the interface, implemented as default.
        //       * Just use the existing method
        method = Arrays.stream(upcallInterface.getDeclaredMethods())
            .filter(m -> Modifier.isAbstract(m.getModifiers()))
            .findFirst()
            .orElseThrow(); // guaranteed to find exactly 1 with @FunctionalInterface

        parameters = method.getParameters();

        binders = new LinkedHashMap<>();

        var hasTracing   = config.traceConsumer != null && (config.tracingFilter == null || config.tracingFilter.test(method));
        var featureFlags = hasTracing ? FF_TRACING.mask : 0;

        var argLayouts = new ArrayList<MemoryLayout>(parameters.length);

        MemoryLayout resLayout = null;
        for (var i = 0; i < parameters.length; i++) {
            var parameter = parameters[i];
            var type      = parameter.getType();

            UnsignedABI.isUnsigned(parameter, type);
            if (parameter.isAnnotationPresent(FFMUpcallReturn.class)) {
                if (i != parameters.length - 1 || method.getReturnType() != void.class || !org.lwjgl.system.Struct.class.isAssignableFrom(type)) {
                    throw new IllegalStateException("FFMUpcallReturn requires the final struct parameter of a void callback: " + method);
                }
                featureFlags |= FF_RETURNS_STRUCT_BY_VALUE;
                resLayout = layoutFromStruct(type);
                continue;
            }

            if (isPointerType(parameter, type)) {
                if (type == long.class) {
                    if (parameter.isAnnotationPresent(FFMCLong.class)) {
                        throw new IllegalStateException("Cannot use both FFMCLong and FFMPointer");
                    }
                    featureFlags |= FF_TYPE_CONVERSION.mask;
                }
                argLayouts.add(ValueLayout.ADDRESS);
                continue;
            } else if (CLONG32 && type == long.class && parameter.isAnnotationPresent(FFMCLong.class)) {
                featureFlags |= FF_TYPE_CONVERSION.mask;
            } else if (type == String.class) {
                featureFlags |= FF_TYPE_CONVERSION.mask;
            } else if (type == boolean.class) {
                if (parameter.isAnnotationPresent(FFMBooleanInt.class)) {
                    featureFlags |= FF_TYPE_CONVERSION.mask;
                }
            } else if (needsBinder(type)) {
                if (!(config.binders.get(type).binder() instanceof GroupBinder<?, ?> group)) {
                    throw new IllegalStateException("Upcall arguments must be raw pointer values: " + parameter);
                }
                binders.putIfAbsent(type, binders.size());
                featureFlags |= FF_BINDER.mask;
                argLayouts.add(parameter.isAnnotationPresent(FFMByValue.class)
                    ? byValueLayout(group.layout())
                    : ValueLayout.ADDRESS.withTargetLayout(group.layout()));
                continue;
            } else if (org.lwjgl.system.Struct.class.isAssignableFrom(type)) {
                if (!parameter.isAnnotationPresent(FFMByValue.class)) {
                    throw new IllegalStateException("LWJGL struct callback parameters must be annotated with @FFMByValue: " + parameter);
                }
                featureFlags |= FF_ACCEPTS_STRUCT_BY_VALUE;
                argLayouts.add(layoutFromStruct(type));
                continue;
            }

            argLayouts.add(valueLayout(parameter));
        }

        var type = method.getReturnType();
        if (type != void.class) {
            if (type == String.class) {
                throw new IllegalStateException("String return types are not supported in upcalls: " + method);
            } else if (type == boolean.class) {
                if (method.isAnnotationPresent(FFMBooleanInt.class)) {
                    featureFlags |= FF_TYPE_CONVERSION.mask;
                }
                resLayout = valueLayout(method, type);
            } else if (type == long.class && method.isAnnotationPresent(FFMPointer.class)) {
                if (method.isAnnotationPresent(FFMCLong.class)) {
                    throw new IllegalStateException("Cannot use both FFMCLong and FFMPointer");
                }
                featureFlags |= FF_TYPE_CONVERSION.mask;
                resLayout = ValueLayout.ADDRESS;
            } else if (type == long.class && CLONG32 && method.isAnnotationPresent(FFMCLong.class)) {
                featureFlags |= FF_TYPE_CONVERSION.mask;
                resLayout = valueLayout(method, type);
            } else if (needsBinder(type)) {
                var groupLayout = switch (config.binders.get(type).binder()) {
                    case GroupBinder<?, ?> groupBinder -> groupBinder.layout();
                    case UpcallBinder<?> _ -> throw new IllegalStateException("Upcalls can only be returned as raw pointer values");
                };

                binders.putIfAbsent(type, binders.size());
                featureFlags |= FF_BINDER.mask;

                if (method.isAnnotationPresent(FFMByValue.class)) {
                    featureFlags |= FF_BY_VALUE.mask;
                    resLayout = byValueLayout(groupLayout);
                } else {
                    resLayout = ValueLayout.ADDRESS.withTargetLayout(groupLayout);
                }
            } else {
                resLayout = valueLayout(method, type);
            }
        }

        //noinspection DataFlowIssue
        var resLayoutPromoted = UnsignedABI.isUnsigned(method, type)
            ? UnsignedABI.CURRENT.promote((ValueLayout)resLayout, true)
            : resLayout;

        promoteResult = resLayoutPromoted != resLayout;
        if (promoteResult) {
            featureFlags |= FF_TYPE_CONVERSION.mask;
        }

        this.featureFlags = featureFlags;

        var argLayoutsArray = argLayouts.toArray(MemoryLayout[]::new);
        this.descriptor = resLayoutPromoted == null
            ? FunctionDescriptor.ofVoid(argLayoutsArray)
            : FunctionDescriptor.of(resLayoutPromoted, argLayoutsArray);
    }

    private static GroupLayout layoutFromStruct(Class<?> type) {
        try {
            var layout = ((GroupBinder<?, ?>)type.getField("$").get(null)).layout();

            var size      = type.getField("SIZEOF").getInt(null);
            var alignment = type.getField("ALIGNOF").getInt(null);

            if (layout.byteSize() != size || layout.byteAlignment() != alignment) {
                throw new IllegalStateException("FFM binder layout does not match " + type.getName());
            }

            return byValueLayout(layout);
        } catch (ReflectiveOperationException | ClassCastException e) {
            throw new IllegalStateException("Missing FFM binder for " + type.getName(), e);
        }
    }

    @SuppressWarnings("unchecked")
    <T> UpcallBinder<T> bootstrap() {
        if (config.debugGenerator) {
            printDebug(method, parameters, descriptor);
        }

        var bridgeDescriptor = switch (featureFlags) {
            case 0 -> null;
            default -> {
                var type = descriptor
                    .toMethodType()
                    .insertParameterTypes(0, upcallInterface);

                if ((featureFlags & FF_RETURNS_STRUCT_BY_VALUE) != 0) {
                    type = type.insertParameterTypes(1, MemorySegment.class);
                }

                yield type.describeConstable().orElseThrow();
            }
        };

        /*
        new UpcallBinder<T>() {
            private static final FunctionDescriptor DESCRIPTOR = <DESCRIPTOR LDC>;
            private static final MethodHandle HANDLE = <either HANDLE LDC or MethodHandle to bridge method>;

            @Override
            public FunctionDescriptor descriptor() {
                return DESCRIPTOR;
            }

            @Override
            public MethodHandle handle() {
                return HANDLE;
            }

            @Override
            public T container(T delegate, long address) {
                return <CONTAINER CONSTRUCTOR CONDY>.invokeExact(delegate, address);
            }

            // BCUpcallReceiver emits bind() and the instance method that handles exceptions.

            // optional (created when featureFlags != 0)
            public static void bridge(T upcall, ...FFM-compatible params...) {
                upcall.invoke(...upcall params...);
            }
        };
        */

        var classData = new ArrayList<>(2 + binders.size());
        classData.add(descriptor);
        if (featureFlags == 0) {
            try {
                classData.add(lookup.unreflect(method));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        } else if (descriptor.returnLayout().orElse(null) instanceof GroupLayout layout) {
            classData.add(layout);
        }

        var binderOffset = classData.size();
        for (var type : binders.sequencedKeySet()) {
            classData.add(config.binders.get(type).binder());
        }

        var containerConstructor = DynamicConstantDesc.ofNamed(
            DMHD_UpcallContainerFactory_bootstrap,
            DEFAULT_NAME,
            CD_MethodHandle,
            upcallInterface.describeConstable().orElseThrow(),
            method.getName(),
            getMethodTypeDesc(method)
        );

        var thisClass = getClassDescWrapper(lookup, method);
        var bytecode = ClassFile.of().build(thisClass, classBuilder -> {
            startHiddenClass(classBuilder, true)
                .withInterfaceSymbols(CD_UpcallBinder);

            classBuilder
                .withField("DESCRIPTOR", CD_FunctionDescriptor, ACC_PRIVATE | ACC_STATIC | ACC_FINAL)
                .withField("HANDLE", CD_MethodHandle, ACC_PRIVATE | ACC_STATIC | ACC_FINAL)
                .withMethod(CLASS_INIT_NAME, MTD_void, ACC_STATIC, mb -> mb.withCode(cb -> {
                        cb
                            .ldc(condyCDataAt(CD_FunctionDescriptor, 0))
                            .putstatic(thisClass, "DESCRIPTOR", CD_FunctionDescriptor);
                        if (featureFlags == 0) {
                            cb.ldc(condyCDataAt(CD_MethodHandle, 1));
                        } else {
                            cb.ldc(MethodHandleDesc.ofMethod(DirectMethodHandleDesc.Kind.STATIC, thisClass, "bridge", bridgeDescriptor));
                        }
                        cb
                            .putstatic(thisClass, "HANDLE", CD_MethodHandle)
                            .return_();
                    })
                )
                .withMethod("descriptor", MTD_FunctionDescriptor, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .getstatic(thisClass, "DESCRIPTOR", CD_FunctionDescriptor)
                    .areturn())
                )
                .withMethod("handle", MTD_MethodHandle, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .getstatic(thisClass, "HANDLE", CD_MethodHandle)
                    .areturn())
                )
                .withMethod("container", MTD_Object_Object_long, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .ldc(containerConstructor)
                    .aload(cb.parameterSlot(0))
                    .lload(cb.parameterSlot(1))
                    .invokevirtual(CD_MethodHandle, "invokeExact", MTD_Object_Object_long)
                    .areturn())
                );

            classBuilder.withMethod("stack", MTD_MemoryLayout, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                if ((featureFlags & FF_RETURNS_STRUCT_BY_VALUE) == 0) {
                    cb
                        .aconst_null()
                        .areturn();
                } else {
                    cb
                        .ldc(RETURN_LAYOUT)
                        .areturn();
                }
            }));

            BCUpcallReceiver.generate(classBuilder, thisClass, upcallInterface.describeConstable().orElseThrow(), descriptor,
                featureFlags == 0 ? method.getName() : null, (featureFlags & FF_RETURNS_STRUCT_BY_VALUE) != 0, false);

            if (featureFlags != 0) {
                var methodTypeDesc = getMethodTypeDesc(method);
                classBuilder.withMethod("bridge", bridgeDescriptor, ACC_PUBLIC | ACC_STATIC, mb -> mb.withCode(cb -> {
                    cb.aload(cb.parameterSlot(0));

                    var paramOffset = (featureFlags & FF_RETURNS_STRUCT_BY_VALUE) == 0 ? 1 : 2;
                    for (var p = 0; p < methodTypeDesc.parameterCount(); p++) {
                        var parameter = parameters[p];

                        var type = parameter.getType();

                        if (p == methodTypeDesc.parameterCount() - 1 && (featureFlags & FF_RETURNS_STRUCT_BY_VALUE) != 0) {
                            // The final parameter receives the struct returned by value.
                            continue;
                        }

                        var slot = cb.parameterSlot(p + paramOffset);
                        if (type == String.class) {
                            cb.aload(slot);
                            var charsetType = getCharsetType(parameter);
                            if (isNullable(config, parameter)) {
                                cb
                                    .invokeinterface(CD_MemorySegment, "address", MTD_long)
                                    .lconst_0()
                                    .lcmp()
                                    .ifThenElse(Opcode.IFEQ,
                                        CodeBuilder::aconst_null,
                                        bcb -> buildGetString(bcb.aload(slot), charsetType));
                            } else {
                                buildGetString(cb, charsetType);
                            }
                        } else if (type == boolean.class) {
                            cb.iload(slot);
                            var booleanInt = parameter.getAnnotation(FFMBooleanInt.class);
                            if (booleanInt != null && !booleanInt.binary()) {
                                cb.ifThenElse(Opcode.IFEQ, CodeBuilder::iconst_0, CodeBuilder::iconst_1);
                            }
                        } else if (type == long.class) {
                            if (parameter.isAnnotationPresent(FFMPointer.class)) {
                                cb
                                    .aload(slot)
                                    .invokeinterface(CD_MemorySegment, "address", MTD_long);
                            } else if (CLONG32 && parameter.isAnnotationPresent(FFMCLong.class)) {
                                cb.iload(slot);
                                widenCLong(cb, parameter);
                            } else {
                                cb.lload(slot);
                            }
                        } else if (needsBinder(type)) {
                            cb.ldc(condyCDataAt(CD_GroupBinder, binderOffset + binders.get(type)))
                                .aload(slot)
                                .invokeinterface(CD_GroupBinder, "get", MTD_Object_MemorySegment)
                                .checkcast(type.describeConstable().orElseThrow());
                        } else if (org.lwjgl.system.Struct.class.isAssignableFrom(type)) {
                            // Convert the bridge's MemorySegment parameter to an LWJGL struct instance.
                            var groupDesc = methodTypeDesc.parameterType(p);
                            cb
                                .aload(slot)
                                .invokeinterface(CD_MemorySegment, "address", MTD_long)
                                .invokestatic(groupDesc, "create", MethodTypeDesc.of(groupDesc, CD_long));
                        } else {
                            // FFMBooleanInt is handled implicitly, boolean parameters use iload anyway
                            cb.loadLocal(TypeKind.from(methodTypeDesc.parameterType(p)), slot);
                        }
                    }

                    if ((featureFlags & FF_RETURNS_STRUCT_BY_VALUE) != 0) {
                        var groupDesc = methodTypeDesc.parameterType(parameters.length - 1);
                        cb
                            .aload(cb.parameterSlot(1)) // __result
                            .invokeinterface(CD_MemorySegment, "address", MTD_long)
                            .invokestatic(groupDesc, "create", MethodTypeDesc.of(groupDesc, CD_long));
                    }

                    cb.invokeinterface(upcallInterface.describeConstable().orElseThrow(), method.getName(), methodTypeDesc);

                    if ((featureFlags & FF_RETURNS_STRUCT_BY_VALUE) != 0) {
                        cb.aload(cb.parameterSlot(1));
                    } else {
                        var type = method.getReturnType();
                        if (type != void.class) {
                            // Return result if non-void, transform if necessary
                            if (promoteResult) {
                                zeroExtend(cb, type);
                            } else if (type == long.class) {
                                if (method.isAnnotationPresent(FFMPointer.class)) {
                                    cb.invokestatic(CD_MemorySegment, "ofAddress", MTD_MemorySegment_long, true);
                                } else if (CLONG32 && method.isAnnotationPresent(FFMCLong.class)) {
                                    cb.l2i();
                                }
                            } else if (needsBinder(type)) {
                                cb
                                    .ldc(condyCDataAt(CD_GroupBinder, binderOffset + binders.get(type)))
                                    .swap() // Group, GroupBinder -> GroupBinder, Group
                                    .invokeinterface(CD_GroupBinder, "asSegment", MTD_MemorySegment_Object);
                            }
                        }
                    }
                    // FFMBooleanInt is handled implicitly, boolean returns use ireturn anyway
                    cb.return_(TypeKind.from(bridgeDescriptor.returnType()));
                }));
            }
        });

        if (config.debugGenerator) {
            printModel(ClassFile.of().parse(bytecode));
        }

        // Store the target handle as class data in the hidden class.
        try {
            var wrapperLookup = lookup.defineHiddenClassWithClassData(bytecode, classData, true);
            return ((Class<UpcallBinder<T>>)wrapperLookup.lookupClass())
                .getDeclaredConstructor()
                .newInstance();
        } catch (Error | RuntimeException e) {
            printModel(ClassFile.of().parse(bytecode));
            throw e;
        } catch (Exception e) {
            printModel(ClassFile.of().parse(bytecode));
            throw new RuntimeException(e);
        }
    }

}
