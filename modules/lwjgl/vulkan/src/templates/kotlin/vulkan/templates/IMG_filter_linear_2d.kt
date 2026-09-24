/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val IMG_filter_linear_2d = "IMGFilterLinear2d".nativeClassVK("IMG_filter_linear_2d", type = "device", postfix = "IMG") {
    ints(
        "IMG_FILTER_LINEAR_2D_SPEC_VERSION".."1"
    )

    strings(
        "IMG_FILTER_LINEAR_2D_EXTENSION_NAME".."VK_IMG_filter_linear_2d"
    )

    VkFormatFeatureFlagBits2.values(
        "FORMAT_FEATURE_2_SAMPLED_IMAGE_FILTER_LINEAR_2D_BIT_IMG"..0x200000000000L
    )
}