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

/** Callback function: {@link #invoke LLVMOrcMaterializationUnitDestroyFunction} */
@FunctionalInterface
@NativeType("LLVMOrcMaterializationUnitDestroyFunction")
public interface LLVMOrcMaterializationUnitDestroyFunction extends Callback {

    UpcallBinder<LLVMOrcMaterializationUnitDestroyFunction> $ = ffmUpcall(LLVMOrcMaterializationUnitDestroyFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcMaterializationUnitDestroyFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcMaterializationUnitDestroyFunction} instance from the specified function pointer. */
    static LLVMOrcMaterializationUnitDestroyFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcMaterializationUnitDestroyFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcMaterializationUnitDestroyFunction} instance that delegates to the specified callback. */
    static LLVMOrcMaterializationUnitDestroyFunction create(LLVMOrcMaterializationUnitDestroyFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcMaterializationUnitDestroyFunction) (void * Ctx)} */
    void invoke(@FFMPointer @NativeType("void *") long Ctx);

}