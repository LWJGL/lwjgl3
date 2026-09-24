/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_non_seamless_cube_map = "EXTNonSeamlessCubeMap".nativeClassVK("EXT_non_seamless_cube_map", type = "device", postfix = "EXT") {
    ints(
        "EXT_NON_SEAMLESS_CUBE_MAP_SPEC_VERSION".."1"
    )

    strings(
        "EXT_NON_SEAMLESS_CUBE_MAP_EXTENSION_NAME".."VK_EXT_non_seamless_cube_map"
    )

    VkSamplerCreateFlagBits.values(
        "SAMPLER_CREATE_NON_SEAMLESS_CUBE_MAP_BIT_EXT"..0x00000004
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_NON_SEAMLESS_CUBE_MAP_FEATURES_EXT".."1000422000"
    )
}