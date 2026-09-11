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
@NativeType("void * (*) (VkImage, uint64_t)")
public interface ktxVulkanTexture_subAllocatorBindImageFuncPtr extends Callback {

    UpcallBinder<ktxVulkanTexture_subAllocatorBindImageFuncPtr> $ = ffmUpcall(ktxVulkanTexture_subAllocatorBindImageFuncPtr.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxVulkanTexture_subAllocatorBindImageFuncPtr> binder() { return $; }

    /** Creates a {@code ktxVulkanTexture_subAllocatorBindImageFuncPtr} instance from the specified function pointer. */
    static ktxVulkanTexture_subAllocatorBindImageFuncPtr create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxVulkanTexture_subAllocatorBindImageFuncPtr createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxVulkanTexture_subAllocatorBindImageFuncPtr} instance that delegates to the specified callback. */
    static ktxVulkanTexture_subAllocatorBindImageFuncPtr create(ktxVulkanTexture_subAllocatorBindImageFuncPtr instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (VkImage image, uint64_t allocId)} */
    @FFMPointer @NativeType("void *") long invoke(@NativeType("VkImage") long image, @NativeType("uint64_t") long allocId);

}