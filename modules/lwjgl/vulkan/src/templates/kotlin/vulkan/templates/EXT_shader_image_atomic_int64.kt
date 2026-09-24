/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_shader_image_atomic_int64 = "EXTShaderImageAtomicInt64".nativeClassVK("EXT_shader_image_atomic_int64", type = "device", postfix = "EXT") {
    ints(
        "EXT_SHADER_IMAGE_ATOMIC_INT64_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SHADER_IMAGE_ATOMIC_INT64_EXTENSION_NAME".."VK_EXT_shader_image_atomic_int64"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_IMAGE_ATOMIC_INT64_FEATURES_EXT".."1000234000"
    )
}