/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_depth_clip_enable = "EXTDepthClipEnable".nativeClassVK("EXT_depth_clip_enable", type = "device", postfix = "EXT") {
    ints(
        "EXT_DEPTH_CLIP_ENABLE_SPEC_VERSION".."1"
    )

    strings(
        "EXT_DEPTH_CLIP_ENABLE_EXTENSION_NAME".."VK_EXT_depth_clip_enable"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_DEPTH_CLIP_ENABLE_FEATURES_EXT".."1000102000",
        "STRUCTURE_TYPE_PIPELINE_RASTERIZATION_DEPTH_CLIP_STATE_CREATE_INFO_EXT".."1000102001"
    )
}