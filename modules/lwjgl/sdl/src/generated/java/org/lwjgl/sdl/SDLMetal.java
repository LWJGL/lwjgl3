/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SDLMetal {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long Metal_CreateView(@FFMPointer long window);
        void Metal_DestroyView(@FFMPointer long view);
        @FFMPointer long Metal_GetLayer(@FFMPointer long view);
    }

    protected SDLMetal() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_Metal_CreateView ] ---

    /** {@code SDL_MetalView SDL_Metal_CreateView(SDL_Window * window)} */
    public static @NativeType("SDL_MetalView") long SDL_Metal_CreateView(@NativeType("SDL_Window *") long window) {
        return $.Metal_CreateView(window);
    }

    // --- [ SDL_Metal_DestroyView ] ---

    /** {@code void SDL_Metal_DestroyView(SDL_MetalView view)} */
    public static void SDL_Metal_DestroyView(@NativeType("SDL_MetalView") long view) {
        $.Metal_DestroyView(view);
    }

    // --- [ SDL_Metal_GetLayer ] ---

    /** {@code void * SDL_Metal_GetLayer(SDL_MetalView view)} */
    public static @NativeType("void *") long SDL_Metal_GetLayer(@NativeType("SDL_MetalView") long view) {
        return $.Metal_GetLayer(view);
    }

}