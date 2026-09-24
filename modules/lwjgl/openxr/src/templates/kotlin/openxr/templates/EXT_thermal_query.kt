/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val EXT_thermal_query = "EXTThermalQuery".nativeClassXR("EXT_thermal_query", type = "instance", postfix = "EXT") {
    ints(
        "EXT_thermal_query_SPEC_VERSION".."2"
    )

    strings(
        "EXT_THERMAL_QUERY_EXTENSION_NAME".."XR_EXT_thermal_query"
    )

    XrPerfSettingsDomainEXT.values(
        "PERF_SETTINGS_DOMAIN_CPU_EXT".."1",
        "PERF_SETTINGS_DOMAIN_GPU_EXT".."2"
    )

    XrPerfSettingsNotificationLevelEXT.values(
        "PERF_SETTINGS_NOTIF_LEVEL_NORMAL_EXT".."0",
        "PERF_SETTINGS_NOTIF_LEVEL_WARNING_EXT".."25",
        "PERF_SETTINGS_NOTIF_LEVEL_IMPAIRED_EXT".."75"
    )

    XrResult(
        "ThermalGetTemperatureTrendEXT",

        XrSession("session"),
        XrPerfSettingsDomainEXT("domain"),
        Check(1)..XrPerfSettingsNotificationLevelEXT.p("notificationLevel"),
        Check(1)..float.p("tempHeadroom"),
        Check(1)..float.p("tempSlope")
    )
}