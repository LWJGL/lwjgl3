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

public class KHRCopyCommands2 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdCopyBuffer2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyBufferInfo);
        void CmdCopyImage2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyImageInfo);
        void CmdCopyBufferToImage2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyBufferToImageInfo);
        void CmdCopyImageToBuffer2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyImageToBufferInfo);
        void CmdBlitImage2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pBlitImageInfo);
        void CmdResolveImage2KHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pResolveImageInfo);
    }

    public static final int VK_KHR_COPY_COMMANDS_2_SPEC_VERSION = 1;

    public static final String VK_KHR_COPY_COMMANDS_2_EXTENSION_NAME = "VK_KHR_copy_commands2";

    public static final int
        VK_STRUCTURE_TYPE_COPY_BUFFER_INFO_2_KHR          = 1000337000,
        VK_STRUCTURE_TYPE_COPY_IMAGE_INFO_2_KHR           = 1000337001,
        VK_STRUCTURE_TYPE_COPY_BUFFER_TO_IMAGE_INFO_2_KHR = 1000337002,
        VK_STRUCTURE_TYPE_COPY_IMAGE_TO_BUFFER_INFO_2_KHR = 1000337003,
        VK_STRUCTURE_TYPE_BLIT_IMAGE_INFO_2_KHR           = 1000337004,
        VK_STRUCTURE_TYPE_RESOLVE_IMAGE_INFO_2_KHR        = 1000337005,
        VK_STRUCTURE_TYPE_BUFFER_COPY_2_KHR               = 1000337006,
        VK_STRUCTURE_TYPE_IMAGE_COPY_2_KHR                = 1000337007,
        VK_STRUCTURE_TYPE_IMAGE_BLIT_2_KHR                = 1000337008,
        VK_STRUCTURE_TYPE_BUFFER_IMAGE_COPY_2_KHR         = 1000337009,
        VK_STRUCTURE_TYPE_IMAGE_RESOLVE_2_KHR             = 1000337010;

    protected KHRCopyCommands2() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdCopyBuffer2KHR ] ---

    /** {@code void vkCmdCopyBuffer2KHR(VkCommandBuffer commandBuffer, VkCopyBufferInfo2 const * pCopyBufferInfo)} */
    public static void nvkCmdCopyBuffer2KHR(VkCommandBuffer commandBuffer, long pCopyBufferInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyBuffer2KHR;
        if (CHECKS) {
            VkCopyBufferInfo2.validate(pCopyBufferInfo);
        }
        $.CmdCopyBuffer2KHR(__functionAddress, commandBuffer.address(), pCopyBufferInfo);
    }

    /** {@code void vkCmdCopyBuffer2KHR(VkCommandBuffer commandBuffer, VkCopyBufferInfo2 const * pCopyBufferInfo)} */
    public static void vkCmdCopyBuffer2KHR(VkCommandBuffer commandBuffer, @NativeType("VkCopyBufferInfo2 const *") VkCopyBufferInfo2 pCopyBufferInfo) {
        nvkCmdCopyBuffer2KHR(commandBuffer, pCopyBufferInfo.address());
    }

    // --- [ vkCmdCopyImage2KHR ] ---

    /** {@code void vkCmdCopyImage2KHR(VkCommandBuffer commandBuffer, VkCopyImageInfo2 const * pCopyImageInfo)} */
    public static void nvkCmdCopyImage2KHR(VkCommandBuffer commandBuffer, long pCopyImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyImage2KHR;
        if (CHECKS) {
            VkCopyImageInfo2.validate(pCopyImageInfo);
        }
        $.CmdCopyImage2KHR(__functionAddress, commandBuffer.address(), pCopyImageInfo);
    }

    /** {@code void vkCmdCopyImage2KHR(VkCommandBuffer commandBuffer, VkCopyImageInfo2 const * pCopyImageInfo)} */
    public static void vkCmdCopyImage2KHR(VkCommandBuffer commandBuffer, @NativeType("VkCopyImageInfo2 const *") VkCopyImageInfo2 pCopyImageInfo) {
        nvkCmdCopyImage2KHR(commandBuffer, pCopyImageInfo.address());
    }

    // --- [ vkCmdCopyBufferToImage2KHR ] ---

    /** {@code void vkCmdCopyBufferToImage2KHR(VkCommandBuffer commandBuffer, VkCopyBufferToImageInfo2 const * pCopyBufferToImageInfo)} */
    public static void nvkCmdCopyBufferToImage2KHR(VkCommandBuffer commandBuffer, long pCopyBufferToImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyBufferToImage2KHR;
        if (CHECKS) {
            VkCopyBufferToImageInfo2.validate(pCopyBufferToImageInfo);
        }
        $.CmdCopyBufferToImage2KHR(__functionAddress, commandBuffer.address(), pCopyBufferToImageInfo);
    }

    /** {@code void vkCmdCopyBufferToImage2KHR(VkCommandBuffer commandBuffer, VkCopyBufferToImageInfo2 const * pCopyBufferToImageInfo)} */
    public static void vkCmdCopyBufferToImage2KHR(VkCommandBuffer commandBuffer, @NativeType("VkCopyBufferToImageInfo2 const *") VkCopyBufferToImageInfo2 pCopyBufferToImageInfo) {
        nvkCmdCopyBufferToImage2KHR(commandBuffer, pCopyBufferToImageInfo.address());
    }

    // --- [ vkCmdCopyImageToBuffer2KHR ] ---

    /** {@code void vkCmdCopyImageToBuffer2KHR(VkCommandBuffer commandBuffer, VkCopyImageToBufferInfo2 const * pCopyImageToBufferInfo)} */
    public static void nvkCmdCopyImageToBuffer2KHR(VkCommandBuffer commandBuffer, long pCopyImageToBufferInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyImageToBuffer2KHR;
        if (CHECKS) {
            VkCopyImageToBufferInfo2.validate(pCopyImageToBufferInfo);
        }
        $.CmdCopyImageToBuffer2KHR(__functionAddress, commandBuffer.address(), pCopyImageToBufferInfo);
    }

    /** {@code void vkCmdCopyImageToBuffer2KHR(VkCommandBuffer commandBuffer, VkCopyImageToBufferInfo2 const * pCopyImageToBufferInfo)} */
    public static void vkCmdCopyImageToBuffer2KHR(VkCommandBuffer commandBuffer, @NativeType("VkCopyImageToBufferInfo2 const *") VkCopyImageToBufferInfo2 pCopyImageToBufferInfo) {
        nvkCmdCopyImageToBuffer2KHR(commandBuffer, pCopyImageToBufferInfo.address());
    }

    // --- [ vkCmdBlitImage2KHR ] ---

    /** {@code void vkCmdBlitImage2KHR(VkCommandBuffer commandBuffer, VkBlitImageInfo2 const * pBlitImageInfo)} */
    public static void nvkCmdBlitImage2KHR(VkCommandBuffer commandBuffer, long pBlitImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBlitImage2KHR;
        if (CHECKS) {
            VkBlitImageInfo2.validate(pBlitImageInfo);
        }
        $.CmdBlitImage2KHR(__functionAddress, commandBuffer.address(), pBlitImageInfo);
    }

    /** {@code void vkCmdBlitImage2KHR(VkCommandBuffer commandBuffer, VkBlitImageInfo2 const * pBlitImageInfo)} */
    public static void vkCmdBlitImage2KHR(VkCommandBuffer commandBuffer, @NativeType("VkBlitImageInfo2 const *") VkBlitImageInfo2 pBlitImageInfo) {
        nvkCmdBlitImage2KHR(commandBuffer, pBlitImageInfo.address());
    }

    // --- [ vkCmdResolveImage2KHR ] ---

    /** {@code void vkCmdResolveImage2KHR(VkCommandBuffer commandBuffer, VkResolveImageInfo2 const * pResolveImageInfo)} */
    public static void nvkCmdResolveImage2KHR(VkCommandBuffer commandBuffer, long pResolveImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdResolveImage2KHR;
        if (CHECKS) {
            VkResolveImageInfo2.validate(pResolveImageInfo);
        }
        $.CmdResolveImage2KHR(__functionAddress, commandBuffer.address(), pResolveImageInfo);
    }

    /** {@code void vkCmdResolveImage2KHR(VkCommandBuffer commandBuffer, VkResolveImageInfo2 const * pResolveImageInfo)} */
    public static void vkCmdResolveImage2KHR(VkCommandBuffer commandBuffer, @NativeType("VkResolveImageInfo2 const *") VkResolveImageInfo2 pResolveImageInfo) {
        nvkCmdResolveImage2KHR(commandBuffer, pResolveImageInfo.address());
    }

}