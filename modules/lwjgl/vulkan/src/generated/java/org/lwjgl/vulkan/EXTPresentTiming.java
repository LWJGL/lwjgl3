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

public class EXTPresentTiming {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int SetSwapchainPresentTimingQueueSizeEXT(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMUnsigned int size);
        int GetSwapchainTimingPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMPointer long pSwapchainTimingProperties, @FFMNullable @FFMPointer long pSwapchainTimingPropertiesCounter);
        int GetSwapchainTimeDomainPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long device, long swapchain, @FFMPointer long pSwapchainTimeDomainProperties, @FFMNullable @FFMPointer long pTimeDomainsCounter);
        int GetPastPresentationTimingEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pPastPresentationTimingInfo, @FFMPointer long pPastPresentationTimingProperties);
    }

    public static final int VK_EXT_PRESENT_TIMING_SPEC_VERSION = 3;

    public static final String VK_EXT_PRESENT_TIMING_EXTENSION_NAME = "VK_EXT_present_timing";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRESENT_TIMING_FEATURES_EXT = 1000208000,
        VK_STRUCTURE_TYPE_SWAPCHAIN_TIMING_PROPERTIES_EXT             = 1000208001,
        VK_STRUCTURE_TYPE_SWAPCHAIN_TIME_DOMAIN_PROPERTIES_EXT        = 1000208002,
        VK_STRUCTURE_TYPE_PRESENT_TIMINGS_INFO_EXT                    = 1000208003,
        VK_STRUCTURE_TYPE_PRESENT_TIMING_INFO_EXT                     = 1000208004,
        VK_STRUCTURE_TYPE_PAST_PRESENTATION_TIMING_INFO_EXT           = 1000208005,
        VK_STRUCTURE_TYPE_PAST_PRESENTATION_TIMING_PROPERTIES_EXT     = 1000208006,
        VK_STRUCTURE_TYPE_PAST_PRESENTATION_TIMING_EXT                = 1000208007,
        VK_STRUCTURE_TYPE_PRESENT_TIMING_SURFACE_CAPABILITIES_EXT     = 1000208008,
        VK_STRUCTURE_TYPE_SWAPCHAIN_CALIBRATED_TIMESTAMP_INFO_EXT     = 1000208009;

    public static final int
        VK_TIME_DOMAIN_PRESENT_STAGE_LOCAL_EXT = 1000208000,
        VK_TIME_DOMAIN_SWAPCHAIN_LOCAL_EXT     = 1000208001;

    public static final int VK_ERROR_PRESENT_TIMING_QUEUE_FULL_EXT = -1000208000;

    public static final int VK_SWAPCHAIN_CREATE_PRESENT_TIMING_BIT_EXT = 0x200;

    public static final int
        VK_PRESENT_STAGE_QUEUE_OPERATIONS_END_BIT_EXT      = 0x1,
        VK_PRESENT_STAGE_REQUEST_DEQUEUED_BIT_EXT          = 0x2,
        VK_PRESENT_STAGE_IMAGE_FIRST_PIXEL_OUT_BIT_EXT     = 0x4,
        VK_PRESENT_STAGE_IMAGE_FIRST_PIXEL_VISIBLE_BIT_EXT = 0x8;

    public static final int
        VK_PRESENT_TIMING_INFO_PRESENT_AT_RELATIVE_TIME_BIT_EXT         = 0x1,
        VK_PRESENT_TIMING_INFO_PRESENT_AT_NEAREST_REFRESH_CYCLE_BIT_EXT = 0x2;

    public static final int
        VK_PAST_PRESENTATION_TIMING_ALLOW_PARTIAL_RESULTS_BIT_EXT      = 0x1,
        VK_PAST_PRESENTATION_TIMING_ALLOW_OUT_OF_ORDER_RESULTS_BIT_EXT = 0x2;

    protected EXTPresentTiming() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkSetSwapchainPresentTimingQueueSizeEXT ] ---

    /** {@code VkResult vkSetSwapchainPresentTimingQueueSizeEXT(VkDevice device, VkSwapchainKHR swapchain, uint32_t size)} */
    public static @NativeType("VkResult") int vkSetSwapchainPresentTimingQueueSizeEXT(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("uint32_t") int size) {
        var __functionAddress = device.capabilities().vkSetSwapchainPresentTimingQueueSizeEXT;
        return $.SetSwapchainPresentTimingQueueSizeEXT(__functionAddress, device.address(), swapchain, size);
    }

    // --- [ vkGetSwapchainTimingPropertiesEXT ] ---

    /** {@code VkResult vkGetSwapchainTimingPropertiesEXT(VkDevice device, VkSwapchainKHR swapchain, VkSwapchainTimingPropertiesEXT * pSwapchainTimingProperties, uint64_t * pSwapchainTimingPropertiesCounter)} */
    public static int nvkGetSwapchainTimingPropertiesEXT(VkDevice device, long swapchain, long pSwapchainTimingProperties, long pSwapchainTimingPropertiesCounter) {
        var __functionAddress = device.capabilities().vkGetSwapchainTimingPropertiesEXT;
        return $.GetSwapchainTimingPropertiesEXT(__functionAddress, device.address(), swapchain, pSwapchainTimingProperties, pSwapchainTimingPropertiesCounter);
    }

    /** {@code VkResult vkGetSwapchainTimingPropertiesEXT(VkDevice device, VkSwapchainKHR swapchain, VkSwapchainTimingPropertiesEXT * pSwapchainTimingProperties, uint64_t * pSwapchainTimingPropertiesCounter)} */
    public static @NativeType("VkResult") int vkGetSwapchainTimingPropertiesEXT(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("VkSwapchainTimingPropertiesEXT *") VkSwapchainTimingPropertiesEXT pSwapchainTimingProperties, @Nullable @NativeType("uint64_t *") LongBuffer pSwapchainTimingPropertiesCounter) {
        if (CHECKS) {
            checkSafe(pSwapchainTimingPropertiesCounter, 1);
        }
        return nvkGetSwapchainTimingPropertiesEXT(device, swapchain, pSwapchainTimingProperties.address(), memAddressSafe(pSwapchainTimingPropertiesCounter));
    }

    // --- [ vkGetSwapchainTimeDomainPropertiesEXT ] ---

    /** {@code VkResult vkGetSwapchainTimeDomainPropertiesEXT(VkDevice device, VkSwapchainKHR swapchain, VkSwapchainTimeDomainPropertiesEXT * pSwapchainTimeDomainProperties, uint64_t * pTimeDomainsCounter)} */
    public static int nvkGetSwapchainTimeDomainPropertiesEXT(VkDevice device, long swapchain, long pSwapchainTimeDomainProperties, long pTimeDomainsCounter) {
        var __functionAddress = device.capabilities().vkGetSwapchainTimeDomainPropertiesEXT;
        return $.GetSwapchainTimeDomainPropertiesEXT(__functionAddress, device.address(), swapchain, pSwapchainTimeDomainProperties, pTimeDomainsCounter);
    }

    /** {@code VkResult vkGetSwapchainTimeDomainPropertiesEXT(VkDevice device, VkSwapchainKHR swapchain, VkSwapchainTimeDomainPropertiesEXT * pSwapchainTimeDomainProperties, uint64_t * pTimeDomainsCounter)} */
    public static @NativeType("VkResult") int vkGetSwapchainTimeDomainPropertiesEXT(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain, @NativeType("VkSwapchainTimeDomainPropertiesEXT *") VkSwapchainTimeDomainPropertiesEXT pSwapchainTimeDomainProperties, @Nullable @NativeType("uint64_t *") LongBuffer pTimeDomainsCounter) {
        if (CHECKS) {
            checkSafe(pTimeDomainsCounter, 1);
        }
        return nvkGetSwapchainTimeDomainPropertiesEXT(device, swapchain, pSwapchainTimeDomainProperties.address(), memAddressSafe(pTimeDomainsCounter));
    }

    // --- [ vkGetPastPresentationTimingEXT ] ---

    /** {@code VkResult vkGetPastPresentationTimingEXT(VkDevice device, VkPastPresentationTimingInfoEXT const * pPastPresentationTimingInfo, VkPastPresentationTimingPropertiesEXT * pPastPresentationTimingProperties)} */
    public static int nvkGetPastPresentationTimingEXT(VkDevice device, long pPastPresentationTimingInfo, long pPastPresentationTimingProperties) {
        var __functionAddress = device.capabilities().vkGetPastPresentationTimingEXT;
        return $.GetPastPresentationTimingEXT(__functionAddress, device.address(), pPastPresentationTimingInfo, pPastPresentationTimingProperties);
    }

    /** {@code VkResult vkGetPastPresentationTimingEXT(VkDevice device, VkPastPresentationTimingInfoEXT const * pPastPresentationTimingInfo, VkPastPresentationTimingPropertiesEXT * pPastPresentationTimingProperties)} */
    public static @NativeType("VkResult") int vkGetPastPresentationTimingEXT(VkDevice device, @NativeType("VkPastPresentationTimingInfoEXT const *") VkPastPresentationTimingInfoEXT pPastPresentationTimingInfo, @NativeType("VkPastPresentationTimingPropertiesEXT *") VkPastPresentationTimingPropertiesEXT pPastPresentationTimingProperties) {
        return nvkGetPastPresentationTimingEXT(device, pPastPresentationTimingInfo.address(), pPastPresentationTimingProperties.address());
    }

}