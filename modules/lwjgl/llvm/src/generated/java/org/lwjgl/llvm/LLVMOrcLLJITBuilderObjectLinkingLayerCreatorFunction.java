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
@NativeType("LLVMOrcObjectLayerRef (*) (void *, LLVMOrcExecutionSessionRef, char const *)")
public interface LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction extends Callback {

    UpcallBinder<LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction> $ = ffmUpcall(LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction} instance from the specified function pointer. */
    static LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction} instance that delegates to the specified callback. */
    static LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction create(LLVMOrcLLJITBuilderObjectLinkingLayerCreatorFunction instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMOrcObjectLayerRef (*) (void * Ctx, LLVMOrcExecutionSessionRef ES, char const * Triple)} */
    @FFMPointer @NativeType("LLVMOrcObjectLayerRef") long invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcExecutionSessionRef") long ES, @FFMPointer @NativeType("char const *") long Triple);

}