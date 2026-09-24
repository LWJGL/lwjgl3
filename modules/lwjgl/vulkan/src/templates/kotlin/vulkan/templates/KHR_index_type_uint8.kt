/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_index_type_uint8 = "KHRIndexTypeUint8".nativeClassVK("KHR_index_type_uint8", type = "device", postfix = "KHR") {
    ints(
        "KHR_INDEX_TYPE_UINT8_SPEC_VERSION".."1"
    )

    strings(
        "KHR_INDEX_TYPE_UINT8_EXTENSION_NAME".."VK_KHR_index_type_uint8"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_INDEX_TYPE_UINT8_FEATURES_KHR".."1000265000"
    )

    VkIndexType.values(
        "INDEX_TYPE_UINT8_KHR".."1000265000"
    )
}