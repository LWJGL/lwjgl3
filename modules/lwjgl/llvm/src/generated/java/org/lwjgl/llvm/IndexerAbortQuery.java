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
@NativeType("int (*) (CXClientData, void *)")
public interface IndexerAbortQuery extends Callback {

    UpcallBinder<IndexerAbortQuery> $ = ffmUpcall(IndexerAbortQuery.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerAbortQuery> binder() { return $; }

    /** Creates a {@code IndexerAbortQuery} instance from the specified function pointer. */
    static IndexerAbortQuery create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerAbortQuery createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerAbortQuery} instance that delegates to the specified callback. */
    static IndexerAbortQuery create(IndexerAbortQuery instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (CXClientData client_data, void * reserved)} */
    int invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("void *") long reserved);

}