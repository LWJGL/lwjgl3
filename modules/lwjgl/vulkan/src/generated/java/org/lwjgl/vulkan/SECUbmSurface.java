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

public class SECUbmSurface {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateUbmSurfaceSEC(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pSurface);
        @FFMBooleanInt boolean GetPhysicalDeviceUbmPresentationSupportSEC(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMUnsigned int queueFamilyIndex, @FFMPointer long device);
    }

    public static final int VK_SEC_UBM_SURFACE_SPEC_VERSION = 1;

    public static final String VK_SEC_UBM_SURFACE_EXTENSION_NAME = "VK_SEC_ubm_surface";

    public static final int VK_STRUCTURE_TYPE_UBM_SURFACE_CREATE_INFO_SEC = 1000664000;

    protected SECUbmSurface() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateUbmSurfaceSEC ] ---

    /** {@code VkResult vkCreateUbmSurfaceSEC(VkInstance instance, VkUbmSurfaceCreateInfoSEC const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static int nvkCreateUbmSurfaceSEC(VkInstance instance, long pCreateInfo, long pAllocator, long pSurface) {
        var __functionAddress = instance.capabilities().vkCreateUbmSurfaceSEC;
        return $.CreateUbmSurfaceSEC(__functionAddress, instance.address(), pCreateInfo, pAllocator, pSurface);
    }

    /** {@code VkResult vkCreateUbmSurfaceSEC(VkInstance instance, VkUbmSurfaceCreateInfoSEC const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static @NativeType("VkResult") int vkCreateUbmSurfaceSEC(VkInstance instance, @NativeType("VkUbmSurfaceCreateInfoSEC const *") VkUbmSurfaceCreateInfoSEC pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkSurfaceKHR *") LongBuffer pSurface) {
        if (CHECKS) {
            check(pSurface, 1);
        }
        return nvkCreateUbmSurfaceSEC(instance, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pSurface));
    }

    // --- [ vkGetPhysicalDeviceUbmPresentationSupportSEC ] ---

    /** {@code VkBool32 vkGetPhysicalDeviceUbmPresentationSupportSEC(VkPhysicalDevice physicalDevice, uint32_t queueFamilyIndex, ubm_device * device)} */
    public static @NativeType("VkBool32") boolean vkGetPhysicalDeviceUbmPresentationSupportSEC(VkPhysicalDevice physicalDevice, @NativeType("uint32_t") int queueFamilyIndex, @NativeType("ubm_device *") long device) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceUbmPresentationSupportSEC;
        return $.GetPhysicalDeviceUbmPresentationSupportSEC(__functionAddress, physicalDevice.address(), queueFamilyIndex, device);
    }

}