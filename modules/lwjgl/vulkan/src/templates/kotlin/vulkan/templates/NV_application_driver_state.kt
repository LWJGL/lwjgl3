/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_application_driver_state = "NVApplicationDriverState".nativeClassVK("NV_application_driver_state", type = "instance", postfix = "NV") {
    ints(
        "NV_APPLICATION_DRIVER_STATE_SPEC_VERSION".."1"
    )

    strings(
        "NV_APPLICATION_DRIVER_STATE_EXTENSION_NAME".."VK_NV_application_driver_state"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_FEATURES_NV".."1000432000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV".."1000432001",
        "STRUCTURE_TYPE_APPLICATION_DRIVER_STATE_RESTORE_INFO_NV".."1000432002"
    )

    VkResult.values(
        "ERROR_INCOMPATIBLE_APPLICATION_DRIVER_STATE_NV".."-1000432000"
    )

    VkResult(
        "GetApplicationDriverStateDataNV",

        VkPhysicalDevice("physicalDevice"),
        AutoSize("pData")..Check(1)..size_t.p("pDataSize"),
        nullable..void.p("pData")
    )

    VkResult(
        "RestoreApplicationDriverStateNV",

        VkPhysicalDevice("physicalDevice"),
        VkApplicationDriverStateRestoreInfoNV.const.p("pRestoreInfo")
    )
}