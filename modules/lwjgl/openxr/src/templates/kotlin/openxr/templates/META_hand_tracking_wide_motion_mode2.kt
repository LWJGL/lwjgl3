/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val META_hand_tracking_wide_motion_mode2 = "METAHandTrackingWideMotionMode2".nativeClassXR("META_hand_tracking_wide_motion_mode2", type = "instance", postfix = "META") {
    ints(
        "META_hand_tracking_wide_motion_mode2_SPEC_VERSION".."1"
    )

    strings(
        "META_HAND_TRACKING_WIDE_MOTION_MODE2_EXTENSION_NAME".."XR_META_hand_tracking_wide_motion_mode2"
    )

    XrHandTrackingDataSourceEXT.values(
        "HAND_TRACKING_DATA_SOURCE_UNOBSTRUCTED_WIDE_MOTION_META".."1000695000"
    )
}