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
@NativeType("void * (*) (VkBuffer, uint64_t)")
public interface ktxVulkanTexture_subAllocatorBindBufferFuncPtr extends Callback {

    UpcallBinder<ktxVulkanTexture_subAllocatorBindBufferFuncPtr> $ = ffmUpcall(ktxVulkanTexture_subAllocatorBindBufferFuncPtr.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxVulkanTexture_subAllocatorBindBufferFuncPtr> binder() { return $; }

    /** Creates a {@code ktxVulkanTexture_subAllocatorBindBufferFuncPtr} instance from the specified function pointer. */
    static ktxVulkanTexture_subAllocatorBindBufferFuncPtr create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxVulkanTexture_subAllocatorBindBufferFuncPtr createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxVulkanTexture_subAllocatorBindBufferFuncPtr} instance that delegates to the specified callback. */
    static ktxVulkanTexture_subAllocatorBindBufferFuncPtr create(ktxVulkanTexture_subAllocatorBindBufferFuncPtr instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (VkBuffer buffer, uint64_t allocId)} */
    @FFMPointer @NativeType("void *") long invoke(@NativeType("VkBuffer") long buffer, @NativeType("uint64_t") long allocId);

}