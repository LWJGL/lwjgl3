/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class KHRPresentWait2 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int WaitForPresent2KHR(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMPointer long pPresentWait2Info);
    }

    public static final int VK_KHR_PRESENT_WAIT_2_SPEC_VERSION = 1;

    public static final String VK_KHR_PRESENT_WAIT_2_EXTENSION_NAME = "VK_KHR_present_wait2";

    public static final int VK_SWAPCHAIN_CREATE_PRESENT_WAIT_2_BIT_KHR = 0x80;

    public static final int
        VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_PRESENT_WAIT_2_KHR     = 1000480000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRESENT_WAIT_2_FEATURES_KHR = 1000480001,
        VK_STRUCTURE_TYPE_PRESENT_WAIT_2_INFO_KHR                     = 1000480002;

    protected KHRPresentWait2() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkWaitForPresent2KHR ] ---

    /** {@code VkResult vkWaitForPresent2KHR(VkDevice device, VkSwapchainKHR swapchain, VkPresentWait2InfoKHR const * pPresentWait2Info)} */
    public static int nvkWaitForPresent2KHR(VkDevice device, long swapchain, long pPresentWait2Info) {
        var __functionAddress = device.capabilities().vkWaitForPresent2KHR;
        return $.WaitForPresent2KHR(__functionAddress, device.address(), swapchain, pPresentWait2Info);
    }

    /** {@code VkResult vkWaitForPresent2KHR(VkDevice device, VkSwapchainKHR swapchain, VkPresentWait2InfoKHR const * pPresentWait2Info)} */
    public static @NativeType("VkResult") int vkWaitForPresent2KHR(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("VkPresentWait2InfoKHR const *") VkPresentWait2InfoKHR pPresentWait2Info) {
        return nvkWaitForPresent2KHR(device, swapchain, pPresentWait2Info.address());
    }

}