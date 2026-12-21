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

public class NVCooperativeVector {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceCooperativeVectorPropertiesNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pPropertyCount, @FFMNullable @FFMPointer long pProperties);
        int ConvertCooperativeVectorMatrixNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        void CmdConvertCooperativeVectorMatrixNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int infoCount, @FFMPointer long pInfos);
    }

    public static final int VK_NV_COOPERATIVE_VECTOR_SPEC_VERSION = 4;

    public static final String VK_NV_COOPERATIVE_VECTOR_EXTENSION_NAME = "VK_NV_cooperative_vector";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_NV   = 1000491000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_NV = 1000491001,
        VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_NV                 = 1000491002,
        VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_NV        = 1000491004;

    public static final int
        VK_COMPONENT_TYPE_FLOAT16_KHR     = 0,
        VK_COMPONENT_TYPE_FLOAT32_KHR     = 1,
        VK_COMPONENT_TYPE_FLOAT64_KHR     = 2,
        VK_COMPONENT_TYPE_SINT8_KHR       = 3,
        VK_COMPONENT_TYPE_SINT16_KHR      = 4,
        VK_COMPONENT_TYPE_SINT32_KHR      = 5,
        VK_COMPONENT_TYPE_SINT64_KHR      = 6,
        VK_COMPONENT_TYPE_UINT8_KHR       = 7,
        VK_COMPONENT_TYPE_UINT16_KHR      = 8,
        VK_COMPONENT_TYPE_UINT32_KHR      = 9,
        VK_COMPONENT_TYPE_UINT64_KHR      = 10,
        VK_COMPONENT_TYPE_SINT8_PACKED_NV = 1000491000,
        VK_COMPONENT_TYPE_UINT8_PACKED_NV = 1000491001,
        VK_COMPONENT_TYPE_FLOAT_E4M3_NV   = 1000491002,
        VK_COMPONENT_TYPE_FLOAT_E5M2_NV   = 1000491003;

    public static final long VK_PIPELINE_STAGE_2_CONVERT_COOPERATIVE_VECTOR_MATRIX_BIT_NV = 0x100000000000L;

    public static final int
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_ROW_MAJOR_NV           = 0,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_COLUMN_MAJOR_NV        = 1,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_INFERENCING_OPTIMAL_NV = 2,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_TRAINING_OPTIMAL_NV    = 3;

    protected NVCooperativeVector() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceCooperativeVectorPropertiesNV ] ---

    /** {@code VkResult vkGetPhysicalDeviceCooperativeVectorPropertiesNV(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkCooperativeVectorPropertiesEXT * pProperties)} */
    public static int nvkGetPhysicalDeviceCooperativeVectorPropertiesNV(VkPhysicalDevice physicalDevice, long pPropertyCount, long pProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceCooperativeVectorPropertiesNV;
        return $.GetPhysicalDeviceCooperativeVectorPropertiesNV(__functionAddress, physicalDevice.address(), pPropertyCount, pProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceCooperativeVectorPropertiesNV(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkCooperativeVectorPropertiesEXT * pProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceCooperativeVectorPropertiesNV(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pPropertyCount, @NativeType("VkCooperativeVectorPropertiesEXT *") VkCooperativeVectorPropertiesEXT.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertyCount, 1);
            checkSafe(pProperties, pPropertyCount.get(pPropertyCount.position()));
        }
        return nvkGetPhysicalDeviceCooperativeVectorPropertiesNV(physicalDevice, memAddress(pPropertyCount), memAddressSafe(pProperties));
    }

    // --- [ vkConvertCooperativeVectorMatrixNV ] ---

    /** {@code VkResult vkConvertCooperativeVectorMatrixNV(VkDevice device, VkConvertCooperativeVectorMatrixInfoEXT const * pInfo)} */
    public static int nvkConvertCooperativeVectorMatrixNV(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkConvertCooperativeVectorMatrixNV;
        return $.ConvertCooperativeVectorMatrixNV(__functionAddress, device.address(), pInfo);
    }

    /** {@code VkResult vkConvertCooperativeVectorMatrixNV(VkDevice device, VkConvertCooperativeVectorMatrixInfoEXT const * pInfo)} */
    public static @NativeType("VkResult") int vkConvertCooperativeVectorMatrixNV(VkDevice device, @NativeType("VkConvertCooperativeVectorMatrixInfoEXT const *") VkConvertCooperativeVectorMatrixInfoEXT pInfo) {
        return nvkConvertCooperativeVectorMatrixNV(device, pInfo.address());
    }

    // --- [ vkCmdConvertCooperativeVectorMatrixNV ] ---

    /** {@code void vkCmdConvertCooperativeVectorMatrixNV(VkCommandBuffer commandBuffer, uint32_t infoCount, VkConvertCooperativeVectorMatrixInfoEXT const * pInfos)} */
    public static void nvkCmdConvertCooperativeVectorMatrixNV(VkCommandBuffer commandBuffer, int infoCount, long pInfos) {
        var __functionAddress = commandBuffer.capabilities().vkCmdConvertCooperativeVectorMatrixNV;
        $.CmdConvertCooperativeVectorMatrixNV(__functionAddress, commandBuffer.address(), infoCount, pInfos);
    }

    /** {@code void vkCmdConvertCooperativeVectorMatrixNV(VkCommandBuffer commandBuffer, uint32_t infoCount, VkConvertCooperativeVectorMatrixInfoEXT const * pInfos)} */
    public static void vkCmdConvertCooperativeVectorMatrixNV(VkCommandBuffer commandBuffer, @NativeType("VkConvertCooperativeVectorMatrixInfoEXT const *") VkConvertCooperativeVectorMatrixInfoEXT.Buffer pInfos) {
        nvkCmdConvertCooperativeVectorMatrixNV(commandBuffer, pInfos.remaining(), pInfos.address());
    }

}