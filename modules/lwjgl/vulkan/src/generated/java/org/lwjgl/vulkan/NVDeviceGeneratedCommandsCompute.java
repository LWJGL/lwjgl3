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

public class NVDeviceGeneratedCommandsCompute {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void GetPipelineIndirectMemoryRequirementsNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMPointer long pMemoryRequirements);
        void CmdUpdatePipelineIndirectBufferNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int pipelineBindPoint, long pipeline);
        long GetPipelineIndirectDeviceAddressNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
    }

    public static final int VK_NV_DEVICE_GENERATED_COMMANDS_COMPUTE_SPEC_VERSION = 2;

    public static final String VK_NV_DEVICE_GENERATED_COMMANDS_COMPUTE_EXTENSION_NAME = "VK_NV_device_generated_commands_compute";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DEVICE_GENERATED_COMMANDS_COMPUTE_FEATURES_NV = 1000428000,
        VK_STRUCTURE_TYPE_COMPUTE_PIPELINE_INDIRECT_BUFFER_INFO_NV                      = 1000428001,
        VK_STRUCTURE_TYPE_PIPELINE_INDIRECT_DEVICE_ADDRESS_INFO_NV                      = 1000428002;

    public static final int
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_PIPELINE_NV = 1000428003,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DISPATCH_NV = 1000428004;

    public static final int VK_DESCRIPTOR_SET_LAYOUT_CREATE_INDIRECT_BINDABLE_BIT_NV = 0x80;

    protected NVDeviceGeneratedCommandsCompute() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPipelineIndirectMemoryRequirementsNV ] ---

    /** {@code void vkGetPipelineIndirectMemoryRequirementsNV(VkDevice device, VkComputePipelineCreateInfo const * pCreateInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void nvkGetPipelineIndirectMemoryRequirementsNV(VkDevice device, long pCreateInfo, long pMemoryRequirements) {
        var __functionAddress = device.capabilities().vkGetPipelineIndirectMemoryRequirementsNV;
        if (CHECKS) {
            VkComputePipelineCreateInfo.validate(pCreateInfo);
        }
        $.GetPipelineIndirectMemoryRequirementsNV(__functionAddress, device.address(), pCreateInfo, pMemoryRequirements);
    }

    /** {@code void vkGetPipelineIndirectMemoryRequirementsNV(VkDevice device, VkComputePipelineCreateInfo const * pCreateInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void vkGetPipelineIndirectMemoryRequirementsNV(VkDevice device, @NativeType("VkComputePipelineCreateInfo const *") VkComputePipelineCreateInfo pCreateInfo, @NativeType("VkMemoryRequirements2 *") VkMemoryRequirements2 pMemoryRequirements) {
        nvkGetPipelineIndirectMemoryRequirementsNV(device, pCreateInfo.address(), pMemoryRequirements.address());
    }

    // --- [ vkCmdUpdatePipelineIndirectBufferNV ] ---

    /** {@code void vkCmdUpdatePipelineIndirectBufferNV(VkCommandBuffer commandBuffer, VkPipelineBindPoint pipelineBindPoint, VkPipeline pipeline)} */
    public static void vkCmdUpdatePipelineIndirectBufferNV(VkCommandBuffer commandBuffer, @NativeType("VkPipelineBindPoint") int pipelineBindPoint, @NativeType("VkPipeline") long pipeline) {
        var __functionAddress = commandBuffer.capabilities().vkCmdUpdatePipelineIndirectBufferNV;
        $.CmdUpdatePipelineIndirectBufferNV(__functionAddress, commandBuffer.address(), pipelineBindPoint, pipeline);
    }

    // --- [ vkGetPipelineIndirectDeviceAddressNV ] ---

    /** {@code VkDeviceAddress vkGetPipelineIndirectDeviceAddressNV(VkDevice device, VkPipelineIndirectDeviceAddressInfoNV const * pInfo)} */
    public static long nvkGetPipelineIndirectDeviceAddressNV(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkGetPipelineIndirectDeviceAddressNV;
        return $.GetPipelineIndirectDeviceAddressNV(__functionAddress, device.address(), pInfo);
    }

    /** {@code VkDeviceAddress vkGetPipelineIndirectDeviceAddressNV(VkDevice device, VkPipelineIndirectDeviceAddressInfoNV const * pInfo)} */
    public static @NativeType("VkDeviceAddress") long vkGetPipelineIndirectDeviceAddressNV(VkDevice device, @NativeType("VkPipelineIndirectDeviceAddressInfoNV const *") VkPipelineIndirectDeviceAddressInfoNV pInfo) {
        return nvkGetPipelineIndirectDeviceAddressNV(device, pInfo.address());
    }

}