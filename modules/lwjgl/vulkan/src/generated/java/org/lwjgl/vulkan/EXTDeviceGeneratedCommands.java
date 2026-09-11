/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDeviceGeneratedCommands {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void GetGeneratedCommandsMemoryRequirementsEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo, @FFMPointer long pMemoryRequirements);
        void CmdPreprocessGeneratedCommandsEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pGeneratedCommandsInfo, @FFMPointer long stateCommandBuffer);
        void CmdExecuteGeneratedCommandsEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean isPreprocessed, @FFMPointer long pGeneratedCommandsInfo);
        int CreateIndirectCommandsLayoutEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pIndirectCommandsLayout);
        void DestroyIndirectCommandsLayoutEXT(MemorySegment __functionAddress, @FFMPointer long device, long indirectCommandsLayout, @FFMNullable @FFMPointer long pAllocator);
        int CreateIndirectExecutionSetEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pIndirectExecutionSet);
        void DestroyIndirectExecutionSetEXT(MemorySegment __functionAddress, @FFMPointer long device, long indirectExecutionSet, @FFMNullable @FFMPointer long pAllocator);
        void UpdateIndirectExecutionSetPipelineEXT(MemorySegment __functionAddress, @FFMPointer long device, long indirectExecutionSet, @FFMUnsigned int executionSetWriteCount, @FFMPointer long pExecutionSetWrites);
        void UpdateIndirectExecutionSetShaderEXT(MemorySegment __functionAddress, @FFMPointer long device, long indirectExecutionSet, @FFMUnsigned int executionSetWriteCount, @FFMPointer long pExecutionSetWrites);
    }

    public static final int VK_EXT_DEVICE_GENERATED_COMMANDS_SPEC_VERSION = 1;

    public static final String VK_EXT_DEVICE_GENERATED_COMMANDS_EXTENSION_NAME = "VK_EXT_device_generated_commands";

    public static final int VK_SHADER_CREATE_INDIRECT_BINDABLE_BIT_EXT = 0x80;

    public static final long VK_BUFFER_USAGE_2_PREPROCESS_BUFFER_BIT_EXT = 0x80000000L;

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DEVICE_GENERATED_COMMANDS_FEATURES_EXT   = 1000572000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DEVICE_GENERATED_COMMANDS_PROPERTIES_EXT = 1000572001,
        VK_STRUCTURE_TYPE_GENERATED_COMMANDS_MEMORY_REQUIREMENTS_INFO_EXT          = 1000572002,
        VK_STRUCTURE_TYPE_INDIRECT_EXECUTION_SET_CREATE_INFO_EXT                   = 1000572003,
        VK_STRUCTURE_TYPE_GENERATED_COMMANDS_INFO_EXT                              = 1000572004,
        VK_STRUCTURE_TYPE_INDIRECT_COMMANDS_LAYOUT_CREATE_INFO_EXT                 = 1000572006,
        VK_STRUCTURE_TYPE_INDIRECT_COMMANDS_LAYOUT_TOKEN_EXT                       = 1000572007,
        VK_STRUCTURE_TYPE_WRITE_INDIRECT_EXECUTION_SET_PIPELINE_EXT                = 1000572008,
        VK_STRUCTURE_TYPE_WRITE_INDIRECT_EXECUTION_SET_SHADER_EXT                  = 1000572009,
        VK_STRUCTURE_TYPE_INDIRECT_EXECUTION_SET_PIPELINE_INFO_EXT                 = 1000572010,
        VK_STRUCTURE_TYPE_INDIRECT_EXECUTION_SET_SHADER_INFO_EXT                   = 1000572011,
        VK_STRUCTURE_TYPE_INDIRECT_EXECUTION_SET_SHADER_LAYOUT_INFO_EXT            = 1000572012,
        VK_STRUCTURE_TYPE_GENERATED_COMMANDS_PIPELINE_INFO_EXT                     = 1000572013,
        VK_STRUCTURE_TYPE_GENERATED_COMMANDS_SHADER_INFO_EXT                       = 1000572014;

    public static final int
        VK_OBJECT_TYPE_INDIRECT_COMMANDS_LAYOUT_EXT = 1000572000,
        VK_OBJECT_TYPE_INDIRECT_EXECUTION_SET_EXT   = 1000572001;

    public static final long VK_PIPELINE_CREATE_2_INDIRECT_BINDABLE_BIT_EXT = 0x4000000000L;

    public static final int VK_PIPELINE_STAGE_COMMAND_PREPROCESS_BIT_EXT = 0x20000;

    public static final int
        VK_ACCESS_COMMAND_PREPROCESS_READ_BIT_EXT  = 0x20000,
        VK_ACCESS_COMMAND_PREPROCESS_WRITE_BIT_EXT = 0x40000;

    public static final int
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_EXECUTION_SET_EXT      = 0,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_PUSH_CONSTANT_EXT      = 1,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_SEQUENCE_INDEX_EXT     = 2,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_INDEX_BUFFER_EXT       = 3,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_VERTEX_BUFFER_EXT      = 4,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DRAW_INDEXED_EXT       = 5,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DRAW_EXT               = 6,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DRAW_INDEXED_COUNT_EXT = 7,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DRAW_COUNT_EXT         = 8,
        VK_INDIRECT_COMMANDS_TOKEN_TYPE_DISPATCH_EXT           = 9;

    public static final int
        VK_INDIRECT_EXECUTION_SET_INFO_TYPE_PIPELINES_EXT      = 0,
        VK_INDIRECT_EXECUTION_SET_INFO_TYPE_SHADER_OBJECTS_EXT = 1;

    public static final int
        VK_INDIRECT_COMMANDS_LAYOUT_USAGE_EXPLICIT_PREPROCESS_BIT_EXT = 0x1,
        VK_INDIRECT_COMMANDS_LAYOUT_USAGE_UNORDERED_SEQUENCES_BIT_EXT = 0x2;

    public static final int
        VK_INDIRECT_COMMANDS_INPUT_MODE_VULKAN_INDEX_BUFFER_EXT = 0x1,
        VK_INDIRECT_COMMANDS_INPUT_MODE_DXGI_INDEX_BUFFER_EXT   = 0x2;

    protected EXTDeviceGeneratedCommands() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetGeneratedCommandsMemoryRequirementsEXT ] ---

    /** {@code void vkGetGeneratedCommandsMemoryRequirementsEXT(VkDevice device, VkGeneratedCommandsMemoryRequirementsInfoEXT const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void nvkGetGeneratedCommandsMemoryRequirementsEXT(VkDevice device, long pInfo, long pMemoryRequirements) {
        var __functionAddress = device.capabilities().vkGetGeneratedCommandsMemoryRequirementsEXT;
        $.GetGeneratedCommandsMemoryRequirementsEXT(__functionAddress, device.address(), pInfo, pMemoryRequirements);
    }

    /** {@code void vkGetGeneratedCommandsMemoryRequirementsEXT(VkDevice device, VkGeneratedCommandsMemoryRequirementsInfoEXT const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void vkGetGeneratedCommandsMemoryRequirementsEXT(VkDevice device, @NativeType("VkGeneratedCommandsMemoryRequirementsInfoEXT const *") VkGeneratedCommandsMemoryRequirementsInfoEXT pInfo, @NativeType("VkMemoryRequirements2 *") VkMemoryRequirements2 pMemoryRequirements) {
        nvkGetGeneratedCommandsMemoryRequirementsEXT(device, pInfo.address(), pMemoryRequirements.address());
    }

    // --- [ vkCmdPreprocessGeneratedCommandsEXT ] ---

    /** {@code void vkCmdPreprocessGeneratedCommandsEXT(VkCommandBuffer commandBuffer, VkGeneratedCommandsInfoEXT const * pGeneratedCommandsInfo, VkCommandBuffer stateCommandBuffer)} */
    public static void nvkCmdPreprocessGeneratedCommandsEXT(VkCommandBuffer commandBuffer, long pGeneratedCommandsInfo, VkCommandBuffer stateCommandBuffer) {
        var __functionAddress = commandBuffer.capabilities().vkCmdPreprocessGeneratedCommandsEXT;
        $.CmdPreprocessGeneratedCommandsEXT(__functionAddress, commandBuffer.address(), pGeneratedCommandsInfo, stateCommandBuffer.address());
    }

    /** {@code void vkCmdPreprocessGeneratedCommandsEXT(VkCommandBuffer commandBuffer, VkGeneratedCommandsInfoEXT const * pGeneratedCommandsInfo, VkCommandBuffer stateCommandBuffer)} */
    public static void vkCmdPreprocessGeneratedCommandsEXT(VkCommandBuffer commandBuffer, @NativeType("VkGeneratedCommandsInfoEXT const *") VkGeneratedCommandsInfoEXT pGeneratedCommandsInfo, VkCommandBuffer stateCommandBuffer) {
        nvkCmdPreprocessGeneratedCommandsEXT(commandBuffer, pGeneratedCommandsInfo.address(), stateCommandBuffer);
    }

    // --- [ vkCmdExecuteGeneratedCommandsEXT ] ---

    /** {@code void vkCmdExecuteGeneratedCommandsEXT(VkCommandBuffer commandBuffer, VkBool32 isPreprocessed, VkGeneratedCommandsInfoEXT const * pGeneratedCommandsInfo)} */
    public static void nvkCmdExecuteGeneratedCommandsEXT(VkCommandBuffer commandBuffer, int isPreprocessed, long pGeneratedCommandsInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdExecuteGeneratedCommandsEXT;
        $.CmdExecuteGeneratedCommandsEXT(__functionAddress, commandBuffer.address(), isPreprocessed != 0, pGeneratedCommandsInfo);
    }

    /** {@code void vkCmdExecuteGeneratedCommandsEXT(VkCommandBuffer commandBuffer, VkBool32 isPreprocessed, VkGeneratedCommandsInfoEXT const * pGeneratedCommandsInfo)} */
    public static void vkCmdExecuteGeneratedCommandsEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean isPreprocessed, @NativeType("VkGeneratedCommandsInfoEXT const *") VkGeneratedCommandsInfoEXT pGeneratedCommandsInfo) {
        nvkCmdExecuteGeneratedCommandsEXT(commandBuffer, isPreprocessed ? 1 : 0, pGeneratedCommandsInfo.address());
    }

    // --- [ vkCreateIndirectCommandsLayoutEXT ] ---

    /** {@code VkResult vkCreateIndirectCommandsLayoutEXT(VkDevice device, VkIndirectCommandsLayoutCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkIndirectCommandsLayoutEXT * pIndirectCommandsLayout)} */
    public static int nvkCreateIndirectCommandsLayoutEXT(VkDevice device, long pCreateInfo, long pAllocator, long pIndirectCommandsLayout) {
        var __functionAddress = device.capabilities().vkCreateIndirectCommandsLayoutEXT;
        if (CHECKS) {
            VkIndirectCommandsLayoutCreateInfoEXT.validate(pCreateInfo);
        }
        return $.CreateIndirectCommandsLayoutEXT(__functionAddress, device.address(), pCreateInfo, pAllocator, pIndirectCommandsLayout);
    }

    /** {@code VkResult vkCreateIndirectCommandsLayoutEXT(VkDevice device, VkIndirectCommandsLayoutCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkIndirectCommandsLayoutEXT * pIndirectCommandsLayout)} */
    public static @NativeType("VkResult") int vkCreateIndirectCommandsLayoutEXT(VkDevice device, @NativeType("VkIndirectCommandsLayoutCreateInfoEXT const *") VkIndirectCommandsLayoutCreateInfoEXT pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkIndirectCommandsLayoutEXT *") LongBuffer pIndirectCommandsLayout) {
        if (CHECKS) {
            check(pIndirectCommandsLayout, 1);
        }
        return nvkCreateIndirectCommandsLayoutEXT(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pIndirectCommandsLayout));
    }

    // --- [ vkDestroyIndirectCommandsLayoutEXT ] ---

    /** {@code void vkDestroyIndirectCommandsLayoutEXT(VkDevice device, VkIndirectCommandsLayoutEXT indirectCommandsLayout, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyIndirectCommandsLayoutEXT(VkDevice device, long indirectCommandsLayout, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyIndirectCommandsLayoutEXT;
        $.DestroyIndirectCommandsLayoutEXT(__functionAddress, device.address(), indirectCommandsLayout, pAllocator);
    }

    /** {@code void vkDestroyIndirectCommandsLayoutEXT(VkDevice device, VkIndirectCommandsLayoutEXT indirectCommandsLayout, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyIndirectCommandsLayoutEXT(VkDevice device, @NativeType("VkIndirectCommandsLayoutEXT") long indirectCommandsLayout, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyIndirectCommandsLayoutEXT(device, indirectCommandsLayout, memAddressSafe(pAllocator));
    }

    // --- [ vkCreateIndirectExecutionSetEXT ] ---

    /** {@code VkResult vkCreateIndirectExecutionSetEXT(VkDevice device, VkIndirectExecutionSetCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkIndirectExecutionSetEXT * pIndirectExecutionSet)} */
    public static int nvkCreateIndirectExecutionSetEXT(VkDevice device, long pCreateInfo, long pAllocator, long pIndirectExecutionSet) {
        var __functionAddress = device.capabilities().vkCreateIndirectExecutionSetEXT;
        return $.CreateIndirectExecutionSetEXT(__functionAddress, device.address(), pCreateInfo, pAllocator, pIndirectExecutionSet);
    }

    /** {@code VkResult vkCreateIndirectExecutionSetEXT(VkDevice device, VkIndirectExecutionSetCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkIndirectExecutionSetEXT * pIndirectExecutionSet)} */
    public static @NativeType("VkResult") int vkCreateIndirectExecutionSetEXT(VkDevice device, @NativeType("VkIndirectExecutionSetCreateInfoEXT const *") VkIndirectExecutionSetCreateInfoEXT pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkIndirectExecutionSetEXT *") LongBuffer pIndirectExecutionSet) {
        if (CHECKS) {
            check(pIndirectExecutionSet, 1);
        }
        return nvkCreateIndirectExecutionSetEXT(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pIndirectExecutionSet));
    }

    // --- [ vkDestroyIndirectExecutionSetEXT ] ---

    /** {@code void vkDestroyIndirectExecutionSetEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyIndirectExecutionSetEXT(VkDevice device, long indirectExecutionSet, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyIndirectExecutionSetEXT;
        $.DestroyIndirectExecutionSetEXT(__functionAddress, device.address(), indirectExecutionSet, pAllocator);
    }

    /** {@code void vkDestroyIndirectExecutionSetEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyIndirectExecutionSetEXT(VkDevice device, @NativeType("VkIndirectExecutionSetEXT") long indirectExecutionSet, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyIndirectExecutionSetEXT(device, indirectExecutionSet, memAddressSafe(pAllocator));
    }

    // --- [ vkUpdateIndirectExecutionSetPipelineEXT ] ---

    /** {@code void vkUpdateIndirectExecutionSetPipelineEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, uint32_t executionSetWriteCount, VkWriteIndirectExecutionSetPipelineEXT const * pExecutionSetWrites)} */
    public static void nvkUpdateIndirectExecutionSetPipelineEXT(VkDevice device, long indirectExecutionSet, int executionSetWriteCount, long pExecutionSetWrites) {
        var __functionAddress = device.capabilities().vkUpdateIndirectExecutionSetPipelineEXT;
        $.UpdateIndirectExecutionSetPipelineEXT(__functionAddress, device.address(), indirectExecutionSet, executionSetWriteCount, pExecutionSetWrites);
    }

    /** {@code void vkUpdateIndirectExecutionSetPipelineEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, uint32_t executionSetWriteCount, VkWriteIndirectExecutionSetPipelineEXT const * pExecutionSetWrites)} */
    public static void vkUpdateIndirectExecutionSetPipelineEXT(VkDevice device, @NativeType("VkIndirectExecutionSetEXT") long indirectExecutionSet, @NativeType("VkWriteIndirectExecutionSetPipelineEXT const *") VkWriteIndirectExecutionSetPipelineEXT.Buffer pExecutionSetWrites) {
        nvkUpdateIndirectExecutionSetPipelineEXT(device, indirectExecutionSet, pExecutionSetWrites.remaining(), pExecutionSetWrites.address());
    }

    // --- [ vkUpdateIndirectExecutionSetShaderEXT ] ---

    /** {@code void vkUpdateIndirectExecutionSetShaderEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, uint32_t executionSetWriteCount, VkWriteIndirectExecutionSetShaderEXT const * pExecutionSetWrites)} */
    public static void nvkUpdateIndirectExecutionSetShaderEXT(VkDevice device, long indirectExecutionSet, int executionSetWriteCount, long pExecutionSetWrites) {
        var __functionAddress = device.capabilities().vkUpdateIndirectExecutionSetShaderEXT;
        $.UpdateIndirectExecutionSetShaderEXT(__functionAddress, device.address(), indirectExecutionSet, executionSetWriteCount, pExecutionSetWrites);
    }

    /** {@code void vkUpdateIndirectExecutionSetShaderEXT(VkDevice device, VkIndirectExecutionSetEXT indirectExecutionSet, uint32_t executionSetWriteCount, VkWriteIndirectExecutionSetShaderEXT const * pExecutionSetWrites)} */
    public static void vkUpdateIndirectExecutionSetShaderEXT(VkDevice device, @NativeType("VkIndirectExecutionSetEXT") long indirectExecutionSet, @NativeType("VkWriteIndirectExecutionSetShaderEXT const *") VkWriteIndirectExecutionSetShaderEXT.Buffer pExecutionSetWrites) {
        nvkUpdateIndirectExecutionSetShaderEXT(device, indirectExecutionSet, pExecutionSetWrites.remaining(), pExecutionSetWrites.address());
    }

}