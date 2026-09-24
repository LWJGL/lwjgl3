/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_container_self_rendering = "EXTSpatialContainerSelfRendering".nativeClassXR("EXT_spatial_container_self_rendering", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_container_self_rendering_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_CONTAINER_SELF_RENDERING_EXTENSION_NAME".."XR_EXT_spatial_container_self_rendering"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT".."1000813000",
        "TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT".."1000813001",
        "TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT".."1000813002",
        "TYPE_SPATIAL_CONTAINER_LAYER_EXT".."1000813003",
        "TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT".."1000813004",
        "TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT".."1000813005",
        "TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT".."1000813006",
        "TYPE_SPATIAL_CONTAINER_END_INFO_EXT".."1000813007",
        "TYPE_SPATIAL_CONTAINER_LAYER_VOLUME_CLIPPING_EXT".."1000813008"
    )

    XrSpatialContainerGraphicsPresentationEXT.values(
        "SPATIAL_CONTAINER_GRAPHICS_PRESENTATION_SELF_RENDERING_EXT".."1000813000"
    )

    XrResult.values(
        "ERROR_SPATIAL_CONTAINER_IS_RENDERING_EXT".."-1000813001",
        "ERROR_SPATIAL_CONTAINER_NOT_RENDERING_EXT".."-1000813002",
        "ERROR_SPATIAL_CONTAINER_MISSING_EXT".."-1000813003",
        "ERROR_SPATIAL_CONTAINER_DUPLICATE_EXT".."-1000813004",
        "ERROR_SPATIAL_CONTAINER_GRAPHICS_PRESENTATION_MISSING_EXT".."-1000813005"
    )

    XrResult(
        "BeginSpatialContainerRenderingEXT",

        XrSession("session"),
        XrSpatialContainerBeginInfoEXT.const.p("beginInfo")
    )

    XrResult(
        "EndSpatialContainerRenderingEXT",

        XrSession("session"),
        XrSpatialContainerEndInfoEXT.const.p("endInfo")
    )

    XrResult(
        "LocateSpatialContainerViewsEXT",

        XrSession("session"),
        XrSpatialContainerViewsLocateInfoEXT.const.p("locateInfo"),
        AutoSize("viewStates")..uint32_t("viewStateCount"),
        XrSpatialContainerViewStateEXT.p("viewStates"),
        AutoSize("views")..uint32_t("viewCount"),
        XrView.p("views")
    )
}