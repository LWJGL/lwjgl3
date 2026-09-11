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

public class EXTDirectfbSurface {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateDirectFBSurfaceEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pSurface);
        @FFMBooleanInt boolean GetPhysicalDeviceDirectFBPresentationSupportEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMUnsigned int queueFamilyIndex, @FFMPointer long dfb);
    }

    public static final int VK_EXT_DIRECTFB_SURFACE_SPEC_VERSION = 1;

    public static final String VK_EXT_DIRECTFB_SURFACE_EXTENSION_NAME = "VK_EXT_directfb_surface";

    public static final int VK_STRUCTURE_TYPE_DIRECTFB_SURFACE_CREATE_INFO_EXT = 1000346000;

    protected EXTDirectfbSurface() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateDirectFBSurfaceEXT ] ---

    /** {@code VkResult vkCreateDirectFBSurfaceEXT(VkInstance instance, VkDirectFBSurfaceCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static int nvkCreateDirectFBSurfaceEXT(VkInstance instance, long pCreateInfo, long pAllocator, long pSurface) {
        var __functionAddress = instance.capabilities().vkCreateDirectFBSurfaceEXT;
        return $.CreateDirectFBSurfaceEXT(__functionAddress, instance.address(), pCreateInfo, pAllocator, pSurface);
    }

    /** {@code VkResult vkCreateDirectFBSurfaceEXT(VkInstance instance, VkDirectFBSurfaceCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkSurfaceKHR * pSurface)} */
    public static @NativeType("VkResult") int vkCreateDirectFBSurfaceEXT(VkInstance instance, @NativeType("VkDirectFBSurfaceCreateInfoEXT const *") VkDirectFBSurfaceCreateInfoEXT pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkSurfaceKHR *") LongBuffer pSurface) {
        if (CHECKS) {
            check(pSurface, 1);
        }
        return nvkCreateDirectFBSurfaceEXT(instance, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pSurface));
    }

    // --- [ vkGetPhysicalDeviceDirectFBPresentationSupportEXT ] ---

    /** {@code VkBool32 vkGetPhysicalDeviceDirectFBPresentationSupportEXT(VkPhysicalDevice physicalDevice, uint32_t queueFamilyIndex, IDirectFB * dfb)} */
    public static @NativeType("VkBool32") boolean vkGetPhysicalDeviceDirectFBPresentationSupportEXT(VkPhysicalDevice physicalDevice, @NativeType("uint32_t") int queueFamilyIndex, @NativeType("IDirectFB *") long dfb) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceDirectFBPresentationSupportEXT;
        return $.GetPhysicalDeviceDirectFBPresentationSupportEXT(__functionAddress, physicalDevice.address(), queueFamilyIndex, dfb);
    }

}