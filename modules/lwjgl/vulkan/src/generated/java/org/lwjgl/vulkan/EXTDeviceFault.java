/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTDeviceFault {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetDeviceFaultInfoEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pFaultCounts, @FFMNullable @FFMPointer long pFaultInfo);
    }

    public static final int VK_EXT_DEVICE_FAULT_SPEC_VERSION = 2;

    public static final String VK_EXT_DEVICE_FAULT_EXTENSION_NAME = "VK_EXT_device_fault";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_FAULT_FEATURES_EXT = 1000341000,
        VK_STRUCTURE_TYPE_DEVICE_FAULT_COUNTS_EXT            = 1000341001,
        VK_STRUCTURE_TYPE_DEVICE_FAULT_INFO_EXT              = 1000341002;

    public static final int
        VK_DEVICE_FAULT_ADDRESS_TYPE_NONE_EXT                        = 0,
        VK_DEVICE_FAULT_ADDRESS_TYPE_READ_INVALID_EXT                = 1,
        VK_DEVICE_FAULT_ADDRESS_TYPE_WRITE_INVALID_EXT               = 2,
        VK_DEVICE_FAULT_ADDRESS_TYPE_EXECUTE_INVALID_EXT             = 3,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_UNKNOWN_EXT = 4,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_INVALID_EXT = 5,
        VK_DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_FAULT_EXT   = 6;

    public static final int VK_DEVICE_FAULT_VENDOR_BINARY_HEADER_VERSION_ONE_EXT = 1;

    protected EXTDeviceFault() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetDeviceFaultInfoEXT ] ---

    /** {@code VkResult vkGetDeviceFaultInfoEXT(VkDevice device, VkDeviceFaultCountsEXT * pFaultCounts, VkDeviceFaultInfoEXT * pFaultInfo)} */
    public static int nvkGetDeviceFaultInfoEXT(VkDevice device, long pFaultCounts, long pFaultInfo) {
        var __functionAddress = device.capabilities().vkGetDeviceFaultInfoEXT;
        return $.GetDeviceFaultInfoEXT(__functionAddress, device.address(), pFaultCounts, pFaultInfo);
    }

    /** {@code VkResult vkGetDeviceFaultInfoEXT(VkDevice device, VkDeviceFaultCountsEXT * pFaultCounts, VkDeviceFaultInfoEXT * pFaultInfo)} */
    public static @NativeType("VkResult") int vkGetDeviceFaultInfoEXT(VkDevice device, @NativeType("VkDeviceFaultCountsEXT *") VkDeviceFaultCountsEXT pFaultCounts, @Nullable @NativeType("VkDeviceFaultInfoEXT *") VkDeviceFaultInfoEXT pFaultInfo) {
        return nvkGetDeviceFaultInfoEXT(device, pFaultCounts.address(), memAddressSafe(pFaultInfo));
    }

}