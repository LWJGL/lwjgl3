/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val FB_space_warp = "FBSpaceWarp".nativeClassXR("FB_space_warp", type = "instance", postfix = "FB") {
    ints(
        "FB_space_warp_SPEC_VERSION".."2"
    )

    strings(
        "FB_SPACE_WARP_EXTENSION_NAME".."XR_FB_space_warp"
    )

    XrStructureType.values(
        "TYPE_COMPOSITION_LAYER_SPACE_WARP_INFO_FB".."1000171000",
        "TYPE_SYSTEM_SPACE_WARP_PROPERTIES_FB".."1000171001"
    )

    XrCompositionLayerSpaceWarpInfoFlagBitsFB.values(
        "COMPOSITION_LAYER_SPACE_WARP_INFO_FRAME_SKIP_BIT_FB"..0x00000001
    )
}