/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_shader_atomic_float2 = "EXTShaderAtomicFloat2".nativeClassVK("EXT_shader_atomic_float2", type = "device", postfix = "EXT") {
    ints(
        "EXT_SHADER_ATOMIC_FLOAT_2_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SHADER_ATOMIC_FLOAT_2_EXTENSION_NAME".."VK_EXT_shader_atomic_float2"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_ATOMIC_FLOAT_2_FEATURES_EXT".."1000273000"
    )
}