/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val QCOM_fragment_density_map_offset = "QCOMFragmentDensityMapOffset".nativeClassVK("QCOM_fragment_density_map_offset", type = "device", postfix = "QCOM") {
    ints(
        "QCOM_FRAGMENT_DENSITY_MAP_OFFSET_SPEC_VERSION".."3"
    )

    strings(
        "QCOM_FRAGMENT_DENSITY_MAP_OFFSET_EXTENSION_NAME".."VK_QCOM_fragment_density_map_offset"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_FRAGMENT_DENSITY_MAP_OFFSET_FEATURES_QCOM".."1000425000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_FRAGMENT_DENSITY_MAP_OFFSET_PROPERTIES_QCOM".."1000425001",
        "STRUCTURE_TYPE_SUBPASS_FRAGMENT_DENSITY_MAP_OFFSET_END_INFO_QCOM".."1000425002"
    )

    VkImageCreateFlagBits.values(
        "IMAGE_CREATE_FRAGMENT_DENSITY_MAP_OFFSET_BIT_QCOM"..0x00008000
    )
}