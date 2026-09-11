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

/** Callback function: {@link #invoke PFN_vkAllocationFunction} */
@FunctionalInterface
@NativeType("PFN_vkAllocationFunction")
public interface VkAllocationFunction extends Callback {

    UpcallBinder<VkAllocationFunction> $ = ffmUpcall(VkAllocationFunction.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkAllocationFunction> binder() { return $; }

    /** Creates a {@code VkAllocationFunction} instance from the specified function pointer. */
    static VkAllocationFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkAllocationFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkAllocationFunction} instance that delegates to the specified callback. */
    static VkAllocationFunction create(VkAllocationFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* PFN_vkAllocationFunction) (void * pUserData, size_t size, size_t alignment, VkSystemAllocationScope allocationScope)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long pUserData, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long alignment, @NativeType("VkSystemAllocationScope") int allocationScope);

}