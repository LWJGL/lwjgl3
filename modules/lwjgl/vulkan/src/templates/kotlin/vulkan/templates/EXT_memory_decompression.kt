/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_memory_decompression = "EXTMemoryDecompression".nativeClassVK("EXT_memory_decompression", type = "device", postfix = "EXT") {
    ints(
        "EXT_MEMORY_DECOMPRESSION_SPEC_VERSION".."1"
    )

    strings(
        "EXT_MEMORY_DECOMPRESSION_EXTENSION_NAME".."VK_EXT_memory_decompression"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MEMORY_DECOMPRESSION_FEATURES_EXT".."1000427000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MEMORY_DECOMPRESSION_PROPERTIES_EXT".."1000427001",
        "STRUCTURE_TYPE_DECOMPRESS_MEMORY_INFO_EXT".."1000550002"
    )

    VkPipelineStageFlagBits2.values(
        "PIPELINE_STAGE_2_MEMORY_DECOMPRESSION_BIT_EXT"..0x200000000000L
    )

    VkAccessFlagBits2.values(
        "ACCESS_2_MEMORY_DECOMPRESSION_READ_BIT_EXT"..0x80000000000000L,
        "ACCESS_2_MEMORY_DECOMPRESSION_WRITE_BIT_EXT"..0x100000000000000L
    )

    VkBufferUsageFlagBits2.values(
        "BUFFER_USAGE_2_MEMORY_DECOMPRESSION_BIT_EXT"..0x100000000L
    )

    VkMemoryDecompressionMethodFlagBitsEXT.values(
        "MEMORY_DECOMPRESSION_METHOD_GDEFLATE_1_0_BIT_EXT"..0x00000001L
    )

    void(
        "CmdDecompressMemoryEXT",

        VkCommandBuffer("commandBuffer"),
        VkDecompressMemoryInfoEXT.const.p("pDecompressMemoryInfoEXT")
    )

    void(
        "CmdDecompressMemoryIndirectCountEXT",

        VkCommandBuffer("commandBuffer"),
        VkMemoryDecompressionMethodFlagsEXT("decompressionMethod"),
        VkDeviceAddress("indirectCommandsAddress"),
        VkDeviceAddress("indirectCommandsCountAddress"),
        uint32_t("maxDecompressionCount"),
        uint32_t("stride")
    )
}