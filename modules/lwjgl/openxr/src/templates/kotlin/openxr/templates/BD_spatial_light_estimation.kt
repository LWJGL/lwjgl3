/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val BD_spatial_light_estimation = "BDSpatialLightEstimation".nativeClassXR("BD_spatial_light_estimation", type = "instance", postfix = "BD") {
    ints(
        "BD_spatial_light_estimation_SPEC_VERSION".."1"
    )

    strings(
        "BD_SPATIAL_LIGHT_ESTIMATION_EXTENSION_NAME".."XR_BD_spatial_light_estimation"
    )

    XrStructureType.values(
        "TYPE_SYSTEM_LIGHT_ESTIMATION_PROPERTIES_BD".."1000397000",
        "TYPE_SENSE_DATA_PROVIDER_CREATE_INFO_LIGHT_ESTIMATION_BD".."1000397001",
        "TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD".."1000397002",
        "TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD".."1000397003",
        "TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD".."1000397005",
        "TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD".."1000397006"
    )

    XrSpatialEntityComponentTypeBD.values(
        "SPATIAL_ENTITY_COMPONENT_TYPE_LIGHT_ESTIMATION_BD".."1000397000"
    )

    XrSenseDataProviderTypeBD.values(
        "SENSE_DATA_PROVIDER_TYPE_LIGHT_ESTIMATION_BD".."1000397000"
    )

    XrLightEstimationCreateFlagBitsBD.values(
        "LIGHT_ESTIMATION_CREATE_SPHERICAL_HARMONICS_BIT_BD"..0x00000001,
        "LIGHT_ESTIMATION_CREATE_ENVIRONMENT_TEXTURE_BIT_BD"..0x00000002
    )

    XrEnvironmentTexturePixelFormatBD.values(
        "ENVIRONMENT_TEXTURE_PIXEL_FORMAT_RGB_16FLOAT_BD".."0",
        "ENVIRONMENT_TEXTURE_PIXEL_FORMAT_RGBA_16FLOAT_BD".."1"
    )

    XrEnvironmentTextureResolutionBD.values(
        "ENVIRONMENT_TEXTURE_RESOLUTION_8_8_BD".."0",
        "ENVIRONMENT_TEXTURE_RESOLUTION_16_16_BD".."1",
        "ENVIRONMENT_TEXTURE_RESOLUTION_32_32_BD".."2",
        "ENVIRONMENT_TEXTURE_RESOLUTION_64_64_BD".."3",
        "ENVIRONMENT_TEXTURE_RESOLUTION_128_128_BD".."4"
    )

    XrEnvironmentTextureTransferTypeBD.values(
        "ENVIRONMENT_TEXTURE_TRANSFER_TYPE_RAW_BD".."0"
    )

    XrSphericalHarmonicsKindBD.values(
        "SPHERICAL_HARMONICS_KIND_TOTAL_BD".."0"
    )

    XrResult(
        "EnumerateEnvironmentTextureResolutionsBD",

        XrSession("session"),
        AutoSize("resolutions")..uint32_t("resolutionCapacityInput"),
        Check(1)..uint32_t.p("resolutionCountOutput"),
        nullable..XrEnvironmentTextureResolutionBD.p("resolutions")
    )

    XrResult(
        "EnumerateEnvironmentTexturePixelFormatsBD",

        XrSession("session"),
        AutoSize("pixelFormats")..uint32_t("pixelFormatCapacityInput"),
        Check(1)..uint32_t.p("pixelFormatCountOutput"),
        nullable..XrEnvironmentTexturePixelFormatBD.p("pixelFormats")
    )

    XrResult(
        "EnumerateEnvironmentTextureTransferTypesBD",

        XrSession("session"),
        AutoSize("transferTypes")..uint32_t("transferTypeCapacityInput"),
        Check(1)..uint32_t.p("transferTypeCountOutput"),
        nullable..XrEnvironmentTextureTransferTypeBD.p("transferTypes")
    )
}