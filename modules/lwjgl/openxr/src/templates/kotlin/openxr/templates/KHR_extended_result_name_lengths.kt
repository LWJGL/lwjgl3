/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val KHR_extended_result_name_lengths = "KHRExtendedResultNameLengths".nativeClassXR("KHR_extended_result_name_lengths", type = "instance", postfix = "KHR") {
    IntConstant(
        "KHR_extended_result_name_lengths_SPEC_VERSION".."1"
    )

    StringConstant(
        "KHR_EXTENDED_RESULT_NAME_LENGTHS_EXTENSION_NAME".."XR_KHR_extended_result_name_lengths"
    )

    EnumConstant(
        "MAX_RESULT_STRING_SIZE_EXTENDED_KHR".."256"
    )

    XrResult(
        "ResultToString2KHR",

        XrInstance("instance"),
        XrResult("value"),
        Check("XR_MAX_RESULT_STRING_SIZE_EXTENDED_KHR")..charUTF8.p("buffer")
    )
}