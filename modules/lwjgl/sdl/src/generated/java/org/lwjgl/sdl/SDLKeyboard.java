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

public class SDLKeyboard {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean HasKeyboard();
        @FFMPointer long GetKeyboards(@FFMPointer long count);
        @FFMPointer long GetKeyboardNameForID(@FFMUnsigned int instance_id);
        @FFMPointer long GetKeyboardFocus();
        @FFMPointer long GetKeyboardState(@FFMPointer long numkeys);
        void ResetKeyboard();
        short GetModState();
        void SetModState(@FFMUnsigned short modstate);
        int GetKeyFromScancode(@FFMUnsigned int scancode, @FFMUnsigned short modstate, boolean key_event);
        int GetScancodeFromKey(@FFMUnsigned int key, @FFMNullable @FFMPointer long modstate);
        boolean SetScancodeName(@FFMUnsigned int scancode, @FFMPointer long name);
        @FFMPointer long GetScancodeName(@FFMUnsigned int scancode);
        int GetScancodeFromName(@FFMPointer long name);
        @FFMPointer long GetKeyName(@FFMUnsigned int key);
        int GetKeyFromName(@FFMPointer long name);
        boolean StartTextInput(@FFMPointer long window);
        boolean StartTextInputWithProperties(@FFMPointer long window, @FFMUnsigned int props);
        boolean TextInputActive(@FFMPointer long window);
        boolean StopTextInput(@FFMPointer long window);
        boolean ClearComposition(@FFMPointer long window);
        boolean SetTextInputArea(@FFMPointer long window, @FFMNullable @FFMPointer long rect, int cursor);
        boolean GetTextInputArea(@FFMPointer long window, @FFMNullable @FFMPointer long rect, @FFMNullable @FFMPointer long cursor);
        boolean HasScreenKeyboardSupport();
        boolean ScreenKeyboardShown(@FFMPointer long window);
    }

    public static final int
        SDL_TEXTINPUT_TYPE_TEXT                    = 0,
        SDL_TEXTINPUT_TYPE_TEXT_NAME               = 1,
        SDL_TEXTINPUT_TYPE_TEXT_EMAIL              = 2,
        SDL_TEXTINPUT_TYPE_TEXT_USERNAME           = 3,
        SDL_TEXTINPUT_TYPE_TEXT_PASSWORD_HIDDEN    = 4,
        SDL_TEXTINPUT_TYPE_TEXT_PASSWORD_VISIBLE   = 5,
        SDL_TEXTINPUT_TYPE_NUMBER                  = 6,
        SDL_TEXTINPUT_TYPE_NUMBER_PASSWORD_HIDDEN  = 7,
        SDL_TEXTINPUT_TYPE_NUMBER_PASSWORD_VISIBLE = 8;

    public static final int
        SDL_CAPITALIZE_NONE      = 0,
        SDL_CAPITALIZE_SENTENCES = 1,
        SDL_CAPITALIZE_WORDS     = 2,
        SDL_CAPITALIZE_LETTERS   = 3;

    public static final String
        SDL_PROP_TEXTINPUT_TYPE_NUMBER              = "SDL.textinput.type",
        SDL_PROP_TEXTINPUT_CAPITALIZATION_NUMBER    = "SDL.textinput.capitalization",
        SDL_PROP_TEXTINPUT_AUTOCORRECT_BOOLEAN      = "SDL.textinput.autocorrect",
        SDL_PROP_TEXTINPUT_MULTILINE_BOOLEAN        = "SDL.textinput.multiline",
        SDL_PROP_TEXTINPUT_ANDROID_INPUTTYPE_NUMBER = "SDL.textinput.android.inputtype";

    protected SDLKeyboard() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_HasKeyboard ] ---

    /** {@code bool SDL_HasKeyboard(void)} */
    public static @NativeType("bool") boolean SDL_HasKeyboard() {
        return $.HasKeyboard();
    }

    // --- [ SDL_GetKeyboards ] ---

    /** {@code SDL_KeyboardID * SDL_GetKeyboards(int * count)} */
    public static @Nullable @NativeType("SDL_KeyboardID *") IntBuffer SDL_GetKeyboards() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetKeyboards(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetKeyboardNameForID ] ---

    /** {@code char const * SDL_GetKeyboardNameForID(SDL_KeyboardID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetKeyboardNameForID(@NativeType("SDL_KeyboardID") int instance_id) {
        var __result = $.GetKeyboardNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetKeyboardFocus ] ---

    /** {@code SDL_Window * SDL_GetKeyboardFocus(void)} */
    public static @NativeType("SDL_Window *") long SDL_GetKeyboardFocus() {
        return $.GetKeyboardFocus();
    }

    // --- [ SDL_GetKeyboardState ] ---

    /** {@code bool const * SDL_GetKeyboardState(int * numkeys)} */
    public static @Nullable @NativeType("bool const *") ByteBuffer SDL_GetKeyboardState() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var numkeys = stack.callocInt(1);
        try {
            var __result = $.GetKeyboardState(memAddress(numkeys));
            return memByteBufferSafe(__result, numkeys.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ResetKeyboard ] ---

    /** {@code void SDL_ResetKeyboard(void)} */
    public static void SDL_ResetKeyboard() {
        $.ResetKeyboard();
    }

    // --- [ SDL_GetModState ] ---

    /** {@code SDL_Keymod SDL_GetModState(void)} */
    public static @NativeType("SDL_Keymod") short SDL_GetModState() {
        return $.GetModState();
    }

    // --- [ SDL_SetModState ] ---

    /** {@code void SDL_SetModState(SDL_Keymod modstate)} */
    public static void SDL_SetModState(@NativeType("SDL_Keymod") short modstate) {
        $.SetModState(modstate);
    }

    // --- [ SDL_GetKeyFromScancode ] ---

    /** {@code SDL_Keycode SDL_GetKeyFromScancode(SDL_Scancode scancode, SDL_Keymod modstate, bool key_event)} */
    public static @NativeType("SDL_Keycode") int SDL_GetKeyFromScancode(@NativeType("SDL_Scancode") int scancode, @NativeType("SDL_Keymod") short modstate, @NativeType("bool") boolean key_event) {
        return $.GetKeyFromScancode(scancode, modstate, key_event);
    }

    // --- [ SDL_GetScancodeFromKey ] ---

    /** {@code SDL_Scancode SDL_GetScancodeFromKey(SDL_Keycode key, SDL_Keymod * modstate)} */
    public static @NativeType("SDL_Scancode") int SDL_GetScancodeFromKey(@NativeType("SDL_Keycode") int key, @Nullable @NativeType("SDL_Keymod *") ShortBuffer modstate) {
        if (CHECKS) {
            checkSafe(modstate, 1);
        }
        return $.GetScancodeFromKey(key, memAddressSafe(modstate));
    }

    // --- [ SDL_SetScancodeName ] ---

    /** {@code bool SDL_SetScancodeName(SDL_Scancode scancode, char const * name)} */
    public static @NativeType("bool") boolean SDL_SetScancodeName(@NativeType("SDL_Scancode") int scancode, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.SetScancodeName(scancode, memAddress(name));
    }

    // --- [ SDL_GetScancodeName ] ---

    /** {@code char const * SDL_GetScancodeName(SDL_Scancode scancode)} */
    public static @Nullable @NativeType("char const *") String SDL_GetScancodeName(@NativeType("SDL_Scancode") int scancode) {
        var __result = $.GetScancodeName(scancode);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetScancodeFromName ] ---

    /** {@code SDL_Scancode SDL_GetScancodeFromName(char const * name)} */
    public static @NativeType("SDL_Scancode") int SDL_GetScancodeFromName(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetScancodeFromName(memAddress(name));
    }

    /** {@code SDL_Scancode SDL_GetScancodeFromName(char const * name)} */
    public static @NativeType("SDL_Scancode") int SDL_GetScancodeFromName(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetScancodeFromName(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetKeyName ] ---

    /** {@code char const * SDL_GetKeyName(SDL_Keycode key)} */
    public static @Nullable @NativeType("char const *") String SDL_GetKeyName(@NativeType("SDL_Keycode") int key) {
        var __result = $.GetKeyName(key);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetKeyFromName ] ---

    /** {@code SDL_Keycode SDL_GetKeyFromName(char const * name)} */
    public static @NativeType("SDL_Keycode") int SDL_GetKeyFromName(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.GetKeyFromName(memAddress(name));
    }

    /** {@code SDL_Keycode SDL_GetKeyFromName(char const * name)} */
    public static @NativeType("SDL_Keycode") int SDL_GetKeyFromName(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.GetKeyFromName(nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_StartTextInput ] ---

    /** {@code bool SDL_StartTextInput(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_StartTextInput(@NativeType("SDL_Window *") long window) {
        return $.StartTextInput(window);
    }

    // --- [ SDL_StartTextInputWithProperties ] ---

    /** {@code bool SDL_StartTextInputWithProperties(SDL_Window * window, SDL_PropertiesID props)} */
    public static @NativeType("bool") boolean SDL_StartTextInputWithProperties(@NativeType("SDL_Window *") long window, @NativeType("SDL_PropertiesID") int props) {
        return $.StartTextInputWithProperties(window, props);
    }

    // --- [ SDL_TextInputActive ] ---

    /** {@code bool SDL_TextInputActive(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_TextInputActive(@NativeType("SDL_Window *") long window) {
        return $.TextInputActive(window);
    }

    // --- [ SDL_StopTextInput ] ---

    /** {@code bool SDL_StopTextInput(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_StopTextInput(@NativeType("SDL_Window *") long window) {
        return $.StopTextInput(window);
    }

    // --- [ SDL_ClearComposition ] ---

    /** {@code bool SDL_ClearComposition(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_ClearComposition(@NativeType("SDL_Window *") long window) {
        return $.ClearComposition(window);
    }

    // --- [ SDL_SetTextInputArea ] ---

    /** {@code bool SDL_SetTextInputArea(SDL_Window * window, SDL_Rect const * rect, int cursor)} */
    public static @NativeType("bool") boolean SDL_SetTextInputArea(@NativeType("SDL_Window *") long window, @NativeType("SDL_Rect const *") SDL_Rect.@Nullable Buffer rect, int cursor) {
        if (CHECKS) {
            checkSafe(rect, 1);
        }
        return $.SetTextInputArea(window, memAddressSafe(rect), cursor);
    }

    // --- [ SDL_GetTextInputArea ] ---

    /** {@code bool SDL_GetTextInputArea(SDL_Window * window, SDL_Rect * rect, int * cursor)} */
    public static @NativeType("bool") boolean SDL_GetTextInputArea(@NativeType("SDL_Window *") long window, @NativeType("SDL_Rect *") SDL_Rect.@Nullable Buffer rect, @Nullable @NativeType("int *") IntBuffer cursor) {
        if (CHECKS) {
            checkSafe(rect, 1);
            checkSafe(cursor, 1);
        }
        return $.GetTextInputArea(window, memAddressSafe(rect), memAddressSafe(cursor));
    }

    // --- [ SDL_HasScreenKeyboardSupport ] ---

    /** {@code bool SDL_HasScreenKeyboardSupport(void)} */
    public static @NativeType("bool") boolean SDL_HasScreenKeyboardSupport() {
        return $.HasScreenKeyboardSupport();
    }

    // --- [ SDL_ScreenKeyboardShown ] ---

    /** {@code bool SDL_ScreenKeyboardShown(SDL_Window * window)} */
    public static @NativeType("bool") boolean SDL_ScreenKeyboardShown(@NativeType("SDL_Window *") long window) {
        return $.ScreenKeyboardShown(window);
    }

}