/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val AMDX_multi_level_acceleration_structure = "AMDXMultiLevelAccelerationStructure".nativeClassVK("AMDX_multi_level_acceleration_structure", type = "device", postfix = "AMDX") {
    ints(
        "AMDX_MULTI_LEVEL_ACCELERATION_STRUCTURE_SPEC_VERSION".."1"
    )

    strings(
        "AMDX_MULTI_LEVEL_ACCELERATION_STRUCTURE_EXTENSION_NAME".."VK_AMDX_multi_level_acceleration_structure"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MULTI_LEVEL_ACCELERATION_STRUCTURE_FEATURES_AMDX".."1000648000"
    )

    VkPipelineCreateFlagBits2.values(
        "PIPELINE_CREATE_2_RAY_TRACING_ALLOW_MULTI_LEVEL_ACCELERATION_STRUCTURES_BIT_AMDX"..0x800000000000L
    )

    VkAccelerationStructureTypeKHR.values(
        "ACCELERATION_STRUCTURE_TYPE_MID_LEVEL_AMDX".."1000648000"
    )
}