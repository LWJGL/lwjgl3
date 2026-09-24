/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_ray_tracing_invocation_reorder = "EXTRayTracingInvocationReorder".nativeClassVK("EXT_ray_tracing_invocation_reorder", type = "device", postfix = "EXT") {
    ints(
        "EXT_RAY_TRACING_INVOCATION_REORDER_SPEC_VERSION".."2"
    )

    strings(
        "EXT_RAY_TRACING_INVOCATION_REORDER_EXTENSION_NAME".."VK_EXT_ray_tracing_invocation_reorder"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_RAY_TRACING_INVOCATION_REORDER_FEATURES_EXT".."1000581000",
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_RAY_TRACING_INVOCATION_REORDER_PROPERTIES_EXT".."1000581001"
    )

    VkRayTracingInvocationReorderModeEXT.values(
        "RAY_TRACING_INVOCATION_REORDER_MODE_NONE_EXT".."0",
        "RAY_TRACING_INVOCATION_REORDER_MODE_REORDER_EXT".."1"
    )
}