/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_image_compression_control_swapchain = "EXTImageCompressionControlSwapchain".nativeClassVK("EXT_image_compression_control_swapchain", type = "device", postfix = "EXT") {
    ints(
        "EXT_IMAGE_COMPRESSION_CONTROL_SWAPCHAIN_SPEC_VERSION".."1"
    )

    strings(
        "EXT_IMAGE_COMPRESSION_CONTROL_SWAPCHAIN_EXTENSION_NAME".."VK_EXT_image_compression_control_swapchain"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_IMAGE_COMPRESSION_CONTROL_SWAPCHAIN_FEATURES_EXT".."1000437000"
    )
}