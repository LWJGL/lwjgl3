/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDEyeTracking {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateEyeTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long eyeTracker);
        int DestroyEyeTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long eyeTracker);
        int GetFineTrackingEyesInfoANDROID(MemorySegment __functionAddress, @FFMPointer long eyeTracker, @FFMPointer long getInfo, @FFMPointer long eyesOutput);
        int GetCoarseTrackingEyesInfoANDROID(MemorySegment __functionAddress, @FFMPointer long eyeTracker, @FFMPointer long getInfo, @FFMPointer long eyesOutput);
    }

    public static final int XR_ANDROID_eye_tracking_SPEC_VERSION = 1;

    public static final String XR_ANDROID_EYE_TRACKING_EXTENSION_NAME = "XR_ANDROID_eye_tracking";

    public static final int
        XR_TYPE_EYES_ANDROID                           = 1000456000,
        XR_TYPE_EYE_TRACKER_CREATE_INFO_ANDROID        = 1000456001,
        XR_TYPE_EYES_GET_INFO_ANDROID                  = 1000456002,
        XR_TYPE_SYSTEM_EYE_TRACKING_PROPERTIES_ANDROID = 1000456004;

    public static final int XR_OBJECT_TYPE_EYE_TRACKER_ANDROID = 1000456000;

    public static final int XR_EYE_MAX_ANDROID = 2;

    public static final int
        XR_EYE_INDEX_LEFT_ANDROID  = 0,
        XR_EYE_INDEX_RIGHT_ANDROID = 1;

    public static final int
        XR_EYE_STATE_INVALID_ANDROID = 0,
        XR_EYE_STATE_GAZING_ANDROID  = 1,
        XR_EYE_STATE_SHUT_ANDROID    = 2;

    public static final int
        XR_EYE_TRACKING_MODE_NOT_TRACKING_ANDROID = 0,
        XR_EYE_TRACKING_MODE_RIGHT_ANDROID        = 1,
        XR_EYE_TRACKING_MODE_LEFT_ANDROID         = 2,
        XR_EYE_TRACKING_MODE_BOTH_ANDROID         = 3;

    protected ANDROIDEyeTracking() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateEyeTrackerANDROID ] ---

    /** {@code XrResult xrCreateEyeTrackerANDROID(XrSession session, XrEyeTrackerCreateInfoANDROID const * createInfo, XrEyeTrackerANDROID * eyeTracker)} */
    public static int nxrCreateEyeTrackerANDROID(XrSession session, long createInfo, long eyeTracker) {
        var __functionAddress = session.capabilities().xrCreateEyeTrackerANDROID;
        return $.CreateEyeTrackerANDROID(__functionAddress, session.address(), createInfo, eyeTracker);
    }

    /** {@code XrResult xrCreateEyeTrackerANDROID(XrSession session, XrEyeTrackerCreateInfoANDROID const * createInfo, XrEyeTrackerANDROID * eyeTracker)} */
    public static @NativeType("XrResult") int xrCreateEyeTrackerANDROID(XrSession session, @NativeType("XrEyeTrackerCreateInfoANDROID const *") XrEyeTrackerCreateInfoANDROID createInfo, @NativeType("XrEyeTrackerANDROID *") PointerBuffer eyeTracker) {
        if (CHECKS) {
            check(eyeTracker, 1);
        }
        return nxrCreateEyeTrackerANDROID(session, createInfo.address(), memAddress(eyeTracker));
    }

    // --- [ xrDestroyEyeTrackerANDROID ] ---

    /** {@code XrResult xrDestroyEyeTrackerANDROID(XrEyeTrackerANDROID eyeTracker)} */
    public static @NativeType("XrResult") int xrDestroyEyeTrackerANDROID(XrEyeTrackerANDROID eyeTracker) {
        var __functionAddress = eyeTracker.capabilities().xrDestroyEyeTrackerANDROID;
        return $.DestroyEyeTrackerANDROID(__functionAddress, eyeTracker.address());
    }

    // --- [ xrGetFineTrackingEyesInfoANDROID ] ---

    /** {@code XrResult xrGetFineTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, XrEyesGetInfoANDROID const * getInfo, XrEyesANDROID * eyesOutput)} */
    public static int nxrGetFineTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, long getInfo, long eyesOutput) {
        var __functionAddress = eyeTracker.capabilities().xrGetFineTrackingEyesInfoANDROID;
        if (CHECKS) {
            XrEyesGetInfoANDROID.validate(getInfo);
        }
        return $.GetFineTrackingEyesInfoANDROID(__functionAddress, eyeTracker.address(), getInfo, eyesOutput);
    }

    /** {@code XrResult xrGetFineTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, XrEyesGetInfoANDROID const * getInfo, XrEyesANDROID * eyesOutput)} */
    public static @NativeType("XrResult") int xrGetFineTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, @NativeType("XrEyesGetInfoANDROID const *") XrEyesGetInfoANDROID getInfo, @NativeType("XrEyesANDROID *") XrEyesANDROID eyesOutput) {
        return nxrGetFineTrackingEyesInfoANDROID(eyeTracker, getInfo.address(), eyesOutput.address());
    }

    // --- [ xrGetCoarseTrackingEyesInfoANDROID ] ---

    /** {@code XrResult xrGetCoarseTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, XrEyesGetInfoANDROID const * getInfo, XrEyesANDROID * eyesOutput)} */
    public static int nxrGetCoarseTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, long getInfo, long eyesOutput) {
        var __functionAddress = eyeTracker.capabilities().xrGetCoarseTrackingEyesInfoANDROID;
        if (CHECKS) {
            XrEyesGetInfoANDROID.validate(getInfo);
        }
        return $.GetCoarseTrackingEyesInfoANDROID(__functionAddress, eyeTracker.address(), getInfo, eyesOutput);
    }

    /** {@code XrResult xrGetCoarseTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, XrEyesGetInfoANDROID const * getInfo, XrEyesANDROID * eyesOutput)} */
    public static @NativeType("XrResult") int xrGetCoarseTrackingEyesInfoANDROID(XrEyeTrackerANDROID eyeTracker, @NativeType("XrEyesGetInfoANDROID const *") XrEyesGetInfoANDROID getInfo, @NativeType("XrEyesANDROID *") XrEyesANDROID eyesOutput) {
        return nxrGetCoarseTrackingEyesInfoANDROID(eyeTracker, getInfo.address(), eyesOutput.address());
    }

}