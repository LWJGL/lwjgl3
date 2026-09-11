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
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class AMDXShaderEnqueue {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateExecutionGraphPipelinesAMDX(MemorySegment __functionAddress, @FFMPointer long device, long pipelineCache, @FFMUnsigned int createInfoCount, @FFMPointer long pCreateInfos, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pPipelines);
        int GetExecutionGraphPipelineScratchSizeAMDX(MemorySegment __functionAddress, @FFMPointer long device, long executionGraph, @FFMPointer long pSizeInfo);
        int GetExecutionGraphPipelineNodeIndexAMDX(MemorySegment __functionAddress, @FFMPointer long device, long executionGraph, @FFMPointer long pNodeInfo, @FFMPointer long pNodeIndex);
        void CmdInitializeGraphScratchMemoryAMDX(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long executionGraph, long scratch, long scratchSize);
        void CmdDispatchGraphAMDX(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long scratch, long scratchSize, @FFMPointer long pCountInfo);
        void CmdDispatchGraphIndirectAMDX(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long scratch, long scratchSize, @FFMPointer long pCountInfo);
        void CmdDispatchGraphIndirectCountAMDX(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long scratch, long scratchSize, long countInfo);
    }

    public static final int VK_AMDX_SHADER_ENQUEUE_SPEC_VERSION = 2;

    public static final String VK_AMDX_SHADER_ENQUEUE_EXTENSION_NAME = "VK_AMDX_shader_enqueue";

    public static final int VK_SHADER_INDEX_UNUSED_AMDX = (~0);

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_ENQUEUE_FEATURES_AMDX   = 1000134000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_ENQUEUE_PROPERTIES_AMDX = 1000134001,
        VK_STRUCTURE_TYPE_EXECUTION_GRAPH_PIPELINE_SCRATCH_SIZE_AMDX     = 1000134002,
        VK_STRUCTURE_TYPE_EXECUTION_GRAPH_PIPELINE_CREATE_INFO_AMDX      = 1000134003,
        VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_NODE_CREATE_INFO_AMDX    = 1000134004;

    public static final int VK_BUFFER_USAGE_EXECUTION_GRAPH_SCRATCH_BIT_AMDX = 0x2000000;

    public static final int VK_PIPELINE_BIND_POINT_EXECUTION_GRAPH_AMDX = 1000134000;

    public static final long VK_BUFFER_USAGE_2_EXECUTION_GRAPH_SCRATCH_BIT_AMDX = 0x2000000L;

    public static final long VK_PIPELINE_CREATE_2_EXECUTION_GRAPH_BIT_AMDX = 0x100000000L;

    protected AMDXShaderEnqueue() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateExecutionGraphPipelinesAMDX ] ---

    /** {@code VkResult vkCreateExecutionGraphPipelinesAMDX(VkDevice device, VkPipelineCache pipelineCache, uint32_t createInfoCount, VkExecutionGraphPipelineCreateInfoAMDX const * pCreateInfos, VkAllocationCallbacks const * pAllocator, VkPipeline * pPipelines)} */
    public static int nvkCreateExecutionGraphPipelinesAMDX(VkDevice device, long pipelineCache, int createInfoCount, long pCreateInfos, long pAllocator, long pPipelines) {
        var __functionAddress = device.capabilities().vkCreateExecutionGraphPipelinesAMDX;
        if (CHECKS) {
            Struct.validate(pCreateInfos, createInfoCount, VkExecutionGraphPipelineCreateInfoAMDX.SIZEOF, VkExecutionGraphPipelineCreateInfoAMDX::validate);
        }
        return $.CreateExecutionGraphPipelinesAMDX(__functionAddress, device.address(), pipelineCache, createInfoCount, pCreateInfos, pAllocator, pPipelines);
    }

    /** {@code VkResult vkCreateExecutionGraphPipelinesAMDX(VkDevice device, VkPipelineCache pipelineCache, uint32_t createInfoCount, VkExecutionGraphPipelineCreateInfoAMDX const * pCreateInfos, VkAllocationCallbacks const * pAllocator, VkPipeline * pPipelines)} */
    public static @NativeType("VkResult") int vkCreateExecutionGraphPipelinesAMDX(VkDevice device, @NativeType("VkPipelineCache") long pipelineCache, @NativeType("VkExecutionGraphPipelineCreateInfoAMDX const *") VkExecutionGraphPipelineCreateInfoAMDX.Buffer pCreateInfos, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkPipeline *") LongBuffer pPipelines) {
        if (CHECKS) {
            check(pPipelines, pCreateInfos.remaining());
        }
        return nvkCreateExecutionGraphPipelinesAMDX(device, pipelineCache, pCreateInfos.remaining(), pCreateInfos.address(), memAddressSafe(pAllocator), memAddress(pPipelines));
    }

    // --- [ vkGetExecutionGraphPipelineScratchSizeAMDX ] ---

    /** {@code VkResult vkGetExecutionGraphPipelineScratchSizeAMDX(VkDevice device, VkPipeline executionGraph, VkExecutionGraphPipelineScratchSizeAMDX * pSizeInfo)} */
    public static int nvkGetExecutionGraphPipelineScratchSizeAMDX(VkDevice device, long executionGraph, long pSizeInfo) {
        var __functionAddress = device.capabilities().vkGetExecutionGraphPipelineScratchSizeAMDX;
        return $.GetExecutionGraphPipelineScratchSizeAMDX(__functionAddress, device.address(), executionGraph, pSizeInfo);
    }

    /** {@code VkResult vkGetExecutionGraphPipelineScratchSizeAMDX(VkDevice device, VkPipeline executionGraph, VkExecutionGraphPipelineScratchSizeAMDX * pSizeInfo)} */
    public static @NativeType("VkResult") int vkGetExecutionGraphPipelineScratchSizeAMDX(VkDevice device, @NativeType("VkPipeline") long executionGraph, @NativeType("VkExecutionGraphPipelineScratchSizeAMDX *") VkExecutionGraphPipelineScratchSizeAMDX pSizeInfo) {
        return nvkGetExecutionGraphPipelineScratchSizeAMDX(device, executionGraph, pSizeInfo.address());
    }

    // --- [ vkGetExecutionGraphPipelineNodeIndexAMDX ] ---

    /** {@code VkResult vkGetExecutionGraphPipelineNodeIndexAMDX(VkDevice device, VkPipeline executionGraph, VkPipelineShaderStageNodeCreateInfoAMDX const * pNodeInfo, uint32_t * pNodeIndex)} */
    public static int nvkGetExecutionGraphPipelineNodeIndexAMDX(VkDevice device, long executionGraph, long pNodeInfo, long pNodeIndex) {
        var __functionAddress = device.capabilities().vkGetExecutionGraphPipelineNodeIndexAMDX;
        return $.GetExecutionGraphPipelineNodeIndexAMDX(__functionAddress, device.address(), executionGraph, pNodeInfo, pNodeIndex);
    }

    /** {@code VkResult vkGetExecutionGraphPipelineNodeIndexAMDX(VkDevice device, VkPipeline executionGraph, VkPipelineShaderStageNodeCreateInfoAMDX const * pNodeInfo, uint32_t * pNodeIndex)} */
    public static @NativeType("VkResult") int vkGetExecutionGraphPipelineNodeIndexAMDX(VkDevice device, @NativeType("VkPipeline") long executionGraph, @NativeType("VkPipelineShaderStageNodeCreateInfoAMDX const *") VkPipelineShaderStageNodeCreateInfoAMDX pNodeInfo, @NativeType("uint32_t *") IntBuffer pNodeIndex) {
        if (CHECKS) {
            check(pNodeIndex, 1);
        }
        return nvkGetExecutionGraphPipelineNodeIndexAMDX(device, executionGraph, pNodeInfo.address(), memAddress(pNodeIndex));
    }

    // --- [ vkCmdInitializeGraphScratchMemoryAMDX ] ---

    /** {@code void vkCmdInitializeGraphScratchMemoryAMDX(VkCommandBuffer commandBuffer, VkPipeline executionGraph, VkDeviceAddress scratch, VkDeviceSize scratchSize)} */
    public static void vkCmdInitializeGraphScratchMemoryAMDX(VkCommandBuffer commandBuffer, @NativeType("VkPipeline") long executionGraph, @NativeType("VkDeviceAddress") long scratch, @NativeType("VkDeviceSize") long scratchSize) {
        var __functionAddress = commandBuffer.capabilities().vkCmdInitializeGraphScratchMemoryAMDX;
        $.CmdInitializeGraphScratchMemoryAMDX(__functionAddress, commandBuffer.address(), executionGraph, scratch, scratchSize);
    }

    // --- [ vkCmdDispatchGraphAMDX ] ---

    /** {@code void vkCmdDispatchGraphAMDX(VkCommandBuffer commandBuffer, VkDeviceAddress scratch, VkDeviceSize scratchSize, VkDispatchGraphCountInfoAMDX const * pCountInfo)} */
    public static void nvkCmdDispatchGraphAMDX(VkCommandBuffer commandBuffer, long scratch, long scratchSize, long pCountInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDispatchGraphAMDX;
        $.CmdDispatchGraphAMDX(__functionAddress, commandBuffer.address(), scratch, scratchSize, pCountInfo);
    }

    /** {@code void vkCmdDispatchGraphAMDX(VkCommandBuffer commandBuffer, VkDeviceAddress scratch, VkDeviceSize scratchSize, VkDispatchGraphCountInfoAMDX const * pCountInfo)} */
    public static void vkCmdDispatchGraphAMDX(VkCommandBuffer commandBuffer, @NativeType("VkDeviceAddress") long scratch, @NativeType("VkDeviceSize") long scratchSize, @NativeType("VkDispatchGraphCountInfoAMDX const *") VkDispatchGraphCountInfoAMDX pCountInfo) {
        nvkCmdDispatchGraphAMDX(commandBuffer, scratch, scratchSize, pCountInfo.address());
    }

    // --- [ vkCmdDispatchGraphIndirectAMDX ] ---

    /** {@code void vkCmdDispatchGraphIndirectAMDX(VkCommandBuffer commandBuffer, VkDeviceAddress scratch, VkDeviceSize scratchSize, VkDispatchGraphCountInfoAMDX const * pCountInfo)} */
    public static void nvkCmdDispatchGraphIndirectAMDX(VkCommandBuffer commandBuffer, long scratch, long scratchSize, long pCountInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDispatchGraphIndirectAMDX;
        $.CmdDispatchGraphIndirectAMDX(__functionAddress, commandBuffer.address(), scratch, scratchSize, pCountInfo);
    }

    /** {@code void vkCmdDispatchGraphIndirectAMDX(VkCommandBuffer commandBuffer, VkDeviceAddress scratch, VkDeviceSize scratchSize, VkDispatchGraphCountInfoAMDX const * pCountInfo)} */
    public static void vkCmdDispatchGraphIndirectAMDX(VkCommandBuffer commandBuffer, @NativeType("VkDeviceAddress") long scratch, @NativeType("VkDeviceSize") long scratchSize, @NativeType("VkDispatchGraphCountInfoAMDX const *") VkDispatchGraphCountInfoAMDX pCountInfo) {
        nvkCmdDispatchGraphIndirectAMDX(commandBuffer, scratch, scratchSize, pCountInfo.address());
    }

    // --- [ vkCmdDispatchGraphIndirectCountAMDX ] ---

    /** {@code void vkCmdDispatchGraphIndirectCountAMDX(VkCommandBuffer commandBuffer, VkDeviceAddress scratch, VkDeviceSize scratchSize, VkDeviceAddress countInfo)} */
    public static void vkCmdDispatchGraphIndirectCountAMDX(VkCommandBuffer commandBuffer, @NativeType("VkDeviceAddress") long scratch, @NativeType("VkDeviceSize") long scratchSize, @NativeType("VkDeviceAddress") long countInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDispatchGraphIndirectCountAMDX;
        $.CmdDispatchGraphIndirectCountAMDX(__functionAddress, commandBuffer.address(), scratch, scratchSize, countInfo);
    }

}