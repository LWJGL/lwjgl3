/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_ycbcr_image_arrays = "EXTYcbcrImageArrays".nativeClassVK("EXT_ycbcr_image_arrays", type = "device", postfix = "EXT") {
    ints(
        "EXT_YCBCR_IMAGE_ARRAYS_SPEC_VERSION".."1"
    )

    strings(
        "EXT_YCBCR_IMAGE_ARRAYS_EXTENSION_NAME".."VK_EXT_ycbcr_image_arrays"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_YCBCR_IMAGE_ARRAYS_FEATURES_EXT".."1000252000"
    )
}