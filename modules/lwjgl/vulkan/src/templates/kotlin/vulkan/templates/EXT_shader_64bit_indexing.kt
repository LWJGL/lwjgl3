/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_shader_64bit_indexing = "EXTShader64bitIndexing".nativeClassVK("EXT_shader_64bit_indexing", type = "device", postfix = "EXT") {
    ints(
        "EXT_SHADER_64BIT_INDEXING_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SHADER_64BIT_INDEXING_EXTENSION_NAME".."VK_EXT_shader_64bit_indexing"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_64_BIT_INDEXING_FEATURES_EXT".."1000627000"
    )

    VkPipelineCreateFlagBits2.values(
        "PIPELINE_CREATE_2_64_BIT_INDEXING_BIT_EXT"..0x80000000000L
    )

    VkShaderCreateFlagBitsEXT.values(
        "SHADER_CREATE_64_BIT_INDEXING_BIT_EXT"..0x00008000
    )
}