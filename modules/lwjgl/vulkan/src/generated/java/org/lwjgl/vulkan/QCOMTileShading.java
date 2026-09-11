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

public class QCOMTileShading {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdDispatchTileQCOM(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pDispatchTileInfo);
        void CmdBeginPerTileExecutionQCOM(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pPerTileBeginInfo);
        void CmdEndPerTileExecutionQCOM(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pPerTileEndInfo);
    }

    public static final int VK_QCOM_TILE_SHADING_SPEC_VERSION = 2;

    public static final String VK_QCOM_TILE_SHADING_EXTENSION_NAME = "VK_QCOM_tile_shading";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TILE_SHADING_FEATURES_QCOM   = 1000309000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TILE_SHADING_PROPERTIES_QCOM = 1000309001,
        VK_STRUCTURE_TYPE_RENDER_PASS_TILE_SHADING_CREATE_INFO_QCOM    = 1000309002,
        VK_STRUCTURE_TYPE_PER_TILE_BEGIN_INFO_QCOM                     = 1000309003,
        VK_STRUCTURE_TYPE_PER_TILE_END_INFO_QCOM                       = 1000309004,
        VK_STRUCTURE_TYPE_DISPATCH_TILE_INFO_QCOM                      = 1000309005;

    public static final long
        VK_ACCESS_2_SHADER_TILE_ATTACHMENT_READ_BIT_QCOM  = 0x8000000000000L,
        VK_ACCESS_2_SHADER_TILE_ATTACHMENT_WRITE_BIT_QCOM = 0x10000000000000L;

    public static final int VK_SUBPASS_DESCRIPTION_TILE_SHADING_APRON_BIT_QCOM = 0x100;

    public static final int
        VK_TILE_SHADING_RENDER_PASS_ENABLE_BIT_QCOM             = 0x1,
        VK_TILE_SHADING_RENDER_PASS_PER_TILE_EXECUTION_BIT_QCOM = 0x2;

    protected QCOMTileShading() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdDispatchTileQCOM ] ---

    /** {@code void vkCmdDispatchTileQCOM(VkCommandBuffer commandBuffer, VkDispatchTileInfoQCOM const * pDispatchTileInfo)} */
    public static void nvkCmdDispatchTileQCOM(VkCommandBuffer commandBuffer, long pDispatchTileInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDispatchTileQCOM;
        $.CmdDispatchTileQCOM(__functionAddress, commandBuffer.address(), pDispatchTileInfo);
    }

    /** {@code void vkCmdDispatchTileQCOM(VkCommandBuffer commandBuffer, VkDispatchTileInfoQCOM const * pDispatchTileInfo)} */
    public static void vkCmdDispatchTileQCOM(VkCommandBuffer commandBuffer, @NativeType("VkDispatchTileInfoQCOM const *") VkDispatchTileInfoQCOM pDispatchTileInfo) {
        nvkCmdDispatchTileQCOM(commandBuffer, pDispatchTileInfo.address());
    }

    // --- [ vkCmdBeginPerTileExecutionQCOM ] ---

    /** {@code void vkCmdBeginPerTileExecutionQCOM(VkCommandBuffer commandBuffer, VkPerTileBeginInfoQCOM const * pPerTileBeginInfo)} */
    public static void nvkCmdBeginPerTileExecutionQCOM(VkCommandBuffer commandBuffer, long pPerTileBeginInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginPerTileExecutionQCOM;
        $.CmdBeginPerTileExecutionQCOM(__functionAddress, commandBuffer.address(), pPerTileBeginInfo);
    }

    /** {@code void vkCmdBeginPerTileExecutionQCOM(VkCommandBuffer commandBuffer, VkPerTileBeginInfoQCOM const * pPerTileBeginInfo)} */
    public static void vkCmdBeginPerTileExecutionQCOM(VkCommandBuffer commandBuffer, @NativeType("VkPerTileBeginInfoQCOM const *") VkPerTileBeginInfoQCOM pPerTileBeginInfo) {
        nvkCmdBeginPerTileExecutionQCOM(commandBuffer, pPerTileBeginInfo.address());
    }

    // --- [ vkCmdEndPerTileExecutionQCOM ] ---

    /** {@code void vkCmdEndPerTileExecutionQCOM(VkCommandBuffer commandBuffer, VkPerTileEndInfoQCOM const * pPerTileEndInfo)} */
    public static void nvkCmdEndPerTileExecutionQCOM(VkCommandBuffer commandBuffer, long pPerTileEndInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdEndPerTileExecutionQCOM;
        $.CmdEndPerTileExecutionQCOM(__functionAddress, commandBuffer.address(), pPerTileEndInfo);
    }

    /** {@code void vkCmdEndPerTileExecutionQCOM(VkCommandBuffer commandBuffer, VkPerTileEndInfoQCOM const * pPerTileEndInfo)} */
    public static void vkCmdEndPerTileExecutionQCOM(VkCommandBuffer commandBuffer, @NativeType("VkPerTileEndInfoQCOM const *") VkPerTileEndInfoQCOM pPerTileEndInfo) {
        nvkCmdEndPerTileExecutionQCOM(commandBuffer, pPerTileEndInfo.address());
    }

}