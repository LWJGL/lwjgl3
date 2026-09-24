/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val ANDROID_unbounded_reference_space = "ANDROIDUnboundedReferenceSpace".nativeClassXR("ANDROID_unbounded_reference_space", type = "instance", postfix = "ANDROID") {
    ints(
        "ANDROID_unbounded_reference_space_SPEC_VERSION".."1"
    )

    strings(
        "ANDROID_UNBOUNDED_REFERENCE_SPACE_EXTENSION_NAME".."XR_ANDROID_unbounded_reference_space"
    )

    XrReferenceSpaceType.values(
        "REFERENCE_SPACE_TYPE_UNBOUNDED_ANDROID".."1000467000"
    )
}