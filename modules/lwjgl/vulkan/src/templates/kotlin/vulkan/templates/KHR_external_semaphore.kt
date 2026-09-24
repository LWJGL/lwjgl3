/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_external_semaphore = "KHRExternalSemaphore".nativeClassVK("KHR_external_semaphore", type = "device", postfix = "KHR") {
    ints(
        "KHR_EXTERNAL_SEMAPHORE_SPEC_VERSION".."1"
    )

    strings(
        "KHR_EXTERNAL_SEMAPHORE_EXTENSION_NAME".."VK_KHR_external_semaphore"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_EXPORT_SEMAPHORE_CREATE_INFO_KHR".."1000077000"
    )

    VkSemaphoreImportFlagBitsKHR.values(
        "SEMAPHORE_IMPORT_TEMPORARY_BIT_KHR"..0x00000001
    )
}