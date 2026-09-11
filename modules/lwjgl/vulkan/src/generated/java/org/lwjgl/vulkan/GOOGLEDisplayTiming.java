/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GOOGLEDisplayTiming {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetRefreshCycleDurationGOOGLE(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMPointer long pDisplayTimingProperties);
        int GetPastPresentationTimingGOOGLE(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMPointer long pPresentationTimingCount, @FFMNullable @FFMPointer long pPresentationTimings);
    }

    public static final int VK_GOOGLE_DISPLAY_TIMING_SPEC_VERSION = 1;

    public static final String VK_GOOGLE_DISPLAY_TIMING_EXTENSION_NAME = "VK_GOOGLE_display_timing";

    public static final int VK_STRUCTURE_TYPE_PRESENT_TIMES_INFO_GOOGLE = 1000092000;

    protected GOOGLEDisplayTiming() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetRefreshCycleDurationGOOGLE ] ---

    /** {@code VkResult vkGetRefreshCycleDurationGOOGLE(VkDevice device, VkSwapchainKHR swapchain, VkRefreshCycleDurationGOOGLE * pDisplayTimingProperties)} */
    public static int nvkGetRefreshCycleDurationGOOGLE(VkDevice device, long swapchain, long pDisplayTimingProperties) {
        var __functionAddress = device.capabilities().vkGetRefreshCycleDurationGOOGLE;
        return $.GetRefreshCycleDurationGOOGLE(__functionAddress, device.address(), swapchain, pDisplayTimingProperties);
    }

    /** {@code VkResult vkGetRefreshCycleDurationGOOGLE(VkDevice device, VkSwapchainKHR swapchain, VkRefreshCycleDurationGOOGLE * pDisplayTimingProperties)} */
    public static @NativeType("VkResult") int vkGetRefreshCycleDurationGOOGLE(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("VkRefreshCycleDurationGOOGLE *") VkRefreshCycleDurationGOOGLE pDisplayTimingProperties) {
        return nvkGetRefreshCycleDurationGOOGLE(device, swapchain, pDisplayTimingProperties.address());
    }

    // --- [ vkGetPastPresentationTimingGOOGLE ] ---

    /** {@code VkResult vkGetPastPresentationTimingGOOGLE(VkDevice device, VkSwapchainKHR swapchain, uint32_t * pPresentationTimingCount, VkPastPresentationTimingGOOGLE * pPresentationTimings)} */
    public static int nvkGetPastPresentationTimingGOOGLE(VkDevice device, long swapchain, long pPresentationTimingCount, long pPresentationTimings) {
        var __functionAddress = device.capabilities().vkGetPastPresentationTimingGOOGLE;
        return $.GetPastPresentationTimingGOOGLE(__functionAddress, device.address(), swapchain, pPresentationTimingCount, pPresentationTimings);
    }

    /** {@code VkResult vkGetPastPresentationTimingGOOGLE(VkDevice device, VkSwapchainKHR swapchain, uint32_t * pPresentationTimingCount, VkPastPresentationTimingGOOGLE * pPresentationTimings)} */
    public static @NativeType("VkResult") int vkGetPastPresentationTimingGOOGLE(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("uint32_t *") IntBuffer pPresentationTimingCount, @NativeType("VkPastPresentationTimingGOOGLE *") VkPastPresentationTimingGOOGLE.@Nullable Buffer pPresentationTimings) {
        if (CHECKS) {
            check(pPresentationTimingCount, 1);
            checkSafe(pPresentationTimings, pPresentationTimingCount.get(pPresentationTimingCount.position()));
        }
        return nvkGetPastPresentationTimingGOOGLE(device, swapchain, memAddress(pPresentationTimingCount), memAddressSafe(pPresentationTimings));
    }

}