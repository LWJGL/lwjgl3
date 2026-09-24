/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_external_fence_capabilities = "KHRExternalFenceCapabilities".nativeClassVK("KHR_external_fence_capabilities", type = "instance", postfix = "KHR") {
    ints(
        "KHR_EXTERNAL_FENCE_CAPABILITIES_SPEC_VERSION".."1"
    )

    strings(
        "KHR_EXTERNAL_FENCE_CAPABILITIES_EXTENSION_NAME".."VK_KHR_external_fence_capabilities"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_ID_PROPERTIES_KHR".."1000071004",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_FENCE_INFO_KHR".."1000112000",
        "STRUCTURE_TYPE_EXTERNAL_FENCE_PROPERTIES_KHR".."1000112001"
    )

    ints(
        "LUID_SIZE_KHR".."8"
    )

    VkExternalFenceHandleTypeFlagBitsKHR.values(
        "EXTERNAL_FENCE_HANDLE_TYPE_OPAQUE_FD_BIT_KHR"..0x00000001,
        "EXTERNAL_FENCE_HANDLE_TYPE_OPAQUE_WIN32_BIT_KHR"..0x00000002,
        "EXTERNAL_FENCE_HANDLE_TYPE_OPAQUE_WIN32_KMT_BIT_KHR"..0x00000004,
        "EXTERNAL_FENCE_HANDLE_TYPE_SYNC_FD_BIT_KHR"..0x00000008
    )

    VkExternalFenceFeatureFlagBitsKHR.values(
        "EXTERNAL_FENCE_FEATURE_EXPORTABLE_BIT_KHR"..0x00000001,
        "EXTERNAL_FENCE_FEATURE_IMPORTABLE_BIT_KHR"..0x00000002
    )

    void(
        "GetPhysicalDeviceExternalFencePropertiesKHR",

        VkPhysicalDevice("physicalDevice"),
        VkPhysicalDeviceExternalFenceInfo.const.p("pExternalFenceInfo"),
        VkExternalFenceProperties.p("pExternalFenceProperties")
    )
}