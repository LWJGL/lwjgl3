/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_enumerate_swapchain_formats2 = "EXTEnumerateSwapchainFormats2".nativeClassXR("EXT_enumerate_swapchain_formats2", type = "instance", postfix = "EXT") {
    ints(
        "EXT_enumerate_swapchain_formats2_SPEC_VERSION".."1"
    )

    strings(
        "EXT_ENUMERATE_SWAPCHAIN_FORMATS2_EXTENSION_NAME".."XR_EXT_enumerate_swapchain_formats2"
    )

    XrStructureType.values(
        "TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT".."1000876000"
    )

    XrResult(
        "EnumerateSwapchainFormats2EXT",

        XrSession("session"),
        XrSwapchainFormatsEnumerateInfoEXT.p("enumerateInfo"),
        AutoSize("formats")..uint32_t("formatCapacityInput"),
        Check(1)..uint32_t.p("formatCountOutput"),
        nullable..int64_t.p("formats")
    )
}