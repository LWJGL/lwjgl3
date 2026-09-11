/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLMisc {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean OpenURL(@FFMPointer long url);
    }

    protected SDLMisc() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_OpenURL ] ---

    /** {@code bool SDL_OpenURL(char const * url)} */
    public static @NativeType("bool") boolean SDL_OpenURL(@NativeType("char const *") ByteBuffer url) {
        if (CHECKS) {
            checkNT1(url);
        }
        return $.OpenURL(memAddress(url));
    }

    /** {@code bool SDL_OpenURL(char const * url)} */
    public static @NativeType("bool") boolean SDL_OpenURL(@NativeType("char const *") CharSequence url) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(url, true);
            var urlEncoded = stack.getPointerAddress();
            return $.OpenURL(urlEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}