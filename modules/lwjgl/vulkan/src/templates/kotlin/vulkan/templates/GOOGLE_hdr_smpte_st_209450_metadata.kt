/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package vulkan.templates

import org.lwjgl.generator.*
import vulkan.*

val GOOGLE_hdr_smpte_st_209450_metadata = "GOOGLEHdrSmpteSt209450Metadata".nativeClassVK("GOOGLE_hdr_smpte_st_209450_metadata", type = "device", postfix = "GOOGLE") {
    ints(
        "GOOGLE_HDR_SMPTE_ST_209450_METADATA_SPEC_VERSION".."1"
    )

    strings(
        "GOOGLE_HDR_SMPTE_ST_209450_METADATA_EXTENSION_NAME".."VK_GOOGLE_hdr_smpte_st_209450_metadata"
    )

    VkStructureType.values(
        "STRUCTURE_TYPE_PHYSICAL_DEVICE_HDR_SMPTE_ST_209450_FEATURES_GOOGLE".."1000718000",
        "STRUCTURE_TYPE_HDR_SMPTE_ST_209450_GOOGLE".."1000718001",
        "STRUCTURE_TYPE_SURFACE_CAPABILITIES_HDR_SMPTE_ST_209450_GOOGLE".."1000718002"
    )

    VkHdrSmpteSt209450PowerPreferenceGOOGLE.values(
        "HDR_SMPTE_ST_209450_POWER_PREFERENCE_COLOR_ACCURACY_GOOGLE".."0",
        "HDR_SMPTE_ST_209450_POWER_PREFERENCE_LOW_POWER_GOOGLE".."1"
    )
}