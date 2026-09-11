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
@NativeType("uint8_t * (*) (void *, uintptr_t, unsigned int, unsigned int, char const *, LLVMBool)")
public interface LLVMMemoryManagerAllocateDataSectionCallback extends Callback {

    UpcallBinder<LLVMMemoryManagerAllocateDataSectionCallback> $ = ffmUpcall(LLVMMemoryManagerAllocateDataSectionCallback.class, LLVMCore.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<LLVMMemoryManagerAllocateDataSectionCallback> binder() { return $; }

    /** Creates a {@code LLVMMemoryManagerAllocateDataSectionCallback} instance from the specified function pointer. */
    static LLVMMemoryManagerAllocateDataSectionCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable LLVMMemoryManagerAllocateDataSectionCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code LLVMMemoryManagerAllocateDataSectionCallback} instance that delegates to the specified callback. */
    static LLVMMemoryManagerAllocateDataSectionCallback create(LLVMMemoryManagerAllocateDataSectionCallback instance) { return $.container(instance, instance.address()); }

    /** {@code uint8_t * (*) (void * Opaque, uintptr_t Size, unsigned int Alignment, unsigned int SectionID, char const * SectionName, LLVMBool IsReadOnly)} */
    @FFMPointer @NativeType("uint8_t *") long invoke(@FFMPointer @NativeType("void *") long Opaque, @FFMPointer @NativeType("uintptr_t") long Size, @NativeType("unsigned int") int Alignment, @NativeType("unsigned int") int SectionID, @FFMPointer @NativeType("char const *") long SectionName, @FFMBooleanInt @NativeType("LLVMBool") boolean IsReadOnly);

}