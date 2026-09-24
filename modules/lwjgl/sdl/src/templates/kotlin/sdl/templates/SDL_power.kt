/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package sdl.templates

import org.lwjgl.generator.*
import sdl.*

val SDL_power = "SDLPower".nativeClassSDL("SDL_power") {
    SDL_PowerState.values(
        "POWERSTATE_ERROR".."-1",
        "POWERSTATE_UNKNOWN",
        "POWERSTATE_ON_BATTERY",
        "POWERSTATE_NO_BATTERY",
        "POWERSTATE_CHARGING",
        "POWERSTATE_CHARGED"
    )

    SDL_PowerState(
        "GetPowerInfo",

        Check(1)..nullable..int.p("seconds"),
        Check(1)..nullable..int.p("percent")
    )
}