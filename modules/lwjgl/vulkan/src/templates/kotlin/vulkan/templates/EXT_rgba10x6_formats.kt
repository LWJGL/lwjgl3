/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_rgba10x6_formats = "EXTRgba10x6Formats".nativeClassVK("EXT_rgba10x6_formats", type = "device", postfix = "EXT") {
    ints(
        "EXT_RGBA10X6_FORMATS_SPEC_VERSION".."1"
    )

    strings(
        "EXT_RGBA10X6_FORMATS_EXTENSION_NAME".."VK_EXT_rgba10x6_formats"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_RGBA10X6_FORMATS_FEATURES_EXT".."1000344000"
    )
}