/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLPower {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetPowerInfo(@FFMNullable @FFMPointer long seconds, @FFMNullable @FFMPointer long percent);
    }

    public static final int
        SDL_POWERSTATE_ERROR      = -1,
        SDL_POWERSTATE_UNKNOWN    = 0,
        SDL_POWERSTATE_ON_BATTERY = 1,
        SDL_POWERSTATE_NO_BATTERY = 2,
        SDL_POWERSTATE_CHARGING   = 3,
        SDL_POWERSTATE_CHARGED    = 4;

    protected SDLPower() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetPowerInfo ] ---

    /** {@code SDL_PowerState SDL_GetPowerInfo(int * seconds, int * percent)} */
    public static @NativeType("SDL_PowerState") int SDL_GetPowerInfo(@Nullable @NativeType("int *") IntBuffer seconds, @Nullable @NativeType("int *") IntBuffer percent) {
        if (CHECKS) {
            checkSafe(seconds, 1);
            checkSafe(percent, 1);
        }
        return $.GetPowerInfo(memAddressSafe(seconds), memAddressSafe(percent));
    }

}