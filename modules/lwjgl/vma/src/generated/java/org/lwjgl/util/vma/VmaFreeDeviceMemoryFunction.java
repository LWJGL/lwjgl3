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

/** Callback function: {@link #invoke PFN_vmaFreeDeviceMemoryFunction} */
@FunctionalInterface
@NativeType("PFN_vmaFreeDeviceMemoryFunction")
public interface VmaFreeDeviceMemoryFunction extends Callback {

    UpcallBinder<VmaFreeDeviceMemoryFunction> $ = ffmUpcall(VmaFreeDeviceMemoryFunction.class, Vma.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VmaFreeDeviceMemoryFunction> binder() { return $; }

    /** Creates a {@code VmaFreeDeviceMemoryFunction} instance from the specified function pointer. */
    static VmaFreeDeviceMemoryFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VmaFreeDeviceMemoryFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VmaFreeDeviceMemoryFunction} instance that delegates to the specified callback. */
    static VmaFreeDeviceMemoryFunction create(VmaFreeDeviceMemoryFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* PFN_vmaFreeDeviceMemoryFunction) (VmaAllocator allocator, uint32_t memoryType, VkDeviceMemory memory, VkDeviceSize size, void * pUserData)} */
    void invoke(@FFMPointer @NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int memoryType, @NativeType("VkDeviceMemory") long memory, @NativeType("VkDeviceSize") long size, @FFMPointer @NativeType("void *") long pUserData);

}