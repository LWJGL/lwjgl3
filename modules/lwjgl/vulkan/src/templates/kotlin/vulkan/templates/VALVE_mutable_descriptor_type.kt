/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val VALVE_mutable_descriptor_type = "VALVEMutableDescriptorType".nativeClassVK("VALVE_mutable_descriptor_type", type = "device", postfix = "VALVE") {
    ints(
        "VALVE_MUTABLE_DESCRIPTOR_TYPE_SPEC_VERSION".."1"
    )

    strings(
        "VALVE_MUTABLE_DESCRIPTOR_TYPE_EXTENSION_NAME".."VK_VALVE_mutable_descriptor_type"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MUTABLE_DESCRIPTOR_TYPE_FEATURES_VALVE".."1000351000",
        "STRUCTURE_TYPE_MUTABLE_DESCRIPTOR_TYPE_CREATE_INFO_VALVE".."1000351002"
    )

    VkDescriptorType.values(
        "DESCRIPTOR_TYPE_MUTABLE_VALVE".."1000351000"
    )

    VkDescriptorPoolCreateFlagBits.values(
        "DESCRIPTOR_POOL_CREATE_HOST_ONLY_BIT_VALVE"..0x00000004
    )

    VkDescriptorSetLayoutCreateFlagBits.values(
        "DESCRIPTOR_SET_LAYOUT_CREATE_HOST_ONLY_POOL_BIT_VALVE"..0x00000004
    )
}