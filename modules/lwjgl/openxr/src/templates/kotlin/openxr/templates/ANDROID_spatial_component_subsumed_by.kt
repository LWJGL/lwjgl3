/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val ANDROID_spatial_component_subsumed_by = "ANDROIDSpatialComponentSubsumedBy".nativeClassXR("ANDROID_spatial_component_subsumed_by", type = "instance", postfix = "ANDROID") {
    ints(
        "ANDROID_spatial_component_subsumed_by_SPEC_VERSION".."1"
    )

    strings(
        "ANDROID_SPATIAL_COMPONENT_SUBSUMED_BY_EXTENSION_NAME".."XR_ANDROID_spatial_component_subsumed_by"
    )

    XrSpatialComponentTypeEXT.values(
        "SPATIAL_COMPONENT_TYPE_SUBSUMED_BY_ANDROID".."1000791000"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_DISCOVERY_UNIQUE_ENTITIES_FILTER_ANDROID".."1000791001",
        "TYPE_SPATIAL_COMPONENT_SUBSUMED_BY_LIST_ANDROID".."1000791002"
    )
}