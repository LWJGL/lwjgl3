/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.vma;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFN_vmaAllocateDeviceMemoryFunction} */
@FunctionalInterface
@NativeType("PFN_vmaAllocateDeviceMemoryFunction")
public interface VmaAllocateDeviceMemoryFunction extends Callback {

    UpcallBinder<VmaAllocateDeviceMemoryFunction> $ = ffmUpcall(VmaAllocateDeviceMemoryFunction.class, Vma.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VmaAllocateDeviceMemoryFunction> binder() { return $; }

    /** Creates a {@code VmaAllocateDeviceMemoryFunction} instance from the specified function pointer. */
    static VmaAllocateDeviceMemoryFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VmaAllocateDeviceMemoryFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VmaAllocateDeviceMemoryFunction} instance that delegates to the specified callback. */
    static VmaAllocateDeviceMemoryFunction create(VmaAllocateDeviceMemoryFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* PFN_vmaAllocateDeviceMemoryFunction) (VmaAllocator allocator, uint32_t memoryType, VkDeviceMemory memory, VkDeviceSize size, void * pUserData)} */
    void invoke(@FFMPointer @NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int memoryType, @NativeType("VkDeviceMemory") long memory, @NativeType("VkDeviceSize") long size, @FFMPointer @NativeType("void *") long pUserData);

}