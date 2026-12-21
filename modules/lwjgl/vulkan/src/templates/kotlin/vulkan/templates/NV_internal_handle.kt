/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val NV_internal_handle = "NVInternalHandle".nativeClassVK("NV_internal_handle", type = "device", postfix = "NV") {
    ints(
        "NV_INTERNAL_HANDLE_SPEC_VERSION".."1"
    )

    strings(
        "NV_INTERNAL_HANDLE_EXTENSION_NAME".."VK_NV_internal_handle"
    )

    void(
        "GetPhysicalDeviceInternalHandleNV",

        VkPhysicalDevice("physicalDevice"),
        Check(1)..VkInternalHandleNV.p("pHandle")
    )

    void(
        "GetDeviceInternalHandleNV",

        VkDevice("device"),
        Check(1)..VkInternalHandleNV.p("pHandle")
    )

    void(
        "GetQueueInternalHandleNV",

        VkQueue("queue"),
        Check(1)..VkInternalHandleNV.p("pHandle")
    )

    void(
        "GetCommandBufferInternalHandleNV",

        VkCommandBuffer("commandBuffer"),
        Check(1)..VkInternalHandleNV.p("pHandle")
    )
}