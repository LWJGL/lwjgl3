/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NVInternalHandle {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void GetPhysicalDeviceInternalHandleNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pHandle);
        void GetDeviceInternalHandleNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pHandle);
        void GetQueueInternalHandleNV(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pHandle);
        void GetCommandBufferInternalHandleNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pHandle);
    }

    public static final int VK_NV_INTERNAL_HANDLE_SPEC_VERSION = 1;

    public static final String VK_NV_INTERNAL_HANDLE_EXTENSION_NAME = "VK_NV_internal_handle";

    protected NVInternalHandle() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceInternalHandleNV ] ---

    /** {@code void vkGetPhysicalDeviceInternalHandleNV(VkPhysicalDevice physicalDevice, VkInternalHandleNV * pHandle)} */
    public static void nvkGetPhysicalDeviceInternalHandleNV(VkPhysicalDevice physicalDevice, long pHandle) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceInternalHandleNV;
        $.GetPhysicalDeviceInternalHandleNV(__functionAddress, physicalDevice.address(), pHandle);
    }

    /** {@code void vkGetPhysicalDeviceInternalHandleNV(VkPhysicalDevice physicalDevice, VkInternalHandleNV * pHandle)} */
    public static void vkGetPhysicalDeviceInternalHandleNV(VkPhysicalDevice physicalDevice, @NativeType("VkInternalHandleNV *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        nvkGetPhysicalDeviceInternalHandleNV(physicalDevice, memAddress(pHandle));
    }

    // --- [ vkGetDeviceInternalHandleNV ] ---

    /** {@code void vkGetDeviceInternalHandleNV(VkDevice device, VkInternalHandleNV * pHandle)} */
    public static void nvkGetDeviceInternalHandleNV(VkDevice device, long pHandle) {
        var __functionAddress = device.capabilities().vkGetDeviceInternalHandleNV;
        $.GetDeviceInternalHandleNV(__functionAddress, device.address(), pHandle);
    }

    /** {@code void vkGetDeviceInternalHandleNV(VkDevice device, VkInternalHandleNV * pHandle)} */
    public static void vkGetDeviceInternalHandleNV(VkDevice device, @NativeType("VkInternalHandleNV *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        nvkGetDeviceInternalHandleNV(device, memAddress(pHandle));
    }

    // --- [ vkGetQueueInternalHandleNV ] ---

    /** {@code void vkGetQueueInternalHandleNV(VkQueue queue, VkInternalHandleNV * pHandle)} */
    public static void nvkGetQueueInternalHandleNV(VkQueue queue, long pHandle) {
        var __functionAddress = queue.capabilities().vkGetQueueInternalHandleNV;
        $.GetQueueInternalHandleNV(__functionAddress, queue.address(), pHandle);
    }

    /** {@code void vkGetQueueInternalHandleNV(VkQueue queue, VkInternalHandleNV * pHandle)} */
    public static void vkGetQueueInternalHandleNV(VkQueue queue, @NativeType("VkInternalHandleNV *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        nvkGetQueueInternalHandleNV(queue, memAddress(pHandle));
    }

    // --- [ vkGetCommandBufferInternalHandleNV ] ---

    /** {@code void vkGetCommandBufferInternalHandleNV(VkCommandBuffer commandBuffer, VkInternalHandleNV * pHandle)} */
    public static void nvkGetCommandBufferInternalHandleNV(VkCommandBuffer commandBuffer, long pHandle) {
        var __functionAddress = commandBuffer.capabilities().vkGetCommandBufferInternalHandleNV;
        $.GetCommandBufferInternalHandleNV(__functionAddress, commandBuffer.address(), pHandle);
    }

    /** {@code void vkGetCommandBufferInternalHandleNV(VkCommandBuffer commandBuffer, VkInternalHandleNV * pHandle)} */
    public static void vkGetCommandBufferInternalHandleNV(VkCommandBuffer commandBuffer, @NativeType("VkInternalHandleNV *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        nvkGetCommandBufferInternalHandleNV(commandBuffer, memAddress(pHandle));
    }

}