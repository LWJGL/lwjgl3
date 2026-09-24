/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val ARM_pipeline_opacity_micromap = "ARMPipelineOpacityMicromap".nativeClassVK("ARM_pipeline_opacity_micromap", type = "device", postfix = "ARM") {
    ints(
        "ARM_PIPELINE_OPACITY_MICROMAP_SPEC_VERSION".."1"
    )

    strings(
        "ARM_PIPELINE_OPACITY_MICROMAP_EXTENSION_NAME".."VK_ARM_pipeline_opacity_micromap"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_OPACITY_MICROMAP_FEATURES_ARM".."1000596000"
    )

    VkPipelineCreateFlagBits2.values(
        "PIPELINE_CREATE_2_DISALLOW_OPACITY_MICROMAP_BIT_ARM"..0x2000000000L
    )
}