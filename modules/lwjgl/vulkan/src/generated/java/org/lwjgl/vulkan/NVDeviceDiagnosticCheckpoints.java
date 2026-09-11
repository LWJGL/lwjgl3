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

public class NVDeviceDiagnosticCheckpoints {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetCheckpointNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMNullable @FFMPointer long pCheckpointMarker);
        void GetQueueCheckpointDataNV(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pCheckpointDataCount, @FFMNullable @FFMPointer long pCheckpointData);
        void GetQueueCheckpointData2NV(MemorySegment __functionAddress, @FFMPointer long queue, @FFMPointer long pCheckpointDataCount, @FFMNullable @FFMPointer long pCheckpointData);
    }

    public static final int VK_NV_DEVICE_DIAGNOSTIC_CHECKPOINTS_SPEC_VERSION = 2;

    public static final String VK_NV_DEVICE_DIAGNOSTIC_CHECKPOINTS_EXTENSION_NAME = "VK_NV_device_diagnostic_checkpoints";

    public static final int
        VK_STRUCTURE_TYPE_CHECKPOINT_DATA_NV                      = 1000206000,
        VK_STRUCTURE_TYPE_QUEUE_FAMILY_CHECKPOINT_PROPERTIES_NV   = 1000206001,
        VK_STRUCTURE_TYPE_QUEUE_FAMILY_CHECKPOINT_PROPERTIES_2_NV = 1000314008,
        VK_STRUCTURE_TYPE_CHECKPOINT_DATA_2_NV                    = 1000314009;

    protected NVDeviceDiagnosticCheckpoints() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetCheckpointNV ] ---

    /** {@code void vkCmdSetCheckpointNV(VkCommandBuffer commandBuffer, void const * pCheckpointMarker)} */
    public static void vkCmdSetCheckpointNV(VkCommandBuffer commandBuffer, @NativeType("void const *") long pCheckpointMarker) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCheckpointNV;
        $.CmdSetCheckpointNV(__functionAddress, commandBuffer.address(), pCheckpointMarker);
    }

    // --- [ vkGetQueueCheckpointDataNV ] ---

    /** {@code void vkGetQueueCheckpointDataNV(VkQueue queue, uint32_t * pCheckpointDataCount, VkCheckpointDataNV * pCheckpointData)} */
    public static void nvkGetQueueCheckpointDataNV(VkQueue queue, long pCheckpointDataCount, long pCheckpointData) {
        var __functionAddress = queue.capabilities().vkGetQueueCheckpointDataNV;
        $.GetQueueCheckpointDataNV(__functionAddress, queue.address(), pCheckpointDataCount, pCheckpointData);
    }

    /** {@code void vkGetQueueCheckpointDataNV(VkQueue queue, uint32_t * pCheckpointDataCount, VkCheckpointDataNV * pCheckpointData)} */
    public static void vkGetQueueCheckpointDataNV(VkQueue queue, @NativeType("uint32_t *") IntBuffer pCheckpointDataCount, @NativeType("VkCheckpointDataNV *") VkCheckpointDataNV.@Nullable Buffer pCheckpointData) {
        if (CHECKS) {
            check(pCheckpointDataCount, 1);
            checkSafe(pCheckpointData, pCheckpointDataCount.get(pCheckpointDataCount.position()));
        }
        nvkGetQueueCheckpointDataNV(queue, memAddress(pCheckpointDataCount), memAddressSafe(pCheckpointData));
    }

    // --- [ vkGetQueueCheckpointData2NV ] ---

    /** {@code void vkGetQueueCheckpointData2NV(VkQueue queue, uint32_t * pCheckpointDataCount, VkCheckpointData2NV * pCheckpointData)} */
    public static void nvkGetQueueCheckpointData2NV(VkQueue queue, long pCheckpointDataCount, long pCheckpointData) {
        var __functionAddress = queue.capabilities().vkGetQueueCheckpointData2NV;
        $.GetQueueCheckpointData2NV(__functionAddress, queue.address(), pCheckpointDataCount, pCheckpointData);
    }

    /** {@code void vkGetQueueCheckpointData2NV(VkQueue queue, uint32_t * pCheckpointDataCount, VkCheckpointData2NV * pCheckpointData)} */
    public static void vkGetQueueCheckpointData2NV(VkQueue queue, @NativeType("uint32_t *") IntBuffer pCheckpointDataCount, @NativeType("VkCheckpointData2NV *") VkCheckpointData2NV.@Nullable Buffer pCheckpointData) {
        if (CHECKS) {
            check(pCheckpointDataCount, 1);
            checkSafe(pCheckpointData, pCheckpointDataCount.get(pCheckpointDataCount.position()));
        }
        nvkGetQueueCheckpointData2NV(queue, memAddress(pCheckpointDataCount), memAddressSafe(pCheckpointData));
    }

}