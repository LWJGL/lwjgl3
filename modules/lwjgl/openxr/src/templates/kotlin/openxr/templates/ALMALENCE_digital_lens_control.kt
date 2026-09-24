/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val ALMALENCE_digital_lens_control = "ALMALENCEDigitalLensControl".nativeClassXR("ALMALENCE_digital_lens_control", type = "instance", postfix = "ALMALENCE") {
    ints(
        "ALMALENCE_digital_lens_control_SPEC_VERSION".."1"
    )

    strings(
        "ALMALENCE_DIGITAL_LENS_CONTROL_EXTENSION_NAME".."XR_ALMALENCE_digital_lens_control"
    )

    XrStructureType.values(
        "TYPE_DIGITAL_LENS_CONTROL_ALMALENCE".."1000196000"
    )

    XrDigitalLensControlFlagBitsALMALENCE.values(
        "DIGITAL_LENS_CONTROL_PROCESSING_DISABLE_BIT_ALMALENCE"..0x00000001
    )

    XrResult(
        "SetDigitalLensControlALMALENCE",

        XrSession("session"),
        XrDigitalLensControlALMALENCE.const.p("digitalLensControl")
    )
}