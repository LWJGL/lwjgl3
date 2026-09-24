/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val INTEL_shader_integer_functions2 = "INTELShaderIntegerFunctions2".nativeClassVK("INTEL_shader_integer_functions2", type = "device", postfix = "INTEL") {
    ints(
        "INTEL_SHADER_INTEGER_FUNCTIONS_2_SPEC_VERSION".."1"
    )

    strings(
        "INTEL_SHADER_INTEGER_FUNCTIONS_2_EXTENSION_NAME".."VK_INTEL_shader_integer_functions2"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_INTEGER_FUNCTIONS_2_FEATURES_INTEL".."1000209000"
    )
}