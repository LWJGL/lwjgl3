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

/** Callback function: {@link #invoke LLVMOrcDisposeCAPIDefinitionGeneratorFunction} */
@FunctionalInterface
@NativeType("LLVMOrcDisposeCAPIDefinitionGeneratorFunction")
public interface LLVMOrcDisposeCAPIDefinitionGeneratorFunction extends Callback {

    UpcallBinder<LLVMOrcDisposeCAPIDefinitionGeneratorFunction> $ = ffmUpcall(LLVMOrcDisposeCAPIDefinitionGeneratorFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcDisposeCAPIDefinitionGeneratorFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcDisposeCAPIDefinitionGeneratorFunction} instance from the specified function pointer. */
    static LLVMOrcDisposeCAPIDefinitionGeneratorFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcDisposeCAPIDefinitionGeneratorFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcDisposeCAPIDefinitionGeneratorFunction} instance that delegates to the specified callback. */
    static LLVMOrcDisposeCAPIDefinitionGeneratorFunction create(LLVMOrcDisposeCAPIDefinitionGeneratorFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcDisposeCAPIDefinitionGeneratorFunction) (void * Ctx)} */
    void invoke(@FFMPointer @NativeType("void *") long Ctx);

}