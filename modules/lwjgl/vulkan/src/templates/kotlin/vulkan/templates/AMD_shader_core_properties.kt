/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val AMD_shader_core_properties = "AMDShaderCoreProperties".nativeClassVK("AMD_shader_core_properties", type = "device", postfix = "AMD") {
    ints(
        "AMD_SHADER_CORE_PROPERTIES_SPEC_VERSION".."2"
    )

    strings(
        "AMD_SHADER_CORE_PROPERTIES_EXTENSION_NAME".."VK_AMD_shader_core_properties"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_CORE_PROPERTIES_AMD".."1000185000"
    )
}