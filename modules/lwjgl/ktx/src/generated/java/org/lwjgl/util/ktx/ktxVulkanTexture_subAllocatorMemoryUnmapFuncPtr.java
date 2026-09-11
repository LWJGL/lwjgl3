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
@NativeType("void * (*) (uint64_t, uint64_t)")
public interface ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr extends Callback {

    UpcallBinder<ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr> $ = ffmUpcall(ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr> binder() { return $; }

    /** Creates a {@code ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr} instance from the specified function pointer. */
    static ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr} instance that delegates to the specified callback. */
    static ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr create(ktxVulkanTexture_subAllocatorMemoryUnmapFuncPtr instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (uint64_t allocId, uint64_t pageNumber)} */
    @FFMPointer @NativeType("void *") long invoke(@NativeType("uint64_t") long allocId, @NativeType("uint64_t") long pageNumber);

}