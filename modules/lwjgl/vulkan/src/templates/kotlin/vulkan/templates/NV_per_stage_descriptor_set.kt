/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_per_stage_descriptor_set = "NVPerStageDescriptorSet".nativeClassVK("NV_per_stage_descriptor_set", type = "device", postfix = "NV") {
    ints(
        "NV_PER_STAGE_DESCRIPTOR_SET_SPEC_VERSION".."1"
    )

    strings(
        "NV_PER_STAGE_DESCRIPTOR_SET_EXTENSION_NAME".."VK_NV_per_stage_descriptor_set"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_PER_STAGE_DESCRIPTOR_SET_FEATURES_NV".."1000516000"
    )

    VkDescriptorSetLayoutCreateFlagBits.values(
        "DESCRIPTOR_SET_LAYOUT_CREATE_PER_STAGE_BIT_NV"..0x00000040
    )
}