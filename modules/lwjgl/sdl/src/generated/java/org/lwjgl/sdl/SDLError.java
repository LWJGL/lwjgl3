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

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLError {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean OutOfMemory();
        @FFMPointer long GetError();
        boolean ClearError();
    }

    protected SDLError() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetError ] ---

    /** {@code bool SDL_SetError(char const * fmt, ...)} */
    @UnboundVariadic
    public static @NativeType("bool") boolean SDL_SetError(@NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_OutOfMemory ] ---

    /** {@code bool SDL_OutOfMemory(void)} */
    public static @NativeType("bool") boolean SDL_OutOfMemory() {
        return $.OutOfMemory();
    }

    // --- [ SDL_GetError ] ---

    /** {@code char const * SDL_GetError(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetError() {
        var __result = $.GetError();
        return memUTF8Safe(__result);
    }

    // --- [ SDL_ClearError ] ---

    /** {@code bool SDL_ClearError(void)} */
    public static @NativeType("bool") boolean SDL_ClearError() {
        return $.ClearError();
    }

}