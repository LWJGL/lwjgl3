/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_device_fault = "KHRDeviceFault".nativeClassVK("KHR_device_fault", type = "device", postfix = "KHR") {
    ints(
        "KHR_DEVICE_FAULT_SPEC_VERSION".."1"
    )

    strings(
        "KHR_DEVICE_FAULT_EXTENSION_NAME".."VK_KHR_device_fault"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_FAULT_FEATURES_KHR".."1000573000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_FAULT_PROPERTIES_KHR".."1000573001",
        "STRUCTURE_TYPE_DEVICE_FAULT_INFO_KHR".."1000573002",
        "STRUCTURE_TYPE_DEVICE_FAULT_DEBUG_INFO_KHR".."1000573003"
    )

    VkDeviceFaultAddressTypeKHR.values(
        "DEVICE_FAULT_ADDRESS_TYPE_NONE_KHR".."0",
        "DEVICE_FAULT_ADDRESS_TYPE_READ_INVALID_KHR".."1",
        "DEVICE_FAULT_ADDRESS_TYPE_WRITE_INVALID_KHR".."2",
        "DEVICE_FAULT_ADDRESS_TYPE_EXECUTE_INVALID_KHR".."3",
        "DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_UNKNOWN_KHR".."4",
        "DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_INVALID_KHR".."5",
        "DEVICE_FAULT_ADDRESS_TYPE_INSTRUCTION_POINTER_FAULT_KHR".."6"
    )

    VkDeviceFaultVendorBinaryHeaderVersionKHR.values(
        "DEVICE_FAULT_VENDOR_BINARY_HEADER_VERSION_ONE_KHR".."1"
    )

    VkDeviceFaultFlagBitsKHR.values(
        "DEVICE_FAULT_FLAG_DEVICE_LOST_KHR"..0x00000001,
        "DEVICE_FAULT_FLAG_MEMORY_ADDRESS_KHR"..0x00000002,
        "DEVICE_FAULT_FLAG_INSTRUCTION_ADDRESS_KHR"..0x00000004,
        "DEVICE_FAULT_FLAG_VENDOR_KHR"..0x00000008,
        "DEVICE_FAULT_FLAG_WATCHDOG_TIMEOUT_KHR"..0x00000010,
        "DEVICE_FAULT_FLAG_OVERFLOW_KHR"..0x00000020
    )

    VkResult(
        "GetDeviceFaultReportsKHR",

        VkDevice("device"),
        uint64_t("timeout"),
        AutoSize("pFaultInfo")..Check(1)..uint32_t.p("pFaultCounts"),
        nullable..VkDeviceFaultInfoKHR.p("pFaultInfo")
    )

    VkResult(
        "GetDeviceFaultDebugInfoKHR",

        VkDevice("device"),
        VkDeviceFaultDebugInfoKHR.p("pDebugInfo")
    )
}