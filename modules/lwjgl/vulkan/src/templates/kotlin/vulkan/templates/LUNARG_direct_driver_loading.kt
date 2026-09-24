/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val LUNARG_direct_driver_loading = "LUNARGDirectDriverLoading".nativeClassVK("LUNARG_direct_driver_loading", type = "instance", postfix = "LUNARG") {
    ints(
        "LUNARG_DIRECT_DRIVER_LOADING_SPEC_VERSION".."1"
    )

    strings(
        "LUNARG_DIRECT_DRIVER_LOADING_EXTENSION_NAME".."VK_LUNARG_direct_driver_loading"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_DIRECT_DRIVER_LOADING_INFO_LUNARG".."1000459000",
        "STRUCTURE_TYPE_DIRECT_DRIVER_LOADING_LIST_LUNARG".."1000459001"
    )

    VkDirectDriverLoadingModeLUNARG.values(
        "DIRECT_DRIVER_LOADING_MODE_EXCLUSIVE_LUNARG".."0",
        "DIRECT_DRIVER_LOADING_MODE_INCLUSIVE_LUNARG".."1"
    )
}