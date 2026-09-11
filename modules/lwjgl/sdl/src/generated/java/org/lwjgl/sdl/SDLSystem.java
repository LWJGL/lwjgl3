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

public class SDLSystem {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void SetWindowsMessageHook(@FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        int GetDirect3D9AdapterIndex(@FFMUnsigned int displayID);
        boolean GetDXGIOutputInfo(@FFMUnsigned int displayID, @FFMPointer long adapterIndex, @FFMPointer long outputIndex);
        void SetX11EventHook(@FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean SetLinuxThreadPriority(long threadID, int priority);
        boolean SetLinuxThreadPriorityAndPolicy(long threadID, int sdlPriority, int schedPolicy);
        boolean IsTablet();
        boolean IsTV();
        int GetSandbox();
    }

    public static final int
        SDL_SANDBOX_NONE              = 0,
        SDL_SANDBOX_UNKNOWN_CONTAINER = 1,
        SDL_SANDBOX_FLATPAK           = 2,
        SDL_SANDBOX_SNAP              = 3,
        SDL_SANDBOX_MACOS             = 4;

    protected SDLSystem() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetWindowsMessageHook ] ---

    /** {@code void SDL_SetWindowsMessageHook(SDL_WindowsMessageHook callback, void * userdata)} */
    public static void SDL_SetWindowsMessageHook(@Nullable SDL_WindowsMessageHook callback, @NativeType("void *") long userdata) {
        $.SetWindowsMessageHook(memAddressSafe(callback), userdata);
    }

    // --- [ SDL_GetDirect3D9AdapterIndex ] ---

    /** {@code int SDL_GetDirect3D9AdapterIndex(SDL_DisplayID displayID)} */
    public static int SDL_GetDirect3D9AdapterIndex(@NativeType("SDL_DisplayID") int displayID) {
        return $.GetDirect3D9AdapterIndex(displayID);
    }

    // --- [ SDL_GetDXGIOutputInfo ] ---

    /** {@code bool SDL_GetDXGIOutputInfo(SDL_DisplayID displayID, int * adapterIndex, int * outputIndex)} */
    public static @NativeType("bool") boolean SDL_GetDXGIOutputInfo(@NativeType("SDL_DisplayID") int displayID, @NativeType("int *") IntBuffer adapterIndex, @NativeType("int *") IntBuffer outputIndex) {
        if (CHECKS) {
            check(adapterIndex, 1);
            check(outputIndex, 1);
        }
        return $.GetDXGIOutputInfo(displayID, memAddress(adapterIndex), memAddress(outputIndex));
    }

    // --- [ SDL_SetX11EventHook ] ---

    /** {@code void SDL_SetX11EventHook(SDL_X11EventHook callback, void * userdata)} */
    public static void SDL_SetX11EventHook(@Nullable SDL_X11EventHook callback, @NativeType("void *") long userdata) {
        $.SetX11EventHook(memAddressSafe(callback), userdata);
    }

    // --- [ SDL_SetLinuxThreadPriority ] ---

    /** {@code bool SDL_SetLinuxThreadPriority(Sint64 threadID, int priority)} */
    public static @NativeType("bool") boolean SDL_SetLinuxThreadPriority(@NativeType("Sint64") long threadID, int priority) {
        return $.SetLinuxThreadPriority(threadID, priority);
    }

    // --- [ SDL_SetLinuxThreadPriorityAndPolicy ] ---

    /** {@code bool SDL_SetLinuxThreadPriorityAndPolicy(Sint64 threadID, int sdlPriority, int schedPolicy)} */
    public static @NativeType("bool") boolean SDL_SetLinuxThreadPriorityAndPolicy(@NativeType("Sint64") long threadID, int sdlPriority, int schedPolicy) {
        return $.SetLinuxThreadPriorityAndPolicy(threadID, sdlPriority, schedPolicy);
    }

    // --- [ SDL_IsTablet ] ---

    /** {@code bool SDL_IsTablet(void)} */
    public static @NativeType("bool") boolean SDL_IsTablet() {
        return $.IsTablet();
    }

    // --- [ SDL_IsTV ] ---

    /** {@code bool SDL_IsTV(void)} */
    public static @NativeType("bool") boolean SDL_IsTV() {
        return $.IsTV();
    }

    // --- [ SDL_GetSandbox ] ---

    /** {@code SDL_Sandbox SDL_GetSandbox(void)} */
    public static @NativeType("SDL_Sandbox") int SDL_GetSandbox() {
        return $.GetSandbox();
    }

}