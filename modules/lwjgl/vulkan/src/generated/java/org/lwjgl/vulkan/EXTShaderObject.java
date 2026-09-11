/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTShaderObject {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateShadersEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int createInfoCount, @FFMPointer long pCreateInfos, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pShaders);
        void DestroyShaderEXT(MemorySegment __functionAddress, @FFMPointer long device, long shader, @FFMNullable @FFMPointer long pAllocator);
        int GetShaderBinaryDataEXT(MemorySegment __functionAddress, @FFMPointer long device, long shader, @FFMPointer long pDataSize, @FFMNullable @FFMPointer long pData);
        void CmdBindShadersEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int stageCount, @FFMPointer long pStages, @FFMPointer long pShaders);
        void CmdSetCullModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int cullMode);
        void CmdSetFrontFaceEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int frontFace);
        void CmdSetPrimitiveTopologyEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int primitiveTopology);
        void CmdSetViewportWithCountEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int viewportCount, @FFMPointer long pViewports);
        void CmdSetScissorWithCountEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int scissorCount, @FFMPointer long pScissors);
        void CmdBindVertexBuffers2EXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstBinding, @FFMUnsigned int bindingCount, @FFMPointer long pBuffers, @FFMPointer long pOffsets, @FFMNullable @FFMPointer long pSizes, @FFMNullable @FFMPointer long pStrides);
        void CmdSetDepthTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthTestEnable);
        void CmdSetDepthWriteEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthWriteEnable);
        void CmdSetDepthCompareOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int depthCompareOp);
        void CmdSetDepthBoundsTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBoundsTestEnable);
        void CmdSetStencilTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean stencilTestEnable);
        void CmdSetStencilOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int faceMask, @FFMUnsigned int failOp, @FFMUnsigned int passOp, @FFMUnsigned int depthFailOp, @FFMUnsigned int compareOp);
        void CmdSetVertexInputEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int vertexBindingDescriptionCount, @FFMNullable @FFMPointer long pVertexBindingDescriptions, @FFMUnsigned int vertexAttributeDescriptionCount, @FFMNullable @FFMPointer long pVertexAttributeDescriptions);
        void CmdSetPatchControlPointsEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int patchControlPoints);
        void CmdSetRasterizerDiscardEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean rasterizerDiscardEnable);
        void CmdSetDepthBiasEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBiasEnable);
        void CmdSetLogicOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int logicOp);
        void CmdSetPrimitiveRestartEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean primitiveRestartEnable);
        void CmdSetTessellationDomainOriginEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int domainOrigin);
        void CmdSetDepthClampEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthClampEnable);
        void CmdSetPolygonModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int polygonMode);
        void CmdSetRasterizationSamplesEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int rasterizationSamples);
        void CmdSetSampleMaskEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int samples, @FFMNullable @FFMPointer long pSampleMask);
        void CmdSetAlphaToCoverageEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean alphaToCoverageEnable);
        void CmdSetAlphaToOneEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean alphaToOneEnable);
        void CmdSetLogicOpEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean logicOpEnable);
        void CmdSetColorBlendEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstAttachment, @FFMUnsigned int attachmentCount, @FFMPointer long pColorBlendEnables);
        void CmdSetColorBlendEquationEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstAttachment, @FFMUnsigned int attachmentCount, @FFMPointer long pColorBlendEquations);
        void CmdSetColorWriteMaskEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstAttachment, @FFMUnsigned int attachmentCount, @FFMPointer long pColorWriteMasks);
        void CmdSetRasterizationStreamEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int rasterizationStream);
        void CmdSetConservativeRasterizationModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int conservativeRasterizationMode);
        void CmdSetExtraPrimitiveOverestimationSizeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, float extraPrimitiveOverestimationSize);
        void CmdSetDepthClipEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthClipEnable);
        void CmdSetSampleLocationsEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean sampleLocationsEnable);
        void CmdSetColorBlendAdvancedEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstAttachment, @FFMUnsigned int attachmentCount, @FFMPointer long pColorBlendAdvanced);
        void CmdSetProvokingVertexModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int provokingVertexMode);
        void CmdSetLineRasterizationModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int lineRasterizationMode);
        void CmdSetLineStippleEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean stippledLineEnable);
        void CmdSetDepthClipNegativeOneToOneEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean negativeOneToOne);
        void CmdSetViewportWScalingEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean viewportWScalingEnable);
        void CmdSetViewportSwizzleNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstViewport, @FFMUnsigned int viewportCount, @FFMPointer long pViewportSwizzles);
        void CmdSetCoverageToColorEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean coverageToColorEnable);
        void CmdSetCoverageToColorLocationNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int coverageToColorLocation);
        void CmdSetCoverageModulationModeNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int coverageModulationMode);
        void CmdSetCoverageModulationTableEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean coverageModulationTableEnable);
        void CmdSetCoverageModulationTableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int coverageModulationTableCount, @FFMPointer long pCoverageModulationTable);
        void CmdSetShadingRateImageEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean shadingRateImageEnable);
        void CmdSetRepresentativeFragmentTestEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean representativeFragmentTestEnable);
        void CmdSetCoverageReductionModeNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int coverageReductionMode);
        void CmdSetDepthClampRangeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int depthClampMode, @FFMNullable @FFMPointer long pDepthClampRange);
    }

    public static final int VK_EXT_SHADER_OBJECT_SPEC_VERSION = 1;

    public static final String VK_EXT_SHADER_OBJECT_EXTENSION_NAME = "VK_EXT_shader_object";

    public static final int
        VK_STRUCTURE_TYPE_SHADER_REQUIRED_SUBGROUP_SIZE_CREATE_INFO_EXT = 1000225001,
        VK_STRUCTURE_TYPE_VERTEX_INPUT_BINDING_DESCRIPTION_2_EXT        = 1000352001,
        VK_STRUCTURE_TYPE_VERTEX_INPUT_ATTRIBUTE_DESCRIPTION_2_EXT      = 1000352002,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_OBJECT_FEATURES_EXT    = 1000482000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_OBJECT_PROPERTIES_EXT  = 1000482001,
        VK_STRUCTURE_TYPE_SHADER_CREATE_INFO_EXT                        = 1000482002;

    public static final int VK_OBJECT_TYPE_SHADER_EXT = 1000482000;

    public static final int
        VK_INCOMPATIBLE_SHADER_BINARY_EXT       = 1000482000,
        VK_ERROR_INCOMPATIBLE_SHADER_BINARY_EXT = 1000482000;

    public static final int
        VK_SHADER_CREATE_LINK_STAGE_BIT_EXT                       = 0x1,
        VK_SHADER_CREATE_ALLOW_VARYING_SUBGROUP_SIZE_BIT_EXT      = 0x2,
        VK_SHADER_CREATE_REQUIRE_FULL_SUBGROUPS_BIT_EXT           = 0x4,
        VK_SHADER_CREATE_NO_TASK_SHADER_BIT_EXT                   = 0x8,
        VK_SHADER_CREATE_DISPATCH_BASE_BIT_EXT                    = 0x10,
        VK_SHADER_CREATE_FRAGMENT_SHADING_RATE_ATTACHMENT_BIT_EXT = 0x20,
        VK_SHADER_CREATE_FRAGMENT_DENSITY_MAP_ATTACHMENT_BIT_EXT  = 0x40;

    public static final int
        VK_SHADER_CODE_TYPE_BINARY_EXT = 0,
        VK_SHADER_CODE_TYPE_SPIRV_EXT  = 1;

    protected EXTShaderObject() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateShadersEXT ] ---

    /** {@code VkResult vkCreateShadersEXT(VkDevice device, uint32_t createInfoCount, VkShaderCreateInfoEXT const * pCreateInfos, VkAllocationCallbacks const * pAllocator, VkShaderEXT * pShaders)} */
    public static int nvkCreateShadersEXT(VkDevice device, int createInfoCount, long pCreateInfos, long pAllocator, long pShaders) {
        var __functionAddress = device.capabilities().vkCreateShadersEXT;
        if (CHECKS) {
            Struct.validate(pCreateInfos, createInfoCount, VkShaderCreateInfoEXT.SIZEOF, VkShaderCreateInfoEXT::validate);
        }
        return $.CreateShadersEXT(__functionAddress, device.address(), createInfoCount, pCreateInfos, pAllocator, pShaders);
    }

    /** {@code VkResult vkCreateShadersEXT(VkDevice device, uint32_t createInfoCount, VkShaderCreateInfoEXT const * pCreateInfos, VkAllocationCallbacks const * pAllocator, VkShaderEXT * pShaders)} */
    public static @NativeType("VkResult") int vkCreateShadersEXT(VkDevice device, @NativeType("VkShaderCreateInfoEXT const *") VkShaderCreateInfoEXT.Buffer pCreateInfos, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkShaderEXT *") LongBuffer pShaders) {
        if (CHECKS) {
            check(pShaders, pCreateInfos.remaining());
        }
        return nvkCreateShadersEXT(device, pCreateInfos.remaining(), pCreateInfos.address(), memAddressSafe(pAllocator), memAddress(pShaders));
    }

    // --- [ vkDestroyShaderEXT ] ---

    /** {@code void vkDestroyShaderEXT(VkDevice device, VkShaderEXT shader, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyShaderEXT(VkDevice device, long shader, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyShaderEXT;
        $.DestroyShaderEXT(__functionAddress, device.address(), shader, pAllocator);
    }

    /** {@code void vkDestroyShaderEXT(VkDevice device, VkShaderEXT shader, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyShaderEXT(VkDevice device, @NativeType("VkShaderEXT") long shader, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyShaderEXT(device, shader, memAddressSafe(pAllocator));
    }

    // --- [ vkGetShaderBinaryDataEXT ] ---

    /** {@code VkResult vkGetShaderBinaryDataEXT(VkDevice device, VkShaderEXT shader, size_t * pDataSize, void * pData)} */
    public static int nvkGetShaderBinaryDataEXT(VkDevice device, long shader, long pDataSize, long pData) {
        var __functionAddress = device.capabilities().vkGetShaderBinaryDataEXT;
        return $.GetShaderBinaryDataEXT(__functionAddress, device.address(), shader, pDataSize, pData);
    }

    /** {@code VkResult vkGetShaderBinaryDataEXT(VkDevice device, VkShaderEXT shader, size_t * pDataSize, void * pData)} */
    public static @NativeType("VkResult") int vkGetShaderBinaryDataEXT(VkDevice device, @NativeType("VkShaderEXT") long shader, @NativeType("size_t *") PointerBuffer pDataSize, @Nullable @NativeType("void *") ByteBuffer pData) {
        if (CHECKS) {
            check(pDataSize, 1);
            checkSafe(pData, pDataSize.get(pDataSize.position()));
        }
        return nvkGetShaderBinaryDataEXT(device, shader, memAddress(pDataSize), memAddressSafe(pData));
    }

    // --- [ vkCmdBindShadersEXT ] ---

    /** {@code void vkCmdBindShadersEXT(VkCommandBuffer commandBuffer, uint32_t stageCount, VkShaderStageFlagBits const * pStages, VkShaderEXT const * pShaders)} */
    public static void nvkCmdBindShadersEXT(VkCommandBuffer commandBuffer, int stageCount, long pStages, long pShaders) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindShadersEXT;
        $.CmdBindShadersEXT(__functionAddress, commandBuffer.address(), stageCount, pStages, pShaders);
    }

    /** {@code void vkCmdBindShadersEXT(VkCommandBuffer commandBuffer, uint32_t stageCount, VkShaderStageFlagBits const * pStages, VkShaderEXT const * pShaders)} */
    public static void vkCmdBindShadersEXT(VkCommandBuffer commandBuffer, @NativeType("VkShaderStageFlagBits const *") IntBuffer pStages, @NativeType("VkShaderEXT const *") LongBuffer pShaders) {
        if (CHECKS) {
            check(pShaders, pStages.remaining());
        }
        nvkCmdBindShadersEXT(commandBuffer, pStages.remaining(), memAddress(pStages), memAddress(pShaders));
    }

    // --- [ vkCmdSetCullModeEXT ] ---

    /** {@code void vkCmdSetCullModeEXT(VkCommandBuffer commandBuffer, VkCullModeFlags cullMode)} */
    public static void vkCmdSetCullModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkCullModeFlags") int cullMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCullModeEXT;
        $.CmdSetCullModeEXT(__functionAddress, commandBuffer.address(), cullMode);
    }

    // --- [ vkCmdSetFrontFaceEXT ] ---

    /** {@code void vkCmdSetFrontFaceEXT(VkCommandBuffer commandBuffer, VkFrontFace frontFace)} */
    public static void vkCmdSetFrontFaceEXT(VkCommandBuffer commandBuffer, @NativeType("VkFrontFace") int frontFace) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetFrontFaceEXT;
        $.CmdSetFrontFaceEXT(__functionAddress, commandBuffer.address(), frontFace);
    }

    // --- [ vkCmdSetPrimitiveTopologyEXT ] ---

    /** {@code void vkCmdSetPrimitiveTopologyEXT(VkCommandBuffer commandBuffer, VkPrimitiveTopology primitiveTopology)} */
    public static void vkCmdSetPrimitiveTopologyEXT(VkCommandBuffer commandBuffer, @NativeType("VkPrimitiveTopology") int primitiveTopology) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPrimitiveTopologyEXT;
        $.CmdSetPrimitiveTopologyEXT(__functionAddress, commandBuffer.address(), primitiveTopology);
    }

    // --- [ vkCmdSetViewportWithCountEXT ] ---

    /** {@code void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void nvkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, int viewportCount, long pViewports) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetViewportWithCountEXT;
        $.CmdSetViewportWithCountEXT(__functionAddress, commandBuffer.address(), viewportCount, pViewports);
    }

    /** {@code void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, @NativeType("VkViewport const *") VkViewport.Buffer pViewports) {
        nvkCmdSetViewportWithCountEXT(commandBuffer, pViewports.remaining(), pViewports.address());
    }

    // --- [ vkCmdSetScissorWithCountEXT ] ---

    /** {@code void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void nvkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, int scissorCount, long pScissors) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetScissorWithCountEXT;
        $.CmdSetScissorWithCountEXT(__functionAddress, commandBuffer.address(), scissorCount, pScissors);
    }

    /** {@code void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, @NativeType("VkRect2D const *") VkRect2D.Buffer pScissors) {
        nvkCmdSetScissorWithCountEXT(commandBuffer, pScissors.remaining(), pScissors.address());
    }

    // --- [ vkCmdBindVertexBuffers2EXT ] ---

    /** {@code void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void nvkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, int firstBinding, int bindingCount, long pBuffers, long pOffsets, long pSizes, long pStrides) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindVertexBuffers2EXT;
        $.CmdBindVertexBuffers2EXT(__functionAddress, commandBuffer.address(), firstBinding, bindingCount, pBuffers, pOffsets, pSizes, pStrides);
    }

    /** {@code void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstBinding, @NativeType("VkBuffer const *") LongBuffer pBuffers, @NativeType("VkDeviceSize const *") LongBuffer pOffsets, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pSizes, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pStrides) {
        if (CHECKS) {
            check(pOffsets, pBuffers.remaining());
            checkSafe(pSizes, pBuffers.remaining());
            checkSafe(pStrides, pBuffers.remaining());
        }
        nvkCmdBindVertexBuffers2EXT(commandBuffer, firstBinding, pBuffers.remaining(), memAddress(pBuffers), memAddress(pOffsets), memAddressSafe(pSizes), memAddressSafe(pStrides));
    }

    // --- [ vkCmdSetDepthTestEnableEXT ] ---

    /** {@code void vkCmdSetDepthTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthTestEnable)} */
    public static void vkCmdSetDepthTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthTestEnableEXT;
        $.CmdSetDepthTestEnableEXT(__functionAddress, commandBuffer.address(), depthTestEnable);
    }

    // --- [ vkCmdSetDepthWriteEnableEXT ] ---

    /** {@code void vkCmdSetDepthWriteEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthWriteEnable)} */
    public static void vkCmdSetDepthWriteEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthWriteEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthWriteEnableEXT;
        $.CmdSetDepthWriteEnableEXT(__functionAddress, commandBuffer.address(), depthWriteEnable);
    }

    // --- [ vkCmdSetDepthCompareOpEXT ] ---

    /** {@code void vkCmdSetDepthCompareOpEXT(VkCommandBuffer commandBuffer, VkCompareOp depthCompareOp)} */
    public static void vkCmdSetDepthCompareOpEXT(VkCommandBuffer commandBuffer, @NativeType("VkCompareOp") int depthCompareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthCompareOpEXT;
        $.CmdSetDepthCompareOpEXT(__functionAddress, commandBuffer.address(), depthCompareOp);
    }

    // --- [ vkCmdSetDepthBoundsTestEnableEXT ] ---

    /** {@code void vkCmdSetDepthBoundsTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthBoundsTestEnable)} */
    public static void vkCmdSetDepthBoundsTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthBoundsTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthBoundsTestEnableEXT;
        $.CmdSetDepthBoundsTestEnableEXT(__functionAddress, commandBuffer.address(), depthBoundsTestEnable);
    }

    // --- [ vkCmdSetStencilTestEnableEXT ] ---

    /** {@code void vkCmdSetStencilTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 stencilTestEnable)} */
    public static void vkCmdSetStencilTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean stencilTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilTestEnableEXT;
        $.CmdSetStencilTestEnableEXT(__functionAddress, commandBuffer.address(), stencilTestEnable);
    }

    // --- [ vkCmdSetStencilOpEXT ] ---

    /** {@code void vkCmdSetStencilOpEXT(VkCommandBuffer commandBuffer, VkStencilFaceFlags faceMask, VkStencilOp failOp, VkStencilOp passOp, VkStencilOp depthFailOp, VkCompareOp compareOp)} */
    public static void vkCmdSetStencilOpEXT(VkCommandBuffer commandBuffer, @NativeType("VkStencilFaceFlags") int faceMask, @NativeType("VkStencilOp") int failOp, @NativeType("VkStencilOp") int passOp, @NativeType("VkStencilOp") int depthFailOp, @NativeType("VkCompareOp") int compareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilOpEXT;
        $.CmdSetStencilOpEXT(__functionAddress, commandBuffer.address(), faceMask, failOp, passOp, depthFailOp, compareOp);
    }

    // --- [ vkCmdSetVertexInputEXT ] ---

    /** {@code void vkCmdSetVertexInputEXT(VkCommandBuffer commandBuffer, uint32_t vertexBindingDescriptionCount, VkVertexInputBindingDescription2EXT const * pVertexBindingDescriptions, uint32_t vertexAttributeDescriptionCount, VkVertexInputAttributeDescription2EXT const * pVertexAttributeDescriptions)} */
    public static void nvkCmdSetVertexInputEXT(VkCommandBuffer commandBuffer, int vertexBindingDescriptionCount, long pVertexBindingDescriptions, int vertexAttributeDescriptionCount, long pVertexAttributeDescriptions) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetVertexInputEXT;
        $.CmdSetVertexInputEXT(__functionAddress, commandBuffer.address(), vertexBindingDescriptionCount, pVertexBindingDescriptions, vertexAttributeDescriptionCount, pVertexAttributeDescriptions);
    }

    /** {@code void vkCmdSetVertexInputEXT(VkCommandBuffer commandBuffer, uint32_t vertexBindingDescriptionCount, VkVertexInputBindingDescription2EXT const * pVertexBindingDescriptions, uint32_t vertexAttributeDescriptionCount, VkVertexInputAttributeDescription2EXT const * pVertexAttributeDescriptions)} */
    public static void vkCmdSetVertexInputEXT(VkCommandBuffer commandBuffer, @NativeType("VkVertexInputBindingDescription2EXT const *") VkVertexInputBindingDescription2EXT.@Nullable Buffer pVertexBindingDescriptions, @NativeType("VkVertexInputAttributeDescription2EXT const *") VkVertexInputAttributeDescription2EXT.@Nullable Buffer pVertexAttributeDescriptions) {
        nvkCmdSetVertexInputEXT(commandBuffer, remainingSafe(pVertexBindingDescriptions), memAddressSafe(pVertexBindingDescriptions), remainingSafe(pVertexAttributeDescriptions), memAddressSafe(pVertexAttributeDescriptions));
    }

    // --- [ vkCmdSetPatchControlPointsEXT ] ---

    /** {@code void vkCmdSetPatchControlPointsEXT(VkCommandBuffer commandBuffer, uint32_t patchControlPoints)} */
    public static void vkCmdSetPatchControlPointsEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int patchControlPoints) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPatchControlPointsEXT;
        $.CmdSetPatchControlPointsEXT(__functionAddress, commandBuffer.address(), patchControlPoints);
    }

    // --- [ vkCmdSetRasterizerDiscardEnableEXT ] ---

    /** {@code void vkCmdSetRasterizerDiscardEnableEXT(VkCommandBuffer commandBuffer, VkBool32 rasterizerDiscardEnable)} */
    public static void vkCmdSetRasterizerDiscardEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean rasterizerDiscardEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetRasterizerDiscardEnableEXT;
        $.CmdSetRasterizerDiscardEnableEXT(__functionAddress, commandBuffer.address(), rasterizerDiscardEnable);
    }

    // --- [ vkCmdSetDepthBiasEnableEXT ] ---

    /** {@code void vkCmdSetDepthBiasEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthBiasEnable)} */
    public static void vkCmdSetDepthBiasEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthBiasEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthBiasEnableEXT;
        $.CmdSetDepthBiasEnableEXT(__functionAddress, commandBuffer.address(), depthBiasEnable);
    }

    // --- [ vkCmdSetLogicOpEXT ] ---

    /** {@code void vkCmdSetLogicOpEXT(VkCommandBuffer commandBuffer, VkLogicOp logicOp)} */
    public static void vkCmdSetLogicOpEXT(VkCommandBuffer commandBuffer, @NativeType("VkLogicOp") int logicOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetLogicOpEXT;
        $.CmdSetLogicOpEXT(__functionAddress, commandBuffer.address(), logicOp);
    }

    // --- [ vkCmdSetPrimitiveRestartEnableEXT ] ---

    /** {@code void vkCmdSetPrimitiveRestartEnableEXT(VkCommandBuffer commandBuffer, VkBool32 primitiveRestartEnable)} */
    public static void vkCmdSetPrimitiveRestartEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean primitiveRestartEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPrimitiveRestartEnableEXT;
        $.CmdSetPrimitiveRestartEnableEXT(__functionAddress, commandBuffer.address(), primitiveRestartEnable);
    }

    // --- [ vkCmdSetTessellationDomainOriginEXT ] ---

    /** {@code void vkCmdSetTessellationDomainOriginEXT(VkCommandBuffer commandBuffer, VkTessellationDomainOrigin domainOrigin)} */
    public static void vkCmdSetTessellationDomainOriginEXT(VkCommandBuffer commandBuffer, @NativeType("VkTessellationDomainOrigin") int domainOrigin) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetTessellationDomainOriginEXT;
        $.CmdSetTessellationDomainOriginEXT(__functionAddress, commandBuffer.address(), domainOrigin);
    }

    // --- [ vkCmdSetDepthClampEnableEXT ] ---

    /** {@code void vkCmdSetDepthClampEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthClampEnable)} */
    public static void vkCmdSetDepthClampEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthClampEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthClampEnableEXT;
        $.CmdSetDepthClampEnableEXT(__functionAddress, commandBuffer.address(), depthClampEnable);
    }

    // --- [ vkCmdSetPolygonModeEXT ] ---

    /** {@code void vkCmdSetPolygonModeEXT(VkCommandBuffer commandBuffer, VkPolygonMode polygonMode)} */
    public static void vkCmdSetPolygonModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkPolygonMode") int polygonMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPolygonModeEXT;
        $.CmdSetPolygonModeEXT(__functionAddress, commandBuffer.address(), polygonMode);
    }

    // --- [ vkCmdSetRasterizationSamplesEXT ] ---

    /** {@code void vkCmdSetRasterizationSamplesEXT(VkCommandBuffer commandBuffer, VkSampleCountFlagBits rasterizationSamples)} */
    public static void vkCmdSetRasterizationSamplesEXT(VkCommandBuffer commandBuffer, @NativeType("VkSampleCountFlagBits") int rasterizationSamples) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetRasterizationSamplesEXT;
        $.CmdSetRasterizationSamplesEXT(__functionAddress, commandBuffer.address(), rasterizationSamples);
    }

    // --- [ vkCmdSetSampleMaskEXT ] ---

    /** {@code void vkCmdSetSampleMaskEXT(VkCommandBuffer commandBuffer, VkSampleCountFlagBits samples, VkSampleMask const * pSampleMask)} */
    public static void nvkCmdSetSampleMaskEXT(VkCommandBuffer commandBuffer, int samples, long pSampleMask) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetSampleMaskEXT;
        $.CmdSetSampleMaskEXT(__functionAddress, commandBuffer.address(), samples, pSampleMask);
    }

    /** {@code void vkCmdSetSampleMaskEXT(VkCommandBuffer commandBuffer, VkSampleCountFlagBits samples, VkSampleMask const * pSampleMask)} */
    public static void vkCmdSetSampleMaskEXT(VkCommandBuffer commandBuffer, @NativeType("VkSampleCountFlagBits") int samples, @Nullable @NativeType("VkSampleMask const *") IntBuffer pSampleMask) {
        nvkCmdSetSampleMaskEXT(commandBuffer, samples, memAddressSafe(pSampleMask));
    }

    // --- [ vkCmdSetAlphaToCoverageEnableEXT ] ---

    /** {@code void vkCmdSetAlphaToCoverageEnableEXT(VkCommandBuffer commandBuffer, VkBool32 alphaToCoverageEnable)} */
    public static void vkCmdSetAlphaToCoverageEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean alphaToCoverageEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetAlphaToCoverageEnableEXT;
        $.CmdSetAlphaToCoverageEnableEXT(__functionAddress, commandBuffer.address(), alphaToCoverageEnable);
    }

    // --- [ vkCmdSetAlphaToOneEnableEXT ] ---

    /** {@code void vkCmdSetAlphaToOneEnableEXT(VkCommandBuffer commandBuffer, VkBool32 alphaToOneEnable)} */
    public static void vkCmdSetAlphaToOneEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean alphaToOneEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetAlphaToOneEnableEXT;
        $.CmdSetAlphaToOneEnableEXT(__functionAddress, commandBuffer.address(), alphaToOneEnable);
    }

    // --- [ vkCmdSetLogicOpEnableEXT ] ---

    /** {@code void vkCmdSetLogicOpEnableEXT(VkCommandBuffer commandBuffer, VkBool32 logicOpEnable)} */
    public static void vkCmdSetLogicOpEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean logicOpEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetLogicOpEnableEXT;
        $.CmdSetLogicOpEnableEXT(__functionAddress, commandBuffer.address(), logicOpEnable);
    }

    // --- [ vkCmdSetColorBlendEnableEXT ] ---

    /** {@code void vkCmdSetColorBlendEnableEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkBool32 const * pColorBlendEnables)} */
    public static void nvkCmdSetColorBlendEnableEXT(VkCommandBuffer commandBuffer, int firstAttachment, int attachmentCount, long pColorBlendEnables) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetColorBlendEnableEXT;
        $.CmdSetColorBlendEnableEXT(__functionAddress, commandBuffer.address(), firstAttachment, attachmentCount, pColorBlendEnables);
    }

    /** {@code void vkCmdSetColorBlendEnableEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkBool32 const * pColorBlendEnables)} */
    public static void vkCmdSetColorBlendEnableEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstAttachment, @NativeType("VkBool32 const *") IntBuffer pColorBlendEnables) {
        nvkCmdSetColorBlendEnableEXT(commandBuffer, firstAttachment, pColorBlendEnables.remaining(), memAddress(pColorBlendEnables));
    }

    // --- [ vkCmdSetColorBlendEquationEXT ] ---

    /** {@code void vkCmdSetColorBlendEquationEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorBlendEquationEXT const * pColorBlendEquations)} */
    public static void nvkCmdSetColorBlendEquationEXT(VkCommandBuffer commandBuffer, int firstAttachment, int attachmentCount, long pColorBlendEquations) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetColorBlendEquationEXT;
        $.CmdSetColorBlendEquationEXT(__functionAddress, commandBuffer.address(), firstAttachment, attachmentCount, pColorBlendEquations);
    }

    /** {@code void vkCmdSetColorBlendEquationEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorBlendEquationEXT const * pColorBlendEquations)} */
    public static void vkCmdSetColorBlendEquationEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstAttachment, @NativeType("VkColorBlendEquationEXT const *") VkColorBlendEquationEXT.Buffer pColorBlendEquations) {
        nvkCmdSetColorBlendEquationEXT(commandBuffer, firstAttachment, pColorBlendEquations.remaining(), pColorBlendEquations.address());
    }

    // --- [ vkCmdSetColorWriteMaskEXT ] ---

    /** {@code void vkCmdSetColorWriteMaskEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorComponentFlags const * pColorWriteMasks)} */
    public static void nvkCmdSetColorWriteMaskEXT(VkCommandBuffer commandBuffer, int firstAttachment, int attachmentCount, long pColorWriteMasks) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetColorWriteMaskEXT;
        $.CmdSetColorWriteMaskEXT(__functionAddress, commandBuffer.address(), firstAttachment, attachmentCount, pColorWriteMasks);
    }

    /** {@code void vkCmdSetColorWriteMaskEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorComponentFlags const * pColorWriteMasks)} */
    public static void vkCmdSetColorWriteMaskEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstAttachment, @NativeType("VkColorComponentFlags const *") IntBuffer pColorWriteMasks) {
        nvkCmdSetColorWriteMaskEXT(commandBuffer, firstAttachment, pColorWriteMasks.remaining(), memAddress(pColorWriteMasks));
    }

    // --- [ vkCmdSetRasterizationStreamEXT ] ---

    /** {@code void vkCmdSetRasterizationStreamEXT(VkCommandBuffer commandBuffer, uint32_t rasterizationStream)} */
    public static void vkCmdSetRasterizationStreamEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int rasterizationStream) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetRasterizationStreamEXT;
        $.CmdSetRasterizationStreamEXT(__functionAddress, commandBuffer.address(), rasterizationStream);
    }

    // --- [ vkCmdSetConservativeRasterizationModeEXT ] ---

    /** {@code void vkCmdSetConservativeRasterizationModeEXT(VkCommandBuffer commandBuffer, VkConservativeRasterizationModeEXT conservativeRasterizationMode)} */
    public static void vkCmdSetConservativeRasterizationModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkConservativeRasterizationModeEXT") int conservativeRasterizationMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetConservativeRasterizationModeEXT;
        $.CmdSetConservativeRasterizationModeEXT(__functionAddress, commandBuffer.address(), conservativeRasterizationMode);
    }

    // --- [ vkCmdSetExtraPrimitiveOverestimationSizeEXT ] ---

    /** {@code void vkCmdSetExtraPrimitiveOverestimationSizeEXT(VkCommandBuffer commandBuffer, float extraPrimitiveOverestimationSize)} */
    public static void vkCmdSetExtraPrimitiveOverestimationSizeEXT(VkCommandBuffer commandBuffer, float extraPrimitiveOverestimationSize) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetExtraPrimitiveOverestimationSizeEXT;
        $.CmdSetExtraPrimitiveOverestimationSizeEXT(__functionAddress, commandBuffer.address(), extraPrimitiveOverestimationSize);
    }

    // --- [ vkCmdSetDepthClipEnableEXT ] ---

    /** {@code void vkCmdSetDepthClipEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthClipEnable)} */
    public static void vkCmdSetDepthClipEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthClipEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthClipEnableEXT;
        $.CmdSetDepthClipEnableEXT(__functionAddress, commandBuffer.address(), depthClipEnable);
    }

    // --- [ vkCmdSetSampleLocationsEnableEXT ] ---

    /** {@code void vkCmdSetSampleLocationsEnableEXT(VkCommandBuffer commandBuffer, VkBool32 sampleLocationsEnable)} */
    public static void vkCmdSetSampleLocationsEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean sampleLocationsEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetSampleLocationsEnableEXT;
        $.CmdSetSampleLocationsEnableEXT(__functionAddress, commandBuffer.address(), sampleLocationsEnable);
    }

    // --- [ vkCmdSetColorBlendAdvancedEXT ] ---

    /** {@code void vkCmdSetColorBlendAdvancedEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorBlendAdvancedEXT const * pColorBlendAdvanced)} */
    public static void nvkCmdSetColorBlendAdvancedEXT(VkCommandBuffer commandBuffer, int firstAttachment, int attachmentCount, long pColorBlendAdvanced) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetColorBlendAdvancedEXT;
        $.CmdSetColorBlendAdvancedEXT(__functionAddress, commandBuffer.address(), firstAttachment, attachmentCount, pColorBlendAdvanced);
    }

    /** {@code void vkCmdSetColorBlendAdvancedEXT(VkCommandBuffer commandBuffer, uint32_t firstAttachment, uint32_t attachmentCount, VkColorBlendAdvancedEXT const * pColorBlendAdvanced)} */
    public static void vkCmdSetColorBlendAdvancedEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstAttachment, @NativeType("VkColorBlendAdvancedEXT const *") VkColorBlendAdvancedEXT.Buffer pColorBlendAdvanced) {
        nvkCmdSetColorBlendAdvancedEXT(commandBuffer, firstAttachment, pColorBlendAdvanced.remaining(), pColorBlendAdvanced.address());
    }

    // --- [ vkCmdSetProvokingVertexModeEXT ] ---

    /** {@code void vkCmdSetProvokingVertexModeEXT(VkCommandBuffer commandBuffer, VkProvokingVertexModeEXT provokingVertexMode)} */
    public static void vkCmdSetProvokingVertexModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkProvokingVertexModeEXT") int provokingVertexMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetProvokingVertexModeEXT;
        $.CmdSetProvokingVertexModeEXT(__functionAddress, commandBuffer.address(), provokingVertexMode);
    }

    // --- [ vkCmdSetLineRasterizationModeEXT ] ---

    /** {@code void vkCmdSetLineRasterizationModeEXT(VkCommandBuffer commandBuffer, VkLineRasterizationModeEXT lineRasterizationMode)} */
    public static void vkCmdSetLineRasterizationModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkLineRasterizationModeEXT") int lineRasterizationMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetLineRasterizationModeEXT;
        $.CmdSetLineRasterizationModeEXT(__functionAddress, commandBuffer.address(), lineRasterizationMode);
    }

    // --- [ vkCmdSetLineStippleEnableEXT ] ---

    /** {@code void vkCmdSetLineStippleEnableEXT(VkCommandBuffer commandBuffer, VkBool32 stippledLineEnable)} */
    public static void vkCmdSetLineStippleEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean stippledLineEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetLineStippleEnableEXT;
        $.CmdSetLineStippleEnableEXT(__functionAddress, commandBuffer.address(), stippledLineEnable);
    }

    // --- [ vkCmdSetDepthClipNegativeOneToOneEXT ] ---

    /** {@code void vkCmdSetDepthClipNegativeOneToOneEXT(VkCommandBuffer commandBuffer, VkBool32 negativeOneToOne)} */
    public static void vkCmdSetDepthClipNegativeOneToOneEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean negativeOneToOne) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthClipNegativeOneToOneEXT;
        $.CmdSetDepthClipNegativeOneToOneEXT(__functionAddress, commandBuffer.address(), negativeOneToOne);
    }

    // --- [ vkCmdSetViewportWScalingEnableNV ] ---

    /** {@code void vkCmdSetViewportWScalingEnableNV(VkCommandBuffer commandBuffer, VkBool32 viewportWScalingEnable)} */
    public static void vkCmdSetViewportWScalingEnableNV(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean viewportWScalingEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetViewportWScalingEnableNV;
        $.CmdSetViewportWScalingEnableNV(__functionAddress, commandBuffer.address(), viewportWScalingEnable);
    }

    // --- [ vkCmdSetViewportSwizzleNV ] ---

    /** {@code void vkCmdSetViewportSwizzleNV(VkCommandBuffer commandBuffer, uint32_t firstViewport, uint32_t viewportCount, VkViewportSwizzleNV const * pViewportSwizzles)} */
    public static void nvkCmdSetViewportSwizzleNV(VkCommandBuffer commandBuffer, int firstViewport, int viewportCount, long pViewportSwizzles) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetViewportSwizzleNV;
        $.CmdSetViewportSwizzleNV(__functionAddress, commandBuffer.address(), firstViewport, viewportCount, pViewportSwizzles);
    }

    /** {@code void vkCmdSetViewportSwizzleNV(VkCommandBuffer commandBuffer, uint32_t firstViewport, uint32_t viewportCount, VkViewportSwizzleNV const * pViewportSwizzles)} */
    public static void vkCmdSetViewportSwizzleNV(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstViewport, @NativeType("VkViewportSwizzleNV const *") VkViewportSwizzleNV.Buffer pViewportSwizzles) {
        nvkCmdSetViewportSwizzleNV(commandBuffer, firstViewport, pViewportSwizzles.remaining(), pViewportSwizzles.address());
    }

    // --- [ vkCmdSetCoverageToColorEnableNV ] ---

    /** {@code void vkCmdSetCoverageToColorEnableNV(VkCommandBuffer commandBuffer, VkBool32 coverageToColorEnable)} */
    public static void vkCmdSetCoverageToColorEnableNV(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean coverageToColorEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageToColorEnableNV;
        $.CmdSetCoverageToColorEnableNV(__functionAddress, commandBuffer.address(), coverageToColorEnable);
    }

    // --- [ vkCmdSetCoverageToColorLocationNV ] ---

    /** {@code void vkCmdSetCoverageToColorLocationNV(VkCommandBuffer commandBuffer, uint32_t coverageToColorLocation)} */
    public static void vkCmdSetCoverageToColorLocationNV(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int coverageToColorLocation) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageToColorLocationNV;
        $.CmdSetCoverageToColorLocationNV(__functionAddress, commandBuffer.address(), coverageToColorLocation);
    }

    // --- [ vkCmdSetCoverageModulationModeNV ] ---

    /** {@code void vkCmdSetCoverageModulationModeNV(VkCommandBuffer commandBuffer, VkCoverageModulationModeNV coverageModulationMode)} */
    public static void vkCmdSetCoverageModulationModeNV(VkCommandBuffer commandBuffer, @NativeType("VkCoverageModulationModeNV") int coverageModulationMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageModulationModeNV;
        $.CmdSetCoverageModulationModeNV(__functionAddress, commandBuffer.address(), coverageModulationMode);
    }

    // --- [ vkCmdSetCoverageModulationTableEnableNV ] ---

    /** {@code void vkCmdSetCoverageModulationTableEnableNV(VkCommandBuffer commandBuffer, VkBool32 coverageModulationTableEnable)} */
    public static void vkCmdSetCoverageModulationTableEnableNV(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean coverageModulationTableEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageModulationTableEnableNV;
        $.CmdSetCoverageModulationTableEnableNV(__functionAddress, commandBuffer.address(), coverageModulationTableEnable);
    }

    // --- [ vkCmdSetCoverageModulationTableNV ] ---

    /** {@code void vkCmdSetCoverageModulationTableNV(VkCommandBuffer commandBuffer, uint32_t coverageModulationTableCount, float const * pCoverageModulationTable)} */
    public static void nvkCmdSetCoverageModulationTableNV(VkCommandBuffer commandBuffer, int coverageModulationTableCount, long pCoverageModulationTable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageModulationTableNV;
        $.CmdSetCoverageModulationTableNV(__functionAddress, commandBuffer.address(), coverageModulationTableCount, pCoverageModulationTable);
    }

    /** {@code void vkCmdSetCoverageModulationTableNV(VkCommandBuffer commandBuffer, uint32_t coverageModulationTableCount, float const * pCoverageModulationTable)} */
    public static void vkCmdSetCoverageModulationTableNV(VkCommandBuffer commandBuffer, @NativeType("float const *") FloatBuffer pCoverageModulationTable) {
        nvkCmdSetCoverageModulationTableNV(commandBuffer, pCoverageModulationTable.remaining(), memAddress(pCoverageModulationTable));
    }

    // --- [ vkCmdSetShadingRateImageEnableNV ] ---

    /** {@code void vkCmdSetShadingRateImageEnableNV(VkCommandBuffer commandBuffer, VkBool32 shadingRateImageEnable)} */
    public static void vkCmdSetShadingRateImageEnableNV(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean shadingRateImageEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetShadingRateImageEnableNV;
        $.CmdSetShadingRateImageEnableNV(__functionAddress, commandBuffer.address(), shadingRateImageEnable);
    }

    // --- [ vkCmdSetRepresentativeFragmentTestEnableNV ] ---

    /** {@code void vkCmdSetRepresentativeFragmentTestEnableNV(VkCommandBuffer commandBuffer, VkBool32 representativeFragmentTestEnable)} */
    public static void vkCmdSetRepresentativeFragmentTestEnableNV(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean representativeFragmentTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetRepresentativeFragmentTestEnableNV;
        $.CmdSetRepresentativeFragmentTestEnableNV(__functionAddress, commandBuffer.address(), representativeFragmentTestEnable);
    }

    // --- [ vkCmdSetCoverageReductionModeNV ] ---

    /** {@code void vkCmdSetCoverageReductionModeNV(VkCommandBuffer commandBuffer, VkCoverageReductionModeNV coverageReductionMode)} */
    public static void vkCmdSetCoverageReductionModeNV(VkCommandBuffer commandBuffer, @NativeType("VkCoverageReductionModeNV") int coverageReductionMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCoverageReductionModeNV;
        $.CmdSetCoverageReductionModeNV(__functionAddress, commandBuffer.address(), coverageReductionMode);
    }

    // --- [ vkCmdSetDepthClampRangeEXT ] ---

    /** {@code void vkCmdSetDepthClampRangeEXT(VkCommandBuffer commandBuffer, VkDepthClampModeEXT depthClampMode, VkDepthClampRangeEXT const * pDepthClampRange)} */
    public static void nvkCmdSetDepthClampRangeEXT(VkCommandBuffer commandBuffer, int depthClampMode, long pDepthClampRange) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthClampRangeEXT;
        $.CmdSetDepthClampRangeEXT(__functionAddress, commandBuffer.address(), depthClampMode, pDepthClampRange);
    }

    /** {@code void vkCmdSetDepthClampRangeEXT(VkCommandBuffer commandBuffer, VkDepthClampModeEXT depthClampMode, VkDepthClampRangeEXT const * pDepthClampRange)} */
    public static void vkCmdSetDepthClampRangeEXT(VkCommandBuffer commandBuffer, @NativeType("VkDepthClampModeEXT") int depthClampMode, @Nullable @NativeType("VkDepthClampRangeEXT const *") VkDepthClampRangeEXT pDepthClampRange) {
        nvkCmdSetDepthClampRangeEXT(commandBuffer, depthClampMode, memAddressSafe(pDepthClampRange));
    }

}