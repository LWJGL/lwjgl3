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

public class KHRLineRasterization {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetLineStippleKHR(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int lineStippleFactor, @FFMUnsigned short lineStipplePattern);
    }

    public static final int VK_KHR_LINE_RASTERIZATION_SPEC_VERSION = 1;

    public static final String VK_KHR_LINE_RASTERIZATION_EXTENSION_NAME = "VK_KHR_line_rasterization";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_LINE_RASTERIZATION_FEATURES_KHR   = 1000259000,
        VK_STRUCTURE_TYPE_PIPELINE_RASTERIZATION_LINE_STATE_CREATE_INFO_KHR = 1000259001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_LINE_RASTERIZATION_PROPERTIES_KHR = 1000259002;

    public static final int VK_DYNAMIC_STATE_LINE_STIPPLE_KHR = 1000259000;

    public static final int
        VK_LINE_RASTERIZATION_MODE_DEFAULT_KHR            = 0,
        VK_LINE_RASTERIZATION_MODE_RECTANGULAR_KHR        = 1,
        VK_LINE_RASTERIZATION_MODE_BRESENHAM_KHR          = 2,
        VK_LINE_RASTERIZATION_MODE_RECTANGULAR_SMOOTH_KHR = 3;

    protected KHRLineRasterization() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetLineStippleKHR ] ---

    /** {@code void vkCmdSetLineStippleKHR(VkCommandBuffer commandBuffer, uint32_t lineStippleFactor, uint16_t lineStipplePattern)} */
    public static void vkCmdSetLineStippleKHR(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int lineStippleFactor, @NativeType("uint16_t") short lineStipplePattern) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetLineStippleKHR;
        $.CmdSetLineStippleKHR(__functionAddress, commandBuffer.address(), lineStippleFactor, lineStipplePattern);
    }

}