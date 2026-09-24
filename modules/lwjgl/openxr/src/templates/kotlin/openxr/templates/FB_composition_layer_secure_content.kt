/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val FB_composition_layer_secure_content = "FBCompositionLayerSecureContent".nativeClassXR("FB_composition_layer_secure_content", type = "instance", postfix = "FB") {
    ints(
        "FB_composition_layer_secure_content_SPEC_VERSION".."1"
    )

    strings(
        "FB_COMPOSITION_LAYER_SECURE_CONTENT_EXTENSION_NAME".."XR_FB_composition_layer_secure_content"
    )

    XrStructureType.values(
        "TYPE_COMPOSITION_LAYER_SECURE_CONTENT_FB".."1000072000"
    )

    XrCompositionLayerSecureContentFlagBitsFB.values(
        "COMPOSITION_LAYER_SECURE_CONTENT_EXCLUDE_LAYER_BIT_FB"..0x00000001,
        "COMPOSITION_LAYER_SECURE_CONTENT_REPLACE_LAYER_BIT_FB"..0x00000002
    )
}