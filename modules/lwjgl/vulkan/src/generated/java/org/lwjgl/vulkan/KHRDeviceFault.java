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

public class KHRDeviceFault {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetDeviceFaultReportsKHR(MemorySegment __functionAddress, @FFMPointer long device, long timeout, @FFMPointer long pFaultCounts, @FFMNullable @FFMPointer long pFaultInfo);
        int GetDeviceFaultDebugInfoKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pDebugInfo);
    }

    public static final int VK_KHR_DEVICE_FAULT_SPEC_VERSION = 1;

    public static final String VK_KHR_DEVICE_FAULT_EXTENSION_NAME = "VK_KHR_device_fault";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_FAULT_FEATURES_KHR   = 1000573000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_FAULT_PROPERTIES_KHR = 1000573001,
        VK_STRUCTURE_TYPE_DEVICE_FAULT_INFO_KHR                = 1000573002,
        VK_STRUCTURE_TYPE_DEVICE_FAULT_DEBUG_INFO_KHR          = 1000573003;

    public static final int
        VK_DEVICE_FAULT_ADDRESS_TYPE_NONE_KHR                        = 0,
        VK_DEVICE_FAULT_ADDRESS_TYPE_READ_INVALID_KHR                = 1,
        VK_DEVICE_FAULT_ADDRESS_TYPE_WRITE_INVALID_KHR               = 2,
        VK_DEVICE_FAULT_ADDRESS_TYPE_EXECUTE_INVALID_KHR             = 3,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_UNKNOWN_KHR = 4,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_INVALID_KHR = 5,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_FAULT_KHR   = 6;

    public static final int VK_DEVICE_FAULT_VENDOR_BINARY_HEADER_VERSION_ONE_KHR = 1;

    public static final int
        VK_DEVICE_FAULT_FLAG_DEVICE_LOST_KHR         = 0x1,
        VK_DEVICE_FAULT_FLAG_MEMORY_ADDRESS_KHR      = 0x2,
        VK_DEVICE_FAULT_FLAG_INSTRUCTION_ADDRESS_KHR = 0x4,
        VK_DEVICE_FAULT_FLAG_VENDOR_KHR              = 0x8,
        VK_DEVICE_FAULT_FLAG_WATCHDOG_TIMEOUT_KHR    = 0x10,
        VK_DEVICE_FAULT_FLAG_OVERFLOW_KHR            = 0x20;

    protected KHRDeviceFault() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetDeviceFaultReportsKHR ] ---

    /** {@code VkResult vkGetDeviceFaultReportsKHR(VkDevice device, uint64_t timeout, uint32_t * pFaultCounts, VkDeviceFaultInfoKHR * pFaultInfo)} */
    public static int nvkGetDeviceFaultReportsKHR(VkDevice device, long timeout, long pFaultCounts, long pFaultInfo) {
        var __functionAddress = device.capabilities().vkGetDeviceFaultReportsKHR;
        return $.GetDeviceFaultReportsKHR(__functionAddress, device.address(), timeout, pFaultCounts, pFaultInfo);
    }

    /** {@code VkResult vkGetDeviceFaultReportsKHR(VkDevice device, uint64_t timeout, uint32_t * pFaultCounts, VkDeviceFaultInfoKHR * pFaultInfo)} */
    public static @NativeType("VkResult") int vkGetDeviceFaultReportsKHR(VkDevice device, @NativeType("uint64_t") long timeout, @NativeType("uint32_t *") IntBuffer pFaultCounts, @NativeType("VkDeviceFaultInfoKHR *") VkDeviceFaultInfoKHR.@Nullable Buffer pFaultInfo) {
        if (CHECKS) {
            check(pFaultCounts, 1);
            checkSafe(pFaultInfo, pFaultCounts.get(pFaultCounts.position()));
        }
        return nvkGetDeviceFaultReportsKHR(device, timeout, memAddress(pFaultCounts), memAddressSafe(pFaultInfo));
    }

    // --- [ vkGetDeviceFaultDebugInfoKHR ] ---

    /** {@code VkResult vkGetDeviceFaultDebugInfoKHR(VkDevice device, VkDeviceFaultDebugInfoKHR * pDebugInfo)} */
    public static int nvkGetDeviceFaultDebugInfoKHR(VkDevice device, long pDebugInfo) {
        var __functionAddress = device.capabilities().vkGetDeviceFaultDebugInfoKHR;
        return $.GetDeviceFaultDebugInfoKHR(__functionAddress, device.address(), pDebugInfo);
    }

    /** {@code VkResult vkGetDeviceFaultDebugInfoKHR(VkDevice device, VkDeviceFaultDebugInfoKHR * pDebugInfo)} */
    public static @NativeType("VkResult") int vkGetDeviceFaultDebugInfoKHR(VkDevice device, @NativeType("VkDeviceFaultDebugInfoKHR *") VkDeviceFaultDebugInfoKHR pDebugInfo) {
        return nvkGetDeviceFaultDebugInfoKHR(device, pDebugInfo.address());
    }

}