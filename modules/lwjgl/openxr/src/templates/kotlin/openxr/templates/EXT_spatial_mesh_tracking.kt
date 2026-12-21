/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_mesh_tracking = "EXTSpatialMeshTracking".nativeClassXR("EXT_spatial_mesh_tracking", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_mesh_tracking_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_MESH_TRACKING_EXTENSION_NAME".."XR_EXT_spatial_mesh_tracking"
    )

    XrSpatialCapabilityEXT.values(
        "SPATIAL_CAPABILITY_MESH_TRACKING_EXT".."1000783000"
    )

    XrSpatialCapabilityFeatureEXT.values(
        "SPATIAL_CAPABILITY_FEATURE_TRACK_WATERTIGHT_MESH_EXT".."1000783000"
    )

    XrSpatialComponentTypeEXT.values(
        "SPATIAL_COMPONENT_TYPE_MESH_3D_NORMALS_EXT".."1000783000",
        "SPATIAL_COMPONENT_TYPE_MESH_3D_VERTEX_SEMANTIC_LABELS_EXT".."1000783001",
        "SPATIAL_COMPONENT_TYPE_MESH_3D_TRIANGLE_SEMANTIC_LABELS_EXT".."1000783002"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_CAPABILITY_CONFIGURATION_MESH_TRACKING_EXT".."1000783000",
        "TYPE_SPATIAL_FEATURE_TRACK_WATERTIGHT_MESH_EXT".."1000783001",
        "TYPE_SPATIAL_COMPONENT_MESH_3D_NORMALS_LIST_EXT".."1000783002",
        "TYPE_SPATIAL_COMPONENT_MESH_3D_VERTEX_SEMANTIC_LABELS_LIST_EXT".."1000783003",
        "TYPE_SPATIAL_COMPONENT_MESH_3D_TRIANGLE_SEMANTIC_LABELS_LIST_EXT".."1000783004"
    )

    XrSpatialMeshSemanticLabelEXT.values(
        "SPATIAL_MESH_SEMANTIC_LABEL_UNCATEGORIZED_EXT".."1",
        "SPATIAL_MESH_SEMANTIC_LABEL_FLOOR_EXT".."2",
        "SPATIAL_MESH_SEMANTIC_LABEL_WALL_EXT".."3",
        "SPATIAL_MESH_SEMANTIC_LABEL_CEILING_EXT".."4",
        "SPATIAL_MESH_SEMANTIC_LABEL_TABLE_EXT".."5",
        "SPATIAL_MESH_SEMANTIC_LABEL_CHAIR_EXT".."6",
        "SPATIAL_MESH_SEMANTIC_LABEL_SOFA_EXT".."7",
        "SPATIAL_MESH_SEMANTIC_LABEL_BED_EXT".."8"
    )
}