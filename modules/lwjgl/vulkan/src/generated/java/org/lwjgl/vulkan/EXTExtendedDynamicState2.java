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

public class EXTExtendedDynamicState2 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetPatchControlPointsEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int patchControlPoints);
        void CmdSetRasterizerDiscardEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean rasterizerDiscardEnable);
        void CmdSetDepthBiasEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBiasEnable);
        void CmdSetLogicOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int logicOp);
        void CmdSetPrimitiveRestartEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean primitiveRestartEnable);
    }

    public static final int VK_EXT_EXTENDED_DYNAMIC_STATE_2_SPEC_VERSION = 1;

    public static final String VK_EXT_EXTENDED_DYNAMIC_STATE_2_EXTENSION_NAME = "VK_EXT_extended_dynamic_state2";

    public static final int VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTENDED_DYNAMIC_STATE_2_FEATURES_EXT = 1000377000;

    public static final int
        VK_DYNAMIC_STATE_PATCH_CONTROL_POINTS_EXT      = 1000377000,
        VK_DYNAMIC_STATE_RASTERIZER_DISCARD_ENABLE_EXT = 1000377001,
        VK_DYNAMIC_STATE_DEPTH_BIAS_ENABLE_EXT         = 1000377002,
        VK_DYNAMIC_STATE_LOGIC_OP_EXT                  = 1000377003,
        VK_DYNAMIC_STATE_PRIMITIVE_RESTART_ENABLE_EXT  = 1000377004;

    protected EXTExtendedDynamicState2() {
        throw new UnsupportedOperationException();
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

}