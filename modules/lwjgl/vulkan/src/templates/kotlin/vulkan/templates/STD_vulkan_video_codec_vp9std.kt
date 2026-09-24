/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val STD_vulkan_video_codec_vp9 = "STDVulkanVideoCodecVP9".nativeClassVK("STD_vulkan_video_codec_vp9", prefix = "STD_VIDEO", type = "device", postfix = STD) {
    subpackage = "video"
    javaImport("static org.lwjgl.vulkan.video.STDVulkanVideo.*")

    ints(
        "VP9_NUM_REF_FRAMES".."8",
        "VP9_REFS_PER_FRAME".."3",
        "VP9_MAX_REF_FRAMES".."4",
        "VP9_LOOP_FILTER_ADJUSTMENTS".."2",
        "VP9_MAX_SEGMENTS".."8",
        "VP9_SEG_LVL_MAX".."4",
        "VP9_MAX_SEGMENTATION_TREE_PROBS".."7",
        "VP9_MAX_SEGMENTATION_PRED_PROB".."3"
    )

    StdVideoVP9Profile.values(
        "VP9_PROFILE_0".."0",
        "VP9_PROFILE_1",
        "VP9_PROFILE_2",
        "VP9_PROFILE_3",
        "VP9_PROFILE_INVALID"..0x7FFFFFFF
    )

    StdVideoVP9Level.values(
        "VP9_LEVEL_1_0".."0",
        "VP9_LEVEL_1_1",
        "VP9_LEVEL_2_0",
        "VP9_LEVEL_2_1",
        "VP9_LEVEL_3_0",
        "VP9_LEVEL_3_1",
        "VP9_LEVEL_4_0",
        "VP9_LEVEL_4_1",
        "VP9_LEVEL_5_0",
        "VP9_LEVEL_5_1",
        "VP9_LEVEL_5_2",
        "VP9_LEVEL_6_0",
        "VP9_LEVEL_6_1",
        "VP9_LEVEL_6_2",
        "VP9_LEVEL_INVALID"..0x7FFFFFFF
    )

    StdVideoVP9FrameType.values(
        "VP9_FRAME_TYPE_KEY".."0",
        "VP9_FRAME_TYPE_NON_KEY",
        "VP9_FRAME_TYPE_INVALID"..0x7FFFFFFF
    )

    "StdVideoVP9ReferenceName".enum(
        "VP9_REFERENCE_NAME_INTRA_FRAME".."0",
        "VP9_REFERENCE_NAME_LAST_FRAME",
        "VP9_REFERENCE_NAME_GOLDEN_FRAME",
        "VP9_REFERENCE_NAME_ALTREF_FRAME",
        "VP9_REFERENCE_NAME_INVALID"..0x7FFFFFFF
    )

    StdVideoVP9InterpolationFilter.values(
        "VP9_INTERPOLATION_FILTER_EIGHTTAP".."0",
        "VP9_INTERPOLATION_FILTER_EIGHTTAP_SMOOTH",
        "VP9_INTERPOLATION_FILTER_EIGHTTAP_SHARP",
        "VP9_INTERPOLATION_FILTER_BILINEAR",
        "VP9_INTERPOLATION_FILTER_SWITCHABLE",
        "VP9_INTERPOLATION_FILTER_INVALID"..0x7FFFFFFF
    )

    StdVideoVP9ColorSpace.values(
        "VP9_COLOR_SPACE_UNKNOWN".."0",
        "VP9_COLOR_SPACE_BT_601",
        "VP9_COLOR_SPACE_BT_709",
        "VP9_COLOR_SPACE_SMPTE_170",
        "VP9_COLOR_SPACE_SMPTE_240",
        "VP9_COLOR_SPACE_BT_2020",
        "VP9_COLOR_SPACE_RESERVED".."6",
        "VP9_COLOR_SPACE_RGB".."7",
        "VP9_COLOR_SPACE_INVALID"..0x7FFFFFFF
    )

    // vulkan_video_codec_h265std_decode.h

    ints(
        "VK_STD_VULKAN_VIDEO_CODEC_VP9_DECODE_SPEC_VERSION".."VK_MAKE_VIDEO_STD_VERSION(1, 0, 0)"
    ).noPrefix()

    strings(
        "VK_STD_VULKAN_VIDEO_CODEC_VP9_DECODE_EXTENSION_NAME".."VK_STD_vulkan_video_codec_vp9_decode"
    ).noPrefix()

}