/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void * (*) (uint64_t, uint64_t, VkDeviceSize *, void **)")
public interface ktxVulkanTexture_subAllocatorMemoryMapFuncPtr extends Callback {

    UpcallBinder<ktxVulkanTexture_subAllocatorMemoryMapFuncPtr> $ = ffmUpcall(ktxVulkanTexture_subAllocatorMemoryMapFuncPtr.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxVulkanTexture_subAllocatorMemoryMapFuncPtr> binder() { return $; }

    /** Creates a {@code ktxVulkanTexture_subAllocatorMemoryMapFuncPtr} instance from the specified function pointer. */
    static ktxVulkanTexture_subAllocatorMemoryMapFuncPtr create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxVulkanTexture_subAllocatorMemoryMapFuncPtr createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxVulkanTexture_subAllocatorMemoryMapFuncPtr} instance that delegates to the specified callback. */
    static ktxVulkanTexture_subAllocatorMemoryMapFuncPtr create(ktxVulkanTexture_subAllocatorMemoryMapFuncPtr instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (uint64_t allocId, uint64_t pageNumber, VkDeviceSize * mapLength, void ** dataPtr)} */
    @FFMPointer @NativeType("void *") long invoke(@NativeType("uint64_t") long allocId, @NativeType("uint64_t") long pageNumber, @FFMPointer @NativeType("VkDeviceSize *") long mapLength, @FFMPointer @NativeType("void **") long dataPtr);

}