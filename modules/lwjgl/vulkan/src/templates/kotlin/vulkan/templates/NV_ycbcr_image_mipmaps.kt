/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_ycbcr_image_mipmaps = "NVYcbcrImageMipmaps".nativeClassVK("NV_ycbcr_image_mipmaps", type = "device", postfix = "NV") {
    ints(
        "NV_YCBCR_IMAGE_MIPMAPS_SPEC_VERSION".."1"
    )

    strings(
        "NV_YCBCR_IMAGE_MIPMAPS_EXTENSION_NAME".."VK_NV_ycbcr_image_mipmaps"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_MIPMAPS_FEATURES_NV".."1000714000",
        "STRUCTURE_TYPE_YCBCR_IMAGE_MIPMAPS_IMAGE_FORMAT_PROPERTIES_NV".."1000714001"
    )
}