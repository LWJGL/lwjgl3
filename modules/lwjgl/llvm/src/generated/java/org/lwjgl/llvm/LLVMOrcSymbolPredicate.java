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

/** Callback function: {@link #invoke LLVMOrcSymbolPredicate} */
@FunctionalInterface
@NativeType("LLVMOrcSymbolPredicate")
public interface LLVMOrcSymbolPredicate extends Callback {

    UpcallBinder<LLVMOrcSymbolPredicate> $ = ffmUpcall(LLVMOrcSymbolPredicate.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMOrcSymbolPredicate> binder() { return $; }

    /** Creates a {@code LLVMOrcSymbolPredicate} instance from the specified function pointer. */
    static LLVMOrcSymbolPredicate create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMOrcSymbolPredicate createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMOrcSymbolPredicate} instance that delegates to the specified callback. */
    static LLVMOrcSymbolPredicate create(LLVMOrcSymbolPredicate instance) { return $.container(instance, instance.address()); }

    /** {@code int (* LLVMOrcSymbolPredicate) (void * Ctx, LLVMOrcSymbolStringPoolEntryRef Sym)} */
    int invoke(@FFMPointer @NativeType("void *") long Ctx, @FFMPointer @NativeType("LLVMOrcSymbolStringPoolEntryRef") long Sym);

}