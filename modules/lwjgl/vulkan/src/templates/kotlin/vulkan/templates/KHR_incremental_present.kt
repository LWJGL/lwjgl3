/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_incremental_present = "KHRIncrementalPresent".nativeClassVK("KHR_incremental_present", type = "device", postfix = "KHR") {
    ints(
        "KHR_INCREMENTAL_PRESENT_SPEC_VERSION".."2"
    )

    strings(
        "KHR_INCREMENTAL_PRESENT_EXTENSION_NAME".."VK_KHR_incremental_present"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PRESENT_REGIONS_KHR".."1000084000"
    )
}