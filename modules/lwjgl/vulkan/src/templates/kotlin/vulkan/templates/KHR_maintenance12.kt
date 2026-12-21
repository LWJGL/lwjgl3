/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_maintenance12 = "KHRMaintenance12".nativeClassVK("KHR_maintenance12", type = "device", postfix = "KHR") {
    ints(
        "KHR_MAINTENANCE_12_SPEC_VERSION".."1"
    )

    strings(
        "KHR_MAINTENANCE_12_EXTENSION_NAME".."VK_KHR_maintenance12"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_12_FEATURES_KHR".."1000680000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_12_PROPERTIES_KHR".."1000680001"
    )
}