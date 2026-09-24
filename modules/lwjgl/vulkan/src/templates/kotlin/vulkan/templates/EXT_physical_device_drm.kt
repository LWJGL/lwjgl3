/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_physical_device_drm = "EXTPhysicalDeviceDrm".nativeClassVK("EXT_physical_device_drm", type = "device", postfix = "EXT") {
    ints(
        "EXT_PHYSICAL_DEVICE_DRM_SPEC_VERSION".."1"
    )

    strings(
        "EXT_PHYSICAL_DEVICE_DRM_EXTENSION_NAME".."VK_EXT_physical_device_drm"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_DRM_PROPERTIES_EXT".."1000353000"
    )
}