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

public class NVLowLatency {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void SetLatencySleepModeLegacyNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMBooleanInt boolean lowLatencyMode, @FFMBooleanInt boolean lowLatencyBoost, @FFMUnsigned int minimumIntervalUs);
        void LatencySleepLegacyNV(MemorySegment __functionAddress, @FFMPointer long device, long signalSemaphore, long value);
        void SetLatencyMarkerLegacyNV(MemorySegment __functionAddress, @FFMPointer long device, long frameID, @FFMUnsigned int marker);
        void GetLatencyTimingsLegacyNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pTimings);
        void QueueNotifyOutOfBandLegacyNV(MemorySegment __functionAddress, @FFMPointer long queue, @FFMUnsigned int queueType);
        void GetSleepStatusLegacyNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pLowLatencyMode);
        void ShutdownLatencyDeviceLegacyNV(MemorySegment __functionAddress, @FFMPointer long device);
    }

    public static final int VK_NV_LOW_LATENCY_SPEC_VERSION = 2;

    public static final String VK_NV_LOW_LATENCY_EXTENSION_NAME = "VK_NV_low_latency";

    public static final int VK_STRUCTURE_TYPE_QUERY_LOW_LATENCY_SUPPORT_NV = 1000310000;

    protected NVLowLatency() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkSetLatencySleepModeLegacyNV ] ---

    /** {@code void vkSetLatencySleepModeLegacyNV(VkDevice device, VkBool32 lowLatencyMode, VkBool32 lowLatencyBoost, uint32_t minimumIntervalUs)} */
    public static void vkSetLatencySleepModeLegacyNV(VkDevice device, @NativeType("VkBool32") boolean lowLatencyMode, @NativeType("VkBool32") boolean lowLatencyBoost, @NativeType("uint32_t") int minimumIntervalUs) {
        var __functionAddress = device.capabilities().vkSetLatencySleepModeLegacyNV;
        $.SetLatencySleepModeLegacyNV(__functionAddress, device.address(), lowLatencyMode, lowLatencyBoost, minimumIntervalUs);
    }

    // --- [ vkLatencySleepLegacyNV ] ---

    /** {@code void vkLatencySleepLegacyNV(VkDevice device, VkSemaphore signalSemaphore, uint64_t value)} */
    public static void vkLatencySleepLegacyNV(VkDevice device, @NativeType("VkSemaphore") long signalSemaphore, @NativeType("uint64_t") long value) {
        var __functionAddress = device.capabilities().vkLatencySleepLegacyNV;
        $.LatencySleepLegacyNV(__functionAddress, device.address(), signalSemaphore, value);
    }

    // --- [ vkSetLatencyMarkerLegacyNV ] ---

    /** {@code void vkSetLatencyMarkerLegacyNV(VkDevice device, uint64_t frameID, uint32_t marker)} */
    public static void vkSetLatencyMarkerLegacyNV(VkDevice device, @NativeType("uint64_t") long frameID, @NativeType("uint32_t") int marker) {
        var __functionAddress = device.capabilities().vkSetLatencyMarkerLegacyNV;
        $.SetLatencyMarkerLegacyNV(__functionAddress, device.address(), frameID, marker);
    }

    // --- [ vkGetLatencyTimingsLegacyNV ] ---

    /** {@code void vkGetLatencyTimingsLegacyNV(VkDevice device, void * pTimings)} */
    public static void nvkGetLatencyTimingsLegacyNV(VkDevice device, long pTimings) {
        var __functionAddress = device.capabilities().vkGetLatencyTimingsLegacyNV;
        $.GetLatencyTimingsLegacyNV(__functionAddress, device.address(), pTimings);
    }

    /** {@code void vkGetLatencyTimingsLegacyNV(VkDevice device, void * pTimings)} */
    public static void vkGetLatencyTimingsLegacyNV(VkDevice device, @NativeType("void *") ByteBuffer pTimings) {
        if (CHECKS) {
            check(pTimings, 1);
        }
        nvkGetLatencyTimingsLegacyNV(device, memAddress(pTimings));
    }

    // --- [ vkQueueNotifyOutOfBandLegacyNV ] ---

    /** {@code void vkQueueNotifyOutOfBandLegacyNV(VkQueue queue, uint32_t queueType)} */
    public static void vkQueueNotifyOutOfBandLegacyNV(VkQueue queue, @NativeType("uint32_t") int queueType) {
        var __functionAddress = queue.capabilities().vkQueueNotifyOutOfBandLegacyNV;
        $.QueueNotifyOutOfBandLegacyNV(__functionAddress, queue.address(), queueType);
    }

    // --- [ vkGetSleepStatusLegacyNV ] ---

    /** {@code void vkGetSleepStatusLegacyNV(VkDevice device, VkBool32 * pLowLatencyMode)} */
    public static void nvkGetSleepStatusLegacyNV(VkDevice device, long pLowLatencyMode) {
        var __functionAddress = device.capabilities().vkGetSleepStatusLegacyNV;
        $.GetSleepStatusLegacyNV(__functionAddress, device.address(), pLowLatencyMode);
    }

    /** {@code void vkGetSleepStatusLegacyNV(VkDevice device, VkBool32 * pLowLatencyMode)} */
    public static void vkGetSleepStatusLegacyNV(VkDevice device, @NativeType("VkBool32 *") IntBuffer pLowLatencyMode) {
        if (CHECKS) {
            check(pLowLatencyMode, 1);
        }
        nvkGetSleepStatusLegacyNV(device, memAddress(pLowLatencyMode));
    }

    // --- [ vkShutdownLatencyDeviceLegacyNV ] ---

    /** {@code void vkShutdownLatencyDeviceLegacyNV(VkDevice device)} */
    public static void vkShutdownLatencyDeviceLegacyNV(VkDevice device) {
        var __functionAddress = device.capabilities().vkShutdownLatencyDeviceLegacyNV;
        $.ShutdownLatencyDeviceLegacyNV(__functionAddress, device.address());
    }

}