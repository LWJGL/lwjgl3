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
@NativeType("CXIdxClientASTFile (*) (CXClientData, CXIdxImportedASTFileInfo const *)")
public interface IndexerImportedASTFile extends Callback {

    UpcallBinder<IndexerImportedASTFile> $ = ffmUpcall(IndexerImportedASTFile.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerImportedASTFile> binder() { return $; }

    /** Creates a {@code IndexerImportedASTFile} instance from the specified function pointer. */
    static IndexerImportedASTFile create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerImportedASTFile createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerImportedASTFile} instance that delegates to the specified callback. */
    static IndexerImportedASTFile create(IndexerImportedASTFile instance) { return $.container(instance, instance.address()); }

    /** {@code CXIdxClientASTFile (*) (CXClientData client_data, CXIdxImportedASTFileInfo const * info)} */
    @FFMPointer @NativeType("CXIdxClientASTFile") long invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXIdxImportedASTFileInfo const *") long info);

}