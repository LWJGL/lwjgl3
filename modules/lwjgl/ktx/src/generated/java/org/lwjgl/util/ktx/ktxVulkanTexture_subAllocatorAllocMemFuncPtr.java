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
@NativeType("void * (*) (VkMemoryAllocateInfo *, VkMemoryRequirements *, uint64_t *)")
public interface ktxVulkanTexture_subAllocatorAllocMemFuncPtr extends Callback {

    UpcallBinder<ktxVulkanTexture_subAllocatorAllocMemFuncPtr> $ = ffmUpcall(ktxVulkanTexture_subAllocatorAllocMemFuncPtr.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxVulkanTexture_subAllocatorAllocMemFuncPtr> binder() { return $; }

    /** Creates a {@code ktxVulkanTexture_subAllocatorAllocMemFuncPtr} instance from the specified function pointer. */
    static ktxVulkanTexture_subAllocatorAllocMemFuncPtr create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxVulkanTexture_subAllocatorAllocMemFuncPtr createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxVulkanTexture_subAllocatorAllocMemFuncPtr} instance that delegates to the specified callback. */
    static ktxVulkanTexture_subAllocatorAllocMemFuncPtr create(ktxVulkanTexture_subAllocatorAllocMemFuncPtr instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (VkMemoryAllocateInfo * allocInfo, VkMemoryRequirements * memReq, uint64_t * pageCount)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("VkMemoryAllocateInfo *") long allocInfo, @FFMPointer @NativeType("VkMemoryRequirements *") long memReq, @FFMPointer @NativeType("uint64_t *") long pageCount);

}