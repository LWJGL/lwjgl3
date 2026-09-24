/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val AMD_rasterization_order = "AMDRasterizationOrder".nativeClassVK("AMD_rasterization_order", type = "device", postfix = "AMD") {
    ints(
        "AMD_RASTERIZATION_ORDER_SPEC_VERSION".."1"
    )

    strings(
        "AMD_RASTERIZATION_ORDER_EXTENSION_NAME".."VK_AMD_rasterization_order"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PIPELINE_RASTERIZATION_STATE_RASTERIZATION_ORDER_AMD".."1000018000"
    )

    VkRasterizationOrderAMD.values(
        "RASTERIZATION_ORDER_STRICT_AMD".."0",
        "RASTERIZATION_ORDER_RELAXED_AMD".."1"
    )
}