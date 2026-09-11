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

/** Callback function: {@link #invoke LLVMOrcMaterializationUnitDiscardFunction} */
@FunctionalInterface
@NativeType("LLVMOrcMaterializationUnitDiscardFunction")
public interface LLVMOrcMaterializationUnitDiscardFunction extends Callback {

    UpcallBinder<LLVMOrcMaterializationUnitDiscardFunction> $ = ffmUpcall(LLVMOrcMaterializationUnitDiscardFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcMaterializationUnitDiscardFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcMaterializationUnitDiscardFunction} instance from the specified function pointer. */
    static LLVMOrcMaterializationUnitDiscardFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcMaterializationUnitDiscardFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcMaterializationUnitDiscardFunction} instance that delegates to the specified callback. */
    static LLVMOrcMaterializationUnitDiscardFunction create(LLVMOrcMaterializationUnitDiscardFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcMaterializationUnitDiscardFunction) (void * Ctx, LLVMOrcJITDylibRef JD, LLVMOrcSymbolStringPoolEntryRef Symbol)} */
    void invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcJITDylibRef") long JD, @FFMPointer @NativeType("LLVMOrcSymbolStringPoolEntryRef") long Symbol);

}