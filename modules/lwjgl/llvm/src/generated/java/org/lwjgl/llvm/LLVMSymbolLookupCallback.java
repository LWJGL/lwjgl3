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
@NativeType("char const * (*) (void *, uint64_t, uint64_t *, uint64_t, char const **)")
public interface LLVMSymbolLookupCallback extends Callback {

    UpcallBinder<LLVMSymbolLookupCallback> $ = ffmUpcall(LLVMSymbolLookupCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMSymbolLookupCallback> binder() { return $; }

    /** Creates a {@code LLVMSymbolLookupCallback} instance from the specified function pointer. */
    static LLVMSymbolLookupCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMSymbolLookupCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMSymbolLookupCallback} instance that delegates to the specified callback. */
    static LLVMSymbolLookupCallback create(LLVMSymbolLookupCallback instance) { return $.container(instance, instance.address()); }

    /** {@code char const * (*) (void * DisInfo, uint64_t ReferenceValue, uint64_t * ReferenceType, uint64_t ReferencePC, char const ** ReferenceName)} */
    @FFMPointer @NativeType("char const *") long invoke(@FFMPointer @NativeType("void *") long DisInfo, @NativeType("uint64_t") long ReferenceValue, @FFMPointer @NativeType("uint64_t *") long ReferenceType, @NativeType("uint64_t") long ReferencePC, @FFMPointer @NativeType("char const **") long ReferenceName);

}