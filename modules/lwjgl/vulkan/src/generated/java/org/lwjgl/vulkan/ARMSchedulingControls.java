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

public class ARMSchedulingControls {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetDispatchParametersARM(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pDispatchParameters);
    }

    public static final int VK_ARM_SCHEDULING_CONTROLS_SPEC_VERSION = 2;

    public static final String VK_ARM_SCHEDULING_CONTROLS_EXTENSION_NAME = "VK_ARM_scheduling_controls";

    public static final int
        VK_STRUCTURE_TYPE_DEVICE_QUEUE_SHADER_CORE_CONTROL_CREATE_INFO_ARM                       = 1000417000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SCHEDULING_CONTROLS_FEATURES_ARM                       = 1000417001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SCHEDULING_CONTROLS_PROPERTIES_ARM                     = 1000417002,
        VK_STRUCTURE_TYPE_DISPATCH_PARAMETERS_ARM                                                = 1000417003,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SCHEDULING_CONTROLS_DISPATCH_PARAMETERS_PROPERTIES_ARM = 1000417004;

    public static final long
        VK_PHYSICAL_DEVICE_SCHEDULING_CONTROLS_SHADER_CORE_COUNT_ARM   = 0x1L,
        VK_PHYSICAL_DEVICE_SCHEDULING_CONTROLS_DISPATCH_PARAMETERS_ARM = 0x2L;

    protected ARMSchedulingControls() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetDispatchParametersARM ] ---

    /** {@code void vkCmdSetDispatchParametersARM(VkCommandBuffer commandBuffer, VkDispatchParametersARM const * pDispatchParameters)} */
    public static void nvkCmdSetDispatchParametersARM(VkCommandBuffer commandBuffer, long pDispatchParameters) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDispatchParametersARM;
        $.CmdSetDispatchParametersARM(__functionAddress, commandBuffer.address(), pDispatchParameters);
    }

    /** {@code void vkCmdSetDispatchParametersARM(VkCommandBuffer commandBuffer, VkDispatchParametersARM const * pDispatchParameters)} */
    public static void vkCmdSetDispatchParametersARM(VkCommandBuffer commandBuffer, @NativeType("VkDispatchParametersARM const *") VkDispatchParametersARM pDispatchParameters) {
        nvkCmdSetDispatchParametersARM(commandBuffer, pDispatchParameters.address());
    }

}