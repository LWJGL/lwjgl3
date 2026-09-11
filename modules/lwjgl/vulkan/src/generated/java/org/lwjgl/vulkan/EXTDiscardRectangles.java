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

public class EXTDiscardRectangles {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetDiscardRectangleEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstDiscardRectangle, @FFMUnsigned int discardRectangleCount, @FFMPointer long pDiscardRectangles);
        void CmdSetDiscardRectangleEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean discardRectangleEnable);
        void CmdSetDiscardRectangleModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int discardRectangleMode);
    }

    public static final int VK_EXT_DISCARD_RECTANGLES_SPEC_VERSION = 2;

    public static final String VK_EXT_DISCARD_RECTANGLES_EXTENSION_NAME = "VK_EXT_discard_rectangles";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DISCARD_RECTANGLE_PROPERTIES_EXT = 1000099000,
        VK_STRUCTURE_TYPE_PIPELINE_DISCARD_RECTANGLE_STATE_CREATE_INFO_EXT = 1000099001;

    public static final int
        VK_DYNAMIC_STATE_DISCARD_RECTANGLE_EXT        = 1000099000,
        VK_DYNAMIC_STATE_DISCARD_RECTANGLE_ENABLE_EXT = 1000099001,
        VK_DYNAMIC_STATE_DISCARD_RECTANGLE_MODE_EXT   = 1000099002;

    public static final int
        VK_DISCARD_RECTANGLE_MODE_INCLUSIVE_EXT = 0,
        VK_DISCARD_RECTANGLE_MODE_EXCLUSIVE_EXT = 1;

    protected EXTDiscardRectangles() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetDiscardRectangleEXT ] ---

    /** {@code void vkCmdSetDiscardRectangleEXT(VkCommandBuffer commandBuffer, uint32_t firstDiscardRectangle, uint32_t discardRectangleCount, VkRect2D const * pDiscardRectangles)} */
    public static void nvkCmdSetDiscardRectangleEXT(VkCommandBuffer commandBuffer, int firstDiscardRectangle, int discardRectangleCount, long pDiscardRectangles) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDiscardRectangleEXT;
        $.CmdSetDiscardRectangleEXT(__functionAddress, commandBuffer.address(), firstDiscardRectangle, discardRectangleCount, pDiscardRectangles);
    }

    /** {@code void vkCmdSetDiscardRectangleEXT(VkCommandBuffer commandBuffer, uint32_t firstDiscardRectangle, uint32_t discardRectangleCount, VkRect2D const * pDiscardRectangles)} */
    public static void vkCmdSetDiscardRectangleEXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstDiscardRectangle, @NativeType("VkRect2D const *") VkRect2D.Buffer pDiscardRectangles) {
        nvkCmdSetDiscardRectangleEXT(commandBuffer, firstDiscardRectangle, pDiscardRectangles.remaining(), pDiscardRectangles.address());
    }

    // --- [ vkCmdSetDiscardRectangleEnableEXT ] ---

    /** {@code void vkCmdSetDiscardRectangleEnableEXT(VkCommandBuffer commandBuffer, VkBool32 discardRectangleEnable)} */
    public static void vkCmdSetDiscardRectangleEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean discardRectangleEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDiscardRectangleEnableEXT;
        $.CmdSetDiscardRectangleEnableEXT(__functionAddress, commandBuffer.address(), discardRectangleEnable);
    }

    // --- [ vkCmdSetDiscardRectangleModeEXT ] ---

    /** {@code void vkCmdSetDiscardRectangleModeEXT(VkCommandBuffer commandBuffer, VkDiscardRectangleModeEXT discardRectangleMode)} */
    public static void vkCmdSetDiscardRectangleModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkDiscardRectangleModeEXT") int discardRectangleMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDiscardRectangleModeEXT;
        $.CmdSetDiscardRectangleModeEXT(__functionAddress, commandBuffer.address(), discardRectangleMode);
    }

}