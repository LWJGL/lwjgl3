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

public class ARMShaderInstrumentation {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int EnumeratePhysicalDeviceShaderInstrumentationMetricsARM(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pDescriptionCount, @FFMNullable @FFMPointer long pDescriptions);
        int CreateShaderInstrumentationARM(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pInstrumentation);
        void DestroyShaderInstrumentationARM(MemorySegment __functionAddress, @FFMPointer long device, long instrumentation, @FFMNullable @FFMPointer long pAllocator);
        void CmdBeginShaderInstrumentationARM(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long instrumentation);
        void CmdEndShaderInstrumentationARM(MemorySegment __functionAddress, @FFMPointer long commandBuffer);
        int GetShaderInstrumentationValuesARM(MemorySegment __functionAddress, @FFMPointer long device, long instrumentation, @FFMPointer long pMetricBlockCount, @FFMNullable @FFMPointer long pMetricValues, @FFMUnsigned int flags);
        void ClearShaderInstrumentationMetricsARM(MemorySegment __functionAddress, @FFMPointer long device, long instrumentation);
    }

    public static final int VK_ARM_SHADER_INSTRUMENTATION_SPEC_VERSION = 1;

    public static final String VK_ARM_SHADER_INSTRUMENTATION_EXTENSION_NAME = "VK_ARM_shader_instrumentation";

    public static final int VK_OBJECT_TYPE_SHADER_INSTRUMENTATION_ARM = 1000607000;

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_INSTRUMENTATION_FEATURES_ARM   = 1000607000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_INSTRUMENTATION_PROPERTIES_ARM = 1000607001,
        VK_STRUCTURE_TYPE_SHADER_INSTRUMENTATION_CREATE_INFO_ARM                = 1000607002,
        VK_STRUCTURE_TYPE_SHADER_INSTRUMENTATION_METRIC_DESCRIPTION_ARM         = 1000607003;

    public static final long VK_PIPELINE_CREATE_2_INSTRUMENT_SHADERS_BIT_ARM = 0x8000000000L;

    public static final int VK_SHADER_CREATE_INSTRUMENT_SHADER_BIT_ARM = 0x800;

    protected ARMShaderInstrumentation() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM ] ---

    /** {@code VkResult vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM(VkPhysicalDevice physicalDevice, uint32_t * pDescriptionCount, VkShaderInstrumentationMetricDescriptionARM * pDescriptions)} */
    public static int nvkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM(VkPhysicalDevice physicalDevice, long pDescriptionCount, long pDescriptions) {
        var __functionAddress = physicalDevice.capabilities().vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM;
        return $.EnumeratePhysicalDeviceShaderInstrumentationMetricsARM(__functionAddress, physicalDevice.address(), pDescriptionCount, pDescriptions);
    }

    /** {@code VkResult vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM(VkPhysicalDevice physicalDevice, uint32_t * pDescriptionCount, VkShaderInstrumentationMetricDescriptionARM * pDescriptions)} */
    public static @NativeType("VkResult") int vkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pDescriptionCount, @NativeType("VkShaderInstrumentationMetricDescriptionARM *") VkShaderInstrumentationMetricDescriptionARM.@Nullable Buffer pDescriptions) {
        if (CHECKS) {
            check(pDescriptionCount, 1);
            checkSafe(pDescriptions, pDescriptionCount.get(pDescriptionCount.position()));
        }
        return nvkEnumeratePhysicalDeviceShaderInstrumentationMetricsARM(physicalDevice, memAddress(pDescriptionCount), memAddressSafe(pDescriptions));
    }

    // --- [ vkCreateShaderInstrumentationARM ] ---

    /** {@code VkResult vkCreateShaderInstrumentationARM(VkDevice device, VkShaderInstrumentationCreateInfoARM const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkShaderInstrumentationARM * pInstrumentation)} */
    public static int nvkCreateShaderInstrumentationARM(VkDevice device, long pCreateInfo, long pAllocator, long pInstrumentation) {
        var __functionAddress = device.capabilities().vkCreateShaderInstrumentationARM;
        return $.CreateShaderInstrumentationARM(__functionAddress, device.address(), pCreateInfo, pAllocator, pInstrumentation);
    }

    /** {@code VkResult vkCreateShaderInstrumentationARM(VkDevice device, VkShaderInstrumentationCreateInfoARM const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkShaderInstrumentationARM * pInstrumentation)} */
    public static @NativeType("VkResult") int vkCreateShaderInstrumentationARM(VkDevice device, @NativeType("VkShaderInstrumentationCreateInfoARM const *") VkShaderInstrumentationCreateInfoARM pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkShaderInstrumentationARM *") LongBuffer pInstrumentation) {
        if (CHECKS) {
            check(pInstrumentation, 1);
        }
        return nvkCreateShaderInstrumentationARM(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pInstrumentation));
    }

    // --- [ vkDestroyShaderInstrumentationARM ] ---

    /** {@code void vkDestroyShaderInstrumentationARM(VkDevice device, VkShaderInstrumentationARM instrumentation, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyShaderInstrumentationARM(VkDevice device, long instrumentation, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyShaderInstrumentationARM;
        $.DestroyShaderInstrumentationARM(__functionAddress, device.address(), instrumentation, pAllocator);
    }

    /** {@code void vkDestroyShaderInstrumentationARM(VkDevice device, VkShaderInstrumentationARM instrumentation, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyShaderInstrumentationARM(VkDevice device, @NativeType("VkShaderInstrumentationARM") long instrumentation, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyShaderInstrumentationARM(device, instrumentation, memAddressSafe(pAllocator));
    }

    // --- [ vkCmdBeginShaderInstrumentationARM ] ---

    /** {@code void vkCmdBeginShaderInstrumentationARM(VkCommandBuffer commandBuffer, VkShaderInstrumentationARM instrumentation)} */
    public static void vkCmdBeginShaderInstrumentationARM(VkCommandBuffer commandBuffer, @NativeType("VkShaderInstrumentationARM") long instrumentation) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginShaderInstrumentationARM;
        $.CmdBeginShaderInstrumentationARM(__functionAddress, commandBuffer.address(), instrumentation);
    }

    // --- [ vkCmdEndShaderInstrumentationARM ] ---

    /** {@code void vkCmdEndShaderInstrumentationARM(VkCommandBuffer commandBuffer)} */
    public static void vkCmdEndShaderInstrumentationARM(VkCommandBuffer commandBuffer) {
        var __functionAddress = commandBuffer.capabilities().vkCmdEndShaderInstrumentationARM;
        $.CmdEndShaderInstrumentationARM(__functionAddress, commandBuffer.address());
    }

    // --- [ vkGetShaderInstrumentationValuesARM ] ---

    /** {@code VkResult vkGetShaderInstrumentationValuesARM(VkDevice device, VkShaderInstrumentationARM instrumentation, uint32_t * pMetricBlockCount, void * pMetricValues, VkShaderInstrumentationValuesFlagsARM flags)} */
    public static int nvkGetShaderInstrumentationValuesARM(VkDevice device, long instrumentation, long pMetricBlockCount, long pMetricValues, int flags) {
        var __functionAddress = device.capabilities().vkGetShaderInstrumentationValuesARM;
        return $.GetShaderInstrumentationValuesARM(__functionAddress, device.address(), instrumentation, pMetricBlockCount, pMetricValues, flags);
    }

    /** {@code VkResult vkGetShaderInstrumentationValuesARM(VkDevice device, VkShaderInstrumentationARM instrumentation, uint32_t * pMetricBlockCount, void * pMetricValues, VkShaderInstrumentationValuesFlagsARM flags)} */
    public static @NativeType("VkResult") int vkGetShaderInstrumentationValuesARM(VkDevice device, @NativeType("VkShaderInstrumentationARM") long instrumentation, @NativeType("uint32_t *") IntBuffer pMetricBlockCount, @Nullable @NativeType("void *") ByteBuffer pMetricValues, @NativeType("VkShaderInstrumentationValuesFlagsARM") int flags) {
        if (CHECKS) {
            check(pMetricBlockCount, 1);
            checkSafe(pMetricValues, 1);
        }
        return nvkGetShaderInstrumentationValuesARM(device, instrumentation, memAddress(pMetricBlockCount), memAddressSafe(pMetricValues), flags);
    }

    // --- [ vkClearShaderInstrumentationMetricsARM ] ---

    /** {@code void vkClearShaderInstrumentationMetricsARM(VkDevice device, VkShaderInstrumentationARM instrumentation)} */
    public static void vkClearShaderInstrumentationMetricsARM(VkDevice device, @NativeType("VkShaderInstrumentationARM") long instrumentation) {
        var __functionAddress = device.capabilities().vkClearShaderInstrumentationMetricsARM;
        $.ClearShaderInstrumentationMetricsARM(__functionAddress, device.address(), instrumentation);
    }

}