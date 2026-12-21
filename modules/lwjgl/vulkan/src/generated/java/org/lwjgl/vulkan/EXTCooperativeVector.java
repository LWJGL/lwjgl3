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

public class EXTCooperativeVector {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceCooperativeVectorPropertiesEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pPropertyCount, @FFMNullable @FFMPointer long pProperties);
        int ConvertCooperativeVectorMatrixEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        void CmdConvertCooperativeVectorMatrixEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int infoCount, @FFMPointer long pInfos);
    }

    public static final int VK_EXT_COOPERATIVE_VECTOR_SPEC_VERSION = 1;

    public static final String VK_EXT_COOPERATIVE_VECTOR_EXTENSION_NAME = "VK_EXT_cooperative_vector";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT = 1000491001,
        VK_STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT                 = 1000491002,
        VK_STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT        = 1000491004,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT   = 1000699000;

    public static final int
        VK_COMPONENT_TYPE_FLOAT16_KHR      = 0,
        VK_COMPONENT_TYPE_FLOAT32_KHR      = 1,
        VK_COMPONENT_TYPE_FLOAT64_KHR      = 2,
        VK_COMPONENT_TYPE_SINT8_KHR        = 3,
        VK_COMPONENT_TYPE_SINT16_KHR       = 4,
        VK_COMPONENT_TYPE_SINT32_KHR       = 5,
        VK_COMPONENT_TYPE_SINT64_KHR       = 6,
        VK_COMPONENT_TYPE_UINT8_KHR        = 7,
        VK_COMPONENT_TYPE_UINT16_KHR       = 8,
        VK_COMPONENT_TYPE_UINT32_KHR       = 9,
        VK_COMPONENT_TYPE_UINT64_KHR       = 10,
        VK_COMPONENT_TYPE_SINT8_PACKED_EXT = 1000491000,
        VK_COMPONENT_TYPE_UINT8_PACKED_EXT = 1000491001,
        VK_COMPONENT_TYPE_FLOAT8_E4M3_EXT  = 1000491002,
        VK_COMPONENT_TYPE_FLOAT8_E5M2_EXT  = 1000491003;

    public static final long VK_PIPELINE_STAGE_2_CONVERT_COOPERATIVE_VECTOR_MATRIX_BIT_EXT = 0x100000000000L;

    public static final int
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_ROW_MAJOR_EXT           = 0,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_COLUMN_MAJOR_EXT        = 1,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_INFERENCING_OPTIMAL_EXT = 2,
        VK_COOPERATIVE_VECTOR_MATRIX_LAYOUT_TRAINING_OPTIMAL_EXT    = 3;

    protected EXTCooperativeVector() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceCooperativeVectorPropertiesEXT ] ---

    /** {@code VkResult vkGetPhysicalDeviceCooperativeVectorPropertiesEXT(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkCooperativeVectorPropertiesEXT * pProperties)} */
    public static int nvkGetPhysicalDeviceCooperativeVectorPropertiesEXT(VkPhysicalDevice physicalDevice, long pPropertyCount, long pProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceCooperativeVectorPropertiesEXT;
        return $.GetPhysicalDeviceCooperativeVectorPropertiesEXT(__functionAddress, physicalDevice.address(), pPropertyCount, pProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceCooperativeVectorPropertiesEXT(VkPhysicalDevice physicalDevice, uint32_t * pPropertyCount, VkCooperativeVectorPropertiesEXT * pProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceCooperativeVectorPropertiesEXT(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pPropertyCount, @NativeType("VkCooperativeVectorPropertiesEXT *") VkCooperativeVectorPropertiesEXT.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertyCount, 1);
            checkSafe(pProperties, pPropertyCount.get(pPropertyCount.position()));
        }
        return nvkGetPhysicalDeviceCooperativeVectorPropertiesEXT(physicalDevice, memAddress(pPropertyCount), memAddressSafe(pProperties));
    }

    // --- [ vkConvertCooperativeVectorMatrixEXT ] ---

    /** {@code VkResult vkConvertCooperativeVectorMatrixEXT(VkDevice device, VkConvertCooperativeVectorMatrixInfoEXT const * pInfo)} */
    public static int nvkConvertCooperativeVectorMatrixEXT(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkConvertCooperativeVectorMatrixEXT;
        return $.ConvertCooperativeVectorMatrixEXT(__functionAddress, device.address(), pInfo);
    }

    /** {@code VkResult vkConvertCooperativeVectorMatrixEXT(VkDevice device, VkConvertCooperativeVectorMatrixInfoEXT const * pInfo)} */
    public static @NativeType("VkResult") int vkConvertCooperativeVectorMatrixEXT(VkDevice device, @NativeType("VkConvertCooperativeVectorMatrixInfoEXT const *") VkConvertCooperativeVectorMatrixInfoEXT pInfo) {
        return nvkConvertCooperativeVectorMatrixEXT(device, pInfo.address());
    }

    // --- [ vkCmdConvertCooperativeVectorMatrixEXT ] ---

    /** {@code void vkCmdConvertCooperativeVectorMatrixEXT(VkCommandBuffer commandBuffer, uint32_t infoCount, VkConvertCooperativeVectorMatrixInfoEXT const * pInfos)} */
    public static void nvkCmdConvertCooperativeVectorMatrixEXT(VkCommandBuffer commandBuffer, int infoCount, long pInfos) {
        var __functionAddress = commandBuffer.capabilities().vkCmdConvertCooperativeVectorMatrixEXT;
        $.CmdConvertCooperativeVectorMatrixEXT(__functionAddress, commandBuffer.address(), infoCount, pInfos);
    }

    /** {@code void vkCmdConvertCooperativeVectorMatrixEXT(VkCommandBuffer commandBuffer, uint32_t infoCount, VkConvertCooperativeVectorMatrixInfoEXT const * pInfos)} */
    public static void vkCmdConvertCooperativeVectorMatrixEXT(VkCommandBuffer commandBuffer, @NativeType("VkConvertCooperativeVectorMatrixInfoEXT const *") VkConvertCooperativeVectorMatrixInfoEXT.Buffer pInfos) {
        nvkCmdConvertCooperativeVectorMatrixEXT(commandBuffer, pInfos.remaining(), pInfos.address());
    }

}