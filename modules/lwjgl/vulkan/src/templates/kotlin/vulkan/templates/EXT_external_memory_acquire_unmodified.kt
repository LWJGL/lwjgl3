/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_external_memory_acquire_unmodified = "EXTExternalMemoryAcquireUnmodified".nativeClassVK("EXT_external_memory_acquire_unmodified", type = "device", postfix = "EXT") {
    ints(
        "EXT_EXTERNAL_MEMORY_ACQUIRE_UNMODIFIED_SPEC_VERSION".."1"
    )

    strings(
        "EXT_EXTERNAL_MEMORY_ACQUIRE_UNMODIFIED_EXTENSION_NAME".."VK_EXT_external_memory_acquire_unmodified"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_EXTERNAL_MEMORY_ACQUIRE_UNMODIFIED_EXT".."1000453000"
    )
}