/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_plane_semantic_label2 = "EXTSpatialPlaneSemanticLabel2".nativeClassXR("EXT_spatial_plane_semantic_label2", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_plane_semantic_label2_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_PLANE_SEMANTIC_LABEL2_EXTENSION_NAME".."XR_EXT_spatial_plane_semantic_label2"
    )

    XrSpatialComponentTypeEXT.values(
        "SPATIAL_COMPONENT_TYPE_PLANE_SEMANTIC_LABEL2_EXT".."1000869000"
    )

    XrSpatialCapabilityFeatureEXT.values(
        "SPATIAL_CAPABILITY_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT".."1000869000"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_COMPONENT_PLANE_SEMANTIC_LABEL2_LIST_EXT".."1000869000",
        "TYPE_SPATIAL_FEATURE_PLANE_SEMANTIC_LABEL2_SUBSET_EXT".."1000869001"
    )

    XrSpatialPlaneSemanticLabel2EXT.values(
        "SPATIAL_PLANE_SEMANTIC_LABEL2_UNCATEGORIZED_EXT".."1",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_FLOOR_EXT".."2",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_WALL_EXT".."3",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_CEILING_EXT".."4",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_TABLE_EXT".."5",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_DOOR_EXT".."6",
        "SPATIAL_PLANE_SEMANTIC_LABEL2_WINDOW_EXT".."7"
    )
}