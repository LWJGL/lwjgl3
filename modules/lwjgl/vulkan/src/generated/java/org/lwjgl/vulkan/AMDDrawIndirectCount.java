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

public class AMDDrawIndirectCount {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdDrawIndirectCountAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long buffer, long offset, long countBuffer, long countBufferOffset, @FFMUnsigned int maxDrawCount, @FFMUnsigned int stride);
        void CmdDrawIndexedIndirectCountAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long buffer, long offset, long countBuffer, long countBufferOffset, @FFMUnsigned int maxDrawCount, @FFMUnsigned int stride);
    }

    public static final int VK_AMD_DRAW_INDIRECT_COUNT_SPEC_VERSION = 2;

    public static final String VK_AMD_DRAW_INDIRECT_COUNT_EXTENSION_NAME = "VK_AMD_draw_indirect_count";

    protected AMDDrawIndirectCount() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdDrawIndirectCountAMD ] ---

    /** {@code void vkCmdDrawIndirectCountAMD(VkCommandBuffer commandBuffer, VkBuffer buffer, VkDeviceSize offset, VkBuffer countBuffer, VkDeviceSize countBufferOffset, uint32_t maxDrawCount, uint32_t stride)} */
    public static void vkCmdDrawIndirectCountAMD(VkCommandBuffer commandBuffer, @NativeType("VkBuffer") long buffer, @NativeType("VkDeviceSize") long offset, @NativeType("VkBuffer") long countBuffer, @NativeType("VkDeviceSize") long countBufferOffset, @NativeType("uint32_t") int maxDrawCount, @NativeType("uint32_t") int stride) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDrawIndirectCountAMD;
        $.CmdDrawIndirectCountAMD(__functionAddress, commandBuffer.address(), buffer, offset, countBuffer, countBufferOffset, maxDrawCount, stride);
    }

    // --- [ vkCmdDrawIndexedIndirectCountAMD ] ---

    /** {@code void vkCmdDrawIndexedIndirectCountAMD(VkCommandBuffer commandBuffer, VkBuffer buffer, VkDeviceSize offset, VkBuffer countBuffer, VkDeviceSize countBufferOffset, uint32_t maxDrawCount, uint32_t stride)} */
    public static void vkCmdDrawIndexedIndirectCountAMD(VkCommandBuffer commandBuffer, @NativeType("VkBuffer") long buffer, @NativeType("VkDeviceSize") long offset, @NativeType("VkBuffer") long countBuffer, @NativeType("VkDeviceSize") long countBufferOffset, @NativeType("uint32_t") int maxDrawCount, @NativeType("uint32_t") int stride) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDrawIndexedIndirectCountAMD;
        $.CmdDrawIndexedIndirectCountAMD(__functionAddress, commandBuffer.address(), buffer, offset, countBuffer, countBufferOffset, maxDrawCount, stride);
    }

}