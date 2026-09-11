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
@NativeType("void (*) (lto_codegen_diagnostic_severity_t, char const *, void *)")
public interface LTODiagnosticHandler extends Callback {

    UpcallBinder<LTODiagnosticHandler> $ = ffmUpcall(LTODiagnosticHandler.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LTODiagnosticHandler> binder() { return $; }

    /** Creates a {@code LTODiagnosticHandler} instance from the specified function pointer. */
    static LTODiagnosticHandler create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LTODiagnosticHandler createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LTODiagnosticHandler} instance that delegates to the specified callback. */
    static LTODiagnosticHandler create(LTODiagnosticHandler instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (lto_codegen_diagnostic_severity_t severity, char const * diag, void * ctxt)} */
    void invoke(@NativeType("lto_codegen_diagnostic_severity_t") int severity, @FFMPointer @NativeType("char const *") long diag, @FFMPointer @NativeType("void *") long ctxt);

}