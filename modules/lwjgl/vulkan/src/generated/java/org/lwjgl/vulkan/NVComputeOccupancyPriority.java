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

public class NVComputeOccupancyPriority {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetComputeOccupancyPriorityNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pParameters);
    }

    public static final int VK_NV_COMPUTE_OCCUPANCY_PRIORITY_SPEC_VERSION = 1;

    public static final String VK_NV_COMPUTE_OCCUPANCY_PRIORITY_EXTENSION_NAME = "VK_NV_compute_occupancy_priority";

    public static final float
        VK_COMPUTE_OCCUPANCY_PRIORITY_LOW_NV    = 0.25f,
        VK_COMPUTE_OCCUPANCY_PRIORITY_NORMAL_NV = 0.50f,
        VK_COMPUTE_OCCUPANCY_PRIORITY_HIGH_NV   = 0.75f;

    public static final int
        VK_STRUCTURE_TYPE_COMPUTE_OCCUPANCY_PRIORITY_PARAMETERS_NV               = 1000645000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COMPUTE_OCCUPANCY_PRIORITY_FEATURES_NV = 1000645001;

    protected NVComputeOccupancyPriority() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetComputeOccupancyPriorityNV ] ---

    /** {@code void vkCmdSetComputeOccupancyPriorityNV(VkCommandBuffer commandBuffer, VkComputeOccupancyPriorityParametersNV const * pParameters)} */
    public static void nvkCmdSetComputeOccupancyPriorityNV(VkCommandBuffer commandBuffer, long pParameters) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetComputeOccupancyPriorityNV;
        $.CmdSetComputeOccupancyPriorityNV(__functionAddress, commandBuffer.address(), pParameters);
    }

    /** {@code void vkCmdSetComputeOccupancyPriorityNV(VkCommandBuffer commandBuffer, VkComputeOccupancyPriorityParametersNV const * pParameters)} */
    public static void vkCmdSetComputeOccupancyPriorityNV(VkCommandBuffer commandBuffer, @NativeType("VkComputeOccupancyPriorityParametersNV const *") VkComputeOccupancyPriorityParametersNV pParameters) {
        nvkCmdSetComputeOccupancyPriorityNV(commandBuffer, pParameters.address());
    }

}