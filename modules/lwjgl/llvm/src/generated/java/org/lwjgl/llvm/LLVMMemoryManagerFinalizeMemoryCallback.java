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
@NativeType("LLVMBool (*) (void *, char **)")
public interface LLVMMemoryManagerFinalizeMemoryCallback extends Callback {

    UpcallBinder<LLVMMemoryManagerFinalizeMemoryCallback> $ = ffmUpcall(LLVMMemoryManagerFinalizeMemoryCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMemoryManagerFinalizeMemoryCallback> binder() { return $; }

    /** Creates a {@code LLVMMemoryManagerFinalizeMemoryCallback} instance from the specified function pointer. */
    static LLVMMemoryManagerFinalizeMemoryCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMemoryManagerFinalizeMemoryCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMemoryManagerFinalizeMemoryCallback} instance that delegates to the specified callback. */
    static LLVMMemoryManagerFinalizeMemoryCallback create(LLVMMemoryManagerFinalizeMemoryCallback instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMBool (*) (void * Opaque, char ** ErrMsg)} */
    @NativeType("LLVMBool") int invoke(@FFMPointer @NativeType("void *") long Opaque, @FFMPointer @NativeType("char **") long ErrMsg);

}