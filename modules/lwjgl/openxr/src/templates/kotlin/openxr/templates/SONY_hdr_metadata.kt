/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val SONY_hdr_metadata = "SONYHdrMetadata".nativeClassXR("SONY_hdr_metadata", type = "instance", postfix = "SONY") {
    IntConstant(
        "SONY_hdr_metadata_SPEC_VERSION".."1"
    )

    StringConstant(
        "SONY_HDR_METADATA_EXTENSION_NAME".."XR_SONY_hdr_metadata"
    )

    EnumConstant(
        "TYPE_HDR_METADATA_SONY".."1000777000"
    )

    XrResult(
        "SetHdrMetadataSONY",

        XrSwapchain("swapchain"),
        XrHdrMetadataSONY.const.p("hdrMetadata")
    )
}