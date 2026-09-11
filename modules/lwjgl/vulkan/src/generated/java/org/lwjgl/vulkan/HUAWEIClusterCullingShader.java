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

public class HUAWEIClusterCullingShader {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdDrawClusterHUAWEI(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int groupCountX, @FFMUnsigned int groupCountY, @FFMUnsigned int groupCountZ);
        void CmdDrawClusterIndirectHUAWEI(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long buffer, long offset);
    }

    public static final int VK_HUAWEI_CLUSTER_CULLING_SHADER_SPEC_VERSION = 3;

    public static final String VK_HUAWEI_CLUSTER_CULLING_SHADER_EXTENSION_NAME = "VK_HUAWEI_cluster_culling_shader";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CLUSTER_CULLING_SHADER_FEATURES_HUAWEI     = 1000404000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CLUSTER_CULLING_SHADER_PROPERTIES_HUAWEI   = 1000404001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CLUSTER_CULLING_SHADER_VRS_FEATURES_HUAWEI = 1000404002;

    public static final long VK_PIPELINE_STAGE_2_CLUSTER_CULLING_SHADER_BIT_HUAWEI = 0x20000000000L;

    public static final int VK_SHADER_STAGE_CLUSTER_CULLING_BIT_HUAWEI = 0x80000;

    public static final int VK_QUERY_PIPELINE_STATISTIC_CLUSTER_CULLING_SHADER_INVOCATIONS_BIT_HUAWEI = 0x2000;

    protected HUAWEIClusterCullingShader() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdDrawClusterHUAWEI ] ---

    /** {@code void vkCmdDrawClusterHUAWEI(VkCommandBuffer commandBuffer, uint32_t groupCountX, uint32_t groupCountY, uint32_t groupCountZ)} */
    public static void vkCmdDrawClusterHUAWEI(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int groupCountX, @NativeType("uint32_t") int groupCountY, @NativeType("uint32_t") int groupCountZ) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDrawClusterHUAWEI;
        $.CmdDrawClusterHUAWEI(__functionAddress, commandBuffer.address(), groupCountX, groupCountY, groupCountZ);
    }

    // --- [ vkCmdDrawClusterIndirectHUAWEI ] ---

    /** {@code void vkCmdDrawClusterIndirectHUAWEI(VkCommandBuffer commandBuffer, VkBuffer buffer, VkDeviceSize offset)} */
    public static void vkCmdDrawClusterIndirectHUAWEI(VkCommandBuffer commandBuffer, @NativeType("VkBuffer") long buffer, @NativeType("VkDeviceSize") long offset) {
        var __functionAddress = commandBuffer.capabilities().vkCmdDrawClusterIndirectHUAWEI;
        $.CmdDrawClusterIndirectHUAWEI(__functionAddress, commandBuffer.address(), buffer, offset);
    }

}