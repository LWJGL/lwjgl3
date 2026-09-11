/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTSwapchainMaintenance1 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int ReleaseSwapchainImagesEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pReleaseInfo);
    }

    public static final int VK_EXT_SWAPCHAIN_MAINTENANCE_1_SPEC_VERSION = 1;

    public static final String VK_EXT_SWAPCHAIN_MAINTENANCE_1_EXTENSION_NAME = "VK_EXT_swapchain_maintenance1";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SWAPCHAIN_MAINTENANCE_1_FEATURES_EXT = 1000275000,
        VK_STRUCTURE_TYPE_SWAPCHAIN_PRESENT_FENCE_INFO_EXT                     = 1000275001,
        VK_STRUCTURE_TYPE_SWAPCHAIN_PRESENT_MODES_CREATE_INFO_EXT              = 1000275002,
        VK_STRUCTURE_TYPE_SWAPCHAIN_PRESENT_MODE_INFO_EXT                      = 1000275003,
        VK_STRUCTURE_TYPE_SWAPCHAIN_PRESENT_SCALING_CREATE_INFO_EXT            = 1000275004,
        VK_STRUCTURE_TYPE_RELEASE_SWAPCHAIN_IMAGES_INFO_EXT                    = 1000275005;

    public static final int VK_SWAPCHAIN_CREATE_DEFERRED_MEMORY_ALLOCATION_BIT_EXT = 0x8;

    protected EXTSwapchainMaintenance1() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkReleaseSwapchainImagesEXT ] ---

    /** {@code VkResult vkReleaseSwapchainImagesEXT(VkDevice device, VkReleaseSwapchainImagesInfoKHR const * pReleaseInfo)} */
    public static int nvkReleaseSwapchainImagesEXT(VkDevice device, long pReleaseInfo) {
        var __functionAddress = device.capabilities().vkReleaseSwapchainImagesEXT;
        if (CHECKS) {
            VkReleaseSwapchainImagesInfoKHR.validate(pReleaseInfo);
        }
        return $.ReleaseSwapchainImagesEXT(__functionAddress, device.address(), pReleaseInfo);
    }

    /** {@code VkResult vkReleaseSwapchainImagesEXT(VkDevice device, VkReleaseSwapchainImagesInfoKHR const * pReleaseInfo)} */
    public static @NativeType("VkResult") int vkReleaseSwapchainImagesEXT(VkDevice device, @NativeType("VkReleaseSwapchainImagesInfoKHR const *") VkReleaseSwapchainImagesInfoKHR pReleaseInfo) {
        return nvkReleaseSwapchainImagesEXT(device, pReleaseInfo.address());
    }

}