/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_depth_clamp_zero_one = "KHRDepthClampZeroOne".nativeClassVK("KHR_depth_clamp_zero_one", type = "device", postfix = "KHR") {
    ints(
        "KHR_DEPTH_CLAMP_ZERO_ONE_SPEC_VERSION".."1"
    )

    strings(
        "KHR_DEPTH_CLAMP_ZERO_ONE_EXTENSION_NAME".."VK_KHR_depth_clamp_zero_one"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_DEPTH_CLAMP_ZERO_ONE_FEATURES_KHR".."1000421000"
    )
}