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

/** Callback function: {@link #invoke LLVMOrcGenericIRModuleOperationFunction} */
@FunctionalInterface
@NativeType("LLVMOrcGenericIRModuleOperationFunction")
public interface LLVMOrcGenericIRModuleOperationFunction extends Callback {

    UpcallBinder<LLVMOrcGenericIRModuleOperationFunction> $ = ffmUpcall(LLVMOrcGenericIRModuleOperationFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcGenericIRModuleOperationFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcGenericIRModuleOperationFunction} instance from the specified function pointer. */
    static LLVMOrcGenericIRModuleOperationFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcGenericIRModuleOperationFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcGenericIRModuleOperationFunction} instance that delegates to the specified callback. */
    static LLVMOrcGenericIRModuleOperationFunction create(LLVMOrcGenericIRModuleOperationFunction instance) { return $.container(instance, instance.address()); }

    /** {@code LLVMErrorRef (* LLVMOrcGenericIRModuleOperationFunction) (void * Ctx, LLVMModuleRef M)} */
    @FFMPointer @NativeType("LLVMErrorRef") long invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMModuleRef") long M);

}