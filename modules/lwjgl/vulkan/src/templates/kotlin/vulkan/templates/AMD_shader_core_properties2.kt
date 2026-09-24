/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val AMD_shader_core_properties2 = "AMDShaderCoreProperties2".nativeClassVK("AMD_shader_core_properties2", type = "device", postfix = "AMD") {
    ints(
        "AMD_SHADER_CORE_PROPERTIES_2_SPEC_VERSION".."1"
    )

    strings(
        "AMD_SHADER_CORE_PROPERTIES_2_EXTENSION_NAME".."VK_AMD_shader_core_properties2"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_CORE_PROPERTIES_2_AMD".."1000227000"
    )
}