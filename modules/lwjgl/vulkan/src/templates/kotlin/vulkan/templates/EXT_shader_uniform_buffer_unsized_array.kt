/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_shader_uniform_buffer_unsized_array = "EXTShaderUniformBufferUnsizedArray".nativeClassVK("EXT_shader_uniform_buffer_unsized_array", type = "device", postfix = "EXT") {
    ints(
        "EXT_SHADER_UNIFORM_BUFFER_UNSIZED_ARRAY_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SHADER_UNIFORM_BUFFER_UNSIZED_ARRAY_EXTENSION_NAME".."VK_EXT_shader_uniform_buffer_unsized_array"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_UNIFORM_BUFFER_UNSIZED_ARRAY_FEATURES_EXT".."1000642000"
    )
}