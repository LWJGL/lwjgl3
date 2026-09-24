/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val QCOM_tracking_optimization_settings = "QCOMTrackingOptimizationSettings".nativeClassXR("QCOM_tracking_optimization_settings", type = "instance", postfix = "QCOM") {
    ints(
        "QCOM_tracking_optimization_settings_SPEC_VERSION".."2"
    )

    strings(
        "QCOM_TRACKING_OPTIMIZATION_SETTINGS_EXTENSION_NAME".."XR_QCOM_tracking_optimization_settings"
    )

    XrResult.values(
        "ERROR_HINT_ALREADY_SET_QCOM".."-1000306000"
    )

    XrTrackingOptimizationSettingsHintQCOM.values(
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_NONE_QCOM".."0",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_LONG_RANGE_PRIORIZATION_QCOM".."1",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_LONG_RANGE_PRIORITIZATION_QCOM".."1",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_CLOSE_RANGE_PRIORIZATION_QCOM".."2",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_CLOSE_RANGE_PRIORITIZATION_QCOM".."2",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_LOW_POWER_PRIORIZATION_QCOM".."3",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_LOW_POWER_PRIORITIZATION_QCOM".."3",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_HIGH_POWER_PRIORIZATION_QCOM".."4",
        "TRACKING_OPTIMIZATION_SETTINGS_HINT_HIGH_POWER_PRIORITIZATION_QCOM".."4"
    )

    XrTrackingOptimizationSettingsDomainQCOM.values(
        "TRACKING_OPTIMIZATION_SETTINGS_DOMAIN_ALL_QCOM".."1"
    )

    XrResult(
        "SetTrackingOptimizationSettingsHintQCOM",

        XrSession("session"),
        XrTrackingOptimizationSettingsDomainQCOM("domain"),
        XrTrackingOptimizationSettingsHintQCOM("hint")
    )
}