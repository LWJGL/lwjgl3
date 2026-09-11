/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class AMDBufferMarker {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdWriteBufferMarkerAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int pipelineStage, long dstBuffer, long dstOffset, @FFMUnsigned int marker);
        void CmdWriteBufferMarker2AMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long stage, long dstBuffer, long dstOffset, @FFMUnsigned int marker);
    }

    public static final int VK_AMD_BUFFER_MARKER_SPEC_VERSION = 1;

    public static final String VK_AMD_BUFFER_MARKER_EXTENSION_NAME = "VK_AMD_buffer_marker";

    protected AMDBufferMarker() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdWriteBufferMarkerAMD ] ---

    /** {@code void vkCmdWriteBufferMarkerAMD(VkCommandBuffer commandBuffer, VkPipelineStageFlagBits pipelineStage, VkBuffer dstBuffer, VkDeviceSize dstOffset, uint32_t marker)} */
    public static void vkCmdWriteBufferMarkerAMD(VkCommandBuffer commandBuffer, @NativeType("VkPipelineStageFlagBits") int pipelineStage, @NativeType("VkBuffer") long dstBuffer, @NativeType("VkDeviceSize") long dstOffset, @NativeType("uint32_t") int marker) {
        var __functionAddress = commandBuffer.capabilities().vkCmdWriteBufferMarkerAMD;
        $.CmdWriteBufferMarkerAMD(__functionAddress, commandBuffer.address(), pipelineStage, dstBuffer, dstOffset, marker);
    }

    // --- [ vkCmdWriteBufferMarker2AMD ] ---

    /** {@code void vkCmdWriteBufferMarker2AMD(VkCommandBuffer commandBuffer, VkPipelineStageFlags2 stage, VkBuffer dstBuffer, VkDeviceSize dstOffset, uint32_t marker)} */
    public static void vkCmdWriteBufferMarker2AMD(VkCommandBuffer commandBuffer, @NativeType("VkPipelineStageFlags2") long stage, @NativeType("VkBuffer") long dstBuffer, @NativeType("VkDeviceSize") long dstOffset, @NativeType("uint32_t") int marker) {
        var __functionAddress = commandBuffer.capabilities().vkCmdWriteBufferMarker2AMD;
        $.CmdWriteBufferMarker2AMD(__functionAddress, commandBuffer.address(), stage, dstBuffer, dstOffset, marker);
    }

}