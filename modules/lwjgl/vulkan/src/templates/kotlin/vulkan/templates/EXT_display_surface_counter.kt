/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val EXT_display_surface_counter = "EXTDisplaySurfaceCounter".nativeClassVK("EXT_display_surface_counter", type = "instance", postfix = "EXT") {
    ints(
        "EXT_DISPLAY_SURFACE_COUNTER_SPEC_VERSION".."1"
    )

    strings(
        "EXT_DISPLAY_SURFACE_COUNTER_EXTENSION_NAME".."VK_EXT_display_surface_counter"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_SURFACE_CAPABILITIES_2_EXT".."1000090000",
        "STRUCTURE_TYPE_SURFACE_CAPABILITIES2_EXT".."1000090000"
    )

    VkSurfaceCounterFlagBitsEXT.values(
        "SURFACE_COUNTER_VBLANK_BIT_EXT"..0x00000001,
        "SURFACE_COUNTER_VBLANK_EXT"..0x00000001
    )

    VkResult(
        "GetPhysicalDeviceSurfaceCapabilities2EXT",

        VkPhysicalDevice("physicalDevice"),
        VkSurfaceKHR("surface"),
        VkSurfaceCapabilities2EXT.p("pSurfaceCapabilities")
    )
}