/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class BDSpatialLightEstimation {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateEnvironmentTextureResolutionsBD(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int resolutionCapacityInput, @FFMPointer long resolutionCountOutput, @FFMNullable @FFMPointer long resolutions);
        int EnumerateEnvironmentTexturePixelFormatsBD(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int pixelFormatCapacityInput, @FFMPointer long pixelFormatCountOutput, @FFMNullable @FFMPointer long pixelFormats);
        int EnumerateEnvironmentTextureTransferTypesBD(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int transferTypeCapacityInput, @FFMPointer long transferTypeCountOutput, @FFMNullable @FFMPointer long transferTypes);
    }

    public static final int XR_BD_spatial_light_estimation_SPEC_VERSION = 1;

    public static final String XR_BD_SPATIAL_LIGHT_ESTIMATION_EXTENSION_NAME = "XR_BD_spatial_light_estimation";

    public static final int
        XR_TYPE_SYSTEM_LIGHT_ESTIMATION_PROPERTIES_BD               = 1000397000,
        XR_TYPE_SENSE_DATA_PROVIDER_CREATE_INFO_LIGHT_ESTIMATION_BD = 1000397001,
        XR_TYPE_ENVIRONMENT_TEXTURE_CREATE_CONFIG_INFO_BD           = 1000397002,
        XR_TYPE_LIGHT_ESTIMATION_DATA_ENVIRONMENT_TEXTURE_RAW_BD    = 1000397003,
        XR_TYPE_LIGHT_ESTIMATION_DATA_SPHERICAL_HARMONICS_BD        = 1000397005,
        XR_TYPE_SPATIAL_ENTITY_COMPONENT_DATA_LIGHT_ESTIMATION_BD   = 1000397006;

    public static final int XR_SPATIAL_ENTITY_COMPONENT_TYPE_LIGHT_ESTIMATION_BD = 1000397000;

    public static final int XR_SENSE_DATA_PROVIDER_TYPE_LIGHT_ESTIMATION_BD = 1000397000;

    public static final long
        XR_LIGHT_ESTIMATION_CREATE_SPHERICAL_HARMONICS_BIT_BD = 0x1L,
        XR_LIGHT_ESTIMATION_CREATE_ENVIRONMENT_TEXTURE_BIT_BD = 0x2L;

    public static final int
        XR_ENVIRONMENT_TEXTURE_PIXEL_FORMAT_RGB_16FLOAT_BD  = 0,
        XR_ENVIRONMENT_TEXTURE_PIXEL_FORMAT_RGBA_16FLOAT_BD = 1;

    public static final int
        XR_ENVIRONMENT_TEXTURE_RESOLUTION_8_8_BD     = 0,
        XR_ENVIRONMENT_TEXTURE_RESOLUTION_16_16_BD   = 1,
        XR_ENVIRONMENT_TEXTURE_RESOLUTION_32_32_BD   = 2,
        XR_ENVIRONMENT_TEXTURE_RESOLUTION_64_64_BD   = 3,
        XR_ENVIRONMENT_TEXTURE_RESOLUTION_128_128_BD = 4;

    public static final int XR_ENVIRONMENT_TEXTURE_TRANSFER_TYPE_RAW_BD = 0;

    public static final int XR_SPHERICAL_HARMONICS_KIND_TOTAL_BD = 0;

    protected BDSpatialLightEstimation() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateEnvironmentTextureResolutionsBD ] ---

    /** {@code XrResult xrEnumerateEnvironmentTextureResolutionsBD(XrSession session, uint32_t resolutionCapacityInput, uint32_t * resolutionCountOutput, XrEnvironmentTextureResolutionBD * resolutions)} */
    public static int nxrEnumerateEnvironmentTextureResolutionsBD(XrSession session, int resolutionCapacityInput, long resolutionCountOutput, long resolutions) {
        var __functionAddress = session.capabilities().xrEnumerateEnvironmentTextureResolutionsBD;
        return $.EnumerateEnvironmentTextureResolutionsBD(__functionAddress, session.address(), resolutionCapacityInput, resolutionCountOutput, resolutions);
    }

    /** {@code XrResult xrEnumerateEnvironmentTextureResolutionsBD(XrSession session, uint32_t resolutionCapacityInput, uint32_t * resolutionCountOutput, XrEnvironmentTextureResolutionBD * resolutions)} */
    public static @NativeType("XrResult") int xrEnumerateEnvironmentTextureResolutionsBD(XrSession session, @NativeType("uint32_t *") IntBuffer resolutionCountOutput, @Nullable @NativeType("XrEnvironmentTextureResolutionBD *") IntBuffer resolutions) {
        if (CHECKS) {
            check(resolutionCountOutput, 1);
        }
        return nxrEnumerateEnvironmentTextureResolutionsBD(session, remainingSafe(resolutions), memAddress(resolutionCountOutput), memAddressSafe(resolutions));
    }

    // --- [ xrEnumerateEnvironmentTexturePixelFormatsBD ] ---

    /** {@code XrResult xrEnumerateEnvironmentTexturePixelFormatsBD(XrSession session, uint32_t pixelFormatCapacityInput, uint32_t * pixelFormatCountOutput, XrEnvironmentTexturePixelFormatBD * pixelFormats)} */
    public static int nxrEnumerateEnvironmentTexturePixelFormatsBD(XrSession session, int pixelFormatCapacityInput, long pixelFormatCountOutput, long pixelFormats) {
        var __functionAddress = session.capabilities().xrEnumerateEnvironmentTexturePixelFormatsBD;
        return $.EnumerateEnvironmentTexturePixelFormatsBD(__functionAddress, session.address(), pixelFormatCapacityInput, pixelFormatCountOutput, pixelFormats);
    }

    /** {@code XrResult xrEnumerateEnvironmentTexturePixelFormatsBD(XrSession session, uint32_t pixelFormatCapacityInput, uint32_t * pixelFormatCountOutput, XrEnvironmentTexturePixelFormatBD * pixelFormats)} */
    public static @NativeType("XrResult") int xrEnumerateEnvironmentTexturePixelFormatsBD(XrSession session, @NativeType("uint32_t *") IntBuffer pixelFormatCountOutput, @Nullable @NativeType("XrEnvironmentTexturePixelFormatBD *") IntBuffer pixelFormats) {
        if (CHECKS) {
            check(pixelFormatCountOutput, 1);
        }
        return nxrEnumerateEnvironmentTexturePixelFormatsBD(session, remainingSafe(pixelFormats), memAddress(pixelFormatCountOutput), memAddressSafe(pixelFormats));
    }

    // --- [ xrEnumerateEnvironmentTextureTransferTypesBD ] ---

    /** {@code XrResult xrEnumerateEnvironmentTextureTransferTypesBD(XrSession session, uint32_t transferTypeCapacityInput, uint32_t * transferTypeCountOutput, XrEnvironmentTextureTransferTypeBD * transferTypes)} */
    public static int nxrEnumerateEnvironmentTextureTransferTypesBD(XrSession session, int transferTypeCapacityInput, long transferTypeCountOutput, long transferTypes) {
        var __functionAddress = session.capabilities().xrEnumerateEnvironmentTextureTransferTypesBD;
        return $.EnumerateEnvironmentTextureTransferTypesBD(__functionAddress, session.address(), transferTypeCapacityInput, transferTypeCountOutput, transferTypes);
    }

    /** {@code XrResult xrEnumerateEnvironmentTextureTransferTypesBD(XrSession session, uint32_t transferTypeCapacityInput, uint32_t * transferTypeCountOutput, XrEnvironmentTextureTransferTypeBD * transferTypes)} */
    public static @NativeType("XrResult") int xrEnumerateEnvironmentTextureTransferTypesBD(XrSession session, @NativeType("uint32_t *") IntBuffer transferTypeCountOutput, @Nullable @NativeType("XrEnvironmentTextureTransferTypeBD *") IntBuffer transferTypes) {
        if (CHECKS) {
            check(transferTypeCountOutput, 1);
        }
        return nxrEnumerateEnvironmentTextureTransferTypesBD(session, remainingSafe(transferTypes), memAddress(transferTypeCountOutput), memAddressSafe(transferTypes));
    }

}