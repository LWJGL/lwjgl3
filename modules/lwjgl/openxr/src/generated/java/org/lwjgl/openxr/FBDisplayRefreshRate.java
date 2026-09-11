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

public class FBDisplayRefreshRate {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateDisplayRefreshRatesFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int displayRefreshRateCapacityInput, @FFMPointer long displayRefreshRateCountOutput, @FFMNullable @FFMPointer long displayRefreshRates);
        int GetDisplayRefreshRateFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long displayRefreshRate);
        int RequestDisplayRefreshRateFB(MemorySegment __functionAddress, @FFMPointer long session, float displayRefreshRate);
    }

    public static final int XR_FB_display_refresh_rate_SPEC_VERSION = 1;

    public static final String XR_FB_DISPLAY_REFRESH_RATE_EXTENSION_NAME = "XR_FB_display_refresh_rate";

    public static final int XR_TYPE_EVENT_DATA_DISPLAY_REFRESH_RATE_CHANGED_FB = 1000101000;

    public static final int XR_ERROR_DISPLAY_REFRESH_RATE_UNSUPPORTED_FB = -1000101000;

    protected FBDisplayRefreshRate() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateDisplayRefreshRatesFB ] ---

    /** {@code XrResult xrEnumerateDisplayRefreshRatesFB(XrSession session, uint32_t displayRefreshRateCapacityInput, uint32_t * displayRefreshRateCountOutput, float * displayRefreshRates)} */
    public static int nxrEnumerateDisplayRefreshRatesFB(XrSession session, int displayRefreshRateCapacityInput, long displayRefreshRateCountOutput, long displayRefreshRates) {
        var __functionAddress = session.capabilities().xrEnumerateDisplayRefreshRatesFB;
        return $.EnumerateDisplayRefreshRatesFB(__functionAddress, session.address(), displayRefreshRateCapacityInput, displayRefreshRateCountOutput, displayRefreshRates);
    }

    /** {@code XrResult xrEnumerateDisplayRefreshRatesFB(XrSession session, uint32_t displayRefreshRateCapacityInput, uint32_t * displayRefreshRateCountOutput, float * displayRefreshRates)} */
    public static @NativeType("XrResult") int xrEnumerateDisplayRefreshRatesFB(XrSession session, @NativeType("uint32_t *") IntBuffer displayRefreshRateCountOutput, @Nullable @NativeType("float *") FloatBuffer displayRefreshRates) {
        if (CHECKS) {
            check(displayRefreshRateCountOutput, 1);
        }
        return nxrEnumerateDisplayRefreshRatesFB(session, remainingSafe(displayRefreshRates), memAddress(displayRefreshRateCountOutput), memAddressSafe(displayRefreshRates));
    }

    // --- [ xrGetDisplayRefreshRateFB ] ---

    /** {@code XrResult xrGetDisplayRefreshRateFB(XrSession session, float * displayRefreshRate)} */
    public static int nxrGetDisplayRefreshRateFB(XrSession session, long displayRefreshRate) {
        var __functionAddress = session.capabilities().xrGetDisplayRefreshRateFB;
        return $.GetDisplayRefreshRateFB(__functionAddress, session.address(), displayRefreshRate);
    }

    /** {@code XrResult xrGetDisplayRefreshRateFB(XrSession session, float * displayRefreshRate)} */
    public static @NativeType("XrResult") int xrGetDisplayRefreshRateFB(XrSession session, @NativeType("float *") FloatBuffer displayRefreshRate) {
        if (CHECKS) {
            check(displayRefreshRate, 1);
        }
        return nxrGetDisplayRefreshRateFB(session, memAddress(displayRefreshRate));
    }

    // --- [ xrRequestDisplayRefreshRateFB ] ---

    /** {@code XrResult xrRequestDisplayRefreshRateFB(XrSession session, float displayRefreshRate)} */
    public static @NativeType("XrResult") int xrRequestDisplayRefreshRateFB(XrSession session, float displayRefreshRate) {
        var __functionAddress = session.capabilities().xrRequestDisplayRefreshRateFB;
        return $.RequestDisplayRefreshRateFB(__functionAddress, session.address(), displayRefreshRate);
    }

}