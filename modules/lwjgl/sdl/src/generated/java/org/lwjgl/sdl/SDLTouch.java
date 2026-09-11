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

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLTouch {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetTouchDevices(@FFMPointer long count);
        @FFMPointer long GetTouchDeviceName(long touchID);
        int GetTouchDeviceType(long touchID);
        @FFMPointer long GetTouchFingers(long touchID, @FFMPointer long count);
    }

    public static final int
        SDL_TOUCH_DEVICE_INVALID           = -1,
        SDL_TOUCH_DEVICE_DIRECT            = 0,
        SDL_TOUCH_DEVICE_INDIRECT_ABSOLUTE = 1,
        SDL_TOUCH_DEVICE_INDIRECT_RELATIVE = 2;

    public static final int SDL_TOUCH_MOUSEID = -1;

    public static final long SDL_MOUSE_TOUCHID = -1L;

    protected SDLTouch() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetTouchDevices ] ---

    /** {@code SDL_TouchID * SDL_GetTouchDevices(int * count)} */
    public static @Nullable @NativeType("SDL_TouchID *") LongBuffer SDL_GetTouchDevices() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetTouchDevices(memAddress(count));
            return memLongBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetTouchDeviceName ] ---

    /** {@code char const * SDL_GetTouchDeviceName(SDL_TouchID touchID)} */
    public static @Nullable @NativeType("char const *") String SDL_GetTouchDeviceName(@NativeType("SDL_TouchID") long touchID) {
        var __result = $.GetTouchDeviceName(touchID);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetTouchDeviceType ] ---

    /** {@code SDL_TouchDeviceType SDL_GetTouchDeviceType(SDL_TouchID touchID)} */
    public static @NativeType("SDL_TouchDeviceType") int SDL_GetTouchDeviceType(@NativeType("SDL_TouchID") long touchID) {
        return $.GetTouchDeviceType(touchID);
    }

    // --- [ SDL_GetTouchFingers ] ---

    /** {@code SDL_Finger ** SDL_GetTouchFingers(SDL_TouchID touchID, int * count)} */
    public static @Nullable @NativeType("SDL_Finger **") PointerBuffer SDL_GetTouchFingers(@NativeType("SDL_TouchID") long touchID) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetTouchFingers(touchID, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}