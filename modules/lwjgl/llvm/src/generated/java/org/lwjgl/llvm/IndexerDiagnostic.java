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
@NativeType("void (*) (CXClientData, CXDiagnosticSet, void *)")
public interface IndexerDiagnostic extends Callback {

    UpcallBinder<IndexerDiagnostic> $ = ffmUpcall(IndexerDiagnostic.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerDiagnostic> binder() { return $; }

    /** Creates a {@code IndexerDiagnostic} instance from the specified function pointer. */
    static IndexerDiagnostic create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerDiagnostic createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerDiagnostic} instance that delegates to the specified callback. */
    static IndexerDiagnostic create(IndexerDiagnostic instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (CXClientData client_data, CXDiagnosticSet diagnosticSet, void * reserved)} */
    void invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXDiagnosticSet") long diagnosticSet, @FFMPointer @NativeType("void *") long reserved);

}