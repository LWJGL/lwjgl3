/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.system.ffm;

import org.jspecify.annotations.*;

import java.lang.classfile.*;
import java.lang.constant.*;
import java.lang.foreign.*;
import java.util.function.*;

import static java.lang.classfile.ClassFile.*;
import static java.lang.constant.ConstantDescs.*;
import static org.lwjgl.system.ffm.BCDescriptors.*;

/**
 * Emit the exception boundary around the entire upcall, including argument and result conversions.
 * MethodHandles.catchException would hide the direct virtual target from Native Image. On HotSpot
 * the same generated try/catch reduced allocation when binding handled callbacks on JDK 25 and 27
 * with comparable callback throughput. Raw HotSpot calls skip the receiver altogether.
 */
final class BCUpcallReceiver {

    private static final ClassDesc CD_Consumer = Consumer.class.describeConstable().orElseThrow();

    private BCUpcallReceiver() {}

    // A hidden binder doubles as the receiver on HotSpot and for generic Native Image stubs.
    // Direct Native Image stubs need a named receiver with exactly one bound argument.
    static void generate(
        ClassBuilder builder, ClassDesc self, ClassDesc type, FunctionDescriptor descriptor,
        @Nullable String interfaceMethod, boolean returnStorage, boolean direct
    ) {
        var invoke = descriptor.toMethodType().describeConstable().orElseThrow();
        var result = TypeKind.from(invoke.returnType());
        var aggregate = descriptor.returnLayout().orElse(null) instanceof GroupLayout;
        var init = aggregate
            ? MethodTypeDesc.of(CD_void, CD_Object, CD_Consumer, CD_MemorySegment)
            : MethodTypeDesc.of(CD_void, CD_Object, CD_Consumer);
        if (aggregate) {
            builder.withField("result", CD_MemorySegment, ACC_PRIVATE | ACC_FINAL);
        }

        builder.withField("delegate", type, ACC_PRIVATE | ACC_FINAL)
            .withField("handler", CD_Consumer, ACC_PRIVATE | ACC_FINAL)
            .withMethod(INIT_NAME, init, ACC_PUBLIC, mb -> mb.withCode(cb -> {
                cb.aload(0).invokespecial(CD_Object, INIT_NAME, MTD_void)
                    .aload(0).aload(1).checkcast(type).putfield(self, "delegate", type)
                    .aload(0).aload(2).putfield(self, "handler", CD_Consumer);
                if (aggregate) {
                    cb.aload(0).aload(3).putfield(self, "result", CD_MemorySegment);
                }
                cb.return_();
            }));

        if (!direct) {
            generateBind(builder, self, invoke, init, aggregate, returnStorage);
        }

        builder.withMethod("invoke", invoke, ACC_PUBLIC, mb -> mb.withCode(cb -> cb.trying(body -> {
            if (interfaceMethod == null) {
                body.getstatic(self, "HANDLE", CD_MethodHandle);
            }
            body.aload(0).getfield(self, "delegate", type);
            if (returnStorage) {
                body.aload(0).getfield(self, "result", CD_MemorySegment);
            }
            for (int i = 0; i < invoke.parameterCount(); i++) {
                body.loadLocal(TypeKind.from(invoke.parameterType(i)), cb.parameterSlot(i));
            }
            if (interfaceMethod == null) {
                var bridge = returnStorage ? invoke.insertParameterTypes(0, type, CD_MemorySegment) : invoke.insertParameterTypes(0, type);
                body.invokevirtual(CD_MethodHandle, "invokeExact", bridge);
            } else {
                body.invokeinterface(type, interfaceMethod, invoke);
            }
            body.return_(result);
        }, catches -> catches.catchingAll(failure -> {
            failure.aload(0).getfield(self, "handler", CD_Consumer);
            if (direct) {
                // Raw direct stubs also use the receiver. Preserve the caller's exception policy.
                failure.dup().ifThen(Opcode.IFNULL, rethrow -> rethrow.pop().athrow());
            }
            failure.swap().invokeinterface(CD_Consumer, "accept", MethodTypeDesc.of(CD_void, CD_Object));
            switch (result) {
                case VOID -> {}
                case LONG -> failure.lconst_0();
                case FLOAT -> failure.fconst_0();
                case DOUBLE -> failure.dconst_0();
                case REFERENCE -> {
                    if (aggregate) {
                        // A by-value return requires readable storage even when the callback failed midway.
                        failure.aload(0).getfield(self, "result", CD_MemorySegment).iconst_0()
                            .invokeinterface(CD_MemorySegment, "fill", MethodTypeDesc.of(CD_MemorySegment, CD_byte));
                    } else {
                        failure.getstatic(CD_MemorySegment, "NULL", CD_MemorySegment);
                    }
                }
                default -> failure.iconst_0();
            }
            failure.return_(result);
        }))));
    }

    private static void generateBind(
        ClassBuilder builder, ClassDesc self, MethodTypeDesc invoke, MethodTypeDesc init, boolean aggregate, boolean returnStorage
    ) {
        var target = MethodHandleDesc.ofMethod(DirectMethodHandleDesc.Kind.VIRTUAL, self, "invoke", invoke);
        var bind = MethodTypeDesc.of(CD_MethodHandle, CD_Object, CD_Arena, CD_Consumer);
        var bindTo = MethodTypeDesc.of(CD_MethodHandle, CD_Object);
        builder.withMethod("bind", bind, ACC_PUBLIC, mb -> mb.withCode(cb -> {
            // bind(delegate, arena, null) keeps the original unwrapped handle and allocates no receiver.
            cb.aload(3).ifThen(Opcode.IFNULL, raw -> {
                raw.getstatic(self, "HANDLE", CD_MethodHandle).aload(1).invokevirtual(CD_MethodHandle, "bindTo", bindTo);
                if (returnStorage) {
                    allocateResult(raw);
                    raw.invokevirtual(CD_MethodHandle, "bindTo", bindTo);
                }
                raw.areturn();
            });
            cb.ldc(target).new_(self).dup().aload(1).aload(3);
            if (aggregate) {
                allocateResult(cb);
            }
            cb.invokespecial(self, INIT_NAME, init).invokevirtual(CD_MethodHandle, "bindTo", bindTo).areturn();
        }));
    }

    // Legacy @FFMUpcallReturn callbacks write into this storage. Other aggregate callbacks need it only on failure.
    private static void allocateResult(CodeBuilder cb) {
        cb.aload(2).ldc(BCCallUp.RETURN_LAYOUT)
            .invokeinterface(CD_Arena, "allocate", MethodTypeDesc.of(CD_MemorySegment, CD_MemoryLayout));
    }
}
