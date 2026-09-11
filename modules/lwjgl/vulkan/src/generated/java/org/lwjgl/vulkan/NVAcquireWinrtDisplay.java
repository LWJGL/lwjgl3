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

public class NVAcquireWinrtDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int AcquireWinrtDisplayNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, long display);
        int GetWinrtDisplayNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMUnsigned int deviceRelativeId, @FFMPointer long pDisplay);
    }

    public static final int VK_NV_ACQUIRE_WINRT_DISPLAY_SPEC_VERSION = 1;

    public static final String VK_NV_ACQUIRE_WINRT_DISPLAY_EXTENSION_NAME = "VK_NV_acquire_winrt_display";

    protected NVAcquireWinrtDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkAcquireWinrtDisplayNV ] ---

    /** {@code VkResult vkAcquireWinrtDisplayNV(VkPhysicalDevice physicalDevice, VkDisplayKHR display)} */
    public static @NativeType("VkResult") int vkAcquireWinrtDisplayNV(VkPhysicalDevice physicalDevice, @NativeType("VkDisplayKHR") long display) {
        var __functionAddress = physicalDevice.capabilities().vkAcquireWinrtDisplayNV;
        return $.AcquireWinrtDisplayNV(__functionAddress, physicalDevice.address(), display);
    }

    // --- [ vkGetWinrtDisplayNV ] ---

    /** {@code VkResult vkGetWinrtDisplayNV(VkPhysicalDevice physicalDevice, uint32_t deviceRelativeId, VkDisplayKHR * pDisplay)} */
    public static int nvkGetWinrtDisplayNV(VkPhysicalDevice physicalDevice, int deviceRelativeId, long pDisplay) {
        var __functionAddress = physicalDevice.capabilities().vkGetWinrtDisplayNV;
        return $.GetWinrtDisplayNV(__functionAddress, physicalDevice.address(), deviceRelativeId, pDisplay);
    }

    /** {@code VkResult vkGetWinrtDisplayNV(VkPhysicalDevice physicalDevice, uint32_t deviceRelativeId, VkDisplayKHR * pDisplay)} */
    public static @NativeType("VkResult") int vkGetWinrtDisplayNV(VkPhysicalDevice physicalDevice, @NativeType("uint32_t") int deviceRelativeId, @NativeType("VkDisplayKHR *") LongBuffer pDisplay) {
        if (CHECKS) {
            check(pDisplay, 1);
        }
        return nvkGetWinrtDisplayNV(physicalDevice, deviceRelativeId, memAddress(pDisplay));
    }

}