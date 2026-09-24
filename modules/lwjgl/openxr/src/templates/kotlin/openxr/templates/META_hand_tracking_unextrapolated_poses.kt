/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val META_hand_tracking_unextrapolated_poses = "METAHandTrackingUnextrapolatedPoses".nativeClassXR("META_hand_tracking_unextrapolated_poses", type = "instance", postfix = "META") {
    ints(
        "META_hand_tracking_unextrapolated_poses_SPEC_VERSION".."1"
    )

    strings(
        "META_HAND_TRACKING_UNEXTRAPOLATED_POSES_EXTENSION_NAME".."XR_META_hand_tracking_unextrapolated_poses"
    )

    XrStructureType.values(
        "TYPE_HAND_TRACKING_UNEXTRAPOLATED_POSES_REQUEST_META".."1000693000",
        "TYPE_HAND_TRACKING_UNEXTRAPOLATED_POSES_META".."1000693001"
    )
}