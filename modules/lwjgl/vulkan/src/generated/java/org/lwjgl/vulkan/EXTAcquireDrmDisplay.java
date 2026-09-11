/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTAcquireDrmDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int AcquireDrmDisplayEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, int drmFd, long display);
        int GetDrmDisplayEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, int drmFd, @FFMUnsigned int connectorId, @FFMPointer long display);
    }

    public static final int VK_EXT_ACQUIRE_DRM_DISPLAY_SPEC_VERSION = 1;

    public static final String VK_EXT_ACQUIRE_DRM_DISPLAY_EXTENSION_NAME = "VK_EXT_acquire_drm_display";

    protected EXTAcquireDrmDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkAcquireDrmDisplayEXT ] ---

    /** {@code VkResult vkAcquireDrmDisplayEXT(VkPhysicalDevice physicalDevice, int32_t drmFd, VkDisplayKHR display)} */
    public static @NativeType("VkResult") int vkAcquireDrmDisplayEXT(VkPhysicalDevice physicalDevice, @NativeType("int32_t") int drmFd, @NativeType("VkDisplayKHR") long display) {
        var __functionAddress = physicalDevice.capabilities().vkAcquireDrmDisplayEXT;
        return $.AcquireDrmDisplayEXT(__functionAddress, physicalDevice.address(), drmFd, display);
    }

    // --- [ vkGetDrmDisplayEXT ] ---

    /** {@code VkResult vkGetDrmDisplayEXT(VkPhysicalDevice physicalDevice, int32_t drmFd, uint32_t connectorId, VkDisplayKHR * display)} */
    public static int nvkGetDrmDisplayEXT(VkPhysicalDevice physicalDevice, int drmFd, int connectorId, long display) {
        var __functionAddress = physicalDevice.capabilities().vkGetDrmDisplayEXT;
        return $.GetDrmDisplayEXT(__functionAddress, physicalDevice.address(), drmFd, connectorId, display);
    }

    /** {@code VkResult vkGetDrmDisplayEXT(VkPhysicalDevice physicalDevice, int32_t drmFd, uint32_t connectorId, VkDisplayKHR * display)} */
    public static @NativeType("VkResult") int vkGetDrmDisplayEXT(VkPhysicalDevice physicalDevice, @NativeType("int32_t") int drmFd, @NativeType("uint32_t") int connectorId, @NativeType("VkDisplayKHR *") LongBuffer display) {
        if (CHECKS) {
            check(display, 1);
        }
        return nvkGetDrmDisplayEXT(physicalDevice, drmFd, connectorId, memAddress(display));
    }

}