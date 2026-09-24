/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_shader_relaxed_extended_instruction = "KHRShaderRelaxedExtendedInstruction".nativeClassVK("KHR_shader_relaxed_extended_instruction", type = "device", postfix = "KHR") {
    ints(
        "KHR_SHADER_RELAXED_EXTENDED_INSTRUCTION_SPEC_VERSION".."1"
    )

    strings(
        "KHR_SHADER_RELAXED_EXTENDED_INSTRUCTION_EXTENSION_NAME".."VK_KHR_shader_relaxed_extended_instruction"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_RELAXED_EXTENDED_INSTRUCTION_FEATURES_KHR".."1000558000"
    )
}