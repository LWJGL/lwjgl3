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
@NativeType("void (*) (CXClientData, CXIdxEntityRefInfo const *)")
public interface IndexerIndexEntityReference extends Callback {

    UpcallBinder<IndexerIndexEntityReference> $ = ffmUpcall(IndexerIndexEntityReference.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<IndexerIndexEntityReference> binder() { return $; }

    /** Creates a {@code IndexerIndexEntityReference} instance from the specified function pointer. */
    static IndexerIndexEntityReference create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable IndexerIndexEntityReference createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code IndexerIndexEntityReference} instance that delegates to the specified callback. */
    static IndexerIndexEntityReference create(IndexerIndexEntityReference instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (CXClientData client_data, CXIdxEntityRefInfo const * info)} */
    void invoke(@FFMPointer @NativeType("CXClientData") long client_data, @FFMPointer @NativeType("CXIdxEntityRefInfo const *") long info);

}