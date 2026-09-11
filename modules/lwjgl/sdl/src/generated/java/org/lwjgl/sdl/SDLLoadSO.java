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

public class SDLLoadSO {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long LoadObject(@FFMPointer long sofile);
        @FFMPointer long LoadFunction(@FFMPointer long handle, @FFMPointer long name);
        void UnloadObject(@FFMPointer long handle);
    }

    protected SDLLoadSO() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LoadObject ] ---

    /** {@code SDL_SharedObject * SDL_LoadObject(char const * sofile)} */
    public static @NativeType("SDL_SharedObject *") long SDL_LoadObject(@NativeType("char const *") ByteBuffer sofile) {
        if (CHECKS) {
            checkNT1(sofile);
        }
        return $.LoadObject(memAddress(sofile));
    }

    /** {@code SDL_SharedObject * SDL_LoadObject(char const * sofile)} */
    public static @NativeType("SDL_SharedObject *") long SDL_LoadObject(@NativeType("char const *") CharSequence sofile) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(sofile, true);
            var sofileEncoded = stack.getPointerAddress();
            return $.LoadObject(sofileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_LoadFunction ] ---

    /** {@code SDL_FunctionPointer SDL_LoadFunction(SDL_SharedObject * handle, char * name)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_LoadFunction(@NativeType("SDL_SharedObject *") long handle, @NativeType("char *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.LoadFunction(handle, memAddress(name));
    }

    // --- [ SDL_UnloadObject ] ---

    /** {@code void SDL_UnloadObject(SDL_SharedObject * handle)} */
    public static void SDL_UnloadObject(@NativeType("SDL_SharedObject *") long handle) {
        $.UnloadObject(handle);
    }

}