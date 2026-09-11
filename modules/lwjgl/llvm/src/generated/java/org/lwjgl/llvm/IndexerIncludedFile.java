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
@NativeType("CXIdxClientFile (*) (CXClientData, CXIdxIncludedFileInfo const *)")
public interface IndexerIncludedFile extends Callback {

    UpcallBinder<IndexerIncludedFile> $ = ffmUpcall(IndexerIncludedFile.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerIncludedFile> binder() { return $; }

    /** Creates a {@code IndexerIncludedFile} instance from the specified function pointer. */
    static IndexerIncludedFile create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerIncludedFile createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerIncludedFile} instance that delegates to the specified callback. */
    static IndexerIncludedFile create(IndexerIncludedFile instance) { return $.container(instance, instance.address()); }

    /** {@code CXIdxClientFile (*) (CXClientData client_data, CXIdxIncludedFileInfo const * info)} */
    @FFMPointer @NativeType("CXIdxClientFile") long invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXIdxIncludedFileInfo const *") long info);

}