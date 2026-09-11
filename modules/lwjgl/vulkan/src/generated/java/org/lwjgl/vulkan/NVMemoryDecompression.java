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

public class NVMemoryDecompression {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdDecompressMemoryNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int decompressRegionCount, @FFMPointer long pDecompressMemoryRegions);
        void CmdDecompressMemoryIndirectCountNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long indirectCommandsAddress, long indirectCommandsCountAddress, @FFMUnsigned int stride);
    }

    public static final int VK_NV_MEMORY_DECOMPRESSION_SPEC_VERSION = 1;

    public static final String VK_NV_MEMORY_DECOMPRESSION_EXTENSION_NAME = "VK_NV_memory_decompression";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MEMORY_DECOMPRESSION_FEATURES_NV   = 1000427000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MEMORY_DECOMPRESSION_PROPERTIES_NV = 1000427001;

    public static final long VK_MEMORY_DECOMPRESSION_METHOD_GDEFLATE_1_0_BIT_NV = 0x1L;

    protected NVMemoryDecompression() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdDecompressMemoryNV ] ---

    /** {@code void vkCmdDecompressMemoryNV(VkCommandBuffer commandBuffer, uint32_t decompressRegionCount, VkDecompressMemoryRegionNV const * pDecompressMemoryRegions)} */
    public static void nvkCmdDecompressMemoryNV(VkCommandBuffer commandBuffer, int decompressRegionCount, long pDecompressMemoryRegions) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDecompressMemoryNV;
        $.CmdDecompressMemoryNV(__functionAddress, commandBuffer.address(), decompressRegionCount, pDecompressMemoryRegions);
    }

    /** {@code void vkCmdDecompressMemoryNV(VkCommandBuffer commandBuffer, uint32_t decompressRegionCount, VkDecompressMemoryRegionNV const * pDecompressMemoryRegions)} */
    public static void vkCmdDecompressMemoryNV(VkCommandBuffer commandBuffer, @NativeType("VkDecompressMemoryRegionNV const *") VkDecompressMemoryRegionNV.Buffer pDecompressMemoryRegions) {
        nvkCmdDecompressMemoryNV(commandBuffer, pDecompressMemoryRegions.remaining(), pDecompressMemoryRegions.address());
    }

    // --- [ vkCmdDecompressMemoryIndirectCountNV ] ---

    /** {@code void vkCmdDecompressMemoryIndirectCountNV(VkCommandBuffer commandBuffer, VkDeviceAddress indirectCommandsAddress, VkDeviceAddress indirectCommandsCountAddress, uint32_t stride)} */
    public static void vkCmdDecompressMemoryIndirectCountNV(VkCommandBuffer commandBuffer, @NativeType("VkDeviceAddress") long indirectCommandsAddress, @NativeType("VkDeviceAddress") long indirectCommandsCountAddress, @NativeType("uint32_t") int stride) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDecompressMemoryIndirectCountNV;
        $.CmdDecompressMemoryIndirectCountNV(__functionAddress, commandBuffer.address(), indirectCommandsAddress, indirectCommandsCountAddress, stride);
    }

}