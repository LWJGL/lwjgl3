/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_pipeline_library = "KHRPipelineLibrary".nativeClassVK("KHR_pipeline_library", type = "device", postfix = "KHR") {
    ints(
        "KHR_PIPELINE_LIBRARY_SPEC_VERSION".."1"
    )

    strings(
        "KHR_PIPELINE_LIBRARY_EXTENSION_NAME".."VK_KHR_pipeline_library"
    )

    VkPipelineCreateFlagBits.values(
        "PIPELINE_CREATE_LIBRARY_BIT_KHR"..0x00000800
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PIPELINE_LIBRARY_CREATE_INFO_KHR".."1000290000"
    )
}