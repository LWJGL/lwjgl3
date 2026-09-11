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
@NativeType("int (*) (void *, uint64_t, uint64_t, uint64_t, uint64_t, int, void *)")
public interface LLVMOpInfoCallback extends Callback {

    UpcallBinder<LLVMOpInfoCallback> $ = ffmUpcall(LLVMOpInfoCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOpInfoCallback> binder() { return $; }

    /** Creates a {@code LLVMOpInfoCallback} instance from the specified function pointer. */
    static LLVMOpInfoCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOpInfoCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOpInfoCallback} instance that delegates to the specified callback. */
    static LLVMOpInfoCallback create(LLVMOpInfoCallback instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * DisInfo, uint64_t PC, uint64_t Offset, uint64_t OpSize, uint64_t InstSize, int TagType, void * TagBuf)} */
    int invoke(@FFMPointer @NativeType("void *") long DisInfo, @NativeType("uint64_t") long PC, @NativeType("uint64_t") long Offset, @NativeType("uint64_t") long OpSize, @NativeType("uint64_t") long InstSize, int TagType, @FFMPointer @NativeType("void *") long TagBuf);

}