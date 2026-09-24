/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_touch = "SDLTouch".nativeClassSDL("SDL_touch") {
    SDL_TouchDeviceType.values(
        "TOUCH_DEVICE_INVALID".."-1",
        "TOUCH_DEVICE_DIRECT",
        "TOUCH_DEVICE_INDIRECT_ABSOLUTE",
        "TOUCH_DEVICE_INDIRECT_RELATIVE"
    )

    ints("TOUCH_MOUSEID".."-1")
    longs("MOUSE_TOUCHID".."-1L")

    SDL_TouchID.p(
        "GetTouchDevices",

        AutoSizeResult..int.p("count")
    )

    charUTF8.const.p(
        "GetTouchDeviceName",

        SDL_TouchID("touchID")
    )

    SDL_TouchDeviceType(
        "GetTouchDeviceType",

        SDL_TouchID("touchID")
    )

    SDL_Finger.p.p(
        "GetTouchFingers",

        SDL_TouchID("touchID"),
        AutoSizeResult..int.p("count")
    )
}