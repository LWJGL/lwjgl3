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

/** Callback function: {@link #invoke LLVMOrcIRTransformLayerTransformFunction} */
@FunctionalInterface
@NativeType("LLVMOrcIRTransformLayerTransformFunction")
public interface LLVMOrcIRTransformLayerTransformFunction extends Callback {

    UpcallBinder<LLVMOrcIRTransformLayerTransformFunction> $ = ffmUpcall(LLVMOrcIRTransformLayerTransformFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcIRTransformLayerTransformFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcIRTransformLayerTransformFunction} instance from the specified function pointer. */
    static LLVMOrcIRTransformLayerTransformFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcIRTransformLayerTransformFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcIRTransformLayerTransformFunction} instance that delegates to the specified callback. */
    static LLVMOrcIRTransformLayerTransformFunction create(LLVMOrcIRTransformLayerTransformFunction instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMErrorRef (* LLVMOrcIRTransformLayerTransformFunction) (void * Ctx, LLVMOrcThreadSafeModuleRef * ModInOut, LLVMOrcMaterializationResponsibilityRef MR)} */
    @FFMPointer @NativeType("LLVMErrorRef") long invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcThreadSafeModuleRef *") long ModInOut, @FFMPointer @NativeType("LLVMOrcMaterializationResponsibilityRef") long MR);

}