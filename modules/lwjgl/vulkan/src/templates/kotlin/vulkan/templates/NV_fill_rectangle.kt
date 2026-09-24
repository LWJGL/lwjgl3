/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_fill_rectangle = "NVFillRectangle".nativeClassVK("NV_fill_rectangle", type = "device", postfix = "NV") {
    ints(
        "NV_FILL_RECTANGLE_SPEC_VERSION".."1"
    )

    strings(
        "NV_FILL_RECTANGLE_EXTENSION_NAME".."VK_NV_fill_rectangle"
    )

    VkPolygonMode.values(
        "POLYGON_MODE_FILL_RECTANGLE_NV".."1000153000"
    )
}