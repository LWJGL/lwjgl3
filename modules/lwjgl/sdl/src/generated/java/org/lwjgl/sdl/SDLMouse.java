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
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLMouse {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean HasMouse();
        @FFMPointer long GetMice(@FFMPointer long count);
        @FFMPointer long GetMouseNameForID(@FFMUnsigned int instance_id);
        @FFMPointer long GetMouseFocus();
        int GetMouseState(@FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y);
        int GetGlobalMouseState(@FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y);
        int GetRelativeMouseState(@FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y);
        void WarpMouseInWindow(@FFMNullable @FFMPointer long window, float x, float y);
        boolean WarpMouseGlobal(float x, float y);
        boolean SetRelativeMouseTransform(@FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean SetWindowRelativeMouseMode(@FFMPointer long window, boolean enabled);
        boolean GetWindowRelativeMouseMode(@FFMPointer long window);
        boolean CaptureMouse(boolean enabled);
        @FFMPointer long CreateCursor(@FFMPointer long data, @FFMPointer long mask, int w, int h, int hot_x, int hot_y);
        @FFMPointer long CreateColorCursor(@FFMPointer long surface, int hot_x, int hot_y);
        @FFMPointer long CreateAnimatedCursor(@FFMPointer long frames, int frame_count, int hot_x, int hot_y);
        @FFMPointer long CreateSystemCursor(@FFMUnsigned int id);
        boolean SetCursor(@FFMNullable @FFMPointer long cursor);
        @FFMPointer long GetCursor();
        @FFMPointer long GetDefaultCursor();
        void DestroyCursor(@FFMNullable @FFMPointer long cursor);
        boolean ShowCursor();
        boolean HideCursor();
        boolean CursorVisible();
    }

    public static final int
        SDL_SYSTEM_CURSOR_DEFAULT     = 0,
        SDL_SYSTEM_CURSOR_TEXT        = 1,
        SDL_SYSTEM_CURSOR_WAIT        = 2,
        SDL_SYSTEM_CURSOR_CROSSHAIR   = 3,
        SDL_SYSTEM_CURSOR_PROGRESS    = 4,
        SDL_SYSTEM_CURSOR_NWSE_RESIZE = 5,
        SDL_SYSTEM_CURSOR_NESW_RESIZE = 6,
        SDL_SYSTEM_CURSOR_EW_RESIZE   = 7,
        SDL_SYSTEM_CURSOR_NS_RESIZE   = 8,
        SDL_SYSTEM_CURSOR_MOVE        = 9,
        SDL_SYSTEM_CURSOR_NOT_ALLOWED = 10,
        SDL_SYSTEM_CURSOR_POINTER     = 11,
        SDL_SYSTEM_CURSOR_NW_RESIZE   = 12,
        SDL_SYSTEM_CURSOR_N_RESIZE    = 13,
        SDL_SYSTEM_CURSOR_NE_RESIZE   = 14,
        SDL_SYSTEM_CURSOR_E_RESIZE    = 15,
        SDL_SYSTEM_CURSOR_SE_RESIZE   = 16,
        SDL_SYSTEM_CURSOR_S_RESIZE    = 17,
        SDL_SYSTEM_CURSOR_SW_RESIZE   = 18,
        SDL_SYSTEM_CURSOR_W_RESIZE    = 19,
        SDL_SYSTEM_CURSOR_COUNT       = 20;

    public static final int
        SDL_MOUSEWHEEL_NORMAL  = 0,
        SDL_MOUSEWHEEL_FLIPPED = 1;

    public static final int
        SDL_BUTTON_LEFT   = 1,
        SDL_BUTTON_MIDDLE = 2,
        SDL_BUTTON_RIGHT  = 3,
        SDL_BUTTON_X1     = 4,
        SDL_BUTTON_X2     = 5;

    public static final int
        SDL_BUTTON_LMASK  = SDL_BUTTON_MASK(SDL_BUTTON_LEFT),
        SDL_BUTTON_MMASK  = SDL_BUTTON_MASK(SDL_BUTTON_MIDDLE),
        SDL_BUTTON_RMASK  = SDL_BUTTON_MASK(SDL_BUTTON_RIGHT),
        SDL_BUTTON_X1MASK = SDL_BUTTON_MASK(SDL_BUTTON_X1),
        SDL_BUTTON_X2MASK = SDL_BUTTON_MASK(SDL_BUTTON_X2);

    protected SDLMouse() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_HasMouse ] ---

    /** {@code bool SDL_HasMouse(void)} */
    public static @NativeType("bool") boolean SDL_HasMouse() {
        return $.HasMouse();
    }

    // --- [ SDL_GetMice ] ---

    /** {@code SDL_MouseID * SDL_GetMice(int * count)} */
    public static @Nullable @NativeType("SDL_MouseID *") IntBuffer SDL_GetMice() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetMice(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetMouseNameForID ] ---

    /** {@code char const * SDL_GetMouseNameForID(SDL_MouseID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetMouseNameForID(@NativeType("SDL_MouseID") int instance_id) {
        var __result = $.GetMouseNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetMouseFocus ] ---

    /** {@code SDL_Window * SDL_GetMouseFocus(void)} */
    public static @NativeType("SDL_Window *") long SDL_GetMouseFocus() {
        return $.GetMouseFocus();
    }

    // --- [ SDL_GetMouseState ] ---

    /** {@code SDL_MouseButtonFlags SDL_GetMouseState(float * x, float * y)} */
    public static @NativeType("SDL_MouseButtonFlags") int SDL_GetMouseState(@Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
        }
        return $.GetMouseState(memAddressSafe(x), memAddressSafe(y));
    }

    // --- [ SDL_GetGlobalMouseState ] ---

    /** {@code SDL_MouseButtonFlags SDL_GetGlobalMouseState(float * x, float * y)} */
    public static @NativeType("SDL_MouseButtonFlags") int SDL_GetGlobalMouseState(@Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
        }
        return $.GetGlobalMouseState(memAddressSafe(x), memAddressSafe(y));
    }

    // --- [ SDL_GetRelativeMouseState ] ---

    /** {@code SDL_MouseButtonFlags SDL_GetRelativeMouseState(float * x, float * y)} */
    public static @NativeType("SDL_MouseButtonFlags") int SDL_GetRelativeMouseState(@Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y) {
        if (CHECKS) {
            checkSafe(x, 1);
            checkSafe(y, 1);
        }
        return $.GetRelativeMouseState(memAddressSafe(x), memAddressSafe(y));
    }

    // --- [ SDL_WarpMouseInWindow ] ---

    /** {@code void SDL_WarpMouseInWindow(SDL_Window * window, float x, float y)} */
    public static void SDL_WarpMouseInWindow(@NativeType("SDL_Window *") long window, float x, float y) {
        $.WarpMouseInWindow(window, x, y);
    }

    // --- [ SDL_WarpMouseGlobal ] ---

    /** {@code bool SDL_WarpMouseGlobal(float x, float y)} */
    public static @NativeType("bool") boolean SDL_WarpMouseGlobal(float x, float y) {
        return $.WarpMouseGlobal(x, y);
    }

    // --- [ SDL_SetRelativeMouseTransform ] ---

    /** {@code bool SDL_SetRelativeMouseTransform(SDL_MouseMotionTransformCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_SetRelativeMouseTransform(SDL_MouseMotionTransformCallback callback, @NativeType("void *") long userdata) {
        return $.SetRelativeMouseTransform(callback.address(), userdata);
    }

    // --- [ SDL_SetWindowRelativeMouseMode ] ---

    /** {@code bool SDL_SetWindowRelativeMouseMode(SDL_Window * window, bool enabled)} */
    public static @NativeType("bool") boolean SDL_SetWindowRelativeMouseMode(@NativeType("SDL_Window *") long window, @NativeType("bool") boolean enabled) {
        return $.SetWindowRelativeMouseMode(window, enabled);
    }

    // --- [ SDL_GetWindowRelativeMouseMode ] ---

    /** {@code bool SDL_GetWindowRelativeMouseMode(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_GetWindowRelativeMouseMode(@NativeType("SDL_Window *") long window) {
        return $.GetWindowRelativeMouseMode(window);
    }

    // --- [ SDL_CaptureMouse ] ---

    /** {@code bool SDL_CaptureMouse(bool enabled)} */
    public static @NativeType("bool") boolean SDL_CaptureMouse(@NativeType("bool") boolean enabled) {
        return $.CaptureMouse(enabled);
    }

    // --- [ SDL_CreateCursor ] ---

    /** {@code SDL_Cursor * SDL_CreateCursor(Uint8 const * data, Uint8 const * mask, int w, int h, int hot_x, int hot_y)} */
    public static @NativeType("SDL_Cursor *") long SDL_CreateCursor(@NativeType("Uint8 const *") ByteBuffer data, @NativeType("Uint8 const *") ByteBuffer mask, int w, int h, int hot_x, int hot_y) {
        if (CHECKS) {
            check(data, (w * h) >> 3);
            check(mask, (w * h) >> 3);
        }
        return $.CreateCursor(memAddress(data), memAddress(mask), w, h, hot_x, hot_y);
    }

    // --- [ SDL_CreateColorCursor ] ---

    /** {@code SDL_Cursor * SDL_CreateColorCursor(SDL_Surface * surface, int hot_x, int hot_y)} */
    public static @NativeType("SDL_Cursor *") long SDL_CreateColorCursor(@NativeType("SDL_Surface *") SDL_Surface surface, int hot_x, int hot_y) {
        return $.CreateColorCursor(surface.address(), hot_x, hot_y);
    }

    // --- [ SDL_CreateAnimatedCursor ] ---

    /** {@code SDL_Cursor * SDL_CreateAnimatedCursor(SDL_CursorFrameInfo * frames, int frame_count, int hot_x, int hot_y)} */
    public static @NativeType("SDL_Cursor *") long SDL_CreateAnimatedCursor(@NativeType("SDL_CursorFrameInfo *") SDL_CursorFrameInfo.Buffer frames, int hot_x, int hot_y) {
        return $.CreateAnimatedCursor(frames.address(), frames.remaining(), hot_x, hot_y);
    }

    // --- [ SDL_CreateSystemCursor ] ---

    /** {@code SDL_Cursor * SDL_CreateSystemCursor(SDL_SystemCursor id)} */
    public static @NativeType("SDL_Cursor *") long SDL_CreateSystemCursor(@NativeType("SDL_SystemCursor") int id) {
        return $.CreateSystemCursor(id);
    }

    // --- [ SDL_SetCursor ] ---

    /** {@code bool SDL_SetCursor(SDL_Cursor * cursor)} */
    public static @NativeType("bool") boolean SDL_SetCursor(@NativeType("SDL_Cursor *") long cursor) {
        return $.SetCursor(cursor);
    }

    // --- [ SDL_GetCursor ] ---

    /** {@code SDL_Cursor * SDL_GetCursor(void)} */
    public static @NativeType("SDL_Cursor *") long SDL_GetCursor() {
        return $.GetCursor();
    }

    // --- [ SDL_GetDefaultCursor ] ---

    /** {@code SDL_Cursor * SDL_GetDefaultCursor(void)} */
    public static @NativeType("SDL_Cursor *") long SDL_GetDefaultCursor() {
        return $.GetDefaultCursor();
    }

    // --- [ SDL_DestroyCursor ] ---

    /** {@code void SDL_DestroyCursor(SDL_Cursor * cursor)} */
    public static void SDL_DestroyCursor(@NativeType("SDL_Cursor *") long cursor) {
        $.DestroyCursor(cursor);
    }

    // --- [ SDL_ShowCursor ] ---

    /** {@code bool SDL_ShowCursor(void)} */
    public static @NativeType("bool") boolean SDL_ShowCursor() {
        return $.ShowCursor();
    }

    // --- [ SDL_HideCursor ] ---

    /** {@code bool SDL_HideCursor(void)} */
    public static @NativeType("bool") boolean SDL_HideCursor() {
        return $.HideCursor();
    }

    // --- [ SDL_CursorVisible ] ---

    /** {@code bool SDL_CursorVisible(void)} */
    public static @NativeType("bool") boolean SDL_CursorVisible() {
        return $.CursorVisible();
    }

    // --- [ SDL_BUTTON_MASK ] ---

    /** {@code uint32_t SDL_BUTTON_MASK(uint32_t X)} */
    private static @NativeType("uint32_t") int SDL_BUTTON_MASK(@NativeType("uint32_t") int X) {
        return 1 << (X - 1);
    }

}