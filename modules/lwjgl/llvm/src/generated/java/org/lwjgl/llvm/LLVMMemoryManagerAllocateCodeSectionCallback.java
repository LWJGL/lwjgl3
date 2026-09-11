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
@NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *)")
public interface LLVMMemoryManagerAllocateCodeSectionCallback extends Callback {

    UpcallBinder<LLVMMemoryManagerAllocateCodeSectionCallback> $ = ffmUpcall(LLVMMemoryManagerAllocateCodeSectionCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMemoryManagerAllocateCodeSectionCallback> binder() { return $; }

    /** Creates a {@code LLVMMemoryManagerAllocateCodeSectionCallback} instance from the specified function pointer. */
    static LLVMMemoryManagerAllocateCodeSectionCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMemoryManagerAllocateCodeSectionCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMemoryManagerAllocateCodeSectionCallback} instance that delegates to the specified callback. */
    static LLVMMemoryManagerAllocateCodeSectionCallback create(LLVMMemoryManagerAllocateCodeSectionCallback instance) { return $.container(instance, instance.address()); }

    /** {@code uint8_t * (*) (void * Opaque, uintptr_t Size, unsigned int Alignment, unsigned int SectionID, char const * SectionName)} */
    @FFMPointer @NativeType("uint8_t *") long invoke(@FFMPointer @NativeType("void *") long Opaque, @FFMPointer @NativeType("uintptr_t") long Size, @NativeType("unsigned int") int Alignment, @NativeType("unsigned int") int SectionID, @FFMPointer @NativeType("char const *") long SectionName);

}