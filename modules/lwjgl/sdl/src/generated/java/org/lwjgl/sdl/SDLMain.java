/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLMain {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void SetMainReady();
        int RunApp(int argc, @FFMNullable @FFMPointer long argv, @FFMPointer long mainFunction, @FFMNullable @FFMPointer long reserved);
        int EnterAppMainCallbacks(int argc, @FFMNullable @FFMPointer long argv, @FFMPointer long appinit, @FFMPointer long appiter, @FFMPointer long appevent, @FFMPointer long appquit);
        boolean RegisterApp(@FFMNullable @FFMPointer long name, @FFMUnsigned int style, @FFMNullable @FFMPointer long hInst);
        void UnregisterApp();
    }

    protected SDLMain() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetMainReady ] ---

    /** {@code void SDL_SetMainReady(void)} */
    public static void SDL_SetMainReady() {
        $.SetMainReady();
    }

    // --- [ SDL_RunApp ] ---

    /** {@code int SDL_RunApp(int argc, char ** argv, SDL_main_func mainFunction, void * reserved)} */
    public static int SDL_RunApp(@Nullable @NativeType("char **") PointerBuffer argv, SDL_main_func mainFunction, @NativeType("void *") long reserved) {
        return $.RunApp(remainingSafe(argv), memAddressSafe(argv), mainFunction.address(), reserved);
    }

    // --- [ SDL_EnterAppMainCallbacks ] ---

    /** {@code int SDL_EnterAppMainCallbacks(int argc, char ** argv, SDL_AppInit_func appinit, SDL_AppIterate_func appiter, SDL_AppEvent_func appevent, SDL_AppQuit_func appquit)} */
    public static int SDL_EnterAppMainCallbacks(@Nullable @NativeType("char **") PointerBuffer argv, SDL_AppInit_func appinit, SDL_AppIterate_func appiter, SDL_AppEvent_func appevent, SDL_AppQuit_func appquit) {
        return $.EnterAppMainCallbacks(remainingSafe(argv), memAddressSafe(argv), appinit.address(), appiter.address(), appevent.address(), appquit.address());
    }

    // --- [ SDL_RegisterApp ] ---

    /** {@code bool SDL_RegisterApp(char * name, Uint32 style, HINSTANCE hInst)} */
    public static @NativeType("bool") boolean SDL_RegisterApp(@Nullable @NativeType("char *") ByteBuffer name, @NativeType("Uint32") int style, @NativeType("HINSTANCE") long hInst) {
        if (CHECKS) {
            checkNT1Safe(name);
        }
        return $.RegisterApp(memAddressSafe(name), style, hInst);
    }

    // --- [ SDL_UnregisterApp ] ---

    /** {@code void SDL_UnregisterApp(void)} */
    public static void SDL_UnregisterApp() {
        $.UnregisterApp();
    }

}