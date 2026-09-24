/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_container = "EXTSpatialContainer".nativeClassXR("EXT_spatial_container", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_container_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_CONTAINER_EXTENSION_NAME".."XR_EXT_spatial_container"
    )

    XrObjectType.values(
        "OBJECT_TYPE_SPATIAL_CONTAINER_EXT".."1000810000"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT".."1000810000",
        "TYPE_SPATIAL_CONTAINER_SPACE_CREATE_INFO_EXT".."1000810001",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_CLOSED_EXT".."1000810003",
        "TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT".."1000810004",
        "TYPE_SPATIAL_CONTAINER_BOUNDS_EXT".."1000810005",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT".."1000810006",
        "TYPE_SPATIAL_CONTAINER_BOUNDS_GET_INFO_EXT".."1000810007",
        "TYPE_SPATIAL_CONTAINER_STATE_GET_INFO_EXT".."1000810008",
        "TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT".."1000810009",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_CHANGED_EXT".."1000810010",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT".."1000810011",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT".."1000810012",
        "TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT".."1000810013",
        "TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT".."1000810014",
        "TYPE_SPATIAL_CONTAINER_STATE_EXT".."1000810015",
        "TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT".."1000810016"
    )

    XrResult.values(
        "ERROR_SPATIAL_CONTAINER_CLOSED_EXT".."-1000810000",
        "ERROR_SPATIAL_CONTAINERS_ENABLED_EXT".."-1000810001",
        "ERROR_SPATIAL_CONTAINERS_NOT_ENABLED_EXT".."-1000810002",
        "ERROR_COMPATIBLE_SPATIAL_CONTAINER_MISSING_EXT".."-1000810003"
    )

    XrSpatialContainerBoundsModeEXT.values(
        "SPATIAL_CONTAINER_BOUNDS_MODE_BOUNDED_EXT".."1",
        "SPATIAL_CONTAINER_BOUNDS_MODE_IMMERSIVE_EXT".."2"
    )

    XrSpatialContainerVolumeClippingEXT.values(
        "SPATIAL_CONTAINER_VOLUME_CLIPPING_NONE_EXT".."0",
        "SPATIAL_CONTAINER_VOLUME_CLIPPING_STRICT_EXT".."1"
    )

    XrResult(
        "CreateSpatialContainerEXT",

        XrSession("session"),
        XrSpatialContainerCreateInfoEXT.const.p("createInfo"),
        Check(1)..XrSpatialContainerEXT.p("spatialContainer")
    )

    XrResult(
        "DestroySpatialContainerEXT",

        XrSpatialContainerEXT("spatialContainer")
    )

    XrResult(
        "CreateSpatialContainerSpaceEXT",

        XrSession("session"),
        XrSpatialContainerSpaceCreateInfoEXT.const.p("createInfo"),
        Check(1)..XrSpace.p("space")
    )

    XrResult(
        "RequestSpatialContainerVisibleEXT",

        XrSpatialContainerEXT("spatialContainer"),
        XrSpatialContainerVisibleRequestInfoEXT.const.p("info")
    )

    XrResult(
        "RequestSpatialContainerBoundsModeEXT",

        XrSpatialContainerEXT("spatialContainer"),
        XrSpatialContainerBoundsModeRequestInfoEXT.const.p("info")
    )

    XrResult(
        "GetSpatialContainerBoundsEXT",

        XrSpatialContainerEXT("spatialContainer"),
        nullable..XrSpatialContainerBoundsGetInfoEXT.const.p("getInfo"),
        XrSpatialContainerBoundsEXT.p("bounds")
    )

    XrResult(
        "GetSpatialContainerStateEXT",

        XrSpatialContainerEXT("spatialContainer"),
        nullable..XrSpatialContainerStateGetInfoEXT.const.p("getInfo"),
        XrSpatialContainerStateEXT.p("state")
    )

    XrResult(
        "EnumerateSupportedSpatialContainerGraphicsPresentationsEXT",

        XrInstance("instance"),
        XrSystemId("systemId"),
        AutoSize("graphicsPresentations")..uint32_t("graphicsPresentationCapacityInput"),
        Check(1)..uint32_t.p("graphicsPresentationCountOutput"),
        nullable..XrSpatialContainerGraphicsPresentationEXT.p("graphicsPresentations")
    )
}