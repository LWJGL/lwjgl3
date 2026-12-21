/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_video_encode_rate_limited_quantization_map = "NVVideoEncodeRateLimitedQuantizationMap".nativeClassVK("NV_video_encode_rate_limited_quantization_map", type = "device", postfix = "NV") {
    ints(
        "NV_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_SPEC_VERSION".."1"
    )

    strings(
        "NV_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_EXTENSION_NAME".."VK_NV_video_encode_rate_limited_quantization_map"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_FEATURES_NV".."1000717000",
        "STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_CAPABILITIES_NV".."1000717001",
        "STRUCTURE_TYPE_VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_INFO_NV".."1000717002"
    )

    VkVideoEncodeRateLimitedQuantizationMapFlagBitsNV.values(
        "VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_LIMIT_NEGATIVE_DELTAS_BIT_NV"..0x00000001,
        "VIDEO_ENCODE_RATE_LIMITED_QUANTIZATION_MAP_LIMIT_POSITIVE_DELTAS_BIT_NV"..0x00000002
    )
}