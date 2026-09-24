/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val STD_vulkan_video_codec_h264 = "STDVulkanVideoCodecH264".nativeClassVK("STD_vulkan_video_codec_h264", prefix = "STD_VIDEO", type = "device", postfix = STD) {
    subpackage = "video"
    javaImport("static org.lwjgl.vulkan.video.STDVulkanVideo.*")

    ints(
        "H264_CPB_CNT_LIST_SIZE".."32",
        "H264_SCALING_LIST_4X4_NUM_LISTS".."6",
        "H264_SCALING_LIST_4X4_NUM_ELEMENTS".."16",
        "H264_SCALING_LIST_8X8_NUM_LISTS".."6",
        "H264_SCALING_LIST_8X8_NUM_ELEMENTS".."64",
        "H264_MAX_NUM_LIST_REF".."32",
        "H264_MAX_CHROMA_PLANES".."2",
        "H264_NO_REFERENCE_PICTURE".."0xFF"
    )

    StdVideoH264ChromaFormatIdc.values(
        "H264_CHROMA_FORMAT_IDC_MONOCHROME".."0",
        "H264_CHROMA_FORMAT_IDC_420",
        "H264_CHROMA_FORMAT_IDC_422",
        "H264_CHROMA_FORMAT_IDC_444",
        "H264_CHROMA_FORMAT_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264ProfileIdc.values(
        "H264_PROFILE_IDC_BASELINE".."66",
        "H264_PROFILE_IDC_MAIN".."77",
        "H264_PROFILE_IDC_HIGH".."100",
        "H264_PROFILE_IDC_HIGH_10".."110",
        "H264_PROFILE_IDC_HIGH_422".."122",
        "H264_PROFILE_IDC_HIGH_444_PREDICTIVE".."244",
        "H264_PROFILE_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264LevelIdc.values(
        "H264_LEVEL_IDC_1_0".."0",
        "H264_LEVEL_IDC_1_1",
        "H264_LEVEL_IDC_1_2",
        "H264_LEVEL_IDC_1_3",
        "H264_LEVEL_IDC_2_0",
        "H264_LEVEL_IDC_2_1",
        "H264_LEVEL_IDC_2_2",
        "H264_LEVEL_IDC_3_0",
        "H264_LEVEL_IDC_3_1",
        "H264_LEVEL_IDC_3_2",
        "H264_LEVEL_IDC_4_0",
        "H264_LEVEL_IDC_4_1",
        "H264_LEVEL_IDC_4_2",
        "H264_LEVEL_IDC_5_0",
        "H264_LEVEL_IDC_5_1",
        "H264_LEVEL_IDC_5_2",
        "H264_LEVEL_IDC_6_0",
        "H264_LEVEL_IDC_6_1",
        "H264_LEVEL_IDC_6_2",
        "H264_LEVEL_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264PocType.values(
        "H264_POC_TYPE_0".."0",
        "H264_POC_TYPE_1",
        "H264_POC_TYPE_2",
        "H264_POC_TYPE_INVALID"..0x7FFFFFFF
    )

    StdVideoH264AspectRatioIdc.values(
        "H264_ASPECT_RATIO_IDC_UNSPECIFIED".."0",
        "H264_ASPECT_RATIO_IDC_SQUARE",
        "H264_ASPECT_RATIO_IDC_12_11",
        "H264_ASPECT_RATIO_IDC_10_11",
        "H264_ASPECT_RATIO_IDC_16_11",
        "H264_ASPECT_RATIO_IDC_40_33",
        "H264_ASPECT_RATIO_IDC_24_11",
        "H264_ASPECT_RATIO_IDC_20_11",
        "H264_ASPECT_RATIO_IDC_32_11",
        "H264_ASPECT_RATIO_IDC_80_33",
        "H264_ASPECT_RATIO_IDC_18_11",
        "H264_ASPECT_RATIO_IDC_15_11",
        "H264_ASPECT_RATIO_IDC_64_33",
        "H264_ASPECT_RATIO_IDC_160_99",
        "H264_ASPECT_RATIO_IDC_4_3",
        "H264_ASPECT_RATIO_IDC_3_2",
        "H264_ASPECT_RATIO_IDC_2_1",
        "H264_ASPECT_RATIO_IDC_EXTENDED_SAR".."255",
        "H264_ASPECT_RATIO_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264WeightedBipredIdc.values(
        "H264_WEIGHTED_BIPRED_IDC_DEFAULT".."0",
        "H264_WEIGHTED_BIPRED_IDC_EXPLICIT",
        "H264_WEIGHTED_BIPRED_IDC_IMPLICIT",
        "H264_WEIGHTED_BIPRED_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264ModificationOfPicNumsIdc.values(
        "H264_MODIFICATION_OF_PIC_NUMS_IDC_SHORT_TERM_SUBTRACT".."0",
        "H264_MODIFICATION_OF_PIC_NUMS_IDC_SHORT_TERM_ADD",
        "H264_MODIFICATION_OF_PIC_NUMS_IDC_LONG_TERM",
        "H264_MODIFICATION_OF_PIC_NUMS_IDC_END",
        "H264_MODIFICATION_OF_PIC_NUMS_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264MemMgmtControlOp.values(
        "H264_MEM_MGMT_CONTROL_OP_END".."0",
        "H264_MEM_MGMT_CONTROL_OP_UNMARK_SHORT_TERM",
        "H264_MEM_MGMT_CONTROL_OP_UNMARK_LONG_TERM",
        "H264_MEM_MGMT_CONTROL_OP_MARK_LONG_TERM",
        "H264_MEM_MGMT_CONTROL_OP_SET_MAX_LONG_TERM_INDEX",
        "H264_MEM_MGMT_CONTROL_OP_UNMARK_ALL",
        "H264_MEM_MGMT_CONTROL_OP_MARK_CURRENT_AS_LONG_TERM",
        "H264_MEM_MGMT_CONTROL_OP_INVALID"..0x7FFFFFFF
    )

    StdVideoH264CabacInitIdc.values(
        "H264_CABAC_INIT_IDC_0".."0",
        "H264_CABAC_INIT_IDC_1",
        "H264_CABAC_INIT_IDC_2",
        "H264_CABAC_INIT_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264DisableDeblockingFilterIdc.values(
        "H264_DISABLE_DEBLOCKING_FILTER_IDC_DISABLED".."0",
        "H264_DISABLE_DEBLOCKING_FILTER_IDC_ENABLED",
        "H264_DISABLE_DEBLOCKING_FILTER_IDC_PARTIAL",
        "H264_DISABLE_DEBLOCKING_FILTER_IDC_INVALID"..0x7FFFFFFF
    )

    StdVideoH264SliceType.values(
        "H264_SLICE_TYPE_P".."0",
        "H264_SLICE_TYPE_B",
        "H264_SLICE_TYPE_I",
        "H264_SLICE_TYPE_INVALID"..0x7FFFFFFF
    )

    StdVideoH264PictureType.values(
        "H264_PICTURE_TYPE_P".."0",
        "H264_PICTURE_TYPE_B",
        "H264_PICTURE_TYPE_I",
        "H264_PICTURE_TYPE_IDR".."5",
        "H264_PICTURE_TYPE_INVALID"..0x7FFFFFFF
    )

    StdVideoH264NonVclNaluType.values(
        "H264_NON_VCL_NALU_TYPE_SPS".."0",
        "H264_NON_VCL_NALU_TYPE_PPS",
        "H264_NON_VCL_NALU_TYPE_AUD",
        "H264_NON_VCL_NALU_TYPE_PREFIX",
        "H264_NON_VCL_NALU_TYPE_END_OF_SEQUENCE",
        "H264_NON_VCL_NALU_TYPE_END_OF_STREAM",
        "H264_NON_VCL_NALU_TYPE_PRECODED",
        "H264_NON_VCL_NALU_TYPE_INVALID"..0x7FFFFFFF
    )

    // vulkan_video_codec_h264std_decode.h

    ints(
        "VK_STD_VULKAN_VIDEO_CODEC_H264_DECODE_SPEC_VERSION".."VK_MAKE_VIDEO_STD_VERSION(1, 0, 0)"
    ).noPrefix()

    strings(
        "VK_STD_VULKAN_VIDEO_CODEC_H264_DECODE_EXTENSION_NAME".."VK_STD_vulkan_video_codec_h264_decode"
    ).noPrefix()

    ints("DECODE_H264_FIELD_ORDER_COUNT_LIST_SIZE".."2")

    "StdVideoDecodeH264FieldOrderCount".enum(
        "DECODE_H264_FIELD_ORDER_COUNT_TOP".."0",
        "DECODE_H264_FIELD_ORDER_COUNT_BOTTOM",
        "DECODE_H264_FIELD_ORDER_COUNT_INVALID"..0x7FFFFFFF
    )

    // vulkan_video_codec_h264std_encode.h

    ints(
        "VK_STD_VULKAN_VIDEO_CODEC_H264_ENCODE_SPEC_VERSION".."VK_MAKE_VIDEO_STD_VERSION(1, 0, 0)"
    ).noPrefix()

    strings(
        "VK_STD_VULKAN_VIDEO_CODEC_H264_ENCODE_EXTENSION_NAME".."VK_STD_vulkan_video_codec_h264_encode"
    ).noPrefix()
}