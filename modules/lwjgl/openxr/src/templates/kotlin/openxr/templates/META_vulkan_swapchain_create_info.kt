/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val META_vulkan_swapchain_create_info = "METAVulkanSwapchainCreateInfo".nativeClassXR("META_vulkan_swapchain_create_info", type = "instance", postfix = "META") {
    ints(
        "META_vulkan_swapchain_create_info_SPEC_VERSION".."1"
    )

    strings(
        "META_VULKAN_SWAPCHAIN_CREATE_INFO_EXTENSION_NAME".."XR_META_vulkan_swapchain_create_info"
    )

    XrStructureType.values(
        "TYPE_VULKAN_SWAPCHAIN_CREATE_INFO_META".."1000227000"
    )
}