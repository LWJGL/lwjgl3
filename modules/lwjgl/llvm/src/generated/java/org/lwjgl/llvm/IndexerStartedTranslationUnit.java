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
@NativeType("CXIdxClientContainer (*) (CXClientData, void *)")
public interface IndexerStartedTranslationUnit extends Callback {

    UpcallBinder<IndexerStartedTranslationUnit> $ = ffmUpcall(IndexerStartedTranslationUnit.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerStartedTranslationUnit> binder() { return $; }

    /** Creates a {@code IndexerStartedTranslationUnit} instance from the specified function pointer. */
    static IndexerStartedTranslationUnit create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerStartedTranslationUnit createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerStartedTranslationUnit} instance that delegates to the specified callback. */
    static IndexerStartedTranslationUnit create(IndexerStartedTranslationUnit instance) { return $.container(instance, instance.address()); }

    /** {@code CXIdxClientContainer (*) (CXClientData client_data, void * reserved)} */
    @FFMPointer @NativeType("CXIdxClientContainer") long invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("void *") long reserved);

}