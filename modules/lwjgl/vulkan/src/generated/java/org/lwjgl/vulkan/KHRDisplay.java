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

public class KHRDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceDisplayPropertiesKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pPropertyCount, @FFMNullable @FFMPointer long pProperties);
        int GetPhysicalDeviceDisplayPlanePropertiesKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pPropertyCount, @FFMNullable @FFMPointer long pProperties);
        int GetDisplayPlaneSupportedDisplaysKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMUnsigned int planeIndex, @FFMPointer long pDisplayCount, @FFMNullable @FFMPointer long pDisplays);
        int GetDisplayModePropertiesKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, long display, @FFMPointer long pPropertyCount, @FFMNullable @FFMPointer long pProperties);
        int CreateDisplayModeKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, long display, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pMode);
        int GetDisplayPlaneCapabilitiesKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, long mode, @FFMUnsigned int planeIndex, @FFMPointer long pCapabilities);
        int CreateDisplayPlaneSurfaceKHR(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pSurface);
    }

    public static final int VK_KHR_DISPLAY_SPEC_VERSION = 23;

    public static final String VK_KHR_DISPLAY_EXTENSION_NAME = "VK_KHR_display";

    public static final int
        VK_STRUCTURE_TYPE_DISPLAY_MODE_CREATE_INFO_KHR    = 1000002000,
        VK_STRUCTURE_TYPE_DISPLAY_SURFACE_CREATE_INFO_KHR = 1000002001;

    public static final int
        VK_OBJECT_TYPE_DISPLAY_KHR      = 1000002000,
        VK_OBJECT_TYPE_DISPLAY_MODE_KHR = 1000002001;

    public static final int
        VK_DISPLAY_PLANE_ALPHA_OPAQUE_BIT_KHR                  = 0x1,
        VK_DISPLAY_PLANE_ALPHA_GLOBAL_BIT_KHR                  = 0x2,
        VK_DISPLAY_PLANE_ALPHA_PER_PIXEL_BIT_KHR               = 0x4,
        VK_DISPLAY_PLANE_ALPHA_PER_PIXEL_PREMULTIPLIED_BIT_KHR = 0x8;

    protected KHRDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceDisplayPropertiesKHR ] ---

    /** {@code VkResult vkGetPhysicalDeviceDisplayPropertiesKHR(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkDisplayPropertiesKHR * pProperties)} */
    public static int nvkGetPhysicalDeviceDisplayPropertiesKHR(VkPhysicalDevice physicalDevice, long pPropertyCount, long pProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceDisplayPropertiesKHR;
        return $.GetPhysicalDeviceDisplayPropertiesKHR(__functionAddress, physicalDevice.address(), pPropertyCount, pProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceDisplayPropertiesKHR(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkDisplayPropertiesKHR * pProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceDisplayPropertiesKHR(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pPropertyCount, @NativeType("VkDisplayPropertiesKHR *") VkDisplayPropertiesKHR.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertyCount, 1);
            checkSafe(pProperties, pPropertyCount.get(pPropertyCount.position()));
        }
        return nvkGetPhysicalDeviceDisplayPropertiesKHR(physicalDevice, memAddress(pPropertyCount), memAddressSafe(pProperties));
    }

    // --- [ vkGetPhysicalDeviceDisplayPlanePropertiesKHR ] ---

    /** {@code VkResult vkGetPhysicalDeviceDisplayPlanePropertiesKHR(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkDisplayPlanePropertiesKHR * pProperties)} */
    public static int nvkGetPhysicalDeviceDisplayPlanePropertiesKHR(VkPhysicalDevice physicalDevice, long pPropertyCount, long pProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceDisplayPlanePropertiesKHR;
        return $.GetPhysicalDeviceDisplayPlanePropertiesKHR(__functionAddress, physicalDevice.address(), pPropertyCount, pProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceDisplayPlanePropertiesKHR(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkDisplayPlanePropertiesKHR * pProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceDisplayPlanePropertiesKHR(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pPropertyCount, @NativeType("VkDisplayPlanePropertiesKHR *") VkDisplayPlanePropertiesKHR.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertyCount, 1);
            checkSafe(pProperties, pPropertyCount.get(pPropertyCount.position()));
        }
        return nvkGetPhysicalDeviceDisplayPlanePropertiesKHR(physicalDevice, memAddress(pPropertyCount), memAddressSafe(pProperties));
    }

    // --- [ vkGetDisplayPlaneSupportedDisplaysKHR ] ---

    /** {@code VkResult vkGetDisplayPlaneSupportedDisplaysKHR(VkPhysicalDevice physicalDevice, uint32_t planeIndex, uint32_t * pDisplayCount, VkDisplayKHR * pDisplays)} */
    public static int nvkGetDisplayPlaneSupportedDisplaysKHR(VkPhysicalDevice physicalDevice, int planeIndex, long pDisplayCount, long pDisplays) {
        var __functionAddress = physicalDevice.capabilities().vkGetDisplayPlaneSupportedDisplaysKHR;
        return $.GetDisplayPlaneSupportedDisplaysKHR(__functionAddress, physicalDevice.address(), planeIndex, pDisplayCount, pDisplays);
    }

    /** {@code VkResult vkGetDisplayPlaneSupportedDisplaysKHR(VkPhysicalDevice physicalDevice, uint32_t planeIndex, uint32_t * pDisplayCount, VkDisplayKHR * pDisplays)} */
    public static @NativeType("VkResult") int vkGetDisplayPlaneSupportedDisplaysKHR(VkPhysicalDevice physicalDevice, @NativeType("uint32_t") int planeIndex, @NativeType("uint32_t *") IntBuffer pDisplayCount, @Nullable @NativeType("VkDisplayKHR *") LongBuffer pDisplays) {
        if (CHECKS) {
            check(pDisplayCount, 1);
            checkSafe(pDisplays, pDisplayCount.get(pDisplayCount.position()));
        }
        return nvkGetDisplayPlaneSupportedDisplaysKHR(physicalDevice, planeIndex, memAddress(pDisplayCount), memAddressSafe(pDisplays));
    }

    // --- [ vkGetDisplayModePropertiesKHR ] ---

    /** {@code VkResult vkGetDisplayModePropertiesKHR(VkPhysicalDevice physicalDevice, VkDisplayKHR display, uint32_t * pPropertyCount, VkDisplayModePropertiesKHR * pProperties)} */
    public static int nvkGetDisplayModePropertiesKHR(VkPhysicalDevice physicalDevice, long display, long pPropertyCount, long pProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetDisplayModePropertiesKHR;
        return $.GetDisplayModePropertiesKHR(__functionAddress, physicalDevice.address(), display, pPropertyCount, pProperties);
    }

    /** {@code VkResult vkGetDisplayModePropertiesKHR(VkPhysicalDevice physicalDevice, VkDisplayKHR display, uint32_t * pPropertyCount, VkDisplayModePropertiesKHR * pProperties)} */
    public static @NativeType("VkResult") int vkGetDisplayModePropertiesKHR(VkPhysicalDevice physicalDevice, @NativeType("VkDisplayKHR") long display, @NativeType("uint32_t *") IntBuffer pPropertyCount, @NativeType("VkDisplayModePropertiesKHR *") VkDisplayModePropertiesKHR.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertyCount, 1);
            checkSafe(pProperties, pPropertyCount.get(pPropertyCount.position()));
        }
        return nvkGetDisplayModePropertiesKHR(physicalDevice, display, memAddress(pPropertyCount), memAddressSafe(pProperties));
    }

    // --- [ vkCreateDisplayModeKHR ] ---

    /** {@code VkResult vkCreateDisplayModeKHR(VkPhysicalDevice physicalDevice, VkDisplayKHR display, VkDisplayModeCreateInfoKHR const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkDisplayModeKHR * pMode)} */
    public static int nvkCreateDisplayModeKHR(VkPhysicalDevice physicalDevice, long display, long pCreateInfo, long pAllocator, long pMode) {
        var __functionAddress = physicalDevice.capabilities().vkCreateDisplayModeKHR;
        return $.CreateDisplayModeKHR(__functionAddress, physicalDevice.address(), display, pCreateInfo, pAllocator, pMode);
    }

    /** {@code VkResult vkCreateDisplayModeKHR(VkPhysicalDevice physicalDevice, VkDisplayKHR display, VkDisplayModeCreateInfoKHR const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkDisplayModeKHR * pMode)} */
    public static @NativeType("VkResult") int vkCreateDisplayModeKHR(VkPhysicalDevice physicalDevice, @NativeType("VkDisplayKHR") long display, @NativeType("VkDisplayModeCreateInfoKHR const *") VkDisplayModeCreateInfoKHR pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkDisplayModeKHR *") LongBuffer pMode) {
        if (CHECKS) {
            check(pMode, 1);
        }
        return nvkCreateDisplayModeKHR(physicalDevice, display, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pMode));
    }

    // --- [ vkGetDisplayPlaneCapabilitiesKHR ] ---

    /** {@code VkResult vkGetDisplayPlaneCapabilitiesKHR(VkPhysicalDevice physicalDevice, VkDisplayModeKHR mode, uint32_t planeIndex, VkDisplayPlaneCapabilitiesKHR * pCapabilities)} */
    public static int nvkGetDisplayPlaneCapabilitiesKHR(VkPhysicalDevice physicalDevice, long mode, int planeIndex, long pCapabilities) {
        var __functionAddress = physicalDevice.capabilities().vkGetDisplayPlaneCapabilitiesKHR;
        return $.GetDisplayPlaneCapabilitiesKHR(__functionAddress, physicalDevice.address(), mode, planeIndex, pCapabilities);
    }

    /** {@code VkResult vkGetDisplayPlaneCapabilitiesKHR(VkPhysicalDevice physicalDevice, VkDisplayModeKHR mode, uint32_t planeIndex, VkDisplayPlaneCapabilitiesKHR * pCapabilities)} */
    public static @NativeType("VkResult") int vkGetDisplayPlaneCapabilitiesKHR(VkPhysicalDevice physicalDevice, @NativeType("VkDisplayModeKHR") long mode, @NativeType("uint32_t") int planeIndex, @NativeType("VkDisplayPlaneCapabilitiesKHR *") VkDisplayPlaneCapabilitiesKHR pCapabilities) {
        return nvkGetDisplayPlaneCapabilitiesKHR(physicalDevice, mode, planeIndex, pCapabilities.address());
    }

    // --- [ vkCreateDisplayPlaneSurfaceKHR ] ---

    /** {@code VkResult vkCreateDisplayPlaneSurfaceKHR(VkInstance instance, VkDisplaySurfaceCreateInfoKHR const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static int nvkCreateDisplayPlaneSurfaceKHR(VkInstance instance, long pCreateInfo, long pAllocator, long pSurface) {
        var __functionAddress = instance.capabilities().vkCreateDisplayPlaneSurfaceKHR;
        return $.CreateDisplayPlaneSurfaceKHR(__functionAddress, instance.address(), pCreateInfo, pAllocator, pSurface);
    }

    /** {@code VkResult vkCreateDisplayPlaneSurfaceKHR(VkInstance instance, VkDisplaySurfaceCreateInfoKHR const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static @NativeType("VkResult") int vkCreateDisplayPlaneSurfaceKHR(VkInstance instance, @NativeType("VkDisplaySurfaceCreateInfoKHR const *") VkDisplaySurfaceCreateInfoKHR pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkSurfaceKHR *") LongBuffer pSurface) {
        if (CHECKS) {
            check(pSurface, 1);
        }
        return nvkCreateDisplayPlaneSurfaceKHR(instance, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pSurface));
    }

}