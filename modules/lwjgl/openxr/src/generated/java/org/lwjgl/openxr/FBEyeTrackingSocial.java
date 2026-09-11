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

public class FBEyeTrackingSocial {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateEyeTrackerFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long eyeTracker);
        int DestroyEyeTrackerFB(MemorySegment __functionAddress, @FFMPointer long eyeTracker);
        int GetEyeGazesFB(MemorySegment __functionAddress, @FFMPointer long eyeTracker, @FFMPointer long gazeInfo, @FFMPointer long eyeGazes);
    }

    public static final int XR_FB_eye_tracking_social_SPEC_VERSION = 1;

    public static final String XR_FB_EYE_TRACKING_SOCIAL_EXTENSION_NAME = "XR_FB_eye_tracking_social";

    public static final int XR_OBJECT_TYPE_EYE_TRACKER_FB = 1000202000;

    public static final int
        XR_TYPE_EYE_TRACKER_CREATE_INFO_FB        = 1000202001,
        XR_TYPE_EYE_GAZES_INFO_FB                 = 1000202002,
        XR_TYPE_EYE_GAZES_FB                      = 1000202003,
        XR_TYPE_SYSTEM_EYE_TRACKING_PROPERTIES_FB = 1000202004;

    public static final int
        XR_EYE_POSITION_LEFT_FB  = 0,
        XR_EYE_POSITION_RIGHT_FB = 1,
        XR_EYE_POSITION_COUNT_FB = 2;

    protected FBEyeTrackingSocial() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateEyeTrackerFB ] ---

    /** {@code XrResult xrCreateEyeTrackerFB(XrSession session, XrEyeTrackerCreateInfoFB const * createInfo, XrEyeTrackerFB * eyeTracker)} */
    public static int nxrCreateEyeTrackerFB(XrSession session, long createInfo, long eyeTracker) {
        var __functionAddress = session.capabilities().xrCreateEyeTrackerFB;
        return $.CreateEyeTrackerFB(__functionAddress, session.address(), createInfo, eyeTracker);
    }

    /** {@code XrResult xrCreateEyeTrackerFB(XrSession session, XrEyeTrackerCreateInfoFB const * createInfo, XrEyeTrackerFB * eyeTracker)} */
    public static @NativeType("XrResult") int xrCreateEyeTrackerFB(XrSession session, @NativeType("XrEyeTrackerCreateInfoFB const *") XrEyeTrackerCreateInfoFB createInfo, @NativeType("XrEyeTrackerFB *") PointerBuffer eyeTracker) {
        if (CHECKS) {
            check(eyeTracker, 1);
        }
        return nxrCreateEyeTrackerFB(session, createInfo.address(), memAddress(eyeTracker));
    }

    // --- [ xrDestroyEyeTrackerFB ] ---

    /** {@code XrResult xrDestroyEyeTrackerFB(XrEyeTrackerFB eyeTracker)} */
    public static @NativeType("XrResult") int xrDestroyEyeTrackerFB(XrEyeTrackerFB eyeTracker) {
        var __functionAddress = eyeTracker.capabilities().xrDestroyEyeTrackerFB;
        return $.DestroyEyeTrackerFB(__functionAddress, eyeTracker.address());
    }

    // --- [ xrGetEyeGazesFB ] ---

    /** {@code XrResult xrGetEyeGazesFB(XrEyeTrackerFB eyeTracker, XrEyeGazesInfoFB const * gazeInfo, XrEyeGazesFB * eyeGazes)} */
    public static int nxrGetEyeGazesFB(XrEyeTrackerFB eyeTracker, long gazeInfo, long eyeGazes) {
        var __functionAddress = eyeTracker.capabilities().xrGetEyeGazesFB;
        if (CHECKS) {
            XrEyeGazesInfoFB.validate(gazeInfo);
        }
        return $.GetEyeGazesFB(__functionAddress, eyeTracker.address(), gazeInfo, eyeGazes);
    }

    /** {@code XrResult xrGetEyeGazesFB(XrEyeTrackerFB eyeTracker, XrEyeGazesInfoFB const * gazeInfo, XrEyeGazesFB * eyeGazes)} */
    public static @NativeType("XrResult") int xrGetEyeGazesFB(XrEyeTrackerFB eyeTracker, @NativeType("XrEyeGazesInfoFB const *") XrEyeGazesInfoFB gazeInfo, @NativeType("XrEyeGazesFB *") XrEyeGazesFB eyeGazes) {
        return nxrGetEyeGazesFB(eyeTracker, gazeInfo.address(), eyeGazes.address());
    }

}