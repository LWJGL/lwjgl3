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

public class KHRCalibratedTimestamps {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceCalibrateableTimeDomainsKHR(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pTimeDomainCount, @FFMNullable @FFMPointer long pTimeDomains);
        int GetCalibratedTimestampsKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int timestampCount, @FFMPointer long pTimestampInfos, @FFMPointer long pTimestamps, @FFMPointer long pMaxDeviation);
    }

    public static final int VK_KHR_CALIBRATED_TIMESTAMPS_SPEC_VERSION = 1;

    public static final String VK_KHR_CALIBRATED_TIMESTAMPS_EXTENSION_NAME = "VK_KHR_calibrated_timestamps";

    public static final int VK_STRUCTURE_TYPE_CALIBRATED_TIMESTAMP_INFO_KHR = 1000184000;

    public static final int
        VK_TIME_DOMAIN_DEVICE_KHR                    = 0,
        VK_TIME_DOMAIN_CLOCK_MONOTONIC_KHR           = 1,
        VK_TIME_DOMAIN_CLOCK_MONOTONIC_RAW_KHR       = 2,
        VK_TIME_DOMAIN_QUERY_PERFORMANCE_COUNTER_KHR = 3;

    protected KHRCalibratedTimestamps() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceCalibrateableTimeDomainsKHR ] ---

    /** {@code VkResult vkGetPhysicalDeviceCalibrateableTimeDomainsKHR(VkPhysicalDevice physicalDevice, uint32_t * pTimeDomainCount, VkTimeDomainKHR * pTimeDomains)} */
    public static int nvkGetPhysicalDeviceCalibrateableTimeDomainsKHR(VkPhysicalDevice physicalDevice, long pTimeDomainCount, long pTimeDomains) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceCalibrateableTimeDomainsKHR;
        return $.GetPhysicalDeviceCalibrateableTimeDomainsKHR(__functionAddress, physicalDevice.address(), pTimeDomainCount, pTimeDomains);
    }

    /** {@code VkResult vkGetPhysicalDeviceCalibrateableTimeDomainsKHR(VkPhysicalDevice physicalDevice, uint32_t * pTimeDomainCount, VkTimeDomainKHR * pTimeDomains)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceCalibrateableTimeDomainsKHR(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pTimeDomainCount, @Nullable @NativeType("VkTimeDomainKHR *") IntBuffer pTimeDomains) {
        if (CHECKS) {
            check(pTimeDomainCount, 1);
            checkSafe(pTimeDomains, pTimeDomainCount.get(pTimeDomainCount.position()));
        }
        return nvkGetPhysicalDeviceCalibrateableTimeDomainsKHR(physicalDevice, memAddress(pTimeDomainCount), memAddressSafe(pTimeDomains));
    }

    // --- [ vkGetCalibratedTimestampsKHR ] ---

    /** {@code VkResult vkGetCalibratedTimestampsKHR(VkDevice device, uint32_t timestampCount, VkCalibratedTimestampInfoKHR const * pTimestampInfos, uint64_t * pTimestamps, uint64_t * pMaxDeviation)} */
    public static int nvkGetCalibratedTimestampsKHR(VkDevice device, int timestampCount, long pTimestampInfos, long pTimestamps, long pMaxDeviation) {
        var __functionAddress = device.capabilities().vkGetCalibratedTimestampsKHR;
        return $.GetCalibratedTimestampsKHR(__functionAddress, device.address(), timestampCount, pTimestampInfos, pTimestamps, pMaxDeviation);
    }

    /** {@code VkResult vkGetCalibratedTimestampsKHR(VkDevice device, uint32_t timestampCount, VkCalibratedTimestampInfoKHR const * pTimestampInfos, uint64_t * pTimestamps, uint64_t * pMaxDeviation)} */
    public static @NativeType("VkResult") int vkGetCalibratedTimestampsKHR(VkDevice device, @NativeType("VkCalibratedTimestampInfoKHR const *") VkCalibratedTimestampInfoKHR.Buffer pTimestampInfos, @NativeType("uint64_t *") LongBuffer pTimestamps, @NativeType("uint64_t *") LongBuffer pMaxDeviation) {
        if (CHECKS) {
            check(pTimestamps, pTimestampInfos.remaining());
            check(pMaxDeviation, 1);
        }
        return nvkGetCalibratedTimestampsKHR(device, pTimestampInfos.remaining(), pTimestampInfos.address(), memAddress(pTimestamps), memAddress(pMaxDeviation));
    }

}