/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.llvm;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke LLVMMemoryManagerNotifyTerminatingCallback} */
@FunctionalInterface
@NativeType("LLVMMemoryManagerNotifyTerminatingCallback")
public interface LLVMMemoryManagerNotifyTerminatingCallback extends Callback {

    UpcallBinder<LLVMMemoryManagerNotifyTerminatingCallback> $ = ffmUpcall(LLVMMemoryManagerNotifyTerminatingCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMemoryManagerNotifyTerminatingCallback> binder() { return $; }

    /** Creates a {@code LLVMMemoryManagerNotifyTerminatingCallback} instance from the specified function pointer. */
    static LLVMMemoryManagerNotifyTerminatingCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMemoryManagerNotifyTerminatingCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMemoryManagerNotifyTerminatingCallback} instance that delegates to the specified callback. */
    static LLVMMemoryManagerNotifyTerminatingCallback create(LLVMMemoryManagerNotifyTerminatingCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMMemoryManagerNotifyTerminatingCallback) (void * CtxCtx)} */
    void invoke(@FFMPointer @NativeType("void *") long CtxCtx);

}