/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_pipeline_library_group_handles = "KHRPipelineLibraryGroupHandles".nativeClassVK("KHR_pipeline_library_group_handles", type = "device", postfix = "KHR") {
    ints(
        "KHR_PIPELINE_LIBRARY_GROUP_HANDLES_SPEC_VERSION".."1"
    )

    strings(
        "KHR_PIPELINE_LIBRARY_GROUP_HANDLES_EXTENSION_NAME".."VK_KHR_pipeline_library_group_handles"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_LIBRARY_GROUP_HANDLES_FEATURES_KHR".."1000498000"
    )
}