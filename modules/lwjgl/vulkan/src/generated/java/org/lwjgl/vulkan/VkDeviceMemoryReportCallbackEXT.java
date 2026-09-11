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

/** Callback function: {@link #invoke PFN_vkDeviceMemoryReportCallbackEXT} */
@FunctionalInterface
@NativeType("PFN_vkDeviceMemoryReportCallbackEXT")
public interface VkDeviceMemoryReportCallbackEXT extends Callback {

    UpcallBinder<VkDeviceMemoryReportCallbackEXT> $ = ffmUpcall(VkDeviceMemoryReportCallbackEXT.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkDeviceMemoryReportCallbackEXT> binder() { return $; }

    /** Creates a {@code VkDeviceMemoryReportCallbackEXT} instance from the specified function pointer. */
    static VkDeviceMemoryReportCallbackEXT create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkDeviceMemoryReportCallbackEXT createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkDeviceMemoryReportCallbackEXT} instance that delegates to the specified callback. */
    static VkDeviceMemoryReportCallbackEXT create(VkDeviceMemoryReportCallbackEXT instance) { return $.container(instance, instance.address()); }

    /** {@code void (* PFN_vkDeviceMemoryReportCallbackEXT) (VkDeviceMemoryReportCallbackDataEXT const * pCallbackData, void * pUserData)} */
    void invoke(@FFMPointer @NativeType("VkDeviceMemoryReportCallbackDataEXT const *") long pCallbackData, @FFMPointer @NativeType("void *") long pUserData);

}