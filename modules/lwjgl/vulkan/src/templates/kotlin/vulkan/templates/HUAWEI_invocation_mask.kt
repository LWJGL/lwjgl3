/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val HUAWEI_invocation_mask = "HUAWEIInvocationMask".nativeClassVK("HUAWEI_invocation_mask", type = "device", postfix = "HUAWEI") {
    ints(
        "HUAWEI_INVOCATION_MASK_SPEC_VERSION".."1"
    )

    strings(
        "HUAWEI_INVOCATION_MASK_EXTENSION_NAME".."VK_HUAWEI_invocation_mask"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_INVOCATION_MASK_FEATURES_HUAWEI".."1000370000"
    )

    VkAccessFlagBits2.values(
        "ACCESS_2_INVOCATION_MASK_READ_BIT_HUAWEI"..0x8000000000L
    )

    VkImageUsageFlagBits.values(
        "IMAGE_USAGE_INVOCATION_MASK_BIT_HUAWEI"..0x00040000
    )

    VkPipelineStageFlagBits2.values(
        "PIPELINE_STAGE_2_INVOCATION_MASK_BIT_HUAWEI"..0x10000000000L
    )

    void(
        "CmdBindInvocationMaskHUAWEI",

        VkCommandBuffer("commandBuffer"),
        VkImageView("imageView"),
        VkImageLayout("imageLayout")
    )
}