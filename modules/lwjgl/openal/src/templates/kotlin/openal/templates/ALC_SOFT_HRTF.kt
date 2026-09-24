/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package openal.templates

import org.lwjgl.generator.*
import openal.*

val ALC_SOFT_HRTF = "SOFTHRTF".nativeClassALC("SOFT_HRTF") {
    ints(
        "HRTF_SOFT"..0x1992
    )

    ints(
        "HRTF_ID_SOFT"..0x1996
    )

    ints(
        "DONT_CARE_SOFT"..0x0002
    )

    ints(
        "HRTF_STATUS_SOFT"..0x1993,
        "NUM_HRTF_SPECIFIERS_SOFT"..0x1994
    )

    ints(
        "HRTF_SPECIFIER_SOFT"..0x1995
    )

    ints(
        "HRTF_DISABLED_SOFT"..0x0000,
        "HRTF_ENABLED_SOFT"..0x0001,
        "HRTF_DENIED_SOFT"..0x0002,
        "HRTF_REQUIRED_SOFT"..0x0003,
        "HRTF_HEADPHONES_DETECTED_SOFT"..0x0004,
        "HRTF_UNSUPPORTED_FORMAT_SOFT"..0x0005
    )

    ALCcharUTF8.const.p(
        "GetStringiSOFT",

        ALCdevice.p("device"),
        ALCenum("paramName"),
        ALCsizei("index")
    )

    ALCboolean(
        "ResetDeviceSOFT",

        ALCdevice.p("device"),
        nullable..NullTerminated..ALCint.const.p("attrList")
    )
}