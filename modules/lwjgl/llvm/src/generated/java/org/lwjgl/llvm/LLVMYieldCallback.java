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

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (LLVMContextRef, void *)")
public interface LLVMYieldCallback extends Callback {

    UpcallBinder<LLVMYieldCallback> $ = ffmUpcall(LLVMYieldCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMYieldCallback> binder() { return $; }

    /** Creates a {@code LLVMYieldCallback} instance from the specified function pointer. */
    static LLVMYieldCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMYieldCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMYieldCallback} instance that delegates to the specified callback. */
    static LLVMYieldCallback create(LLVMYieldCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (LLVMContextRef Context, void * OpaqueHandle)} */
    void invoke(@FFMPointer @NativeType("LLVMContextRef") long Context, @FFMPointer @NativeType("void *") long OpaqueHandle);

}