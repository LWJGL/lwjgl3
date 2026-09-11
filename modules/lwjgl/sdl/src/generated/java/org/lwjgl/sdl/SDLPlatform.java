/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLPlatform {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetPlatform();
    }

    protected SDLPlatform() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetPlatform ] ---

    /** {@code char const * SDL_GetPlatform(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetPlatform() {
        var __result = $.GetPlatform();
        return memASCIISafe(__result);
    }

}