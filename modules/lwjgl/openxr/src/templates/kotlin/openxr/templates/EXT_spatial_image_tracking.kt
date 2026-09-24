/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_spatial_image_tracking = "EXTSpatialImageTracking".nativeClassXR("EXT_spatial_image_tracking", type = "instance", postfix = "EXT") {
    ints(
        "EXT_spatial_image_tracking_SPEC_VERSION".."1"
    )

    strings(
        "EXT_SPATIAL_IMAGE_TRACKING_EXTENSION_NAME".."XR_EXT_spatial_image_tracking"
    )

    XrObjectType.values(
        "OBJECT_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_EXT".."1000782000"
    )

    XrResult.values(
        "ERROR_SPATIAL_IMAGE_FORMAT_UNSUPPORTED_EXT".."-1000782001",
        "ERROR_SPATIAL_IMAGE_INVALID_EXT".."-1000782002",
        "ERROR_SPATIAL_IMAGE_SIZE_MISSING_EXT".."-1000782003"
    )

    XrStructureType.values(
        "TYPE_SPATIAL_REFERENCE_IMAGE_EXT".."1000782000",
        "TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT".."1000782001",
        "TYPE_SPATIAL_IMAGE_SIZE_EXT".."1000782002",
        "TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT".."1000782003",
        "TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT".."1000782004",
        "TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT".."1000782005",
        "TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT".."1000782006"
    )

    XrSpatialCapabilityEXT.values(
        "SPATIAL_CAPABILITY_IMAGE_TRACKING_EXT".."1000782000"
    )

    XrSpatialComponentTypeEXT.values(
        "SPATIAL_COMPONENT_TYPE_IMAGE_2D_EXT".."1000782000"
    )

    XrSpatialCapabilityFeatureEXT.values(
        "SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_AUTOMATIC_SIZE_IMAGES_EXT".."1000782000",
        "SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_STATIC_IMAGES_EXT".."1000782001",
        "SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_FIXED_SIZE_IMAGES_EXT".."1000782002"
    )

    XrSpatialReferenceImageFormatEXT.values(
        "SPATIAL_REFERENCE_IMAGE_FORMAT_RGBA_8888_EXT".."1",
        "SPATIAL_REFERENCE_IMAGE_FORMAT_RGB_888_EXT".."2",
        "SPATIAL_REFERENCE_IMAGE_FORMAT_YUV_420_888_EXT".."3"
    )

    XrResult(
        "EnumerateSpatialReferenceImageFormatsEXT",

        XrInstance("instance"),
        XrSystemId("systemId"),
        XrSpatialCapabilityEXT("capability"),
        AutoSize("formats")..uint32_t("formatCapacityInput"),
        Check(1)..uint32_t.p("formatCountOutput"),
        nullable..XrSpatialReferenceImageFormatEXT.p("formats")
    )

    XrResult(
        "CreateSpatialImageTrackingDatabaseAsyncEXT",

        XrSession("session"),
        XrSpatialImageTrackingDatabaseCreateInfoEXT.const.p("createInfo"),
        Check(1)..XrFutureEXT.p("future")
    )

    XrResult(
        "CreateSpatialImageTrackingDatabaseCompleteEXT",

        XrSession("session"),
        XrFutureEXT("future"),
        XrCreateSpatialImageTrackingDatabaseCompletionEXT.p("completion")
    )

    XrResult(
        "DestroySpatialImageTrackingDatabaseEXT",

        XrSpatialImageTrackingDatabaseEXT("database")
    )
}