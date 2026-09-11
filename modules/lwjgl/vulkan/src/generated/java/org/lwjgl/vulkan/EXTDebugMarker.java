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

public class EXTDebugMarker {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int DebugMarkerSetObjectTagEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pTagInfo);
        int DebugMarkerSetObjectNameEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pNameInfo);
        void CmdDebugMarkerBeginEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pMarkerInfo);
        void CmdDebugMarkerEndEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer);
        void CmdDebugMarkerInsertEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pMarkerInfo);
    }

    public static final int VK_EXT_DEBUG_MARKER_SPEC_VERSION = 4;

    public static final String VK_EXT_DEBUG_MARKER_EXTENSION_NAME = "VK_EXT_debug_marker";

    public static final int
        VK_STRUCTURE_TYPE_DEBUG_MARKER_OBJECT_NAME_INFO_EXT = 1000022000,
        VK_STRUCTURE_TYPE_DEBUG_MARKER_OBJECT_TAG_INFO_EXT  = 1000022001,
        VK_STRUCTURE_TYPE_DEBUG_MARKER_MARKER_INFO_EXT      = 1000022002;

    public static final int
        VK_DEBUG_REPORT_OBJECT_TYPE_UNKNOWN_EXT                   = 0,
        VK_DEBUG_REPORT_OBJECT_TYPE_INSTANCE_EXT                  = 1,
        VK_DEBUG_REPORT_OBJECT_TYPE_PHYSICAL_DEVICE_EXT           = 2,
        VK_DEBUG_REPORT_OBJECT_TYPE_DEVICE_EXT                    = 3,
        VK_DEBUG_REPORT_OBJECT_TYPE_QUEUE_EXT                     = 4,
        VK_DEBUG_REPORT_OBJECT_TYPE_SEMAPHORE_EXT                 = 5,
        VK_DEBUG_REPORT_OBJECT_TYPE_COMMAND_BUFFER_EXT            = 6,
        VK_DEBUG_REPORT_OBJECT_TYPE_FENCE_EXT                     = 7,
        VK_DEBUG_REPORT_OBJECT_TYPE_DEVICE_MEMORY_EXT             = 8,
        VK_DEBUG_REPORT_OBJECT_TYPE_BUFFER_EXT                    = 9,
        VK_DEBUG_REPORT_OBJECT_TYPE_IMAGE_EXT                     = 10,
        VK_DEBUG_REPORT_OBJECT_TYPE_EVENT_EXT                     = 11,
        VK_DEBUG_REPORT_OBJECT_TYPE_QUERY_POOL_EXT                = 12,
        VK_DEBUG_REPORT_OBJECT_TYPE_BUFFER_VIEW_EXT               = 13,
        VK_DEBUG_REPORT_OBJECT_TYPE_IMAGE_VIEW_EXT                = 14,
        VK_DEBUG_REPORT_OBJECT_TYPE_SHADER_MODULE_EXT             = 15,
        VK_DEBUG_REPORT_OBJECT_TYPE_PIPELINE_CACHE_EXT            = 16,
        VK_DEBUG_REPORT_OBJECT_TYPE_PIPELINE_LAYOUT_EXT           = 17,
        VK_DEBUG_REPORT_OBJECT_TYPE_RENDER_PASS_EXT               = 18,
        VK_DEBUG_REPORT_OBJECT_TYPE_PIPELINE_EXT                  = 19,
        VK_DEBUG_REPORT_OBJECT_TYPE_DESCRIPTOR_SET_LAYOUT_EXT     = 20,
        VK_DEBUG_REPORT_OBJECT_TYPE_SAMPLER_EXT                   = 21,
        VK_DEBUG_REPORT_OBJECT_TYPE_DESCRIPTOR_POOL_EXT           = 22,
        VK_DEBUG_REPORT_OBJECT_TYPE_DESCRIPTOR_SET_EXT            = 23,
        VK_DEBUG_REPORT_OBJECT_TYPE_FRAMEBUFFER_EXT               = 24,
        VK_DEBUG_REPORT_OBJECT_TYPE_COMMAND_POOL_EXT              = 25,
        VK_DEBUG_REPORT_OBJECT_TYPE_SURFACE_KHR_EXT               = 26,
        VK_DEBUG_REPORT_OBJECT_TYPE_SWAPCHAIN_KHR_EXT             = 27,
        VK_DEBUG_REPORT_OBJECT_TYPE_DEBUG_REPORT_CALLBACK_EXT_EXT = 28,
        VK_DEBUG_REPORT_OBJECT_TYPE_DEBUG_REPORT_EXT              = 28,
        VK_DEBUG_REPORT_OBJECT_TYPE_DISPLAY_KHR_EXT               = 29,
        VK_DEBUG_REPORT_OBJECT_TYPE_DISPLAY_MODE_KHR_EXT          = 30,
        VK_DEBUG_REPORT_OBJECT_TYPE_VALIDATION_CACHE_EXT_EXT      = 33,
        VK_DEBUG_REPORT_OBJECT_TYPE_VALIDATION_CACHE_EXT          = 33;

    protected EXTDebugMarker() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkDebugMarkerSetObjectTagEXT ] ---

    /** {@code VkResult vkDebugMarkerSetObjectTagEXT(VkDevice device, VkDebugMarkerObjectTagInfoEXT const * pTagInfo)} */
    public static int nvkDebugMarkerSetObjectTagEXT(VkDevice device, long pTagInfo) {
        var __functionAddress = device.capabilities().vkDebugMarkerSetObjectTagEXT;
        if (CHECKS) {
            VkDebugMarkerObjectTagInfoEXT.validate(pTagInfo);
        }
        return $.DebugMarkerSetObjectTagEXT(__functionAddress, device.address(), pTagInfo);
    }

    /** {@code VkResult vkDebugMarkerSetObjectTagEXT(VkDevice device, VkDebugMarkerObjectTagInfoEXT const * pTagInfo)} */
    public static @NativeType("VkResult") int vkDebugMarkerSetObjectTagEXT(VkDevice device, @NativeType("VkDebugMarkerObjectTagInfoEXT const *") VkDebugMarkerObjectTagInfoEXT pTagInfo) {
        return nvkDebugMarkerSetObjectTagEXT(device, pTagInfo.address());
    }

    // --- [ vkDebugMarkerSetObjectNameEXT ] ---

    /** {@code VkResult vkDebugMarkerSetObjectNameEXT(VkDevice device, VkDebugMarkerObjectNameInfoEXT const * pNameInfo)} */
    public static int nvkDebugMarkerSetObjectNameEXT(VkDevice device, long pNameInfo) {
        var __functionAddress = device.capabilities().vkDebugMarkerSetObjectNameEXT;
        if (CHECKS) {
            VkDebugMarkerObjectNameInfoEXT.validate(pNameInfo);
        }
        return $.DebugMarkerSetObjectNameEXT(__functionAddress, device.address(), pNameInfo);
    }

    /** {@code VkResult vkDebugMarkerSetObjectNameEXT(VkDevice device, VkDebugMarkerObjectNameInfoEXT const * pNameInfo)} */
    public static @NativeType("VkResult") int vkDebugMarkerSetObjectNameEXT(VkDevice device, @NativeType("VkDebugMarkerObjectNameInfoEXT const *") VkDebugMarkerObjectNameInfoEXT pNameInfo) {
        return nvkDebugMarkerSetObjectNameEXT(device, pNameInfo.address());
    }

    // --- [ vkCmdDebugMarkerBeginEXT ] ---

    /** {@code void vkCmdDebugMarkerBeginEXT(VkCommandBuffer commandBuffer, VkDebugMarkerMarkerInfoEXT const * pMarkerInfo)} */
    public static void nvkCmdDebugMarkerBeginEXT(VkCommandBuffer commandBuffer, long pMarkerInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDebugMarkerBeginEXT;
        if (CHECKS) {
            VkDebugMarkerMarkerInfoEXT.validate(pMarkerInfo);
        }
        $.CmdDebugMarkerBeginEXT(__functionAddress, commandBuffer.address(), pMarkerInfo);
    }

    /** {@code void vkCmdDebugMarkerBeginEXT(VkCommandBuffer commandBuffer, VkDebugMarkerMarkerInfoEXT const * pMarkerInfo)} */
    public static void vkCmdDebugMarkerBeginEXT(VkCommandBuffer commandBuffer, @NativeType("VkDebugMarkerMarkerInfoEXT const *") VkDebugMarkerMarkerInfoEXT pMarkerInfo) {
        nvkCmdDebugMarkerBeginEXT(commandBuffer, pMarkerInfo.address());
    }

    // --- [ vkCmdDebugMarkerEndEXT ] ---

    /** {@code void vkCmdDebugMarkerEndEXT(VkCommandBuffer commandBuffer)} */
    public static void vkCmdDebugMarkerEndEXT(VkCommandBuffer commandBuffer) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDebugMarkerEndEXT;
        $.CmdDebugMarkerEndEXT(__functionAddress, commandBuffer.address());
    }

    // --- [ vkCmdDebugMarkerInsertEXT ] ---

    /** {@code void vkCmdDebugMarkerInsertEXT(VkCommandBuffer commandBuffer, VkDebugMarkerMarkerInfoEXT const * pMarkerInfo)} */
    public static void nvkCmdDebugMarkerInsertEXT(VkCommandBuffer commandBuffer, long pMarkerInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDebugMarkerInsertEXT;
        if (CHECKS) {
            VkDebugMarkerMarkerInfoEXT.validate(pMarkerInfo);
        }
        $.CmdDebugMarkerInsertEXT(__functionAddress, commandBuffer.address(), pMarkerInfo);
    }

    /** {@code void vkCmdDebugMarkerInsertEXT(VkCommandBuffer commandBuffer, VkDebugMarkerMarkerInfoEXT const * pMarkerInfo)} */
    public static void vkCmdDebugMarkerInsertEXT(VkCommandBuffer commandBuffer, @NativeType("VkDebugMarkerMarkerInfoEXT const *") VkDebugMarkerMarkerInfoEXT pMarkerInfo) {
        nvkCmdDebugMarkerInsertEXT(commandBuffer, pMarkerInfo.address());
    }

}