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

public class METAHandTrackingFrequencyHint {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetHandTrackingFrequencyHintMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int frequencyHint);
    }

    public static final int XR_META_hand_tracking_frequency_hint_SPEC_VERSION = 1;

    public static final String XR_META_HAND_TRACKING_FREQUENCY_HINT_EXTENSION_NAME = "XR_META_hand_tracking_frequency_hint";

    public static final int
        XR_HAND_TRACKING_FREQUENCY_HINT_DEFAULT_META = 1,
        XR_HAND_TRACKING_FREQUENCY_HINT_HIGH_META    = 2;

    protected METAHandTrackingFrequencyHint() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetHandTrackingFrequencyHintMETA ] ---

    /** {@code XrResult xrSetHandTrackingFrequencyHintMETA(XrSession session, XrHandTrackingFrequencyHintMETA frequencyHint)} */
    public static @NativeType("XrResult") int xrSetHandTrackingFrequencyHintMETA(XrSession session, @NativeType("XrHandTrackingFrequencyHintMETA") int frequencyHint) {
        var __functionAddress = session.capabilities().xrSetHandTrackingFrequencyHintMETA;
        return $.SetHandTrackingFrequencyHintMETA(__functionAddress, session.address(), frequencyHint);
    }

}