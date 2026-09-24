/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_optical_flow = "NVOpticalFlow".nativeClassVK("NV_optical_flow", type = "device", postfix = "NV") {
    ints(
        "NV_OPTICAL_FLOW_SPEC_VERSION".."1"
    )

    strings(
        "NV_OPTICAL_FLOW_EXTENSION_NAME".."VK_NV_optical_flow"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_OPTICAL_FLOW_FEATURES_NV".."1000464000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_OPTICAL_FLOW_PROPERTIES_NV".."1000464001",
        "STRUCTURE_TYPE_OPTICAL_FLOW_IMAGE_FORMAT_INFO_NV".."1000464002",
        "STRUCTURE_TYPE_OPTICAL_FLOW_IMAGE_FORMAT_PROPERTIES_NV".."1000464003",
        "STRUCTURE_TYPE_OPTICAL_FLOW_SESSION_CREATE_INFO_NV".."1000464004",
        "STRUCTURE_TYPE_OPTICAL_FLOW_EXECUTE_INFO_NV".."1000464005",
        "STRUCTURE_TYPE_OPTICAL_FLOW_SESSION_CREATE_PRIVATE_DATA_INFO_NV".."1000464010"
    )

    VkFormat.values(
        "FORMAT_R16G16_SFIXED5_NV".."1000464000",
        "FORMAT_R16G16_S10_5_NV".."1000464000"
    )

    VkObjectType.values(
        "OBJECT_TYPE_OPTICAL_FLOW_SESSION_NV".."1000464000"
    )

    VkQueueFlagBits.values(
        "QUEUE_OPTICAL_FLOW_BIT_NV"..0x00000100
    )

    VkPipelineStageFlagBits2.values(
        "PIPELINE_STAGE_2_OPTICAL_FLOW_BIT_NV"..0x20000000L
    )

    VkAccessFlagBits2.values(
        "ACCESS_2_OPTICAL_FLOW_READ_BIT_NV"..0x40000000000L,
        "ACCESS_2_OPTICAL_FLOW_WRITE_BIT_NV"..0x80000000000L
    )

    VkFormatFeatureFlagBits2.values(
        "FORMAT_FEATURE_2_OPTICAL_FLOW_IMAGE_BIT_NV"..0x10000000000L,
        "FORMAT_FEATURE_2_OPTICAL_FLOW_VECTOR_BIT_NV"..0x20000000000L,
        "FORMAT_FEATURE_2_OPTICAL_FLOW_COST_BIT_NV"..0x40000000000L
    )

    VkOpticalFlowUsageFlagBitsNV.values(
        "OPTICAL_FLOW_USAGE_UNKNOWN_NV".."0",
        "OPTICAL_FLOW_USAGE_INPUT_BIT_NV"..0x00000001,
        "OPTICAL_FLOW_USAGE_OUTPUT_BIT_NV"..0x00000002,
        "OPTICAL_FLOW_USAGE_HINT_BIT_NV"..0x00000004,
        "OPTICAL_FLOW_USAGE_COST_BIT_NV"..0x00000008,
        "OPTICAL_FLOW_USAGE_GLOBAL_FLOW_BIT_NV"..0x00000010
    )

    VkOpticalFlowGridSizeFlagBitsNV.values(
        "OPTICAL_FLOW_GRID_SIZE_UNKNOWN_NV".."0",
        "OPTICAL_FLOW_GRID_SIZE_1X1_BIT_NV"..0x00000001,
        "OPTICAL_FLOW_GRID_SIZE_2X2_BIT_NV"..0x00000002,
        "OPTICAL_FLOW_GRID_SIZE_4X4_BIT_NV"..0x00000004,
        "OPTICAL_FLOW_GRID_SIZE_8X8_BIT_NV"..0x00000008
    )

    VkOpticalFlowPerformanceLevelNV.values(
        "OPTICAL_FLOW_PERFORMANCE_LEVEL_UNKNOWN_NV".."0",
        "OPTICAL_FLOW_PERFORMANCE_LEVEL_SLOW_NV".."1",
        "OPTICAL_FLOW_PERFORMANCE_LEVEL_MEDIUM_NV".."2",
        "OPTICAL_FLOW_PERFORMANCE_LEVEL_FAST_NV".."3"
    )

    VkOpticalFlowSessionBindingPointNV.values(
        "OPTICAL_FLOW_SESSION_BINDING_POINT_UNKNOWN_NV".."0",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_INPUT_NV".."1",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_REFERENCE_NV".."2",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_HINT_NV".."3",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_FLOW_VECTOR_NV".."4",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_BACKWARD_FLOW_VECTOR_NV".."5",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_COST_NV".."6",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_BACKWARD_COST_NV".."7",
        "OPTICAL_FLOW_SESSION_BINDING_POINT_GLOBAL_FLOW_NV".."8"
    )

    VkOpticalFlowSessionCreateFlagBitsNV.values(
        "OPTICAL_FLOW_SESSION_CREATE_ENABLE_HINT_BIT_NV"..0x00000001,
        "OPTICAL_FLOW_SESSION_CREATE_ENABLE_COST_BIT_NV"..0x00000002,
        "OPTICAL_FLOW_SESSION_CREATE_ENABLE_GLOBAL_FLOW_BIT_NV"..0x00000004,
        "OPTICAL_FLOW_SESSION_CREATE_ALLOW_REGIONS_BIT_NV"..0x00000008,
        "OPTICAL_FLOW_SESSION_CREATE_BOTH_DIRECTIONS_BIT_NV"..0x00000010
    )

    VkOpticalFlowExecuteFlagBitsNV.values(
        "OPTICAL_FLOW_EXECUTE_DISABLE_TEMPORAL_HINTS_BIT_NV"..0x00000001
    )

    VkResult(
        "GetPhysicalDeviceOpticalFlowImageFormatsNV",

        VkPhysicalDevice("physicalDevice"),
        VkOpticalFlowImageFormatInfoNV.const.p("pOpticalFlowImageFormatInfo"),
        AutoSize("pImageFormatProperties")..Check(1)..uint32_t.p("pFormatCount"),
        nullable..VkOpticalFlowImageFormatPropertiesNV.p("pImageFormatProperties")
    )

    VkResult(
        "CreateOpticalFlowSessionNV",

        VkDevice("device"),
        VkOpticalFlowSessionCreateInfoNV.const.p("pCreateInfo"),
        nullable..VkAllocationCallbacks.const.p("pAllocator"),
        Check(1)..VkOpticalFlowSessionNV.p("pSession")
    )

    void(
        "DestroyOpticalFlowSessionNV",

        VkDevice("device"),
        VkOpticalFlowSessionNV("session"),
        nullable..VkAllocationCallbacks.const.p("pAllocator")
    )

    VkResult(
        "BindOpticalFlowSessionImageNV",

        VkDevice("device"),
        VkOpticalFlowSessionNV("session"),
        VkOpticalFlowSessionBindingPointNV("bindingPoint"),
        VkImageView("view"),
        VkImageLayout("layout")
    )

    void(
        "CmdOpticalFlowExecuteNV",

        VkCommandBuffer("commandBuffer"),
        VkOpticalFlowSessionNV("session"),
        VkOpticalFlowExecuteInfoNV.const.p("pExecuteInfo")
    )
}