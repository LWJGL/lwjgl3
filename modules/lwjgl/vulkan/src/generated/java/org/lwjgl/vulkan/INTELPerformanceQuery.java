/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class INTELPerformanceQuery {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int InitializePerformanceApiINTEL(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInitializeInfo);
        void UninitializePerformanceApiINTEL(MemorySegment __functionAddress, @FFMPointer long device);
        int CmdSetPerformanceMarkerINTEL(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pMarkerInfo);
        int CmdSetPerformanceStreamMarkerINTEL(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pMarkerInfo);
        int CmdSetPerformanceOverrideINTEL(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pOverrideInfo);
        int AcquirePerformanceConfigurationINTEL(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pAcquireInfo, @FFMPointer long pConfiguration);
        int ReleasePerformanceConfigurationINTEL(MemorySegment __functionAddress, @FFMPointer long device, long configuration);
        int QueueSetPerformanceConfigurationINTEL(MemorySegment __functionAddress, @FFMPointer long queue, long configuration);
        int GetPerformanceParameterINTEL(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int parameter, @FFMPointer long pValue);
    }

    public static final int VK_INTEL_PERFORMANCE_QUERY_SPEC_VERSION = 2;

    public static final String VK_INTEL_PERFORMANCE_QUERY_EXTENSION_NAME = "VK_INTEL_performance_query";

    public static final int
        VK_STRUCTURE_TYPE_QUERY_POOL_PERFORMANCE_QUERY_CREATE_INFO_INTEL = 1000210000,
        VK_STRUCTURE_TYPE_QUERY_POOL_CREATE_INFO_INTEL                   = 1000210000,
        VK_STRUCTURE_TYPE_INITIALIZE_PERFORMANCE_API_INFO_INTEL          = 1000210001,
        VK_STRUCTURE_TYPE_PERFORMANCE_MARKER_INFO_INTEL                  = 1000210002,
        VK_STRUCTURE_TYPE_PERFORMANCE_STREAM_MARKER_INFO_INTEL           = 1000210003,
        VK_STRUCTURE_TYPE_PERFORMANCE_OVERRIDE_INFO_INTEL                = 1000210004,
        VK_STRUCTURE_TYPE_PERFORMANCE_CONFIGURATION_ACQUIRE_INFO_INTEL   = 1000210005;

    public static final int VK_QUERY_TYPE_PERFORMANCE_QUERY_INTEL = 1000210000;

    public static final int VK_OBJECT_TYPE_PERFORMANCE_CONFIGURATION_INTEL = 1000210000;

    public static final int VK_PERFORMANCE_CONFIGURATION_TYPE_COMMAND_QUEUE_METRICS_DISCOVERY_ACTIVATED_INTEL = 0;

    public static final int VK_QUERY_POOL_SAMPLING_MODE_MANUAL_INTEL = 0;

    public static final int
        VK_PERFORMANCE_OVERRIDE_TYPE_NULL_HARDWARE_INTEL    = 0,
        VK_PERFORMANCE_OVERRIDE_TYPE_FLUSH_GPU_CACHES_INTEL = 1;

    public static final int
        VK_PERFORMANCE_PARAMETER_TYPE_HW_COUNTERS_SUPPORTED_INTEL    = 0,
        VK_PERFORMANCE_PARAMETER_TYPE_STREAM_MARKER_VALID_BITS_INTEL = 1;

    public static final int
        VK_PERFORMANCE_VALUE_TYPE_UINT32_INTEL = 0,
        VK_PERFORMANCE_VALUE_TYPE_UINT64_INTEL = 1,
        VK_PERFORMANCE_VALUE_TYPE_FLOAT_INTEL  = 2,
        VK_PERFORMANCE_VALUE_TYPE_BOOL_INTEL   = 3,
        VK_PERFORMANCE_VALUE_TYPE_STRING_INTEL = 4;

    protected INTELPerformanceQuery() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkInitializePerformanceApiINTEL ] ---

    /** {@code VkResult vkInitializePerformanceApiINTEL(VkDevice device, VkInitializePerformanceApiInfoINTEL const * pInitializeInfo)} */
    public static int nvkInitializePerformanceApiINTEL(VkDevice device, long pInitializeInfo) {
        var __functionAddress = device.capabilities().vkInitializePerformanceApiINTEL;
        return $.InitializePerformanceApiINTEL(__functionAddress, device.address(), pInitializeInfo);
    }

    /** {@code VkResult vkInitializePerformanceApiINTEL(VkDevice device, VkInitializePerformanceApiInfoINTEL const * pInitializeInfo)} */
    public static @NativeType("VkResult") int vkInitializePerformanceApiINTEL(VkDevice device, @NativeType("VkInitializePerformanceApiInfoINTEL const *") VkInitializePerformanceApiInfoINTEL pInitializeInfo) {
        return nvkInitializePerformanceApiINTEL(device, pInitializeInfo.address());
    }

    // --- [ vkUninitializePerformanceApiINTEL ] ---

    /** {@code void vkUninitializePerformanceApiINTEL(VkDevice device)} */
    public static void vkUninitializePerformanceApiINTEL(VkDevice device) {
        var __functionAddress = device.capabilities().vkUninitializePerformanceApiINTEL;
        $.UninitializePerformanceApiINTEL(__functionAddress, device.address());
    }

    // --- [ vkCmdSetPerformanceMarkerINTEL ] ---

    /** {@code VkResult vkCmdSetPerformanceMarkerINTEL(VkCommandBuffer commandBuffer, VkPerformanceMarkerInfoINTEL const * pMarkerInfo)} */
    public static int nvkCmdSetPerformanceMarkerINTEL(VkCommandBuffer commandBuffer, long pMarkerInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPerformanceMarkerINTEL;
        return $.CmdSetPerformanceMarkerINTEL(__functionAddress, commandBuffer.address(), pMarkerInfo);
    }

    /** {@code VkResult vkCmdSetPerformanceMarkerINTEL(VkCommandBuffer commandBuffer, VkPerformanceMarkerInfoINTEL const * pMarkerInfo)} */
    public static @NativeType("VkResult") int vkCmdSetPerformanceMarkerINTEL(VkCommandBuffer commandBuffer, @NativeType("VkPerformanceMarkerInfoINTEL const *") VkPerformanceMarkerInfoINTEL pMarkerInfo) {
        return nvkCmdSetPerformanceMarkerINTEL(commandBuffer, pMarkerInfo.address());
    }

    // --- [ vkCmdSetPerformanceStreamMarkerINTEL ] ---

    /** {@code VkResult vkCmdSetPerformanceStreamMarkerINTEL(VkCommandBuffer commandBuffer, VkPerformanceStreamMarkerInfoINTEL const * pMarkerInfo)} */
    public static int nvkCmdSetPerformanceStreamMarkerINTEL(VkCommandBuffer commandBuffer, long pMarkerInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPerformanceStreamMarkerINTEL;
        return $.CmdSetPerformanceStreamMarkerINTEL(__functionAddress, commandBuffer.address(), pMarkerInfo);
    }

    /** {@code VkResult vkCmdSetPerformanceStreamMarkerINTEL(VkCommandBuffer commandBuffer, VkPerformanceStreamMarkerInfoINTEL const * pMarkerInfo)} */
    public static @NativeType("VkResult") int vkCmdSetPerformanceStreamMarkerINTEL(VkCommandBuffer commandBuffer, @NativeType("VkPerformanceStreamMarkerInfoINTEL const *") VkPerformanceStreamMarkerInfoINTEL pMarkerInfo) {
        return nvkCmdSetPerformanceStreamMarkerINTEL(commandBuffer, pMarkerInfo.address());
    }

    // --- [ vkCmdSetPerformanceOverrideINTEL ] ---

    /** {@code VkResult vkCmdSetPerformanceOverrideINTEL(VkCommandBuffer commandBuffer, VkPerformanceOverrideInfoINTEL const * pOverrideInfo)} */
    public static int nvkCmdSetPerformanceOverrideINTEL(VkCommandBuffer commandBuffer, long pOverrideInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPerformanceOverrideINTEL;
        return $.CmdSetPerformanceOverrideINTEL(__functionAddress, commandBuffer.address(), pOverrideInfo);
    }

    /** {@code VkResult vkCmdSetPerformanceOverrideINTEL(VkCommandBuffer commandBuffer, VkPerformanceOverrideInfoINTEL const * pOverrideInfo)} */
    public static @NativeType("VkResult") int vkCmdSetPerformanceOverrideINTEL(VkCommandBuffer commandBuffer, @NativeType("VkPerformanceOverrideInfoINTEL const *") VkPerformanceOverrideInfoINTEL pOverrideInfo) {
        return nvkCmdSetPerformanceOverrideINTEL(commandBuffer, pOverrideInfo.address());
    }

    // --- [ vkAcquirePerformanceConfigurationINTEL ] ---

    /** {@code VkResult vkAcquirePerformanceConfigurationINTEL(VkDevice device, VkPerformanceConfigurationAcquireInfoINTEL const * pAcquireInfo, VkPerformanceConfigurationINTEL * pConfiguration)} */
    public static int nvkAcquirePerformanceConfigurationINTEL(VkDevice device, long pAcquireInfo, long pConfiguration) {
        var __functionAddress = device.capabilities().vkAcquirePerformanceConfigurationINTEL;
        return $.AcquirePerformanceConfigurationINTEL(__functionAddress, device.address(), pAcquireInfo, pConfiguration);
    }

    /** {@code VkResult vkAcquirePerformanceConfigurationINTEL(VkDevice device, VkPerformanceConfigurationAcquireInfoINTEL const * pAcquireInfo, VkPerformanceConfigurationINTEL * pConfiguration)} */
    public static @NativeType("VkResult") int vkAcquirePerformanceConfigurationINTEL(VkDevice device, @NativeType("VkPerformanceConfigurationAcquireInfoINTEL const *") VkPerformanceConfigurationAcquireInfoINTEL pAcquireInfo, @NativeType("VkPerformanceConfigurationINTEL *") LongBuffer pConfiguration) {
        if (CHECKS) {
            check(pConfiguration, 1);
        }
        return nvkAcquirePerformanceConfigurationINTEL(device, pAcquireInfo.address(), memAddress(pConfiguration));
    }

    // --- [ vkReleasePerformanceConfigurationINTEL ] ---

    /** {@code VkResult vkReleasePerformanceConfigurationINTEL(VkDevice device, VkPerformanceConfigurationINTEL configuration)} */
    public static @NativeType("VkResult") int vkReleasePerformanceConfigurationINTEL(VkDevice device, @NativeType("VkPerformanceConfigurationINTEL") long configuration) {
        var __functionAddress = device.capabilities().vkReleasePerformanceConfigurationINTEL;
        return $.ReleasePerformanceConfigurationINTEL(__functionAddress, device.address(), configuration);
    }

    // --- [ vkQueueSetPerformanceConfigurationINTEL ] ---

    /** {@code VkResult vkQueueSetPerformanceConfigurationINTEL(VkQueue queue, VkPerformanceConfigurationINTEL configuration)} */
    public static @NativeType("VkResult") int vkQueueSetPerformanceConfigurationINTEL(VkQueue queue, @NativeType("VkPerformanceConfigurationINTEL") long configuration) {
        var __functionAddress = queue.capabilities().vkQueueSetPerformanceConfigurationINTEL;
        return $.QueueSetPerformanceConfigurationINTEL(__functionAddress, queue.address(), configuration);
    }

    // --- [ vkGetPerformanceParameterINTEL ] ---

    /** {@code VkResult vkGetPerformanceParameterINTEL(VkDevice device, VkPerformanceParameterTypeINTEL parameter, VkPerformanceValueINTEL * pValue)} */
    public static int nvkGetPerformanceParameterINTEL(VkDevice device, int parameter, long pValue) {
        var __functionAddress = device.capabilities().vkGetPerformanceParameterINTEL;
        return $.GetPerformanceParameterINTEL(__functionAddress, device.address(), parameter, pValue);
    }

    /** {@code VkResult vkGetPerformanceParameterINTEL(VkDevice device, VkPerformanceParameterTypeINTEL parameter, VkPerformanceValueINTEL * pValue)} */
    public static @NativeType("VkResult") int vkGetPerformanceParameterINTEL(VkDevice device, @NativeType("VkPerformanceParameterTypeINTEL") int parameter, @NativeType("VkPerformanceValueINTEL *") VkPerformanceValueINTEL pValue) {
        return nvkGetPerformanceParameterINTEL(device, parameter, pValue.address());
    }

}