/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val FB_hand_tracking_capsules = "FBHandTrackingCapsules".nativeClassXR("FB_hand_tracking_capsules", type = "instance", postfix = "FB") {
    ints(
        "FB_hand_tracking_capsules_SPEC_VERSION".."3"
    )

    strings(
        "FB_HAND_TRACKING_CAPSULES_EXTENSION_NAME".."XR_FB_hand_tracking_capsules"
    )

    ints(
        "HAND_TRACKING_CAPSULE_POINT_COUNT_FB".."2"
    )

    ints(
        "HAND_TRACKING_CAPSULE_COUNT_FB".."19"
    )

    ints(
        "FB_HAND_TRACKING_CAPSULE_POINT_COUNT".."2"
    )

    ints(
        "FB_HAND_TRACKING_CAPSULE_COUNT".."19"
    )

    XrStructureType.values(
        "TYPE_HAND_TRACKING_CAPSULES_STATE_FB".."1000112000"
    )
}