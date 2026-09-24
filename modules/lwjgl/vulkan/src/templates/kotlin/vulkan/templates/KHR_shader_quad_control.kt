/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_shader_quad_control = "KHRShaderQuadControl".nativeClassVK("KHR_shader_quad_control", type = "device", postfix = "KHR") {
    ints(
        "KHR_SHADER_QUAD_CONTROL_SPEC_VERSION".."1"
    )

    strings(
        "KHR_SHADER_QUAD_CONTROL_EXTENSION_NAME".."VK_KHR_shader_quad_control"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_QUAD_CONTROL_FEATURES_KHR".."1000235000"
    )
}