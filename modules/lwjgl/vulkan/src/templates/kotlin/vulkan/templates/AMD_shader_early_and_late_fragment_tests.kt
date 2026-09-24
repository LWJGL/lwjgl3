/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val AMD_shader_early_and_late_fragment_tests = "AMDShaderEarlyAndLateFragmentTests".nativeClassVK("AMD_shader_early_and_late_fragment_tests", type = "device", postfix = "AMD") {
    ints(
        "AMD_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_SPEC_VERSION".."1"
    )

    strings(
        "AMD_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_EXTENSION_NAME".."VK_AMD_shader_early_and_late_fragment_tests"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_FEATURES_AMD".."1000321000"
    )
}