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

public class EXTSpatialImageTracking {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSpatialReferenceImageFormatsEXT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int capability, @FFMUnsigned int formatCapacityInput, @FFMPointer long formatCountOutput, @FFMNullable @FFMPointer long formats);
        int CreateSpatialImageTrackingDatabaseAsyncEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateSpatialImageTrackingDatabaseCompleteEXT(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int DestroySpatialImageTrackingDatabaseEXT(MemorySegment __functionAddress, @FFMPointer long database);
    }

    public static final int XR_EXT_spatial_image_tracking_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_IMAGE_TRACKING_EXTENSION_NAME = "XR_EXT_spatial_image_tracking";

    public static final int XR_OBJECT_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_EXT = 1000782000;

    public static final int
        XR_ERROR_SPATIAL_IMAGE_FORMAT_UNSUPPORTED_EXT = -1000782001,
        XR_ERROR_SPATIAL_IMAGE_INVALID_EXT            = -1000782002,
        XR_ERROR_SPATIAL_IMAGE_SIZE_MISSING_EXT       = -1000782003;

    public static final int
        XR_TYPE_SPATIAL_REFERENCE_IMAGE_EXT                           = 1000782000,
        XR_TYPE_SPATIAL_IMAGE_STATIC_OPTIMIZATION_EXT                 = 1000782001,
        XR_TYPE_SPATIAL_IMAGE_SIZE_EXT                                = 1000782002,
        XR_TYPE_SPATIAL_CAPABILITY_CONFIGURATION_IMAGE_TRACKING_EXT   = 1000782003,
        XR_TYPE_SPATIAL_IMAGE_TRACKING_DATABASE_CREATE_INFO_EXT       = 1000782004,
        XR_TYPE_SPATIAL_COMPONENT_IMAGE_2D_LIST_EXT                   = 1000782005,
        XR_TYPE_CREATE_SPATIAL_IMAGE_TRACKING_DATABASE_COMPLETION_EXT = 1000782006;

    public static final int XR_SPATIAL_CAPABILITY_IMAGE_TRACKING_EXT = 1000782000;

    public static final int XR_SPATIAL_COMPONENT_TYPE_IMAGE_2D_EXT = 1000782000;

    public static final int
        XR_SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_AUTOMATIC_SIZE_IMAGES_EXT = 1000782000,
        XR_SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_STATIC_IMAGES_EXT         = 1000782001,
        XR_SPATIAL_CAPABILITY_FEATURE_IMAGE_TRACKING_FIXED_SIZE_IMAGES_EXT     = 1000782002;

    public static final int
        XR_SPATIAL_REFERENCE_IMAGE_FORMAT_RGBA_8888_EXT   = 1,
        XR_SPATIAL_REFERENCE_IMAGE_FORMAT_RGB_888_EXT     = 2,
        XR_SPATIAL_REFERENCE_IMAGE_FORMAT_YUV_420_888_EXT = 3;

    protected EXTSpatialImageTracking() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSpatialReferenceImageFormatsEXT ] ---

    /** {@code XrResult xrEnumerateSpatialReferenceImageFormatsEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, uint32_t formatCapacityInput, uint32_t * formatCountOutput, XrSpatialReferenceImageFormatEXT * formats)} */
    public static int nxrEnumerateSpatialReferenceImageFormatsEXT(XrInstance instance, long systemId, int capability, int formatCapacityInput, long formatCountOutput, long formats) {
        var __functionAddress = instance.capabilities().xrEnumerateSpatialReferenceImageFormatsEXT;
        return $.EnumerateSpatialReferenceImageFormatsEXT(__functionAddress, instance.address(), systemId, capability, formatCapacityInput, formatCountOutput, formats);
    }

    /** {@code XrResult xrEnumerateSpatialReferenceImageFormatsEXT(XrInstance instance, XrSystemId systemId, XrSpatialCapabilityEXT capability, uint32_t formatCapacityInput, uint32_t * formatCountOutput, XrSpatialReferenceImageFormatEXT * formats)} */
    public static @NativeType("XrResult") int xrEnumerateSpatialReferenceImageFormatsEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("XrSpatialCapabilityEXT") int capability, @NativeType("uint32_t *") IntBuffer formatCountOutput, @Nullable @NativeType("XrSpatialReferenceImageFormatEXT *") IntBuffer formats) {
        if (CHECKS) {
            check(formatCountOutput, 1);
        }
        return nxrEnumerateSpatialReferenceImageFormatsEXT(instance, systemId, capability, remainingSafe(formats), memAddress(formatCountOutput), memAddressSafe(formats));
    }

    // --- [ xrCreateSpatialImageTrackingDatabaseAsyncEXT ] ---

    /** {@code XrResult xrCreateSpatialImageTrackingDatabaseAsyncEXT(XrSession session, XrSpatialImageTrackingDatabaseCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateSpatialImageTrackingDatabaseAsyncEXT(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateSpatialImageTrackingDatabaseAsyncEXT;
        if (CHECKS) {
            XrSpatialImageTrackingDatabaseCreateInfoEXT.validate(createInfo);
        }
        return $.CreateSpatialImageTrackingDatabaseAsyncEXT(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateSpatialImageTrackingDatabaseAsyncEXT(XrSession session, XrSpatialImageTrackingDatabaseCreateInfoEXT const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialImageTrackingDatabaseAsyncEXT(XrSession session, @NativeType("XrSpatialImageTrackingDatabaseCreateInfoEXT const *") XrSpatialImageTrackingDatabaseCreateInfoEXT createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialImageTrackingDatabaseAsyncEXT(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialImageTrackingDatabaseCompleteEXT ] ---

    /** {@code XrResult xrCreateSpatialImageTrackingDatabaseCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialImageTrackingDatabaseCompletionEXT * completion)} */
    public static int nxrCreateSpatialImageTrackingDatabaseCompleteEXT(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateSpatialImageTrackingDatabaseCompleteEXT;
        return $.CreateSpatialImageTrackingDatabaseCompleteEXT(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateSpatialImageTrackingDatabaseCompleteEXT(XrSession session, XrFutureEXT future, XrCreateSpatialImageTrackingDatabaseCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialImageTrackingDatabaseCompleteEXT(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateSpatialImageTrackingDatabaseCompletionEXT *") XrCreateSpatialImageTrackingDatabaseCompletionEXT completion) {
        return nxrCreateSpatialImageTrackingDatabaseCompleteEXT(session, future, completion.address());
    }

    // --- [ xrDestroySpatialImageTrackingDatabaseEXT ] ---

    /** {@code XrResult xrDestroySpatialImageTrackingDatabaseEXT(XrSpatialImageTrackingDatabaseEXT database)} */
    public static @NativeType("XrResult") int xrDestroySpatialImageTrackingDatabaseEXT(XrSpatialImageTrackingDatabaseEXT database) {
        var __functionAddress = database.capabilities().xrDestroySpatialImageTrackingDatabaseEXT;
        return $.DestroySpatialImageTrackingDatabaseEXT(__functionAddress, database.address());
    }

}