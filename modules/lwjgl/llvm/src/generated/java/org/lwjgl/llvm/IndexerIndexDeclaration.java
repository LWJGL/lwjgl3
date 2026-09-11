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
@NativeType("void (*) (CXClientData, CXIdxDeclInfo const *)")
public interface IndexerIndexDeclaration extends Callback {

    UpcallBinder<IndexerIndexDeclaration> $ = ffmUpcall(IndexerIndexDeclaration.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerIndexDeclaration> binder() { return $; }

    /** Creates a {@code IndexerIndexDeclaration} instance from the specified function pointer. */
    static IndexerIndexDeclaration create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerIndexDeclaration createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerIndexDeclaration} instance that delegates to the specified callback. */
    static IndexerIndexDeclaration create(IndexerIndexDeclaration instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (CXClientData client_data, CXIdxDeclInfo const * info)} */
    void invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXIdxDeclInfo const *") long info);

}