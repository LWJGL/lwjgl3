/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFN_vkReallocationFunction} */
@FunctionalInterface
@NativeType("PFN_vkReallocationFunction")
public interface VkReallocationFunction extends Callback {

    UpcallBinder<VkReallocationFunction> $ = ffmUpcall(VkReallocationFunction.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkReallocationFunction> binder() { return $; }

    /** Creates a {@code VkReallocationFunction} instance from the specified function pointer. */
    static VkReallocationFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkReallocationFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkReallocationFunction} instance that delegates to the specified callback. */
    static VkReallocationFunction create(VkReallocationFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* PFN_vkReallocationFunction) (void * pUserData, void * pOriginal, size_t size, size_t alignment, VkSystemAllocationScope allocationScope)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long pUserData, @FFMPointer @NativeType("void *") long pOriginal, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long alignment, @NativeType("VkSystemAllocationScope") int allocationScope);

}