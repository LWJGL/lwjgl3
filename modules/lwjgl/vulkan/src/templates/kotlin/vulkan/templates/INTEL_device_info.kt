/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val INTEL_device_info = "INTELDeviceInfo".nativeClassVK("INTEL_device_info", type = "device", postfix = "INTEL") {
    ints(
        "INTEL_DEVICE_INFO_SPEC_VERSION".."1"
    )

    strings(
        "INTEL_DEVICE_INFO_EXTENSION_NAME".."VK_INTEL_device_info"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_INFO_PROPERTIES_INTEL".."1000708000"
    )
}