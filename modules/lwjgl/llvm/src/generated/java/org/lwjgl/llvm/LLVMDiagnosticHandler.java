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
@NativeType("void (*) (LLVMDiagnosticInfoRef, void *)")
public interface LLVMDiagnosticHandler extends Callback {

    UpcallBinder<LLVMDiagnosticHandler> $ = ffmUpcall(LLVMDiagnosticHandler.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMDiagnosticHandler> binder() { return $; }

    /** Creates a {@code LLVMDiagnosticHandler} instance from the specified function pointer. */
    static LLVMDiagnosticHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMDiagnosticHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMDiagnosticHandler} instance that delegates to the specified callback. */
    static LLVMDiagnosticHandler create(LLVMDiagnosticHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (LLVMDiagnosticInfoRef DiagnosticInfo, void * DiagnosticContext)} */
    void invoke(@FFMPointer @NativeType("LLVMDiagnosticInfoRef") long DiagnosticInfo, @FFMPointer @NativeType("void *") long DiagnosticContext);

}