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

/** Callback function: {@link #invoke LLVMMemoryManagerCreateContextCallback} */
@FunctionalInterface
@NativeType("LLVMMemoryManagerCreateContextCallback")
public interface LLVMMemoryManagerCreateContextCallback extends Callback {

    UpcallBinder<LLVMMemoryManagerCreateContextCallback> $ = ffmUpcall(LLVMMemoryManagerCreateContextCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMemoryManagerCreateContextCallback> binder() { return $; }

    /** Creates a {@code LLVMMemoryManagerCreateContextCallback} instance from the specified function pointer. */
    static LLVMMemoryManagerCreateContextCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMemoryManagerCreateContextCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMemoryManagerCreateContextCallback} instance that delegates to the specified callback. */
    static LLVMMemoryManagerCreateContextCallback create(LLVMMemoryManagerCreateContextCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMMemoryManagerCreateContextCallback) (void * CtxCtx)} */
    void invoke(@FFMPointer @NativeType("void *") long CtxCtx);

}