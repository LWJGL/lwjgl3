/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDGeospatial {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateGeospatialTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long geospatialTrackerOutput);
        int DestroyGeospatialTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long geospatialTracker);
        int LocateGeospatialPoseFromPoseANDROID(MemorySegment __functionAddress, @FFMPointer long geospatialTracker, @FFMPointer long locateInfo, @FFMPointer long geospatialPoseResult);
        int LocateGeospatialPoseANDROID(MemorySegment __functionAddress, @FFMPointer long geospatialTracker, @FFMPointer long locateInfo, @FFMPointer long location);
        int CheckVpsAvailabilityAsyncANDROID(MemorySegment __functionAddress, @FFMPointer long session, double latitude, double longitude, @FFMPointer long future);
        int CheckVpsAvailabilityCompleteANDROID(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
    }

    public static final int XR_ANDROID_geospatial_SPEC_VERSION = 1;

    public static final String XR_ANDROID_GEOSPATIAL_EXTENSION_NAME = "XR_ANDROID_geospatial";

    public static final int
        XR_TYPE_SYSTEM_GEOSPATIAL_PROPERTIES_ANDROID                = 1000789000,
        XR_TYPE_GEOSPATIAL_TRACKER_CREATE_INFO_ANDROID              = 1000789001,
        XR_TYPE_EVENT_DATA_GEOSPATIAL_TRACKER_STATE_CHANGED_ANDROID = 1000789002,
        XR_TYPE_GEOSPATIAL_POSE_FROM_POSE_LOCATE_INFO_ANDROID       = 1000789003,
        XR_TYPE_GEOSPATIAL_POSE_RESULT_ANDROID                      = 1000789004,
        XR_TYPE_GEOSPATIAL_POSE_LOCATE_INFO_ANDROID                 = 1000789005,
        XR_TYPE_VPS_AVAILABILITY_CHECK_COMPLETION_ANDROID           = 1000789006;

    public static final int XR_OBJECT_TYPE_GEOSPATIAL_TRACKER_ANDROID = 1000789000;

    public static final int
        XR_ERROR_GEOSPATIAL_TRACKER_NOT_RUNNING_ANDROID = -1000789000,
        XR_ERROR_GEOSPATIAL_COORDINATES_INVALID_ANDROID = -1000789001,
        XR_ERROR_GEOSPATIAL_CLOUD_AUTH_FAILED_ANDROID   = -1000789002;

    public static final int
        XR_GEOSPATIAL_TRACKER_STATE_STOPPED_ANDROID               = 0,
        XR_GEOSPATIAL_TRACKER_STATE_RUNNING_ANDROID               = 1,
        XR_GEOSPATIAL_TRACKER_STATE_INITIALIZATION_FAILED_ANDROID = 2;

    public static final long
        XR_GEOSPATIAL_POSE_ORIENTATION_VALID_BIT_ANDROID = 0x1L,
        XR_GEOSPATIAL_POSE_POSITION_VALID_BIT_ANDROID    = 0x2L;

    public static final int
        XR_VPS_AVAILABILITY_UNAVAILABLE_ANDROID = 1,
        XR_VPS_AVAILABILITY_AVAILABLE_ANDROID   = 2;

    protected ANDROIDGeospatial() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateGeospatialTrackerANDROID ] ---

    /** {@code XrResult xrCreateGeospatialTrackerANDROID(XrSession session, XrGeospatialTrackerCreateInfoANDROID const * createInfo, XrGeospatialTrackerANDROID * geospatialTrackerOutput)} */
    public static int nxrCreateGeospatialTrackerANDROID(XrSession session, long createInfo, long geospatialTrackerOutput) {
        var __functionAddress = session.capabilities().xrCreateGeospatialTrackerANDROID;
        return $.CreateGeospatialTrackerANDROID(__functionAddress, session.address(), createInfo, geospatialTrackerOutput);
    }

    /** {@code XrResult xrCreateGeospatialTrackerANDROID(XrSession session, XrGeospatialTrackerCreateInfoANDROID const * createInfo, XrGeospatialTrackerANDROID * geospatialTrackerOutput)} */
    public static @NativeType("XrResult") int xrCreateGeospatialTrackerANDROID(XrSession session, @NativeType("XrGeospatialTrackerCreateInfoANDROID const *") XrGeospatialTrackerCreateInfoANDROID createInfo, @NativeType("XrGeospatialTrackerANDROID *") PointerBuffer geospatialTrackerOutput) {
        if (CHECKS) {
            check(geospatialTrackerOutput, 1);
        }
        return nxrCreateGeospatialTrackerANDROID(session, createInfo.address(), memAddress(geospatialTrackerOutput));
    }

    // --- [ xrDestroyGeospatialTrackerANDROID ] ---

    /** {@code XrResult xrDestroyGeospatialTrackerANDROID(XrGeospatialTrackerANDROID geospatialTracker)} */
    public static @NativeType("XrResult") int xrDestroyGeospatialTrackerANDROID(XrGeospatialTrackerANDROID geospatialTracker) {
        var __functionAddress = geospatialTracker.capabilities().xrDestroyGeospatialTrackerANDROID;
        return $.DestroyGeospatialTrackerANDROID(__functionAddress, geospatialTracker.address());
    }

    // --- [ xrLocateGeospatialPoseFromPoseANDROID ] ---

    /** {@code XrResult xrLocateGeospatialPoseFromPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, XrGeospatialPoseFromPoseLocateInfoANDROID const * locateInfo, XrGeospatialPoseResultANDROID * geospatialPoseResult)} */
    public static int nxrLocateGeospatialPoseFromPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, long locateInfo, long geospatialPoseResult) {
        var __functionAddress = geospatialTracker.capabilities().xrLocateGeospatialPoseFromPoseANDROID;
        if (CHECKS) {
            XrGeospatialPoseFromPoseLocateInfoANDROID.validate(locateInfo);
        }
        return $.LocateGeospatialPoseFromPoseANDROID(__functionAddress, geospatialTracker.address(), locateInfo, geospatialPoseResult);
    }

    /** {@code XrResult xrLocateGeospatialPoseFromPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, XrGeospatialPoseFromPoseLocateInfoANDROID const * locateInfo, XrGeospatialPoseResultANDROID * geospatialPoseResult)} */
    public static @NativeType("XrResult") int xrLocateGeospatialPoseFromPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, @NativeType("XrGeospatialPoseFromPoseLocateInfoANDROID const *") XrGeospatialPoseFromPoseLocateInfoANDROID locateInfo, @NativeType("XrGeospatialPoseResultANDROID *") XrGeospatialPoseResultANDROID geospatialPoseResult) {
        return nxrLocateGeospatialPoseFromPoseANDROID(geospatialTracker, locateInfo.address(), geospatialPoseResult.address());
    }

    // --- [ xrLocateGeospatialPoseANDROID ] ---

    /** {@code XrResult xrLocateGeospatialPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, XrGeospatialPoseLocateInfoANDROID const * locateInfo, XrSpaceLocation * location)} */
    public static int nxrLocateGeospatialPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, long locateInfo, long location) {
        var __functionAddress = geospatialTracker.capabilities().xrLocateGeospatialPoseANDROID;
        if (CHECKS) {
            XrGeospatialPoseLocateInfoANDROID.validate(locateInfo);
        }
        return $.LocateGeospatialPoseANDROID(__functionAddress, geospatialTracker.address(), locateInfo, location);
    }

    /** {@code XrResult xrLocateGeospatialPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, XrGeospatialPoseLocateInfoANDROID const * locateInfo, XrSpaceLocation * location)} */
    public static @NativeType("XrResult") int xrLocateGeospatialPoseANDROID(XrGeospatialTrackerANDROID geospatialTracker, @NativeType("XrGeospatialPoseLocateInfoANDROID const *") XrGeospatialPoseLocateInfoANDROID locateInfo, @NativeType("XrSpaceLocation *") XrSpaceLocation location) {
        return nxrLocateGeospatialPoseANDROID(geospatialTracker, locateInfo.address(), location.address());
    }

    // --- [ xrCheckVpsAvailabilityAsyncANDROID ] ---

    /** {@code XrResult xrCheckVpsAvailabilityAsyncANDROID(XrSession session, double latitude, double longitude, XrFutureEXT * future)} */
    public static int nxrCheckVpsAvailabilityAsyncANDROID(XrSession session, double latitude, double longitude, long future) {
        var __functionAddress = session.capabilities().xrCheckVpsAvailabilityAsyncANDROID;
        return $.CheckVpsAvailabilityAsyncANDROID(__functionAddress, session.address(), latitude, longitude, future);
    }

    /** {@code XrResult xrCheckVpsAvailabilityAsyncANDROID(XrSession session, double latitude, double longitude, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCheckVpsAvailabilityAsyncANDROID(XrSession session, double latitude, double longitude, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCheckVpsAvailabilityAsyncANDROID(session, latitude, longitude, memAddress(future));
    }

    // --- [ xrCheckVpsAvailabilityCompleteANDROID ] ---

    /** {@code XrResult xrCheckVpsAvailabilityCompleteANDROID(XrSession session, XrFutureEXT future, XrVPSAvailabilityCheckCompletionANDROID * completion)} */
    public static int nxrCheckVpsAvailabilityCompleteANDROID(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCheckVpsAvailabilityCompleteANDROID;
        return $.CheckVpsAvailabilityCompleteANDROID(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCheckVpsAvailabilityCompleteANDROID(XrSession session, XrFutureEXT future, XrVPSAvailabilityCheckCompletionANDROID * completion)} */
    public static @NativeType("XrResult") int xrCheckVpsAvailabilityCompleteANDROID(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrVPSAvailabilityCheckCompletionANDROID *") XrVPSAvailabilityCheckCompletionANDROID completion) {
        return nxrCheckVpsAvailabilityCompleteANDROID(session, future, completion.address());
    }

}