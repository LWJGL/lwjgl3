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

/** Callback function: {@link #invoke LLVMOrcMaterializationUnitMaterializeFunction} */
@FunctionalInterface
@NativeType("LLVMOrcMaterializationUnitMaterializeFunction")
public interface LLVMOrcMaterializationUnitMaterializeFunction extends Callback {

    UpcallBinder<LLVMOrcMaterializationUnitMaterializeFunction> $ = ffmUpcall(LLVMOrcMaterializationUnitMaterializeFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcMaterializationUnitMaterializeFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcMaterializationUnitMaterializeFunction} instance from the specified function pointer. */
    static LLVMOrcMaterializationUnitMaterializeFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcMaterializationUnitMaterializeFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcMaterializationUnitMaterializeFunction} instance that delegates to the specified callback. */
    static LLVMOrcMaterializationUnitMaterializeFunction create(LLVMOrcMaterializationUnitMaterializeFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcMaterializationUnitMaterializeFunction) (void * Ctx, LLVMOrcMaterializationResponsibilityRef MR)} */
    void invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcMaterializationResponsibilityRef") long MR);

}