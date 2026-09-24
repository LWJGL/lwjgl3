/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_external_fence = "KHRExternalFence".nativeClassVK("KHR_external_fence", type = "device", postfix = "KHR") {
    ints(
        "KHR_EXTERNAL_FENCE_SPEC_VERSION".."1"
    )

    strings(
        "KHR_EXTERNAL_FENCE_EXTENSION_NAME".."VK_KHR_external_fence"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_EXPORT_FENCE_CREATE_INFO_KHR".."1000113000"
    )

    VkFenceImportFlagBitsKHR.values(
        "FENCE_IMPORT_TEMPORARY_BIT_KHR"..0x00000001
    )
}