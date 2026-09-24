/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_pen = "SDLPen".nativeClassSDL("SDL_pen") {
    ints("PEN_MOUSEID".."-2")
    longs("PEN_TOUCHID".."-2L")

    ints(
        "PEN_INPUT_DOWN".."(1 << 0)",
        "PEN_INPUT_BUTTON_1".."(1 << 1)",
        "PEN_INPUT_BUTTON_2".."(1 << 2)",
        "PEN_INPUT_BUTTON_3".."(1 << 3)",
        "PEN_INPUT_BUTTON_4".."(1 << 4)",
        "PEN_INPUT_BUTTON_5".."(1 << 5)",
        "PEN_INPUT_ERASER_TIP".."(1 << 30)",
        "PEN_INPUT_IN_PROXIMITY".."(1 << 31)"
    )

    SDL_PenAxis.values(
        "PEN_AXIS_PRESSURE".."0",
        "PEN_AXIS_XTILT",
        "PEN_AXIS_YTILT",
        "PEN_AXIS_DISTANCE",
        "PEN_AXIS_ROTATION",
        "PEN_AXIS_SLIDER",
        "PEN_AXIS_TANGENTIAL_PRESSURE",
        "PEN_AXIS_COUNT"
    )

    SDL_PenDeviceType.values(
        "PEN_DEVICE_TYPE_INVALID".."-1",
        "PEN_DEVICE_TYPE_UNKNOWN",
        "PEN_DEVICE_TYPE_DIRECT",
        "PEN_DEVICE_TYPE_INDIRECT"
    )

    SDL_PenDeviceType(
        "GetPenDeviceType",

        SDL_PenID("instance_id")
    )
}