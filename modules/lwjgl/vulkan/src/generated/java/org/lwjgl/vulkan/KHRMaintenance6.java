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

public class KHRMaintenance6 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdBindDescriptorSets2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pBindDescriptorSetsInfo);
        void CmdPushConstants2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pPushConstantsInfo);
        void CmdPushDescriptorSet2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pPushDescriptorSetInfo);
        void CmdPushDescriptorSetWithTemplate2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pPushDescriptorSetWithTemplateInfo);
        void CmdSetDescriptorBufferOffsets2EXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pSetDescriptorBufferOffsetsInfo);
        void CmdBindDescriptorBufferEmbeddedSamplers2EXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pBindDescriptorBufferEmbeddedSamplersInfo);
    }

    public static final int VK_KHR_MAINTENANCE_6_SPEC_VERSION = 1;

    public static final String VK_KHR_MAINTENANCE_6_EXTENSION_NAME = "VK_KHR_maintenance6";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_6_FEATURES_KHR        = 1000545000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_6_PROPERTIES_KHR      = 1000545001,
        VK_STRUCTURE_TYPE_BIND_MEMORY_STATUS_KHR                            = 1000545002,
        VK_STRUCTURE_TYPE_BIND_DESCRIPTOR_SETS_INFO_KHR                     = 1000545003,
        VK_STRUCTURE_TYPE_PUSH_CONSTANTS_INFO_KHR                           = 1000545004,
        VK_STRUCTURE_TYPE_PUSH_DESCRIPTOR_SET_INFO_KHR                      = 1000545005,
        VK_STRUCTURE_TYPE_PUSH_DESCRIPTOR_SET_WITH_TEMPLATE_INFO_KHR        = 1000545006,
        VK_STRUCTURE_TYPE_SET_DESCRIPTOR_BUFFER_OFFSETS_INFO_EXT            = 1000545007,
        VK_STRUCTURE_TYPE_BIND_DESCRIPTOR_BUFFER_EMBEDDED_SAMPLERS_INFO_EXT = 1000545008;

    protected KHRMaintenance6() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdBindDescriptorSets2KHR ] ---

    /** {@code void vkCmdBindDescriptorSets2KHR(VkCommandBuffer commandBuffer, VkBindDescriptorSetsInfo const * pBindDescriptorSetsInfo)} */
    public static void nvkCmdBindDescriptorSets2KHR(VkCommandBuffer commandBuffer, long pBindDescriptorSetsInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindDescriptorSets2KHR;
        if (CHECKS) {
            VkBindDescriptorSetsInfo.validate(pBindDescriptorSetsInfo);
        }
        $.CmdBindDescriptorSets2KHR(__functionAddress, commandBuffer.address(), pBindDescriptorSetsInfo);
    }

    /** {@code void vkCmdBindDescriptorSets2KHR(VkCommandBuffer commandBuffer, VkBindDescriptorSetsInfo const * pBindDescriptorSetsInfo)} */
    public static void vkCmdBindDescriptorSets2KHR(VkCommandBuffer commandBuffer, @NativeType("VkBindDescriptorSetsInfo const *") VkBindDescriptorSetsInfo pBindDescriptorSetsInfo) {
        nvkCmdBindDescriptorSets2KHR(commandBuffer, pBindDescriptorSetsInfo.address());
    }

    // --- [ vkCmdPushConstants2KHR ] ---

    /** {@code void vkCmdPushConstants2KHR(VkCommandBuffer commandBuffer, VkPushConstantsInfo const * pPushConstantsInfo)} */
    public static void nvkCmdPushConstants2KHR(VkCommandBuffer commandBuffer, long pPushConstantsInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdPushConstants2KHR;
        if (CHECKS) {
            VkPushConstantsInfo.validate(pPushConstantsInfo);
        }
        $.CmdPushConstants2KHR(__functionAddress, commandBuffer.address(), pPushConstantsInfo);
    }

    /** {@code void vkCmdPushConstants2KHR(VkCommandBuffer commandBuffer, VkPushConstantsInfo const * pPushConstantsInfo)} */
    public static void vkCmdPushConstants2KHR(VkCommandBuffer commandBuffer, @NativeType("VkPushConstantsInfo const *") VkPushConstantsInfo pPushConstantsInfo) {
        nvkCmdPushConstants2KHR(commandBuffer, pPushConstantsInfo.address());
    }

    // --- [ vkCmdPushDescriptorSet2KHR ] ---

    /** {@code void vkCmdPushDescriptorSet2KHR(VkCommandBuffer commandBuffer, VkPushDescriptorSetInfo const * pPushDescriptorSetInfo)} */
    public static void nvkCmdPushDescriptorSet2KHR(VkCommandBuffer commandBuffer, long pPushDescriptorSetInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdPushDescriptorSet2KHR;
        if (CHECKS) {
            VkPushDescriptorSetInfo.validate(pPushDescriptorSetInfo);
        }
        $.CmdPushDescriptorSet2KHR(__functionAddress, commandBuffer.address(), pPushDescriptorSetInfo);
    }

    /** {@code void vkCmdPushDescriptorSet2KHR(VkCommandBuffer commandBuffer, VkPushDescriptorSetInfo const * pPushDescriptorSetInfo)} */
    public static void vkCmdPushDescriptorSet2KHR(VkCommandBuffer commandBuffer, @NativeType("VkPushDescriptorSetInfo const *") VkPushDescriptorSetInfo pPushDescriptorSetInfo) {
        nvkCmdPushDescriptorSet2KHR(commandBuffer, pPushDescriptorSetInfo.address());
    }

    // --- [ vkCmdPushDescriptorSetWithTemplate2KHR ] ---

    /** {@code void vkCmdPushDescriptorSetWithTemplate2KHR(VkCommandBuffer commandBuffer, VkPushDescriptorSetWithTemplateInfo const * pPushDescriptorSetWithTemplateInfo)} */
    public static void nvkCmdPushDescriptorSetWithTemplate2KHR(VkCommandBuffer commandBuffer, long pPushDescriptorSetWithTemplateInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdPushDescriptorSetWithTemplate2KHR;
        if (CHECKS) {
            VkPushDescriptorSetWithTemplateInfo.validate(pPushDescriptorSetWithTemplateInfo);
        }
        $.CmdPushDescriptorSetWithTemplate2KHR(__functionAddress, commandBuffer.address(), pPushDescriptorSetWithTemplateInfo);
    }

    /** {@code void vkCmdPushDescriptorSetWithTemplate2KHR(VkCommandBuffer commandBuffer, VkPushDescriptorSetWithTemplateInfo const * pPushDescriptorSetWithTemplateInfo)} */
    public static void vkCmdPushDescriptorSetWithTemplate2KHR(VkCommandBuffer commandBuffer, @NativeType("VkPushDescriptorSetWithTemplateInfo const *") VkPushDescriptorSetWithTemplateInfo pPushDescriptorSetWithTemplateInfo) {
        nvkCmdPushDescriptorSetWithTemplate2KHR(commandBuffer, pPushDescriptorSetWithTemplateInfo.address());
    }

    // --- [ vkCmdSetDescriptorBufferOffsets2EXT ] ---

    /** {@code void vkCmdSetDescriptorBufferOffsets2EXT(VkCommandBuffer commandBuffer, VkSetDescriptorBufferOffsetsInfoEXT const * pSetDescriptorBufferOffsetsInfo)} */
    public static void nvkCmdSetDescriptorBufferOffsets2EXT(VkCommandBuffer commandBuffer, long pSetDescriptorBufferOffsetsInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDescriptorBufferOffsets2EXT;
        if (CHECKS) {
            VkSetDescriptorBufferOffsetsInfoEXT.validate(pSetDescriptorBufferOffsetsInfo);
        }
        $.CmdSetDescriptorBufferOffsets2EXT(__functionAddress, commandBuffer.address(), pSetDescriptorBufferOffsetsInfo);
    }

    /** {@code void vkCmdSetDescriptorBufferOffsets2EXT(VkCommandBuffer commandBuffer, VkSetDescriptorBufferOffsetsInfoEXT const * pSetDescriptorBufferOffsetsInfo)} */
    public static void vkCmdSetDescriptorBufferOffsets2EXT(VkCommandBuffer commandBuffer, @NativeType("VkSetDescriptorBufferOffsetsInfoEXT const *") VkSetDescriptorBufferOffsetsInfoEXT pSetDescriptorBufferOffsetsInfo) {
        nvkCmdSetDescriptorBufferOffsets2EXT(commandBuffer, pSetDescriptorBufferOffsetsInfo.address());
    }

    // --- [ vkCmdBindDescriptorBufferEmbeddedSamplers2EXT ] ---

    /** {@code void vkCmdBindDescriptorBufferEmbeddedSamplers2EXT(VkCommandBuffer commandBuffer, VkBindDescriptorBufferEmbeddedSamplersInfoEXT const * pBindDescriptorBufferEmbeddedSamplersInfo)} */
    public static void nvkCmdBindDescriptorBufferEmbeddedSamplers2EXT(VkCommandBuffer commandBuffer, long pBindDescriptorBufferEmbeddedSamplersInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindDescriptorBufferEmbeddedSamplers2EXT;
        $.CmdBindDescriptorBufferEmbeddedSamplers2EXT(__functionAddress, commandBuffer.address(), pBindDescriptorBufferEmbeddedSamplersInfo);
    }

    /** {@code void vkCmdBindDescriptorBufferEmbeddedSamplers2EXT(VkCommandBuffer commandBuffer, VkBindDescriptorBufferEmbeddedSamplersInfoEXT const * pBindDescriptorBufferEmbeddedSamplersInfo)} */
    public static void vkCmdBindDescriptorBufferEmbeddedSamplers2EXT(VkCommandBuffer commandBuffer, @NativeType("VkBindDescriptorBufferEmbeddedSamplersInfoEXT const *") VkBindDescriptorBufferEmbeddedSamplersInfoEXT pBindDescriptorBufferEmbeddedSamplersInfo) {
        nvkCmdBindDescriptorBufferEmbeddedSamplers2EXT(commandBuffer, pBindDescriptorBufferEmbeddedSamplersInfo.address());
    }

}