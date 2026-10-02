/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.lwjgl.system.*;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.invoke.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCUtil.*;

/** Condy bootstrap for callback containers. [INTERNAL API] */
public final class UpcallContainerFactory {

    private UpcallContainerFactory() {
    }

    /** Generates a hidden callback container and returns its constructor. */
    public static MethodHandle bootstrap(
        MethodHandles.Lookup lookup,
        String name,
        Class<?> constantType,
        Class<?> callbackInterface,
        String methodName,
        MethodType methodType
    ) {
        if (!Callback.class.isAssignableFrom(callbackInterface)) {
            throw new IllegalStateException("Upcall container requires a Callback interface: " + callbackInterface);
        }

        var thisClass = ClassDesc.of(callbackInterface.getName() + "$Container");
        var callbackDesc = callbackInterface.describeConstable().orElseThrow();
        var callbackDescMethod = methodType.describeConstable().orElseThrow();
        var constructorDesc = MethodTypeDesc.of(CD_void, callbackDesc, CD_long);
        var upcallsClass = Upcalls.class.describeConstable().orElseThrow();

        var bytecode = ClassFile.of().build(thisClass, classBuilder -> {
            startHiddenClass(classBuilder, false)
                .withInterfaceSymbols(callbackDesc);

            classBuilder
                .withField("delegate", callbackDesc, ACC_PRIVATE | ACC_FINAL)
                .withField("address", CD_long, ACC_PRIVATE | ACC_FINAL)
                .withMethod(INIT_NAME, constructorDesc, ACC_PUBLIC, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .invokespecial(CD_Object, INIT_NAME, MethodTypeDesc.of(CD_void), false)
                    .aload(cb.receiverSlot())
                    .aload(cb.parameterSlot(0))
                    .putfield(thisClass, "delegate", callbackDesc)
                    .aload(cb.receiverSlot())
                    .lload(cb.parameterSlot(1))
                    .putfield(thisClass, "address", CD_long)
                    .return_()
                ))
                .withMethod("address", MethodTypeDesc.of(CD_long), ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .getfield(thisClass, "address", CD_long)
                    .lreturn()
                ))
                .withMethod("free", MethodTypeDesc.of(CD_void), ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> cb
                    .aload(cb.receiverSlot())
                    .getfield(thisClass, "address", CD_long)
                    .invokestatic(upcallsClass, "free", MethodTypeDesc.of(CD_void, CD_long))
                    .return_()
                ))
                .withMethod(methodName, callbackDescMethod, ACC_PUBLIC | ACC_FINAL, mb -> mb.withCode(cb -> {
                    cb.aload(cb.receiverSlot()).getfield(thisClass, "delegate", callbackDesc);
                    for (var i = 0; i < callbackDescMethod.parameterCount(); i++) {
                        cb.loadLocal(TypeKind.from(callbackDescMethod.parameterType(i)), cb.parameterSlot(i));
                    }
                    cb.invokeinterface(callbackDesc, methodName, callbackDescMethod)
                        .return_(TypeKind.from(callbackDescMethod.returnType()));
                }));
        });

        try {
            var hiddenClass = lookup.defineHiddenClass(bytecode, true).lookupClass();
            return lookup
                .findConstructor(hiddenClass, MethodType.methodType(void.class, callbackInterface, long.class))
                .asType(MethodType.methodType(Object.class, Object.class, long.class));
        } catch (IllegalAccessException | NoSuchMethodException e) {
            throw new IllegalStateException("Cannot create callback container for " + callbackInterface, e);
        }
    }
}
