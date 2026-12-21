/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_cooperative_vector = "EXTCooperativeVector".nativeClassVK("EXT_cooperative_vector", type = "device", postfix = "EXT") {
    ints(
        "EXT_COOPERATIVE_VECTOR_SPEC_VERSION".."1"
    )

    strings(
        "EXT_COOPERATIVE_VECTOR_EXTENSION_NAME".."VK_EXT_cooperative_vector"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_PROPERTIES_EXT".."1000491001",
        "STRUCTURE_TYPE_COOPERATIVE_VECTOR_PROPERTIES_EXT".."1000491002",
        "STRUCTURE_TYPE_CONVERT_COOPERATIVE_VECTOR_MATRIX_INFO_EXT".."1000491004",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_COOPERATIVE_VECTOR_FEATURES_EXT".."1000699000"
    )

    VkComponentTypeKHR.values(
        "COMPONENT_TYPE_FLOAT16_KHR".."0",
        "COMPONENT_TYPE_FLOAT32_KHR".."1",
        "COMPONENT_TYPE_FLOAT64_KHR".."2",
        "COMPONENT_TYPE_SINT8_KHR".."3",
        "COMPONENT_TYPE_SINT16_KHR".."4",
        "COMPONENT_TYPE_SINT32_KHR".."5",
        "COMPONENT_TYPE_SINT64_KHR".."6",
        "COMPONENT_TYPE_UINT8_KHR".."7",
        "COMPONENT_TYPE_UINT16_KHR".."8",
        "COMPONENT_TYPE_UINT32_KHR".."9",
        "COMPONENT_TYPE_UINT64_KHR".."10",
        "COMPONENT_TYPE_SINT8_PACKED_EXT".."1000491000",
        "COMPONENT_TYPE_UINT8_PACKED_EXT".."1000491001",
        "COMPONENT_TYPE_FLOAT8_E4M3_EXT".."1000491002",
        "COMPONENT_TYPE_FLOAT8_E5M2_EXT".."1000491003"
    )

    VkPipelineStageFlagBits2.values(
        "PIPELINE_STAGE_2_CONVERT_COOPERATIVE_VECTOR_MATRIX_BIT_EXT"..0x100000000000L
    )

    VkCooperativeVectorMatrixLayoutEXT.values(
        "COOPERATIVE_VECTOR_MATRIX_LAYOUT_ROW_MAJOR_EXT".."0",
        "COOPERATIVE_VECTOR_MATRIX_LAYOUT_COLUMN_MAJOR_EXT".."1",
        "COOPERATIVE_VECTOR_MATRIX_LAYOUT_INFERENCING_OPTIMAL_EXT".."2",
        "COOPERATIVE_VECTOR_MATRIX_LAYOUT_TRAINING_OPTIMAL_EXT".."3"
    )

    VkResult(
        "GetPhysicalDeviceCooperativeVectorPropertiesEXT",

        VkPhysicalDevice("physicalDevice"),
        AutoSize("pProperties")..Check(1)..uint32_t.p("pPropertyCount"),
        nullable..VkCooperativeVectorPropertiesEXT.p("pProperties")
    )

    VkResult(
        "ConvertCooperativeVectorMatrixEXT",

        VkDevice("device"),
        VkConvertCooperativeVectorMatrixInfoEXT.const.p("pInfo")
    )

    void(
        "CmdConvertCooperativeVectorMatrixEXT",

        VkCommandBuffer("commandBuffer"),
        AutoSize("pInfos")..uint32_t("infoCount"),
        VkConvertCooperativeVectorMatrixInfoEXT.const.p("pInfos")
    )
}