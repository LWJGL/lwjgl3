/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_shader_fma = "KHRShaderFma".nativeClassVK("KHR_shader_fma", type = "device", postfix = "KHR") {
    ints(
        "KHR_SHADER_FMA_SPEC_VERSION".."1"
    )

    strings(
        "KHR_SHADER_FMA_EXTENSION_NAME".."VK_KHR_shader_fma"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_FMA_FEATURES_KHR".."1000579000"
    )
}