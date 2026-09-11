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

public class EXTDebugUtils {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int SetDebugUtilsObjectNameEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pNameInfo);
        int SetDebugUtilsObjectTagEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pTagInfo);
        void QueueBeginDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pLabelInfo);
        void QueueEndDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long queue);
        void QueueInsertDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pLabelInfo);
        void CmdBeginDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pLabelInfo);
        void CmdEndDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer);
        void CmdInsertDebugUtilsLabelEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pLabelInfo);
        int CreateDebugUtilsMessengerEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pMessenger);
        void DestroyDebugUtilsMessengerEXT(MemorySegment __functionAddress, @FFMPointer long instance, long messenger, @FFMNullable @FFMPointer long pAllocator);
        void SubmitDebugUtilsMessageEXT(MemorySegment __functionAddress, @FFMPointer long instance, @FFMUnsigned int messageSeverity, @FFMUnsigned int messageTypes, @FFMPointer long pCallbackData);
    }

    public static final int VK_EXT_DEBUG_UTILS_SPEC_VERSION = 2;

    public static final String VK_EXT_DEBUG_UTILS_EXTENSION_NAME = "VK_EXT_debug_utils";

    public static final int
        VK_STRUCTURE_TYPE_DEBUG_UTILS_OBJECT_NAME_INFO_EXT        = 1000128000,
        VK_STRUCTURE_TYPE_DEBUG_UTILS_OBJECT_TAG_INFO_EXT         = 1000128001,
        VK_STRUCTURE_TYPE_DEBUG_UTILS_LABEL_EXT                   = 1000128002,
        VK_STRUCTURE_TYPE_DEBUG_UTILS_MESSENGER_CALLBACK_DATA_EXT = 1000128003,
        VK_STRUCTURE_TYPE_DEBUG_UTILS_MESSENGER_CREATE_INFO_EXT   = 1000128004;

    public static final int VK_OBJECT_TYPE_DEBUG_UTILS_MESSENGER_EXT = 1000128000;

    public static final int
        VK_DEBUG_UTILS_MESSAGE_SEVERITY_VERBOSE_BIT_EXT = 0x1,
        VK_DEBUG_UTILS_MESSAGE_SEVERITY_INFO_BIT_EXT    = 0x10,
        VK_DEBUG_UTILS_MESSAGE_SEVERITY_WARNING_BIT_EXT = 0x100,
        VK_DEBUG_UTILS_MESSAGE_SEVERITY_ERROR_BIT_EXT   = 0x1000;

    public static final int
        VK_DEBUG_UTILS_MESSAGE_TYPE_GENERAL_BIT_EXT     = 0x1,
        VK_DEBUG_UTILS_MESSAGE_TYPE_VALIDATION_BIT_EXT  = 0x2,
        VK_DEBUG_UTILS_MESSAGE_TYPE_PERFORMANCE_BIT_EXT = 0x4;

    protected EXTDebugUtils() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkSetDebugUtilsObjectNameEXT ] ---

    /** {@code VkResult vkSetDebugUtilsObjectNameEXT(VkDevice device, VkDebugUtilsObjectNameInfoEXT const * pNameInfo)} */
    public static int nvkSetDebugUtilsObjectNameEXT(VkDevice device, long pNameInfo) {
        var __functionAddress = device.capabilitiesInstance().vkSetDebugUtilsObjectNameEXT;
        return $.SetDebugUtilsObjectNameEXT(__functionAddress, device.address(), pNameInfo);
    }

    /** {@code VkResult vkSetDebugUtilsObjectNameEXT(VkDevice device, VkDebugUtilsObjectNameInfoEXT const * pNameInfo)} */
    public static @NativeType("VkResult") int vkSetDebugUtilsObjectNameEXT(VkDevice device, @NativeType("VkDebugUtilsObjectNameInfoEXT const *") VkDebugUtilsObjectNameInfoEXT pNameInfo) {
        return nvkSetDebugUtilsObjectNameEXT(device, pNameInfo.address());
    }

    // --- [ vkSetDebugUtilsObjectTagEXT ] ---

    /** {@code VkResult vkSetDebugUtilsObjectTagEXT(VkDevice device, VkDebugUtilsObjectTagInfoEXT const * pTagInfo)} */
    public static int nvkSetDebugUtilsObjectTagEXT(VkDevice device, long pTagInfo) {
        var __functionAddress = device.capabilitiesInstance().vkSetDebugUtilsObjectTagEXT;
        if (CHECKS) {
            VkDebugUtilsObjectTagInfoEXT.validate(pTagInfo);
        }
        return $.SetDebugUtilsObjectTagEXT(__functionAddress, device.address(), pTagInfo);
    }

    /** {@code VkResult vkSetDebugUtilsObjectTagEXT(VkDevice device, VkDebugUtilsObjectTagInfoEXT const * pTagInfo)} */
    public static @NativeType("VkResult") int vkSetDebugUtilsObjectTagEXT(VkDevice device, @NativeType("VkDebugUtilsObjectTagInfoEXT const *") VkDebugUtilsObjectTagInfoEXT pTagInfo) {
        return nvkSetDebugUtilsObjectTagEXT(device, pTagInfo.address());
    }

    // --- [ vkQueueBeginDebugUtilsLabelEXT ] ---

    /** {@code void vkQueueBeginDebugUtilsLabelEXT(VkQueue queue, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void nvkQueueBeginDebugUtilsLabelEXT(VkQueue queue, long pLabelInfo) {
        var __functionAddress = queue.capabilitiesInstance().vkQueueBeginDebugUtilsLabelEXT;
        if (CHECKS) {
            VkDebugUtilsLabelEXT.validate(pLabelInfo);
        }
        $.QueueBeginDebugUtilsLabelEXT(__functionAddress, queue.address(), pLabelInfo);
    }

    /** {@code void vkQueueBeginDebugUtilsLabelEXT(VkQueue queue, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void vkQueueBeginDebugUtilsLabelEXT(VkQueue queue, @NativeType("VkDebugUtilsLabelEXT const *") VkDebugUtilsLabelEXT pLabelInfo) {
        nvkQueueBeginDebugUtilsLabelEXT(queue, pLabelInfo.address());
    }

    // --- [ vkQueueEndDebugUtilsLabelEXT ] ---

    /** {@code void vkQueueEndDebugUtilsLabelEXT(VkQueue queue)} */
    public static void vkQueueEndDebugUtilsLabelEXT(VkQueue queue) {
        var __functionAddress = queue.capabilitiesInstance().vkQueueEndDebugUtilsLabelEXT;
        $.QueueEndDebugUtilsLabelEXT(__functionAddress, queue.address());
    }

    // --- [ vkQueueInsertDebugUtilsLabelEXT ] ---

    /** {@code void vkQueueInsertDebugUtilsLabelEXT(VkQueue queue, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void nvkQueueInsertDebugUtilsLabelEXT(VkQueue queue, long pLabelInfo) {
        var __functionAddress = queue.capabilitiesInstance().vkQueueInsertDebugUtilsLabelEXT;
        if (CHECKS) {
            VkDebugUtilsLabelEXT.validate(pLabelInfo);
        }
        $.QueueInsertDebugUtilsLabelEXT(__functionAddress, queue.address(), pLabelInfo);
    }

    /** {@code void vkQueueInsertDebugUtilsLabelEXT(VkQueue queue, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void vkQueueInsertDebugUtilsLabelEXT(VkQueue queue, @NativeType("VkDebugUtilsLabelEXT const *") VkDebugUtilsLabelEXT pLabelInfo) {
        nvkQueueInsertDebugUtilsLabelEXT(queue, pLabelInfo.address());
    }

    // --- [ vkCmdBeginDebugUtilsLabelEXT ] ---

    /** {@code void vkCmdBeginDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void nvkCmdBeginDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, long pLabelInfo) {
        var __functionAddress = commandBuffer.capabilitiesInstance().vkCmdBeginDebugUtilsLabelEXT;
        if (CHECKS) {
            VkDebugUtilsLabelEXT.validate(pLabelInfo);
        }
        $.CmdBeginDebugUtilsLabelEXT(__functionAddress, commandBuffer.address(), pLabelInfo);
    }

    /** {@code void vkCmdBeginDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void vkCmdBeginDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, @NativeType("VkDebugUtilsLabelEXT const *") VkDebugUtilsLabelEXT pLabelInfo) {
        nvkCmdBeginDebugUtilsLabelEXT(commandBuffer, pLabelInfo.address());
    }

    // --- [ vkCmdEndDebugUtilsLabelEXT ] ---

    /** {@code void vkCmdEndDebugUtilsLabelEXT(VkCommandBuffer commandBuffer)} */
    public static void vkCmdEndDebugUtilsLabelEXT(VkCommandBuffer commandBuffer) {
        var __functionAddress = commandBuffer.capabilitiesInstance().vkCmdEndDebugUtilsLabelEXT;
        $.CmdEndDebugUtilsLabelEXT(__functionAddress, commandBuffer.address());
    }

    // --- [ vkCmdInsertDebugUtilsLabelEXT ] ---

    /** {@code void vkCmdInsertDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void nvkCmdInsertDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, long pLabelInfo) {
        var __functionAddress = commandBuffer.capabilitiesInstance().vkCmdInsertDebugUtilsLabelEXT;
        if (CHECKS) {
            VkDebugUtilsLabelEXT.validate(pLabelInfo);
        }
        $.CmdInsertDebugUtilsLabelEXT(__functionAddress, commandBuffer.address(), pLabelInfo);
    }

    /** {@code void vkCmdInsertDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, VkDebugUtilsLabelEXT const * pLabelInfo)} */
    public static void vkCmdInsertDebugUtilsLabelEXT(VkCommandBuffer commandBuffer, @NativeType("VkDebugUtilsLabelEXT const *") VkDebugUtilsLabelEXT pLabelInfo) {
        nvkCmdInsertDebugUtilsLabelEXT(commandBuffer, pLabelInfo.address());
    }

    // --- [ vkCreateDebugUtilsMessengerEXT ] ---

    /** {@code VkResult vkCreateDebugUtilsMessengerEXT(VkInstance instance, VkDebugUtilsMessengerCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkDebugUtilsMessengerEXT * pMessenger)} */
    public static int nvkCreateDebugUtilsMessengerEXT(VkInstance instance, long pCreateInfo, long pAllocator, long pMessenger) {
        var __functionAddress = instance.capabilities().vkCreateDebugUtilsMessengerEXT;
        if (CHECKS) {
            VkDebugUtilsMessengerCreateInfoEXT.validate(pCreateInfo);
        }
        return $.CreateDebugUtilsMessengerEXT(__functionAddress, instance.address(), pCreateInfo, pAllocator, pMessenger);
    }

    /** {@code VkResult vkCreateDebugUtilsMessengerEXT(VkInstance instance, VkDebugUtilsMessengerCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkDebugUtilsMessengerEXT * pMessenger)} */
    public static @NativeType("VkResult") int vkCreateDebugUtilsMessengerEXT(VkInstance instance, @NativeType("VkDebugUtilsMessengerCreateInfoEXT const *") VkDebugUtilsMessengerCreateInfoEXT pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkDebugUtilsMessengerEXT *") LongBuffer pMessenger) {
        if (CHECKS) {
            check(pMessenger, 1);
        }
        return nvkCreateDebugUtilsMessengerEXT(instance, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pMessenger));
    }

    // --- [ vkDestroyDebugUtilsMessengerEXT ] ---

    /** {@code void vkDestroyDebugUtilsMessengerEXT(VkInstance instance, VkDebugUtilsMessengerEXT messenger, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyDebugUtilsMessengerEXT(VkInstance instance, long messenger, long pAllocator) {
        var __functionAddress = instance.capabilities().vkDestroyDebugUtilsMessengerEXT;
        $.DestroyDebugUtilsMessengerEXT(__functionAddress, instance.address(), messenger, pAllocator);
    }

    /** {@code void vkDestroyDebugUtilsMessengerEXT(VkInstance instance, VkDebugUtilsMessengerEXT messenger, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyDebugUtilsMessengerEXT(VkInstance instance, @NativeType("VkDebugUtilsMessengerEXT") long messenger, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyDebugUtilsMessengerEXT(instance, messenger, memAddressSafe(pAllocator));
    }

    // --- [ vkSubmitDebugUtilsMessageEXT ] ---

    /** {@code void vkSubmitDebugUtilsMessageEXT(VkInstance instance, VkDebugUtilsMessageSeverityFlagBitsEXT messageSeverity, VkDebugUtilsMessageTypeFlagsEXT messageTypes, VkDebugUtilsMessengerCallbackDataEXT const * pCallbackData)} */
    public static void nvkSubmitDebugUtilsMessageEXT(VkInstance instance, int messageSeverity, int messageTypes, long pCallbackData) {
        var __functionAddress = instance.capabilities().vkSubmitDebugUtilsMessageEXT;
        if (CHECKS) {
            VkDebugUtilsMessengerCallbackDataEXT.validate(pCallbackData);
        }
        $.SubmitDebugUtilsMessageEXT(__functionAddress, instance.address(), messageSeverity, messageTypes, pCallbackData);
    }

    /** {@code void vkSubmitDebugUtilsMessageEXT(VkInstance instance, VkDebugUtilsMessageSeverityFlagBitsEXT messageSeverity, VkDebugUtilsMessageTypeFlagsEXT messageTypes, VkDebugUtilsMessengerCallbackDataEXT const * pCallbackData)} */
    public static void vkSubmitDebugUtilsMessageEXT(VkInstance instance, @NativeType("VkDebugUtilsMessageSeverityFlagBitsEXT") int messageSeverity, @NativeType("VkDebugUtilsMessageTypeFlagsEXT") int messageTypes, @NativeType("VkDebugUtilsMessengerCallbackDataEXT const *") VkDebugUtilsMessengerCallbackDataEXT pCallbackData) {
        nvkSubmitDebugUtilsMessageEXT(instance, messageSeverity, messageTypes, pCallbackData.address());
    }

}