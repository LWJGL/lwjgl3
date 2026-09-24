/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_linear_color_attachment = "NVLinearColorAttachment".nativeClassVK("NV_linear_color_attachment", type = "device", postfix = "NV") {
    ints(
        "NV_LINEAR_COLOR_ATTACHMENT_SPEC_VERSION".."1"
    )

    strings(
        "NV_LINEAR_COLOR_ATTACHMENT_EXTENSION_NAME".."VK_NV_linear_color_attachment"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_LINEAR_COLOR_ATTACHMENT_FEATURES_NV".."1000430000"
    )

    VkFormatFeatureFlagBits2.values(
        "FORMAT_FEATURE_2_LINEAR_COLOR_ATTACHMENT_BIT_NV"..0x4000000000L
    )
}