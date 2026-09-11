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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTExtendedDynamicState3 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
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
        void CmdSetTessellationDomainOriginEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int domainOrigin);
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
    }

    public static final int VK_EXT_EXTENDED_DYNAMIC_STATE_3_SPEC_VERSION = 2;

    public static final String VK_EXT_EXTENDED_DYNAMIC_STATE_3_EXTENSION_NAME = "VK_EXT_extended_dynamic_state3";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTENDED_DYNAMIC_STATE_3_FEATURES_EXT   = 1000455000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTENDED_DYNAMIC_STATE_3_PROPERTIES_EXT = 1000455001;

    public static final int
        VK_DYNAMIC_STATE_TESSELLATION_DOMAIN_ORIGIN_EXT          = 1000455002,
        VK_DYNAMIC_STATE_DEPTH_CLAMP_ENABLE_EXT                  = 1000455003,
        VK_DYNAMIC_STATE_POLYGON_MODE_EXT                        = 1000455004,
        VK_DYNAMIC_STATE_RASTERIZATION_SAMPLES_EXT               = 1000455005,
        VK_DYNAMIC_STATE_SAMPLE_MASK_EXT                         = 1000455006,
        VK_DYNAMIC_STATE_ALPHA_TO_COVERAGE_ENABLE_EXT            = 1000455007,
        VK_DYNAMIC_STATE_ALPHA_TO_ONE_ENABLE_EXT                 = 1000455008,
        VK_DYNAMIC_STATE_LOGIC_OP_ENABLE_EXT                     = 1000455009,
        VK_DYNAMIC_STATE_COLOR_BLEND_ENABLE_EXT                  = 1000455010,
        VK_DYNAMIC_STATE_COLOR_BLEND_EQUATION_EXT                = 1000455011,
        VK_DYNAMIC_STATE_COLOR_WRITE_MASK_EXT                    = 1000455012,
        VK_DYNAMIC_STATE_RASTERIZATION_STREAM_EXT                = 1000455013,
        VK_DYNAMIC_STATE_CONSERVATIVE_RASTERIZATION_MODE_EXT     = 1000455014,
        VK_DYNAMIC_STATE_EXTRA_PRIMITIVE_OVERESTIMATION_SIZE_EXT = 1000455015,
        VK_DYNAMIC_STATE_DEPTH_CLIP_ENABLE_EXT                   = 1000455016,
        VK_DYNAMIC_STATE_SAMPLE_LOCATIONS_ENABLE_EXT             = 1000455017,
        VK_DYNAMIC_STATE_COLOR_BLEND_ADVANCED_EXT                = 1000455018,
        VK_DYNAMIC_STATE_PROVOKING_VERTEX_MODE_EXT               = 1000455019,
        VK_DYNAMIC_STATE_LINE_RASTERIZATION_MODE_EXT             = 1000455020,
        VK_DYNAMIC_STATE_LINE_STIPPLE_ENABLE_EXT                 = 1000455021,
        VK_DYNAMIC_STATE_DEPTH_CLIP_NEGATIVE_ONE_TO_ONE_EXT      = 1000455022,
        VK_DYNAMIC_STATE_VIEWPORT_W_SCALING_ENABLE_NV            = 1000455023,
        VK_DYNAMIC_STATE_VIEWPORT_SWIZZLE_NV                     = 1000455024,
        VK_DYNAMIC_STATE_COVERAGE_TO_COLOR_ENABLE_NV             = 1000455025,
        VK_DYNAMIC_STATE_COVERAGE_TO_COLOR_LOCATION_NV           = 1000455026,
        VK_DYNAMIC_STATE_COVERAGE_MODULATION_MODE_NV             = 1000455027,
        VK_DYNAMIC_STATE_COVERAGE_MODULATION_TABLE_ENABLE_NV     = 1000455028,
        VK_DYNAMIC_STATE_COVERAGE_MODULATION_TABLE_NV            = 1000455029,
        VK_DYNAMIC_STATE_SHADING_RATE_IMAGE_ENABLE_NV            = 1000455030,
        VK_DYNAMIC_STATE_REPRESENTATIVE_FRAGMENT_TEST_ENABLE_NV  = 1000455031,
        VK_DYNAMIC_STATE_COVERAGE_REDUCTION_MODE_NV              = 1000455032;

    protected EXTExtendedDynamicState3() {
        throw new UnsupportedOperationException();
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

    // --- [ vkCmdSetTessellationDomainOriginEXT ] ---

    /** {@code void vkCmdSetTessellationDomainOriginEXT(VkCommandBuffer commandBuffer, VkTessellationDomainOrigin domainOrigin)} */
    public static void vkCmdSetTessellationDomainOriginEXT(VkCommandBuffer commandBuffer, @NativeType("VkTessellationDomainOrigin") int domainOrigin) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetTessellationDomainOriginEXT;
        $.CmdSetTessellationDomainOriginEXT(__functionAddress, commandBuffer.address(), domainOrigin);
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

}