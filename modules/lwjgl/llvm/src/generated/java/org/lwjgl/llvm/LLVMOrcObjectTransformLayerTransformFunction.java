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

/** Callback function: {@link #invoke LLVMOrcObjectTransformLayerTransformFunction} */
@FunctionalInterface
@NativeType("LLVMOrcObjectTransformLayerTransformFunction")
public interface LLVMOrcObjectTransformLayerTransformFunction extends Callback {

    UpcallBinder<LLVMOrcObjectTransformLayerTransformFunction> $ = ffmUpcall(LLVMOrcObjectTransformLayerTransformFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcObjectTransformLayerTransformFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcObjectTransformLayerTransformFunction} instance from the specified function pointer. */
    static LLVMOrcObjectTransformLayerTransformFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcObjectTransformLayerTransformFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcObjectTransformLayerTransformFunction} instance that delegates to the specified callback. */
    static LLVMOrcObjectTransformLayerTransformFunction create(LLVMOrcObjectTransformLayerTransformFunction instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMErrorRef (* LLVMOrcObjectTransformLayerTransformFunction) (void * Ctx, LLVMMemoryBufferRef * ObjInOut)} */
    @FFMPointer @NativeType("LLVMErrorRef") long invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMMemoryBufferRef *") long ObjInOut);

}