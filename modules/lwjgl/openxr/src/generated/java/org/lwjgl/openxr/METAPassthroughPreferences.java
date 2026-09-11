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

public class METAPassthroughPreferences {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetPassthroughPreferencesMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long preferences);
    }

    public static final int XR_META_passthrough_preferences_SPEC_VERSION = 1;

    public static final String XR_META_PASSTHROUGH_PREFERENCES_EXTENSION_NAME = "XR_META_passthrough_preferences";

    public static final int XR_TYPE_PASSTHROUGH_PREFERENCES_META = 1000217000;

    public static final long XR_PASSTHROUGH_PREFERENCE_DEFAULT_TO_ACTIVE_BIT_META = 0x1L;

    protected METAPassthroughPreferences() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetPassthroughPreferencesMETA ] ---

    /** {@code XrResult xrGetPassthroughPreferencesMETA(XrSession session, XrPassthroughPreferencesMETA * preferences)} */
    public static int nxrGetPassthroughPreferencesMETA(XrSession session, long preferences) {
        var __functionAddress = session.capabilities().xrGetPassthroughPreferencesMETA;
        return $.GetPassthroughPreferencesMETA(__functionAddress, session.address(), preferences);
    }

    /** {@code XrResult xrGetPassthroughPreferencesMETA(XrSession session, XrPassthroughPreferencesMETA * preferences)} */
    public static @NativeType("XrResult") int xrGetPassthroughPreferencesMETA(XrSession session, @NativeType("XrPassthroughPreferencesMETA *") XrPassthroughPreferencesMETA preferences) {
        return nxrGetPassthroughPreferencesMETA(session, preferences.address());
    }

}