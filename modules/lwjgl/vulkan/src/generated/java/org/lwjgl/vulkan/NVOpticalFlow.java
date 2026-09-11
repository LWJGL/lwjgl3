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

public class NVOpticalFlow {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceOpticalFlowImageFormatsNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pOpticalFlowImageFormatInfo, @FFMPointer long pFormatCount, @FFMNullable @FFMPointer long pImageFormatProperties);
        int CreateOpticalFlowSessionNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pSession);
        void DestroyOpticalFlowSessionNV(MemorySegment __functionAddress, @FFMPointer long device, long session, @FFMNullable @FFMPointer long pAllocator);
        int BindOpticalFlowSessionImageNV(MemorySegment __functionAddress, @FFMPointer long device, long session, @FFMUnsigned int bindingPoint, long view, @FFMUnsigned int layout);
        void CmdOpticalFlowExecuteNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long session, @FFMPointer long pExecuteInfo);
    }

    public static final int VK_NV_OPTICAL_FLOW_SPEC_VERSION = 1;

    public static final String VK_NV_OPTICAL_FLOW_EXTENSION_NAME = "VK_NV_optical_flow";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_OPTICAL_FLOW_FEATURES_NV         = 1000464000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_OPTICAL_FLOW_PROPERTIES_NV       = 1000464001,
        VK_STRUCTURE_TYPE_OPTICAL_FLOW_IMAGE_FORMAT_INFO_NV                = 1000464002,
        VK_STRUCTURE_TYPE_OPTICAL_FLOW_IMAGE_FORMAT_PROPERTIES_NV          = 1000464003,
        VK_STRUCTURE_TYPE_OPTICAL_FLOW_SESSION_CREATE_INFO_NV              = 1000464004,
        VK_STRUCTURE_TYPE_OPTICAL_FLOW_EXECUTE_INFO_NV                     = 1000464005,
        VK_STRUCTURE_TYPE_OPTICAL_FLOW_SESSION_CREATE_PRIVATE_DATA_INFO_NV = 1000464010;

    public static final int
        VK_FORMAT_R16G16_SFIXED5_NV = 1000464000,
        VK_FORMAT_R16G16_S10_5_NV   = 1000464000;

    public static final int VK_OBJECT_TYPE_OPTICAL_FLOW_SESSION_NV = 1000464000;

    public static final int VK_QUEUE_OPTICAL_FLOW_BIT_NV = 0x100;

    public static final long VK_PIPELINE_STAGE_2_OPTICAL_FLOW_BIT_NV = 0x20000000L;

    public static final long
        VK_ACCESS_2_OPTICAL_FLOW_READ_BIT_NV  = 0x40000000000L,
        VK_ACCESS_2_OPTICAL_FLOW_WRITE_BIT_NV = 0x80000000000L;

    public static final long
        VK_FORMAT_FEATURE_2_OPTICAL_FLOW_IMAGE_BIT_NV  = 0x10000000000L,
        VK_FORMAT_FEATURE_2_OPTICAL_FLOW_VECTOR_BIT_NV = 0x20000000000L,
        VK_FORMAT_FEATURE_2_OPTICAL_FLOW_COST_BIT_NV   = 0x40000000000L;

    public static final int
        VK_OPTICAL_FLOW_USAGE_UNKNOWN_NV         = 0,
        VK_OPTICAL_FLOW_USAGE_INPUT_BIT_NV       = 0x1,
        VK_OPTICAL_FLOW_USAGE_OUTPUT_BIT_NV      = 0x2,
        VK_OPTICAL_FLOW_USAGE_HINT_BIT_NV        = 0x4,
        VK_OPTICAL_FLOW_USAGE_COST_BIT_NV        = 0x8,
        VK_OPTICAL_FLOW_USAGE_GLOBAL_FLOW_BIT_NV = 0x10;

    public static final int
        VK_OPTICAL_FLOW_GRID_SIZE_UNKNOWN_NV = 0,
        VK_OPTICAL_FLOW_GRID_SIZE_1X1_BIT_NV = 0x1,
        VK_OPTICAL_FLOW_GRID_SIZE_2X2_BIT_NV = 0x2,
        VK_OPTICAL_FLOW_GRID_SIZE_4X4_BIT_NV = 0x4,
        VK_OPTICAL_FLOW_GRID_SIZE_8X8_BIT_NV = 0x8;

    public static final int
        VK_OPTICAL_FLOW_PERFORMANCE_LEVEL_UNKNOWN_NV = 0,
        VK_OPTICAL_FLOW_PERFORMANCE_LEVEL_SLOW_NV    = 1,
        VK_OPTICAL_FLOW_PERFORMANCE_LEVEL_MEDIUM_NV  = 2,
        VK_OPTICAL_FLOW_PERFORMANCE_LEVEL_FAST_NV    = 3;

    public static final int
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_UNKNOWN_NV              = 0,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_INPUT_NV                = 1,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_REFERENCE_NV            = 2,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_HINT_NV                 = 3,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_FLOW_VECTOR_NV          = 4,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_BACKWARD_FLOW_VECTOR_NV = 5,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_COST_NV                 = 6,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_BACKWARD_COST_NV        = 7,
        VK_OPTICAL_FLOW_SESSION_BINDING_POINT_GLOBAL_FLOW_NV          = 8;

    public static final int
        VK_OPTICAL_FLOW_SESSION_CREATE_ENABLE_HINT_BIT_NV        = 0x1,
        VK_OPTICAL_FLOW_SESSION_CREATE_ENABLE_COST_BIT_NV        = 0x2,
        VK_OPTICAL_FLOW_SESSION_CREATE_ENABLE_GLOBAL_FLOW_BIT_NV = 0x4,
        VK_OPTICAL_FLOW_SESSION_CREATE_ALLOW_REGIONS_BIT_NV      = 0x8,
        VK_OPTICAL_FLOW_SESSION_CREATE_BOTH_DIRECTIONS_BIT_NV    = 0x10;

    public static final int VK_OPTICAL_FLOW_EXECUTE_DISABLE_TEMPORAL_HINTS_BIT_NV = 0x1;

    protected NVOpticalFlow() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceOpticalFlowImageFormatsNV ] ---

    /** {@code VkResult vkGetPhysicalDeviceOpticalFlowImageFormatsNV(VkPhysicalDevice physicalDevice, VkOpticalFlowImageFormatInfoNV const * pOpticalFlowImageFormatInfo, uint32_t * pFormatCount, VkOpticalFlowImageFormatPropertiesNV * pImageFormatProperties)} */
    public static int nvkGetPhysicalDeviceOpticalFlowImageFormatsNV(VkPhysicalDevice physicalDevice, long pOpticalFlowImageFormatInfo, long pFormatCount, long pImageFormatProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceOpticalFlowImageFormatsNV;
        return $.GetPhysicalDeviceOpticalFlowImageFormatsNV(__functionAddress, physicalDevice.address(), pOpticalFlowImageFormatInfo, pFormatCount, pImageFormatProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceOpticalFlowImageFormatsNV(VkPhysicalDevice physicalDevice, VkOpticalFlowImageFormatInfoNV const * pOpticalFlowImageFormatInfo, uint32_t * pFormatCount, VkOpticalFlowImageFormatPropertiesNV * pImageFormatProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceOpticalFlowImageFormatsNV(VkPhysicalDevice physicalDevice, @NativeType("VkOpticalFlowImageFormatInfoNV const *") VkOpticalFlowImageFormatInfoNV pOpticalFlowImageFormatInfo, @NativeType("uint32_t *") IntBuffer pFormatCount, @NativeType("VkOpticalFlowImageFormatPropertiesNV *") VkOpticalFlowImageFormatPropertiesNV.@Nullable Buffer pImageFormatProperties) {
        if (CHECKS) {
            check(pFormatCount, 1);
            checkSafe(pImageFormatProperties, pFormatCount.get(pFormatCount.position()));
        }
        return nvkGetPhysicalDeviceOpticalFlowImageFormatsNV(physicalDevice, pOpticalFlowImageFormatInfo.address(), memAddress(pFormatCount), memAddressSafe(pImageFormatProperties));
    }

    // --- [ vkCreateOpticalFlowSessionNV ] ---

    /** {@code VkResult vkCreateOpticalFlowSessionNV(VkDevice device, VkOpticalFlowSessionCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkOpticalFlowSessionNV * pSession)} */
    public static int nvkCreateOpticalFlowSessionNV(VkDevice device, long pCreateInfo, long pAllocator, long pSession) {
        var __functionAddress = device.capabilities().vkCreateOpticalFlowSessionNV;
        return $.CreateOpticalFlowSessionNV(__functionAddress, device.address(), pCreateInfo, pAllocator, pSession);
    }

    /** {@code VkResult vkCreateOpticalFlowSessionNV(VkDevice device, VkOpticalFlowSessionCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkOpticalFlowSessionNV * pSession)} */
    public static @NativeType("VkResult") int vkCreateOpticalFlowSessionNV(VkDevice device, @NativeType("VkOpticalFlowSessionCreateInfoNV const *") VkOpticalFlowSessionCreateInfoNV pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkOpticalFlowSessionNV *") LongBuffer pSession) {
        if (CHECKS) {
            check(pSession, 1);
        }
        return nvkCreateOpticalFlowSessionNV(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pSession));
    }

    // --- [ vkDestroyOpticalFlowSessionNV ] ---

    /** {@code void vkDestroyOpticalFlowSessionNV(VkDevice device, VkOpticalFlowSessionNV session, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyOpticalFlowSessionNV(VkDevice device, long session, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyOpticalFlowSessionNV;
        $.DestroyOpticalFlowSessionNV(__functionAddress, device.address(), session, pAllocator);
    }

    /** {@code void vkDestroyOpticalFlowSessionNV(VkDevice device, VkOpticalFlowSessionNV session, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyOpticalFlowSessionNV(VkDevice device, @NativeType("VkOpticalFlowSessionNV") long session, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyOpticalFlowSessionNV(device, session, memAddressSafe(pAllocator));
    }

    // --- [ vkBindOpticalFlowSessionImageNV ] ---

    /** {@code VkResult vkBindOpticalFlowSessionImageNV(VkDevice device, VkOpticalFlowSessionNV session, VkOpticalFlowSessionBindingPointNV bindingPoint, VkImageView view, VkImageLayout layout)} */
    public static @NativeType("VkResult") int vkBindOpticalFlowSessionImageNV(VkDevice device, @NativeType("VkOpticalFlowSessionNV") long session, @NativeType("VkOpticalFlowSessionBindingPointNV") int bindingPoint, @NativeType("VkImageView") long view, @NativeType("VkImageLayout") int layout) {
        var __functionAddress = device.capabilities().vkBindOpticalFlowSessionImageNV;
        return $.BindOpticalFlowSessionImageNV(__functionAddress, device.address(), session, bindingPoint, view, layout);
    }

    // --- [ vkCmdOpticalFlowExecuteNV ] ---

    /** {@code void vkCmdOpticalFlowExecuteNV(VkCommandBuffer commandBuffer, VkOpticalFlowSessionNV session, VkOpticalFlowExecuteInfoNV const * pExecuteInfo)} */
    public static void nvkCmdOpticalFlowExecuteNV(VkCommandBuffer commandBuffer, long session, long pExecuteInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdOpticalFlowExecuteNV;
        if (CHECKS) {
            VkOpticalFlowExecuteInfoNV.validate(pExecuteInfo);
        }
        $.CmdOpticalFlowExecuteNV(__functionAddress, commandBuffer.address(), session, pExecuteInfo);
    }

    /** {@code void vkCmdOpticalFlowExecuteNV(VkCommandBuffer commandBuffer, VkOpticalFlowSessionNV session, VkOpticalFlowExecuteInfoNV const * pExecuteInfo)} */
    public static void vkCmdOpticalFlowExecuteNV(VkCommandBuffer commandBuffer, @NativeType("VkOpticalFlowSessionNV") long session, @NativeType("VkOpticalFlowExecuteInfoNV const *") VkOpticalFlowExecuteInfoNV pExecuteInfo) {
        nvkCmdOpticalFlowExecuteNV(commandBuffer, session, pExecuteInfo.address());
    }

}