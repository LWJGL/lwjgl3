/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBHapticPcm {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetDeviceSampleRateFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long hapticActionInfo, @FFMPointer long deviceSampleRate);
    }

    public static final int XR_FB_haptic_pcm_SPEC_VERSION = 1;

    public static final String XR_FB_HAPTIC_PCM_EXTENSION_NAME = "XR_FB_haptic_pcm";

    public static final int
        XR_TYPE_HAPTIC_PCM_VIBRATION_FB            = 1000209001,
        XR_TYPE_DEVICE_PCM_SAMPLE_RATE_STATE_FB    = 1000209002,
        XR_TYPE_DEVICE_PCM_SAMPLE_RATE_GET_INFO_FB = 1000209002;

    public static final int XR_MAX_HAPTIC_PCM_BUFFER_SIZE_FB = 0xFA0;

    protected FBHapticPcm() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetDeviceSampleRateFB ] ---

    /** {@code XrResult xrGetDeviceSampleRateFB(XrSession session, XrHapticActionInfo const * hapticActionInfo, XrDevicePcmSampleRateGetInfoFB * deviceSampleRate)} */
    public static int nxrGetDeviceSampleRateFB(XrSession session, long hapticActionInfo, long deviceSampleRate) {
        var __functionAddress = session.capabilities().xrGetDeviceSampleRateFB;
        if (CHECKS) {
            XrHapticActionInfo.validate(hapticActionInfo);
        }
        return $.GetDeviceSampleRateFB(__functionAddress, session.address(), hapticActionInfo, deviceSampleRate);
    }

    /** {@code XrResult xrGetDeviceSampleRateFB(XrSession session, XrHapticActionInfo const * hapticActionInfo, XrDevicePcmSampleRateGetInfoFB * deviceSampleRate)} */
    public static @NativeType("XrResult") int xrGetDeviceSampleRateFB(XrSession session, @NativeType("XrHapticActionInfo const *") XrHapticActionInfo hapticActionInfo, @NativeType("XrDevicePcmSampleRateGetInfoFB *") XrDevicePcmSampleRateGetInfoFB deviceSampleRate) {
        return nxrGetDeviceSampleRateFB(session, hapticActionInfo.address(), deviceSampleRate.address());
    }

}