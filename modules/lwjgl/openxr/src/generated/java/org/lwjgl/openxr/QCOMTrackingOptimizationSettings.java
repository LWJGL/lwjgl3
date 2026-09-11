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

public class QCOMTrackingOptimizationSettings {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetTrackingOptimizationSettingsHintQCOM(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int domain, @FFMUnsigned int hint);
    }

    public static final int XR_QCOM_tracking_optimization_settings_SPEC_VERSION = 2;

    public static final String XR_QCOM_TRACKING_OPTIMIZATION_SETTINGS_EXTENSION_NAME = "XR_QCOM_tracking_optimization_settings";

    public static final int XR_ERROR_HINT_ALREADY_SET_QCOM = -1000306000;

    public static final int
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_NONE_QCOM                       = 0,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_LONG_RANGE_PRIORIZATION_QCOM    = 1,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_LONG_RANGE_PRIORITIZATION_QCOM  = 1,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_CLOSE_RANGE_PRIORIZATION_QCOM   = 2,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_CLOSE_RANGE_PRIORITIZATION_QCOM = 2,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_LOW_POWER_PRIORIZATION_QCOM     = 3,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_LOW_POWER_PRIORITIZATION_QCOM   = 3,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_HIGH_POWER_PRIORIZATION_QCOM    = 4,
        XR_TRACKING_OPTIMIZATION_SETTINGS_HINT_HIGH_POWER_PRIORITIZATION_QCOM  = 4;

    public static final int XR_TRACKING_OPTIMIZATION_SETTINGS_DOMAIN_ALL_QCOM = 1;

    protected QCOMTrackingOptimizationSettings() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetTrackingOptimizationSettingsHintQCOM ] ---

    /** {@code XrResult xrSetTrackingOptimizationSettingsHintQCOM(XrSession session, XrTrackingOptimizationSettingsDomainQCOM domain, XrTrackingOptimizationSettingsHintQCOM hint)} */
    public static @NativeType("XrResult") int xrSetTrackingOptimizationSettingsHintQCOM(XrSession session, @NativeType("XrTrackingOptimizationSettingsDomainQCOM") int domain, @NativeType("XrTrackingOptimizationSettingsHintQCOM") int hint) {
        var __functionAddress = session.capabilities().xrSetTrackingOptimizationSettingsHintQCOM;
        return $.SetTrackingOptimizationSettingsHintQCOM(__functionAddress, session.address(), domain, hint);
    }

}