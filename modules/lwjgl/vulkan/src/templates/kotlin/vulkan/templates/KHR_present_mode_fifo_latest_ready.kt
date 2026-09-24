/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val KHR_present_mode_fifo_latest_ready = "KHRPresentModeFifoLatestReady".nativeClassVK("KHR_present_mode_fifo_latest_ready", type = "device", postfix = "KHR") {
    ints(
        "KHR_PRESENT_MODE_FIFO_LATEST_READY_SPEC_VERSION".."1"
    )

    strings(
        "KHR_PRESENT_MODE_FIFO_LATEST_READY_EXTENSION_NAME".."VK_KHR_present_mode_fifo_latest_ready"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_PRESENT_MODE_FIFO_LATEST_READY_FEATURES_KHR".."1000361000"
    )

    VkPresentModeKHR.values(
        "PRESENT_MODE_FIFO_LATEST_READY_KHR".."1000361000"
    )
}