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

/** Callback function: {@link #invoke LLVMOrcErrorReporterFunction} */
@FunctionalInterface
@NativeType("LLVMOrcErrorReporterFunction")
public interface LLVMOrcErrorReporterFunction extends Callback {

    UpcallBinder<LLVMOrcErrorReporterFunction> $ = ffmUpcall(LLVMOrcErrorReporterFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcErrorReporterFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcErrorReporterFunction} instance from the specified function pointer. */
    static LLVMOrcErrorReporterFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcErrorReporterFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcErrorReporterFunction} instance that delegates to the specified callback. */
    static LLVMOrcErrorReporterFunction create(LLVMOrcErrorReporterFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcErrorReporterFunction) (void * Ctx, LLVMErrorRef Err)} */
    void invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMErrorRef") long Err);

}