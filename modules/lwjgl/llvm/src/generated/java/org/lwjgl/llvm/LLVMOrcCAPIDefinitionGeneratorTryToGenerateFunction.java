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

/** Callback function: {@link #invoke LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction} */
@FunctionalInterface
@NativeType("LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction")
public interface LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction extends Callback {

    UpcallBinder<LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction> $ = ffmUpcall(LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction} instance from the specified function pointer. */
    static LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction} instance that delegates to the specified callback. */
    static LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction create(LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMErrorRef (* LLVMOrcCAPIDefinitionGeneratorTryToGenerateFunction) (LLVMOrcDefinitionGeneratorRef GeneratorObj, void * Ctx, LLVMOrcLookupStateRef * LookupState, LLVMOrcLookupKind Kind, LLVMOrcJITDylibRef JD, LLVMOrcJITDylibLookupFlags JDLookupFlags, LLVMOrcCLookupSet LookupSet, size_t LookupSetSize)} */
    @FFMPointer @NativeType("LLVMErrorRef") long invoke(@FFMPointer @NativeType("LLVMOrcDefinitionGeneratorRef") long GeneratorObj, @FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcLookupStateRef *") long LookupState, @NativeType("LLVMOrcLookupKind") int Kind, @FFMPointer @NativeType("LLVMOrcJITDylibRef") long JD, @NativeType("LLVMOrcJITDylibLookupFlags") int JDLookupFlags, @FFMPointer @NativeType("LLVMOrcCLookupSet") long LookupSet, @FFMPointer @NativeType("size_t") long LookupSetSize);

}