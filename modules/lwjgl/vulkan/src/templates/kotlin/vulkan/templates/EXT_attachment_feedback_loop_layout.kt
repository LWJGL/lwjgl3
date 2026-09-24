/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_attachment_feedback_loop_layout = "EXTAttachmentFeedbackLoopLayout".nativeClassVK("EXT_attachment_feedback_loop_layout", type = "device", postfix = "EXT") {
    ints(
        "EXT_ATTACHMENT_FEEDBACK_LOOP_LAYOUT_SPEC_VERSION".."2"
    )

    strings(
        "EXT_ATTACHMENT_FEEDBACK_LOOP_LAYOUT_EXTENSION_NAME".."VK_EXT_attachment_feedback_loop_layout"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_ATTACHMENT_FEEDBACK_LOOP_LAYOUT_FEATURES_EXT".."1000339000"
    )

    VkImageLayout.values(
        "IMAGE_LAYOUT_ATTACHMENT_FEEDBACK_LOOP_OPTIMAL_EXT".."1000339000"
    )

    VkImageUsageFlagBits.values(
        "IMAGE_USAGE_ATTACHMENT_FEEDBACK_LOOP_BIT_EXT"..0x00080000
    )

    VkPipelineCreateFlagBits.values(
        "PIPELINE_CREATE_COLOR_ATTACHMENT_FEEDBACK_LOOP_BIT_EXT"..0x02000000,
        "PIPELINE_CREATE_DEPTH_STENCIL_ATTACHMENT_FEEDBACK_LOOP_BIT_EXT"..0x04000000
    )

    VkDependencyFlagBits.values(
        "DEPENDENCY_FEEDBACK_LOOP_BIT_EXT"..0x00000008
    )
}