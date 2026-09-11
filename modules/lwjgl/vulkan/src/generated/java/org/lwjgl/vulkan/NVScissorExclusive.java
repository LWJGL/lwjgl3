/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NVScissorExclusive {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetExclusiveScissorEnableNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstExclusiveScissor, @FFMUnsigned int exclusiveScissorCount, @FFMPointer long pExclusiveScissorEnables);
        void CmdSetExclusiveScissorNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstExclusiveScissor, @FFMUnsigned int exclusiveScissorCount, @FFMPointer long pExclusiveScissors);
    }

    public static final int VK_NV_SCISSOR_EXCLUSIVE_SPEC_VERSION = 2;

    public static final String VK_NV_SCISSOR_EXCLUSIVE_EXTENSION_NAME = "VK_NV_scissor_exclusive";

    public static final int
        VK_STRUCTURE_TYPE_PIPELINE_VIEWPORT_EXCLUSIVE_SCISSOR_STATE_CREATE_INFO_NV = 1000205000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXCLUSIVE_SCISSOR_FEATURES_NV            = 1000205002;

    public static final int
        VK_DYNAMIC_STATE_EXCLUSIVE_SCISSOR_ENABLE_NV = 1000205000,
        VK_DYNAMIC_STATE_EXCLUSIVE_SCISSOR_NV        = 1000205001;

    protected NVScissorExclusive() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetExclusiveScissorEnableNV ] ---

    /** {@code void vkCmdSetExclusiveScissorEnableNV(VkCommandBuffer commandBuffer, uint32_t firstExclusiveScissor, uint32_t exclusiveScissorCount, VkBool32 const * pExclusiveScissorEnables)} */
    public static void nvkCmdSetExclusiveScissorEnableNV(VkCommandBuffer commandBuffer, int firstExclusiveScissor, int exclusiveScissorCount, long pExclusiveScissorEnables) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetExclusiveScissorEnableNV;
        $.CmdSetExclusiveScissorEnableNV(__functionAddress, commandBuffer.address(), firstExclusiveScissor, exclusiveScissorCount, pExclusiveScissorEnables);
    }

    /** {@code void vkCmdSetExclusiveScissorEnableNV(VkCommandBuffer commandBuffer, uint32_t firstExclusiveScissor, uint32_t exclusiveScissorCount, VkBool32 const * pExclusiveScissorEnables)} */
    public static void vkCmdSetExclusiveScissorEnableNV(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstExclusiveScissor, @NativeType("VkBool32 const *") IntBuffer pExclusiveScissorEnables) {
        nvkCmdSetExclusiveScissorEnableNV(commandBuffer, firstExclusiveScissor, pExclusiveScissorEnables.remaining(), memAddress(pExclusiveScissorEnables));
    }

    // --- [ vkCmdSetExclusiveScissorNV ] ---

    /** {@code void vkCmdSetExclusiveScissorNV(VkCommandBuffer commandBuffer, uint32_t firstExclusiveScissor, uint32_t exclusiveScissorCount, VkRect2D const * pExclusiveScissors)} */
    public static void nvkCmdSetExclusiveScissorNV(VkCommandBuffer commandBuffer, int firstExclusiveScissor, int exclusiveScissorCount, long pExclusiveScissors) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetExclusiveScissorNV;
        $.CmdSetExclusiveScissorNV(__functionAddress, commandBuffer.address(), firstExclusiveScissor, exclusiveScissorCount, pExclusiveScissors);
    }

    /** {@code void vkCmdSetExclusiveScissorNV(VkCommandBuffer commandBuffer, uint32_t firstExclusiveScissor, uint32_t exclusiveScissorCount, VkRect2D const * pExclusiveScissors)} */
    public static void vkCmdSetExclusiveScissorNV(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstExclusiveScissor, @NativeType("VkRect2D const *") VkRect2D.Buffer pExclusiveScissors) {
        nvkCmdSetExclusiveScissorNV(commandBuffer, firstExclusiveScissor, pExclusiveScissors.remaining(), pExclusiveScissors.address());
    }

}