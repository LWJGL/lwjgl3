/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_external_semaphore_drm_syncobj = "EXTExternalSemaphoreDrmSyncobj".nativeClassVK("EXT_external_semaphore_drm_syncobj", type = "device", postfix = "EXT") {
    ints(
        "EXT_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_SPEC_VERSION".."1"
    )

    strings(
        "EXT_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_EXTENSION_NAME".."VK_EXT_external_semaphore_drm_syncobj"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTERNAL_SEMAPHORE_DRM_SYNCOBJ_FEATURES_EXT".."1000677000"
    )

    VkExternalSemaphoreHandleTypeFlagBits.values(
        "EXTERNAL_SEMAPHORE_HANDLE_TYPE_DRM_SYNCOBJ_BIT_EXT"..0x00000100
    )
}