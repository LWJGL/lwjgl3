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
@NativeType("CXIdxClientFile (*) (CXClientData, CXFile, void *)")
public interface IndexerEnteredMainFile extends Callback {

    UpcallBinder<IndexerEnteredMainFile> $ = ffmUpcall(IndexerEnteredMainFile.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerEnteredMainFile> binder() { return $; }

    /** Creates a {@code IndexerEnteredMainFile} instance from the specified function pointer. */
    static IndexerEnteredMainFile create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerEnteredMainFile createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerEnteredMainFile} instance that delegates to the specified callback. */
    static IndexerEnteredMainFile create(IndexerEnteredMainFile instance) { return $.container(instance, instance.address()); }

    /** {@code CXIdxClientFile (*) (CXClientData client_data, CXFile mainFile, void * reserved)} */
    @FFMPointer @NativeType("CXIdxClientFile") long invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXFile") long mainFile, @FFMPointer @NativeType("void *") long reserved);

}