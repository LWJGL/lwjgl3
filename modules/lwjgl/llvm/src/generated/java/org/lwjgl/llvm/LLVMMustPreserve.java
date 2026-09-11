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
@NativeType("LLVMBool (*) (LLVMValueRef, void *)")
public interface LLVMMustPreserve extends Callback {

    UpcallBinder<LLVMMustPreserve> $ = ffmUpcall(LLVMMustPreserve.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMustPreserve> binder() { return $; }

    /** Creates a {@code LLVMMustPreserve} instance from the specified function pointer. */
    static LLVMMustPreserve create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMustPreserve createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMustPreserve} instance that delegates to the specified callback. */
    static LLVMMustPreserve create(LLVMMustPreserve instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMBool (*) (LLVMValueRef Val, void * Context)} */
    @NativeType("LLVMBool") int invoke(@FFMPointer @NativeType("LLVMValueRef") long Val, @FFMPointer @NativeType("void *") long Context);

}