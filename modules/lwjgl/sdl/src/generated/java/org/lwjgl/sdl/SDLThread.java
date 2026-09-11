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

public class SDLThread {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetTLS(@FFMPointer long id);
        boolean SetTLS(@FFMPointer long id, @FFMNullable @FFMPointer long value, @FFMNullable @FFMPointer long destructor);
        void CleanupTLS();
    }

    protected SDLThread() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetTLS ] ---

    /** {@code void * SDL_GetTLS(SDL_TLSID * id)} */
    public static @NativeType("void *") long SDL_GetTLS(@NativeType("SDL_TLSID *") IntBuffer id) {
        if (CHECKS) {
            check(id, 1);
        }
        return $.GetTLS(memAddress(id));
    }

    // --- [ SDL_SetTLS ] ---

    /** {@code bool SDL_SetTLS(SDL_TLSID * id, void * value, SDL_TLSDestructorCallback destructor)} */
    public static @NativeType("bool") boolean SDL_SetTLS(@NativeType("SDL_TLSID *") IntBuffer id, @NativeType("void *") long value, @Nullable SDL_TLSDestructorCallback destructor) {
        if (CHECKS) {
            check(id, 1);
        }
        return $.SetTLS(memAddress(id), value, memAddressSafe(destructor));
    }

    // --- [ SDL_CleanupTLS ] ---

    /** {@code void SDL_CleanupTLS(void)} */
    public static void SDL_CleanupTLS() {
        $.CleanupTLS();
    }

}