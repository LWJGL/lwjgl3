/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_video_maintenance1 = "KHRVideoMaintenance1".nativeClassVK("KHR_video_maintenance1", type = "device", postfix = "KHR") {
    ints(
        "KHR_VIDEO_MAINTENANCE_1_SPEC_VERSION".."1"
    )

    strings(
        "KHR_VIDEO_MAINTENANCE_1_EXTENSION_NAME".."VK_KHR_video_maintenance1"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_MAINTENANCE_1_FEATURES_KHR".."1000515000",
        "STRUCTURE_TYPE_VIDEO_INLINE_QUERY_INFO_KHR".."1000515001"
    )

    VkImageCreateFlagBits.values(
        "IMAGE_CREATE_VIDEO_PROFILE_INDEPENDENT_BIT_KHR"..0x00100000
    )

    VkBufferCreateFlagBits.values(
        "BUFFER_CREATE_VIDEO_PROFILE_INDEPENDENT_BIT_KHR"..0x00000040
    )

    VkVideoSessionCreateFlagBitsKHR.values(
        "VIDEO_SESSION_CREATE_INLINE_QUERIES_BIT_KHR"..0x00000004
    )
}