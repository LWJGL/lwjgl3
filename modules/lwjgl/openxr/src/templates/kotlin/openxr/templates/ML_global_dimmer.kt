/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val ML_global_dimmer = "MLGlobalDimmer".nativeClassXR("ML_global_dimmer", type = "instance", postfix = "ML") {
    ints(
        "ML_global_dimmer_SPEC_VERSION".."1"
    )

    strings(
        "ML_GLOBAL_DIMMER_EXTENSION_NAME".."XR_ML_global_dimmer"
    )

    XrStructureType.values(
        "TYPE_GLOBAL_DIMMER_FRAME_END_INFO_ML".."1000136000"
    )

    XrGlobalDimmerFrameEndInfoFlagBitsML.values(
        "GLOBAL_DIMMER_FRAME_END_INFO_ENABLED_BIT_ML"..0x00000001
    )
}