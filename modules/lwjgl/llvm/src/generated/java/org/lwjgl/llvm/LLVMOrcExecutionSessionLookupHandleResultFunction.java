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

/** Callback function: {@link #invoke LLVMOrcExecutionSessionLookupHandleResultFunction} */
@FunctionalInterface
@NativeType("LLVMOrcExecutionSessionLookupHandleResultFunction")
public interface LLVMOrcExecutionSessionLookupHandleResultFunction extends Callback {

    UpcallBinder<LLVMOrcExecutionSessionLookupHandleResultFunction> $ = ffmUpcall(LLVMOrcExecutionSessionLookupHandleResultFunction.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcExecutionSessionLookupHandleResultFunction> binder() { return $; }

    /** Creates a {@code LLVMOrcExecutionSessionLookupHandleResultFunction} instance from the specified function pointer. */
    static LLVMOrcExecutionSessionLookupHandleResultFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcExecutionSessionLookupHandleResultFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcExecutionSessionLookupHandleResultFunction} instance that delegates to the specified callback. */
    static LLVMOrcExecutionSessionLookupHandleResultFunction create(LLVMOrcExecutionSessionLookupHandleResultFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* LLVMOrcExecutionSessionLookupHandleResultFunction) (LLVMErrorRef Err, LLVMOrcCSymbolMapPairs Result, size_t NumPairs, void * Ctx)} */
    void invoke(@FFMPointer @NativeType("LLVMErrorRef") long Err, @FFMPointer @NativeType("LLVMOrcCSymbolMapPairs") long Result, @FFMPointer @NativeType("size_t") long NumPairs, @FFMPointer @NativeType("void *") long Ctx);

}