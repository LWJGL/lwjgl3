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

/** Callback function: {@link #invoke PFN_vkInternalAllocationNotification} */
@FunctionalInterface
@NativeType("PFN_vkInternalAllocationNotification")
public interface VkInternalAllocationNotification extends Callback {

    UpcallBinder<VkInternalAllocationNotification> $ = ffmUpcall(VkInternalAllocationNotification.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkInternalAllocationNotification> binder() { return $; }

    /** Creates a {@code VkInternalAllocationNotification} instance from the specified function pointer. */
    static VkInternalAllocationNotification create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkInternalAllocationNotification createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkInternalAllocationNotification} instance that delegates to the specified callback. */
    static VkInternalAllocationNotification create(VkInternalAllocationNotification instance) { return $.container(instance, instance.address()); }

    /** {@code void (* PFN_vkInternalAllocationNotification) (void * pUserData, size_t size, VkInternalAllocationType allocationType, VkSystemAllocationScope allocationScope)} */
    void invoke(@FFMPointer @NativeType("void *") long pUserData, @FFMPointer @NativeType("size_t") long size, @NativeType("VkInternalAllocationType") int allocationType, @NativeType("VkSystemAllocationScope") int allocationScope);

}