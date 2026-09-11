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

public class EXTFullScreenExclusive {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceSurfacePresentModes2EXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pSurfaceInfo, @FFMPointer long pPresentModeCount, @FFMNullable @FFMPointer long pPresentModes);
        int AcquireFullScreenExclusiveModeEXT(MemorySegment __functionAddress, @FFMPointer long device, long swapchain);
        int ReleaseFullScreenExclusiveModeEXT(MemorySegment __functionAddress, @FFMPointer long device, long swapchain);
        int GetDeviceGroupSurfacePresentModes2EXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pSurfaceInfo, @FFMPointer long pModes);
    }

    public static final int VK_EXT_FULL_SCREEN_EXCLUSIVE_SPEC_VERSION = 4;

    public static final String VK_EXT_FULL_SCREEN_EXCLUSIVE_EXTENSION_NAME = "VK_EXT_full_screen_exclusive";

    public static final int
        VK_STRUCTURE_TYPE_SURFACE_FULL_SCREEN_EXCLUSIVE_INFO_EXT         = 1000255000,
        VK_STRUCTURE_TYPE_SURFACE_FULL_SCREEN_EXCLUSIVE_WIN32_INFO_EXT   = 1000255001,
        VK_STRUCTURE_TYPE_SURFACE_CAPABILITIES_FULL_SCREEN_EXCLUSIVE_EXT = 1000255002;

    public static final int VK_ERROR_FULL_SCREEN_EXCLUSIVE_MODE_LOST_EXT = -1000255000;

    public static final int
        VK_FULL_SCREEN_EXCLUSIVE_DEFAULT_EXT                = 0,
        VK_FULL_SCREEN_EXCLUSIVE_ALLOWED_EXT                = 1,
        VK_FULL_SCREEN_EXCLUSIVE_DISALLOWED_EXT             = 2,
        VK_FULL_SCREEN_EXCLUSIVE_APPLICATION_CONTROLLED_EXT = 3;

    protected EXTFullScreenExclusive() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceSurfacePresentModes2EXT ] ---

    /** {@code VkResult vkGetPhysicalDeviceSurfacePresentModes2EXT(VkPhysicalDevice physicalDevice, VkPhysicalDeviceSurfaceInfo2KHR const * pSurfaceInfo, uint32_t * pPresentModeCount, VkPresentModeKHR * pPresentModes)} */
    public static int nvkGetPhysicalDeviceSurfacePresentModes2EXT(VkPhysicalDevice physicalDevice, long pSurfaceInfo, long pPresentModeCount, long pPresentModes) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceSurfacePresentModes2EXT;
        return $.GetPhysicalDeviceSurfacePresentModes2EXT(__functionAddress, physicalDevice.address(), pSurfaceInfo, pPresentModeCount, pPresentModes);
    }

    /** {@code VkResult vkGetPhysicalDeviceSurfacePresentModes2EXT(VkPhysicalDevice physicalDevice, VkPhysicalDeviceSurfaceInfo2KHR const * pSurfaceInfo, uint32_t * pPresentModeCount, VkPresentModeKHR * pPresentModes)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceSurfacePresentModes2EXT(VkPhysicalDevice physicalDevice, @NativeType("VkPhysicalDeviceSurfaceInfo2KHR const *") VkPhysicalDeviceSurfaceInfo2KHR pSurfaceInfo, @NativeType("uint32_t *") IntBuffer pPresentModeCount, @Nullable @NativeType("VkPresentModeKHR *") IntBuffer pPresentModes) {
        if (CHECKS) {
            check(pPresentModeCount, 1);
            checkSafe(pPresentModes, pPresentModeCount.get(pPresentModeCount.position()));
        }
        return nvkGetPhysicalDeviceSurfacePresentModes2EXT(physicalDevice, pSurfaceInfo.address(), memAddress(pPresentModeCount), memAddressSafe(pPresentModes));
    }

    // --- [ vkAcquireFullScreenExclusiveModeEXT ] ---

    /** {@code VkResult vkAcquireFullScreenExclusiveModeEXT(VkDevice device, VkSwapchainKHR swapchain)} */
    public static @NativeType("VkResult") int vkAcquireFullScreenExclusiveModeEXT(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain) {
        var __functionAddress = device.capabilities().vkAcquireFullScreenExclusiveModeEXT;
        return $.AcquireFullScreenExclusiveModeEXT(__functionAddress, device.address(), swapchain);
    }

    // --- [ vkReleaseFullScreenExclusiveModeEXT ] ---

    /** {@code VkResult vkReleaseFullScreenExclusiveModeEXT(VkDevice device, VkSwapchainKHR swapchain)} */
    public static @NativeType("VkResult") int vkReleaseFullScreenExclusiveModeEXT(VkDevice device, @NativeType("VkSwapchainKHR") long swapchain) {
        var __functionAddress = device.capabilities().vkReleaseFullScreenExclusiveModeEXT;
        return $.ReleaseFullScreenExclusiveModeEXT(__functionAddress, device.address(), swapchain);
    }

    // --- [ vkGetDeviceGroupSurfacePresentModes2EXT ] ---

    /** {@code VkResult vkGetDeviceGroupSurfacePresentModes2EXT(VkDevice device, VkPhysicalDeviceSurfaceInfo2KHR const * pSurfaceInfo, VkDeviceGroupPresentModeFlagsKHR * pModes)} */
    public static int nvkGetDeviceGroupSurfacePresentModes2EXT(VkDevice device, long pSurfaceInfo, long pModes) {
        var __functionAddress = device.capabilities().vkGetDeviceGroupSurfacePresentModes2EXT;
        return $.GetDeviceGroupSurfacePresentModes2EXT(__functionAddress, device.address(), pSurfaceInfo, pModes);
    }

    /** {@code VkResult vkGetDeviceGroupSurfacePresentModes2EXT(VkDevice device, VkPhysicalDeviceSurfaceInfo2KHR const * pSurfaceInfo, VkDeviceGroupPresentModeFlagsKHR * pModes)} */
    public static @NativeType("VkResult") int vkGetDeviceGroupSurfacePresentModes2EXT(VkDevice device, @NativeType("VkPhysicalDeviceSurfaceInfo2KHR const *") VkPhysicalDeviceSurfaceInfo2KHR pSurfaceInfo, @NativeType("VkDeviceGroupPresentModeFlagsKHR *") IntBuffer pModes) {
        if (CHECKS) {
            check(pModes, 1);
        }
        return nvkGetDeviceGroupSurfacePresentModes2EXT(device, pSurfaceInfo.address(), memAddress(pModes));
    }

}