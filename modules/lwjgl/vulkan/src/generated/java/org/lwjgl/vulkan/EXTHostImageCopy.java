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

public class EXTHostImageCopy {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CopyMemoryToImageEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCopyMemoryToImageInfo);
        int CopyImageToMemoryEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCopyImageToMemoryInfo);
        int CopyImageToImageEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCopyImageToImageInfo);
        int TransitionImageLayoutEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int transitionCount, @FFMPointer long pTransitions);
        void GetImageSubresourceLayout2EXT(MemorySegment __functionAddress, @FFMPointer long device, long image, @FFMPointer long pSubresource, @FFMPointer long pLayout);
    }

    public static final int VK_EXT_HOST_IMAGE_COPY_SPEC_VERSION = 1;

    public static final String VK_EXT_HOST_IMAGE_COPY_EXTENSION_NAME = "VK_EXT_host_image_copy";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HOST_IMAGE_COPY_FEATURES_EXT   = 1000270000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HOST_IMAGE_COPY_PROPERTIES_EXT = 1000270001,
        VK_STRUCTURE_TYPE_MEMORY_TO_IMAGE_COPY_EXT                       = 1000270002,
        VK_STRUCTURE_TYPE_IMAGE_TO_MEMORY_COPY_EXT                       = 1000270003,
        VK_STRUCTURE_TYPE_COPY_IMAGE_TO_MEMORY_INFO_EXT                  = 1000270004,
        VK_STRUCTURE_TYPE_COPY_MEMORY_TO_IMAGE_INFO_EXT                  = 1000270005,
        VK_STRUCTURE_TYPE_HOST_IMAGE_LAYOUT_TRANSITION_INFO_EXT          = 1000270006,
        VK_STRUCTURE_TYPE_COPY_IMAGE_TO_IMAGE_INFO_EXT                   = 1000270007,
        VK_STRUCTURE_TYPE_SUBRESOURCE_HOST_MEMCPY_SIZE_EXT               = 1000270008,
        VK_STRUCTURE_TYPE_HOST_IMAGE_COPY_DEVICE_PERFORMANCE_QUERY_EXT   = 1000270009;

    public static final int VK_IMAGE_USAGE_HOST_TRANSFER_BIT_EXT = 0x400000;

    public static final long VK_FORMAT_FEATURE_2_HOST_IMAGE_TRANSFER_BIT_EXT = 0x400000000000L;

    public static final int
        VK_HOST_IMAGE_COPY_MEMCPY_BIT_EXT = 0x1,
        VK_HOST_IMAGE_COPY_MEMCPY_EXT     = 0x1;

    protected EXTHostImageCopy() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCopyMemoryToImageEXT ] ---

    /** {@code VkResult vkCopyMemoryToImageEXT(VkDevice device, VkCopyMemoryToImageInfo const * pCopyMemoryToImageInfo)} */
    public static int nvkCopyMemoryToImageEXT(VkDevice device, long pCopyMemoryToImageInfo) {
        var __functionAddress = device.capabilities().vkCopyMemoryToImageEXT;
        if (CHECKS) {
            VkCopyMemoryToImageInfo.validate(pCopyMemoryToImageInfo);
        }
        return $.CopyMemoryToImageEXT(__functionAddress, device.address(), pCopyMemoryToImageInfo);
    }

    /** {@code VkResult vkCopyMemoryToImageEXT(VkDevice device, VkCopyMemoryToImageInfo const * pCopyMemoryToImageInfo)} */
    public static @NativeType("VkResult") int vkCopyMemoryToImageEXT(VkDevice device, @NativeType("VkCopyMemoryToImageInfo const *") VkCopyMemoryToImageInfo pCopyMemoryToImageInfo) {
        return nvkCopyMemoryToImageEXT(device, pCopyMemoryToImageInfo.address());
    }

    // --- [ vkCopyImageToMemoryEXT ] ---

    /** {@code VkResult vkCopyImageToMemoryEXT(VkDevice device, VkCopyImageToMemoryInfo const * pCopyImageToMemoryInfo)} */
    public static int nvkCopyImageToMemoryEXT(VkDevice device, long pCopyImageToMemoryInfo) {
        var __functionAddress = device.capabilities().vkCopyImageToMemoryEXT;
        if (CHECKS) {
            VkCopyImageToMemoryInfo.validate(pCopyImageToMemoryInfo);
        }
        return $.CopyImageToMemoryEXT(__functionAddress, device.address(), pCopyImageToMemoryInfo);
    }

    /** {@code VkResult vkCopyImageToMemoryEXT(VkDevice device, VkCopyImageToMemoryInfo const * pCopyImageToMemoryInfo)} */
    public static @NativeType("VkResult") int vkCopyImageToMemoryEXT(VkDevice device, @NativeType("VkCopyImageToMemoryInfo const *") VkCopyImageToMemoryInfo pCopyImageToMemoryInfo) {
        return nvkCopyImageToMemoryEXT(device, pCopyImageToMemoryInfo.address());
    }

    // --- [ vkCopyImageToImageEXT ] ---

    /** {@code VkResult vkCopyImageToImageEXT(VkDevice device, VkCopyImageToImageInfo const * pCopyImageToImageInfo)} */
    public static int nvkCopyImageToImageEXT(VkDevice device, long pCopyImageToImageInfo) {
        var __functionAddress = device.capabilities().vkCopyImageToImageEXT;
        if (CHECKS) {
            VkCopyImageToImageInfo.validate(pCopyImageToImageInfo);
        }
        return $.CopyImageToImageEXT(__functionAddress, device.address(), pCopyImageToImageInfo);
    }

    /** {@code VkResult vkCopyImageToImageEXT(VkDevice device, VkCopyImageToImageInfo const * pCopyImageToImageInfo)} */
    public static @NativeType("VkResult") int vkCopyImageToImageEXT(VkDevice device, @NativeType("VkCopyImageToImageInfo const *") VkCopyImageToImageInfo pCopyImageToImageInfo) {
        return nvkCopyImageToImageEXT(device, pCopyImageToImageInfo.address());
    }

    // --- [ vkTransitionImageLayoutEXT ] ---

    /** {@code VkResult vkTransitionImageLayoutEXT(VkDevice device, uint32_t transitionCount, VkHostImageLayoutTransitionInfo const * pTransitions)} */
    public static int nvkTransitionImageLayoutEXT(VkDevice device, int transitionCount, long pTransitions) {
        var __functionAddress = device.capabilities().vkTransitionImageLayoutEXT;
        return $.TransitionImageLayoutEXT(__functionAddress, device.address(), transitionCount, pTransitions);
    }

    /** {@code VkResult vkTransitionImageLayoutEXT(VkDevice device, uint32_t transitionCount, VkHostImageLayoutTransitionInfo const * pTransitions)} */
    public static @NativeType("VkResult") int vkTransitionImageLayoutEXT(VkDevice device, @NativeType("VkHostImageLayoutTransitionInfo const *") VkHostImageLayoutTransitionInfo.Buffer pTransitions) {
        return nvkTransitionImageLayoutEXT(device, pTransitions.remaining(), pTransitions.address());
    }

    // --- [ vkGetImageSubresourceLayout2EXT ] ---

    /** {@code void vkGetImageSubresourceLayout2EXT(VkDevice device, VkImage image, VkImageSubresource2 const * pSubresource, VkSubresourceLayout2 * pLayout)} */
    public static void nvkGetImageSubresourceLayout2EXT(VkDevice device, long image, long pSubresource, long pLayout) {
        var __functionAddress = device.capabilities().vkGetImageSubresourceLayout2EXT;
        $.GetImageSubresourceLayout2EXT(__functionAddress, device.address(), image, pSubresource, pLayout);
    }

    /** {@code void vkGetImageSubresourceLayout2EXT(VkDevice device, VkImage image, VkImageSubresource2 const * pSubresource, VkSubresourceLayout2 * pLayout)} */
    public static void vkGetImageSubresourceLayout2EXT(VkDevice device, @NativeType("VkImage") long image, @NativeType("VkImageSubresource2 const *") VkImageSubresource2 pSubresource, @NativeType("VkSubresourceLayout2 *") VkSubresourceLayout2 pLayout) {
        nvkGetImageSubresourceLayout2EXT(device, image, pSubresource.address(), pLayout.address());
    }

}