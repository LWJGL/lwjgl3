/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_index_type_uint8 = "EXTIndexTypeUint8".nativeClassVK("EXT_index_type_uint8", type = "device", postfix = "EXT") {
    ints(
        "EXT_INDEX_TYPE_UINT8_SPEC_VERSION".."1"
    )

    strings(
        "EXT_INDEX_TYPE_UINT8_EXTENSION_NAME".."VK_EXT_index_type_uint8"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_INDEX_TYPE_UINT8_FEATURES_EXT".."1000265000"
    )

    VkIndexType.values(
        "INDEX_TYPE_UINT8_EXT".."1000265000"
    )
}