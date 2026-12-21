/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_shader_early_and_late_fragment_tests = "EXTShaderEarlyAndLateFragmentTests".nativeClassVK("EXT_shader_early_and_late_fragment_tests", type = "device", postfix = "EXT") {
    ints(
        "EXT_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_EXTENSION_NAME".."VK_EXT_shader_early_and_late_fragment_tests"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_EARLY_AND_LATE_FRAGMENT_TESTS_FEATURES_EXT".."1000705000"
    )
}