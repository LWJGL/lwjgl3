/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SDLPen {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int GetPenDeviceType(@FFMUnsigned int instance_id);
    }

    public static final int SDL_PEN_MOUSEID = -2;

    public static final long SDL_PEN_TOUCHID = -2L;

    public static final int
        SDL_PEN_INPUT_DOWN         = (1 << 0),
        SDL_PEN_INPUT_BUTTON_1     = (1 << 1),
        SDL_PEN_INPUT_BUTTON_2     = (1 << 2),
        SDL_PEN_INPUT_BUTTON_3     = (1 << 3),
        SDL_PEN_INPUT_BUTTON_4     = (1 << 4),
        SDL_PEN_INPUT_BUTTON_5     = (1 << 5),
        SDL_PEN_INPUT_ERASER_TIP   = (1 << 30),
        SDL_PEN_INPUT_IN_PROXIMITY = (1 << 31);

    public static final int
        SDL_PEN_AXIS_PRESSURE            = 0,
        SDL_PEN_AXIS_XTILT               = 1,
        SDL_PEN_AXIS_YTILT               = 2,
        SDL_PEN_AXIS_DISTANCE            = 3,
        SDL_PEN_AXIS_ROTATION            = 4,
        SDL_PEN_AXIS_SLIDER              = 5,
        SDL_PEN_AXIS_TANGENTIAL_PRESSURE = 6,
        SDL_PEN_AXIS_COUNT               = 7;

    public static final int
        SDL_PEN_DEVICE_TYPE_INVALID  = -1,
        SDL_PEN_DEVICE_TYPE_UNKNOWN  = 0,
        SDL_PEN_DEVICE_TYPE_DIRECT   = 1,
        SDL_PEN_DEVICE_TYPE_INDIRECT = 2;

    protected SDLPen() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetPenDeviceType ] ---

    /** {@code SDL_PenDeviceType SDL_GetPenDeviceType(SDL_PenID instance_id)} */
    public static @NativeType("SDL_PenDeviceType") int SDL_GetPenDeviceType(@NativeType("SDL_PenID") int instance_id) {
        return $.GetPenDeviceType(instance_id);
    }

}