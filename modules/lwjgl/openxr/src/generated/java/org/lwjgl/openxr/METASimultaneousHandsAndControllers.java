/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class METASimultaneousHandsAndControllers {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ResumeSimultaneousHandsAndControllersTrackingMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long resumeInfo);
        int PauseSimultaneousHandsAndControllersTrackingMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long pauseInfo);
    }

    public static final int XR_META_simultaneous_hands_and_controllers_SPEC_VERSION = 1;

    public static final String XR_META_SIMULTANEOUS_HANDS_AND_CONTROLLERS_EXTENSION_NAME = "XR_META_simultaneous_hands_and_controllers";

    public static final int
        XR_TYPE_SYSTEM_SIMULTANEOUS_HANDS_AND_CONTROLLERS_PROPERTIES_META    = 1000532001,
        XR_TYPE_SIMULTANEOUS_HANDS_AND_CONTROLLERS_TRACKING_RESUME_INFO_META = 1000532002,
        XR_TYPE_SIMULTANEOUS_HANDS_AND_CONTROLLERS_TRACKING_PAUSE_INFO_META  = 1000532003;

    protected METASimultaneousHandsAndControllers() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrResumeSimultaneousHandsAndControllersTrackingMETA ] ---

    /** {@code XrResult xrResumeSimultaneousHandsAndControllersTrackingMETA(XrSession session, XrSimultaneousHandsAndControllersTrackingResumeInfoMETA const * resumeInfo)} */
    public static int nxrResumeSimultaneousHandsAndControllersTrackingMETA(XrSession session, long resumeInfo) {
        var __functionAddress = session.capabilities().xrResumeSimultaneousHandsAndControllersTrackingMETA;
        return $.ResumeSimultaneousHandsAndControllersTrackingMETA(__functionAddress, session.address(), resumeInfo);
    }

    /** {@code XrResult xrResumeSimultaneousHandsAndControllersTrackingMETA(XrSession session, XrSimultaneousHandsAndControllersTrackingResumeInfoMETA const * resumeInfo)} */
    public static @NativeType("XrResult") int xrResumeSimultaneousHandsAndControllersTrackingMETA(XrSession session, @NativeType("XrSimultaneousHandsAndControllersTrackingResumeInfoMETA const *") XrSimultaneousHandsAndControllersTrackingResumeInfoMETA resumeInfo) {
        return nxrResumeSimultaneousHandsAndControllersTrackingMETA(session, resumeInfo.address());
    }

    // --- [ xrPauseSimultaneousHandsAndControllersTrackingMETA ] ---

    /** {@code XrResult xrPauseSimultaneousHandsAndControllersTrackingMETA(XrSession session, XrSimultaneousHandsAndControllersTrackingPauseInfoMETA const * pauseInfo)} */
    public static int nxrPauseSimultaneousHandsAndControllersTrackingMETA(XrSession session, long pauseInfo) {
        var __functionAddress = session.capabilities().xrPauseSimultaneousHandsAndControllersTrackingMETA;
        return $.PauseSimultaneousHandsAndControllersTrackingMETA(__functionAddress, session.address(), pauseInfo);
    }

    /** {@code XrResult xrPauseSimultaneousHandsAndControllersTrackingMETA(XrSession session, XrSimultaneousHandsAndControllersTrackingPauseInfoMETA const * pauseInfo)} */
    public static @NativeType("XrResult") int xrPauseSimultaneousHandsAndControllersTrackingMETA(XrSession session, @NativeType("XrSimultaneousHandsAndControllersTrackingPauseInfoMETA const *") XrSimultaneousHandsAndControllersTrackingPauseInfoMETA pauseInfo) {
        return nxrPauseSimultaneousHandsAndControllersTrackingMETA(session, pauseInfo.address());
    }

}