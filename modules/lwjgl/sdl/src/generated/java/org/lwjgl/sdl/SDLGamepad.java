/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLGamepad {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        int AddGamepadMapping(@FFMPointer long mapping);
        int AddGamepadMappingsFromIO(@FFMPointer long src, boolean closeio);
        int AddGamepadMappingsFromFile(@FFMPointer long file);
        boolean ReloadGamepadMappings();
        @FFMPointer long GetGamepadMappings(@FFMPointer long count);
        @FFMPointer long GetGamepadMappingForGUID(@FFMByValue SDL_GUID.FFM guid);
        @FFMPointer long GetGamepadMapping(@FFMPointer long gamepad);
        boolean SetGamepadMapping(@FFMUnsigned int instance_id, @FFMPointer long mapping);
        boolean HasGamepad();
        @FFMPointer long GetGamepads(@FFMPointer long count);
        boolean IsGamepad(@FFMUnsigned int instance_id);
        @FFMPointer long GetGamepadNameForID(@FFMUnsigned int instance_id);
        @FFMPointer long GetGamepadPathForID(@FFMUnsigned int instance_id);
        int GetGamepadPlayerIndexForID(@FFMUnsigned int instance_id);
        @FFMByValue SDL_GUID.FFM GetGamepadGUIDForID(SegmentAllocator __allocator, @FFMUnsigned int instance_id);
        short GetGamepadVendorForID(@FFMUnsigned int instance_id);
        short GetGamepadProductForID(@FFMUnsigned int instance_id);
        short GetGamepadProductVersionForID(@FFMUnsigned int instance_id);
        int GetGamepadTypeForID(@FFMUnsigned int instance_id);
        int GetRealGamepadTypeForID(@FFMUnsigned int instance_id);
        @FFMPointer long GetGamepadMappingForID(@FFMUnsigned int instance_id);
        @FFMPointer long OpenGamepad(@FFMUnsigned int instance_id);
        @FFMPointer long GetGamepadFromID(@FFMUnsigned int instance_id);
        @FFMPointer long GetGamepadFromPlayerIndex(int player_index);
        int GetGamepadProperties(@FFMPointer long gamepad);
        int GetGamepadID(@FFMPointer long gamepad);
        @FFMPointer long GetGamepadName(@FFMPointer long gamepad);
        @FFMPointer long GetGamepadPath(@FFMPointer long gamepad);
        int GetGamepadType(@FFMPointer long gamepad);
        int GetRealGamepadType(@FFMPointer long gamepad);
        int GetGamepadPlayerIndex(@FFMPointer long gamepad);
        boolean SetGamepadPlayerIndex(@FFMPointer long gamepad, int player_index);
        short GetGamepadVendor(@FFMPointer long gamepad);
        short GetGamepadProduct(@FFMPointer long gamepad);
        short GetGamepadProductVersion(@FFMPointer long gamepad);
        short GetGamepadFirmwareVersion(@FFMPointer long gamepad);
        @FFMPointer long GetGamepadSerial(@FFMPointer long gamepad);
        long GetGamepadSteamHandle(@FFMPointer long gamepad);
        int GetGamepadConnectionState(@FFMPointer long gamepad);
        int GetGamepadPowerInfo(@FFMPointer long gamepad, @FFMNullable @FFMPointer long percent);
        boolean GamepadConnected(@FFMPointer long gamepad);
        @FFMPointer long GetGamepadJoystick(@FFMPointer long gamepad);
        void SetGamepadEventsEnabled(boolean enabled);
        boolean GamepadEventsEnabled();
        @FFMPointer long GetGamepadBindings(@FFMPointer long gamepad, @FFMPointer long count);
        void UpdateGamepads();
        int GetGamepadTypeFromString(@FFMPointer long str);
        @FFMPointer long GetGamepadStringForType(@FFMUnsigned int type);
        int GetGamepadAxisFromString(@FFMPointer long str);
        @FFMPointer long GetGamepadStringForAxis(int axis);
        boolean GamepadHasAxis(@FFMPointer long gamepad, int axis);
        short GetGamepadAxis(@FFMPointer long gamepad, int axis);
        int GetGamepadButtonFromString(@FFMPointer long str);
        @FFMPointer long GetGamepadStringForButton(int button);
        boolean GamepadHasButton(@FFMPointer long gamepad, int button);
        boolean GetGamepadButton(@FFMPointer long gamepad, int button);
        int GetGamepadButtonLabelForType(@FFMUnsigned int type, int button);
        int GetGamepadButtonLabel(@FFMPointer long gamepad, int button);
        int GetNumGamepadTouchpads(@FFMPointer long gamepad);
        int GetNumGamepadTouchpadFingers(@FFMPointer long gamepad, int touchpad);
        boolean GetGamepadTouchpadFinger(@FFMPointer long gamepad, int touchpad, int finger, @FFMNullable @FFMPointer long down, @FFMNullable @FFMPointer long x, @FFMNullable @FFMPointer long y, @FFMNullable @FFMPointer long pressure);
        boolean GamepadHasSensor(@FFMPointer long gamepad, int type);
        boolean SetGamepadSensorEnabled(@FFMPointer long gamepad, int type, boolean enabled);
        boolean GamepadSensorEnabled(@FFMPointer long gamepad, int type);
        float GetGamepadSensorDataRate(@FFMPointer long gamepad, int type);
        boolean GetGamepadSensorData(@FFMPointer long gamepad, int type, @FFMPointer long data, int num_values);
        boolean RumbleGamepad(@FFMPointer long gamepad, @FFMUnsigned short low_frequency_rumble, @FFMUnsigned short high_frequency_rumble, @FFMUnsigned int duration_ms);
        boolean RumbleGamepadTriggers(@FFMPointer long gamepad, @FFMUnsigned short left_rumble, @FFMUnsigned short right_rumble, @FFMUnsigned int duration_ms);
        boolean SetGamepadLED(@FFMPointer long gamepad, @FFMUnsigned byte red, @FFMUnsigned byte green, @FFMUnsigned byte blue);
        boolean SendGamepadEffect(@FFMPointer long gamepad, @FFMPointer long data, int size);
        void CloseGamepad(@FFMPointer long gamepad);
        @FFMPointer long GetGamepadAppleSFSymbolsNameForButton(@FFMPointer long gamepad, int button);
        @FFMPointer long GetGamepadAppleSFSymbolsNameForAxis(@FFMPointer long gamepad, int axis);
    }

    public static final String
        SDL_PROP_GAMEPAD_CAP_MONO_LED_BOOLEAN       = SDLJoystick.SDL_PROP_JOYSTICK_CAP_MONO_LED_BOOLEAN,
        SDL_PROP_GAMEPAD_CAP_RGB_LED_BOOLEAN        = SDLJoystick.SDL_PROP_JOYSTICK_CAP_RGB_LED_BOOLEAN,
        SDL_PROP_GAMEPAD_CAP_PLAYER_LED_BOOLEAN     = SDLJoystick.SDL_PROP_JOYSTICK_CAP_PLAYER_LED_BOOLEAN,
        SDL_PROP_GAMEPAD_CAP_RUMBLE_BOOLEAN         = SDLJoystick.SDL_PROP_JOYSTICK_CAP_RUMBLE_BOOLEAN,
        SDL_PROP_GAMEPAD_CAP_TRIGGER_RUMBLE_BOOLEAN = SDLJoystick.SDL_PROP_JOYSTICK_CAP_TRIGGER_RUMBLE_BOOLEAN;

    public static final int
        SDL_GAMEPAD_TYPE_UNKNOWN                      = 0,
        SDL_GAMEPAD_TYPE_STANDARD                     = 1,
        SDL_GAMEPAD_TYPE_XBOX360                      = 2,
        SDL_GAMEPAD_TYPE_XBOXONE                      = 3,
        SDL_GAMEPAD_TYPE_PS3                          = 4,
        SDL_GAMEPAD_TYPE_PS4                          = 5,
        SDL_GAMEPAD_TYPE_PS5                          = 6,
        SDL_GAMEPAD_TYPE_NINTENDO_SWITCH_PRO          = 7,
        SDL_GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_LEFT  = 8,
        SDL_GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_RIGHT = 9,
        SDL_GAMEPAD_TYPE_NINTENDO_SWITCH_JOYCON_PAIR  = 10,
        SDL_GAMEPAD_TYPE_GAMECUBE                     = 11,
        SDL_GAMEPAD_TYPE_STEAM                        = 12,
        SDL_GAMEPAD_TYPE_COUNT                        = 13;

    public static final int
        SDL_GAMEPAD_BUTTON_INVALID        = -1,
        SDL_GAMEPAD_BUTTON_SOUTH          = 0,
        SDL_GAMEPAD_BUTTON_EAST           = 1,
        SDL_GAMEPAD_BUTTON_WEST           = 2,
        SDL_GAMEPAD_BUTTON_NORTH          = 3,
        SDL_GAMEPAD_BUTTON_BACK           = 4,
        SDL_GAMEPAD_BUTTON_GUIDE          = 5,
        SDL_GAMEPAD_BUTTON_START          = 6,
        SDL_GAMEPAD_BUTTON_LEFT_STICK     = 7,
        SDL_GAMEPAD_BUTTON_RIGHT_STICK    = 8,
        SDL_GAMEPAD_BUTTON_LEFT_SHOULDER  = 9,
        SDL_GAMEPAD_BUTTON_RIGHT_SHOULDER = 10,
        SDL_GAMEPAD_BUTTON_DPAD_UP        = 11,
        SDL_GAMEPAD_BUTTON_DPAD_DOWN      = 12,
        SDL_GAMEPAD_BUTTON_DPAD_LEFT      = 13,
        SDL_GAMEPAD_BUTTON_DPAD_RIGHT     = 14,
        SDL_GAMEPAD_BUTTON_MISC1          = 15,
        SDL_GAMEPAD_BUTTON_RIGHT_PADDLE1  = 16,
        SDL_GAMEPAD_BUTTON_LEFT_PADDLE1   = 17,
        SDL_GAMEPAD_BUTTON_RIGHT_PADDLE2  = 18,
        SDL_GAMEPAD_BUTTON_LEFT_PADDLE2   = 19,
        SDL_GAMEPAD_BUTTON_TOUCHPAD       = 20,
        SDL_GAMEPAD_BUTTON_MISC2          = 21,
        SDL_GAMEPAD_BUTTON_MISC3          = 22,
        SDL_GAMEPAD_BUTTON_MISC4          = 23,
        SDL_GAMEPAD_BUTTON_MISC5          = 24,
        SDL_GAMEPAD_BUTTON_MISC6          = 25,
        SDL_GAMEPAD_BUTTON_COUNT          = 26;

    public static final int
        SDL_GAMEPAD_BUTTON_LABEL_UNKNOWN  = 0,
        SDL_GAMEPAD_BUTTON_LABEL_A        = 1,
        SDL_GAMEPAD_BUTTON_LABEL_B        = 2,
        SDL_GAMEPAD_BUTTON_LABEL_X        = 3,
        SDL_GAMEPAD_BUTTON_LABEL_Y        = 4,
        SDL_GAMEPAD_BUTTON_LABEL_CROSS    = 5,
        SDL_GAMEPAD_BUTTON_LABEL_CIRCLE   = 6,
        SDL_GAMEPAD_BUTTON_LABEL_SQUARE   = 7,
        SDL_GAMEPAD_BUTTON_LABEL_TRIANGLE = 8;

    public static final int
        SDL_GAMEPAD_AXIS_INVALID       = -1,
        SDL_GAMEPAD_AXIS_LEFTX         = 0,
        SDL_GAMEPAD_AXIS_LEFTY         = 1,
        SDL_GAMEPAD_AXIS_RIGHTX        = 2,
        SDL_GAMEPAD_AXIS_RIGHTY        = 3,
        SDL_GAMEPAD_AXIS_LEFT_TRIGGER  = 4,
        SDL_GAMEPAD_AXIS_RIGHT_TRIGGER = 5,
        SDL_GAMEPAD_AXIS_COUNT         = 6;

    public static final int
        SDL_GAMEPAD_BINDTYPE_NONE   = 0,
        SDL_GAMEPAD_BINDTYPE_BUTTON = 1,
        SDL_GAMEPAD_BINDTYPE_AXIS   = 2,
        SDL_GAMEPAD_BINDTYPE_HAT    = 3;

    protected SDLGamepad() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_AddGamepadMapping ] ---

    /** {@code int SDL_AddGamepadMapping(char const * mapping)} */
    public static int SDL_AddGamepadMapping(@NativeType("char const *") ByteBuffer mapping) {
        if (CHECKS) {
            checkNT1(mapping);
        }
        return $.AddGamepadMapping(memAddress(mapping));
    }

    /** {@code int SDL_AddGamepadMapping(char const * mapping)} */
    public static int SDL_AddGamepadMapping(@NativeType("char const *") CharSequence mapping) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(mapping, true);
            var mappingEncoded = stack.getPointerAddress();
            return $.AddGamepadMapping(mappingEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_AddGamepadMappingsFromIO ] ---

    /** {@code int SDL_AddGamepadMappingsFromIO(SDL_IOStream * src, bool closeio)} */
    public static int SDL_AddGamepadMappingsFromIO(@NativeType("SDL_IOStream *") long src, @NativeType("bool") boolean closeio) {
        return $.AddGamepadMappingsFromIO(src, closeio);
    }

    // --- [ SDL_AddGamepadMappingsFromFile ] ---

    /** {@code int SDL_AddGamepadMappingsFromFile(char const * file)} */
    public static int SDL_AddGamepadMappingsFromFile(@NativeType("char const *") ByteBuffer file) {
        if (CHECKS) {
            checkNT1(file);
        }
        return $.AddGamepadMappingsFromFile(memAddress(file));
    }

    /** {@code int SDL_AddGamepadMappingsFromFile(char const * file)} */
    public static int SDL_AddGamepadMappingsFromFile(@NativeType("char const *") CharSequence file) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(file, true);
            var fileEncoded = stack.getPointerAddress();
            return $.AddGamepadMappingsFromFile(fileEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ReloadGamepadMappings ] ---

    /** {@code bool SDL_ReloadGamepadMappings(void)} */
    public static @NativeType("bool") boolean SDL_ReloadGamepadMappings() {
        return $.ReloadGamepadMappings();
    }

    // --- [ SDL_GetGamepadMappings ] ---

    /** {@code char ** SDL_GetGamepadMappings(int * count)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GetGamepadMappings() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetGamepadMappings(memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetGamepadMappingForGUID ] ---

    /** {@code char * SDL_GetGamepadMappingForGUID(SDL_GUID guid)} */
    public static long nSDL_GetGamepadMappingForGUID(long guid) {
        return $.GetGamepadMappingForGUID(SDL_GUID.$.ofAddress(guid));
    }

    /** {@code char * SDL_GetGamepadMappingForGUID(SDL_GUID guid)} */
    public static @Nullable @NativeType("char *") String SDL_GetGamepadMappingForGUID(SDL_GUID guid) {
        var __result = NULL;
        try {
            __result = nSDL_GetGamepadMappingForGUID(guid.address());
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    // --- [ SDL_GetGamepadMapping ] ---

    /** {@code char * SDL_GetGamepadMapping(SDL_Gamepad * gamepad)} */
    public static @Nullable @NativeType("char *") String SDL_GetGamepadMapping(@NativeType("SDL_Gamepad *") long gamepad) {
        var __result = NULL;
        try {
            __result = $.GetGamepadMapping(gamepad);
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    // --- [ SDL_SetGamepadMapping ] ---

    /** {@code bool SDL_SetGamepadMapping(SDL_JoystickID instance_id, char const * mapping)} */
    public static @NativeType("bool") boolean SDL_SetGamepadMapping(@NativeType("SDL_JoystickID") int instance_id, @NativeType("char const *") ByteBuffer mapping) {
        if (CHECKS) {
            checkNT1(mapping);
        }
        return $.SetGamepadMapping(instance_id, memAddress(mapping));
    }

    /** {@code bool SDL_SetGamepadMapping(SDL_JoystickID instance_id, char const * mapping)} */
    public static @NativeType("bool") boolean SDL_SetGamepadMapping(@NativeType("SDL_JoystickID") int instance_id, @NativeType("char const *") CharSequence mapping) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(mapping, true);
            var mappingEncoded = stack.getPointerAddress();
            return $.SetGamepadMapping(instance_id, mappingEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_HasGamepad ] ---

    /** {@code bool SDL_HasGamepad(void)} */
    public static @NativeType("bool") boolean SDL_HasGamepad() {
        return $.HasGamepad();
    }

    // --- [ SDL_GetGamepads ] ---

    /** {@code SDL_JoystickID * SDL_GetGamepads(int * count)} */
    public static @Nullable @NativeType("SDL_JoystickID *") IntBuffer SDL_GetGamepads() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetGamepads(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_IsGamepad ] ---

    /** {@code bool SDL_IsGamepad(SDL_JoystickID instance_id)} */
    public static @NativeType("bool") boolean SDL_IsGamepad(@NativeType("SDL_JoystickID") int instance_id) {
        return $.IsGamepad(instance_id);
    }

    // --- [ SDL_GetGamepadNameForID ] ---

    /** {@code char const * SDL_GetGamepadNameForID(SDL_JoystickID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadNameForID(@NativeType("SDL_JoystickID") int instance_id) {
        var __result = $.GetGamepadNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadPathForID ] ---

    /** {@code char const * SDL_GetGamepadPathForID(SDL_JoystickID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadPathForID(@NativeType("SDL_JoystickID") int instance_id) {
        var __result = $.GetGamepadPathForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadPlayerIndexForID ] ---

    /** {@code int SDL_GetGamepadPlayerIndexForID(SDL_JoystickID instance_id)} */
    public static int SDL_GetGamepadPlayerIndexForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadPlayerIndexForID(instance_id);
    }

    // --- [ SDL_GetGamepadGUIDForID ] ---

    /** {@code SDL_GUID SDL_GetGamepadGUIDForID(SDL_JoystickID instance_id)} */
    public static void nSDL_GetGamepadGUIDForID(int instance_id, long __result) {
        $.GetGamepadGUIDForID((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), instance_id);
    }

    /** {@code SDL_GUID SDL_GetGamepadGUIDForID(SDL_JoystickID instance_id)} */
    public static SDL_GUID SDL_GetGamepadGUIDForID(@NativeType("SDL_JoystickID") int instance_id, SDL_GUID __result) {
        nSDL_GetGamepadGUIDForID(instance_id, __result.address());
        return __result;
    }

    // --- [ SDL_GetGamepadVendorForID ] ---

    /** {@code Uint16 SDL_GetGamepadVendorForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetGamepadVendorForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadVendorForID(instance_id);
    }

    // --- [ SDL_GetGamepadProductForID ] ---

    /** {@code Uint16 SDL_GetGamepadProductForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetGamepadProductForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadProductForID(instance_id);
    }

    // --- [ SDL_GetGamepadProductVersionForID ] ---

    /** {@code Uint16 SDL_GetGamepadProductVersionForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetGamepadProductVersionForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadProductVersionForID(instance_id);
    }

    // --- [ SDL_GetGamepadTypeForID ] ---

    /** {@code SDL_GamepadType SDL_GetGamepadTypeForID(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetGamepadTypeForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadTypeForID(instance_id);
    }

    // --- [ SDL_GetRealGamepadTypeForID ] ---

    /** {@code SDL_GamepadType SDL_GetRealGamepadTypeForID(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetRealGamepadTypeForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetRealGamepadTypeForID(instance_id);
    }

    // --- [ SDL_GetGamepadMappingForID ] ---

    /** {@code char * SDL_GetGamepadMappingForID(SDL_JoystickID instance_id)} */
    public static @Nullable @NativeType("char *") String SDL_GetGamepadMappingForID(@NativeType("SDL_JoystickID") int instance_id) {
        var __result = NULL;
        try {
            __result = $.GetGamepadMappingForID(instance_id);
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    // --- [ SDL_OpenGamepad ] ---

    /** {@code SDL_Gamepad * SDL_OpenGamepad(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_Gamepad *") long SDL_OpenGamepad(@NativeType("SDL_JoystickID") int instance_id) {
        return $.OpenGamepad(instance_id);
    }

    // --- [ SDL_GetGamepadFromID ] ---

    /** {@code SDL_Gamepad * SDL_GetGamepadFromID(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_Gamepad *") long SDL_GetGamepadFromID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetGamepadFromID(instance_id);
    }

    // --- [ SDL_GetGamepadFromPlayerIndex ] ---

    /** {@code SDL_Gamepad * SDL_GetGamepadFromPlayerIndex(int player_index)} */
    public static @NativeType("SDL_Gamepad *") long SDL_GetGamepadFromPlayerIndex(int player_index) {
        return $.GetGamepadFromPlayerIndex(player_index);
    }

    // --- [ SDL_GetGamepadProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetGamepadProperties(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetGamepadProperties(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadProperties(gamepad);
    }

    // --- [ SDL_GetGamepadID ] ---

    /** {@code SDL_JoystickID SDL_GetGamepadID(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_JoystickID") int SDL_GetGamepadID(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadID(gamepad);
    }

    // --- [ SDL_GetGamepadName ] ---

    /** {@code char const * SDL_GetGamepadName(SDL_Gamepad * gamepad)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadName(@NativeType("SDL_Gamepad *") long gamepad) {
        var __result = $.GetGamepadName(gamepad);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadPath ] ---

    /** {@code char const * SDL_GetGamepadPath(SDL_Gamepad * gamepad)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadPath(@NativeType("SDL_Gamepad *") long gamepad) {
        var __result = $.GetGamepadPath(gamepad);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadType ] ---

    /** {@code SDL_GamepadType SDL_GetGamepadType(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetGamepadType(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadType(gamepad);
    }

    // --- [ SDL_GetRealGamepadType ] ---

    /** {@code SDL_GamepadType SDL_GetRealGamepadType(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetRealGamepadType(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetRealGamepadType(gamepad);
    }

    // --- [ SDL_GetGamepadPlayerIndex ] ---

    /** {@code int SDL_GetGamepadPlayerIndex(SDL_Gamepad * gamepad)} */
    public static int SDL_GetGamepadPlayerIndex(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadPlayerIndex(gamepad);
    }

    // --- [ SDL_SetGamepadPlayerIndex ] ---

    /** {@code bool SDL_SetGamepadPlayerIndex(SDL_Gamepad * gamepad, int player_index)} */
    public static @NativeType("bool") boolean SDL_SetGamepadPlayerIndex(@NativeType("SDL_Gamepad *") long gamepad, int player_index) {
        return $.SetGamepadPlayerIndex(gamepad, player_index);
    }

    // --- [ SDL_GetGamepadVendor ] ---

    /** {@code Uint16 SDL_GetGamepadVendor(SDL_Gamepad * gamepad)} */
    public static @NativeType("Uint16") short SDL_GetGamepadVendor(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadVendor(gamepad);
    }

    // --- [ SDL_GetGamepadProduct ] ---

    /** {@code Uint16 SDL_GetGamepadProduct(SDL_Gamepad * gamepad)} */
    public static @NativeType("Uint16") short SDL_GetGamepadProduct(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadProduct(gamepad);
    }

    // --- [ SDL_GetGamepadProductVersion ] ---

    /** {@code Uint16 SDL_GetGamepadProductVersion(SDL_Gamepad * gamepad)} */
    public static @NativeType("Uint16") short SDL_GetGamepadProductVersion(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadProductVersion(gamepad);
    }

    // --- [ SDL_GetGamepadFirmwareVersion ] ---

    /** {@code Uint16 SDL_GetGamepadFirmwareVersion(SDL_Gamepad * gamepad)} */
    public static @NativeType("Uint16") short SDL_GetGamepadFirmwareVersion(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadFirmwareVersion(gamepad);
    }

    // --- [ SDL_GetGamepadSerial ] ---

    /** {@code char const * SDL_GetGamepadSerial(SDL_Gamepad * gamepad)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadSerial(@NativeType("SDL_Gamepad *") long gamepad) {
        var __result = $.GetGamepadSerial(gamepad);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadSteamHandle ] ---

    /** {@code Uint64 SDL_GetGamepadSteamHandle(SDL_Gamepad * gamepad)} */
    public static @NativeType("Uint64") long SDL_GetGamepadSteamHandle(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadSteamHandle(gamepad);
    }

    // --- [ SDL_GetGamepadConnectionState ] ---

    /** {@code SDL_JoystickConnectionState SDL_GetGamepadConnectionState(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_JoystickConnectionState") int SDL_GetGamepadConnectionState(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadConnectionState(gamepad);
    }

    // --- [ SDL_GetGamepadPowerInfo ] ---

    /** {@code SDL_PowerState SDL_GetGamepadPowerInfo(SDL_Gamepad * gamepad, int * percent)} */
    public static @NativeType("SDL_PowerState") int SDL_GetGamepadPowerInfo(@NativeType("SDL_Gamepad *") long gamepad, @Nullable @NativeType("int *") IntBuffer percent) {
        if (CHECKS) {
            checkSafe(percent, 1);
        }
        return $.GetGamepadPowerInfo(gamepad, memAddressSafe(percent));
    }

    // --- [ SDL_GamepadConnected ] ---

    /** {@code bool SDL_GamepadConnected(SDL_Gamepad * gamepad)} */
    public static @NativeType("bool") boolean SDL_GamepadConnected(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GamepadConnected(gamepad);
    }

    // --- [ SDL_GetGamepadJoystick ] ---

    /** {@code SDL_Joystick * SDL_GetGamepadJoystick(SDL_Gamepad * gamepad)} */
    public static @NativeType("SDL_Joystick *") long SDL_GetGamepadJoystick(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetGamepadJoystick(gamepad);
    }

    // --- [ SDL_SetGamepadEventsEnabled ] ---

    /** {@code void SDL_SetGamepadEventsEnabled(bool enabled)} */
    public static void SDL_SetGamepadEventsEnabled(@NativeType("bool") boolean enabled) {
        $.SetGamepadEventsEnabled(enabled);
    }

    // --- [ SDL_GamepadEventsEnabled ] ---

    /** {@code bool SDL_GamepadEventsEnabled(void)} */
    public static @NativeType("bool") boolean SDL_GamepadEventsEnabled() {
        return $.GamepadEventsEnabled();
    }

    // --- [ SDL_GetGamepadBindings ] ---

    /** {@code SDL_GamepadBinding ** SDL_GetGamepadBindings(SDL_Gamepad * gamepad, int * count)} */
    public static @Nullable @NativeType("SDL_GamepadBinding **") PointerBuffer SDL_GetGamepadBindings(@NativeType("SDL_Gamepad *") long gamepad) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetGamepadBindings(gamepad, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_UpdateGamepads ] ---

    /** {@code void SDL_UpdateGamepads(void)} */
    public static void SDL_UpdateGamepads() {
        $.UpdateGamepads();
    }

    // --- [ SDL_GetGamepadTypeFromString ] ---

    /** {@code SDL_GamepadType SDL_GetGamepadTypeFromString(char const * str)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetGamepadTypeFromString(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.GetGamepadTypeFromString(memAddress(str));
    }

    /** {@code SDL_GamepadType SDL_GetGamepadTypeFromString(char const * str)} */
    public static @NativeType("SDL_GamepadType") int SDL_GetGamepadTypeFromString(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.GetGamepadTypeFromString(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetGamepadStringForType ] ---

    /** {@code char const * SDL_GetGamepadStringForType(SDL_GamepadType type)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadStringForType(@NativeType("SDL_GamepadType") int type) {
        var __result = $.GetGamepadStringForType(type);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadAxisFromString ] ---

    /** {@code SDL_GamepadAxis SDL_GetGamepadAxisFromString(char const * str)} */
    public static @NativeType("SDL_GamepadAxis") int SDL_GetGamepadAxisFromString(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.GetGamepadAxisFromString(memAddress(str));
    }

    /** {@code SDL_GamepadAxis SDL_GetGamepadAxisFromString(char const * str)} */
    public static @NativeType("SDL_GamepadAxis") int SDL_GetGamepadAxisFromString(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.GetGamepadAxisFromString(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetGamepadStringForAxis ] ---

    /** {@code char const * SDL_GetGamepadStringForAxis(SDL_GamepadAxis axis)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadStringForAxis(@NativeType("SDL_GamepadAxis") int axis) {
        var __result = $.GetGamepadStringForAxis(axis);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GamepadHasAxis ] ---

    /** {@code bool SDL_GamepadHasAxis(SDL_Gamepad * gamepad, SDL_GamepadAxis axis)} */
    public static @NativeType("bool") boolean SDL_GamepadHasAxis(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadAxis") int axis) {
        return $.GamepadHasAxis(gamepad, axis);
    }

    // --- [ SDL_GetGamepadAxis ] ---

    /** {@code Sint16 SDL_GetGamepadAxis(SDL_Gamepad * gamepad, SDL_GamepadAxis axis)} */
    public static @NativeType("Sint16") short SDL_GetGamepadAxis(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadAxis") int axis) {
        return $.GetGamepadAxis(gamepad, axis);
    }

    // --- [ SDL_GetGamepadButtonFromString ] ---

    /** {@code SDL_GamepadButton SDL_GetGamepadButtonFromString(char const * str)} */
    public static @NativeType("SDL_GamepadButton") int SDL_GetGamepadButtonFromString(@NativeType("char const *") ByteBuffer str) {
        if (CHECKS) {
            checkNT1(str);
        }
        return $.GetGamepadButtonFromString(memAddress(str));
    }

    /** {@code SDL_GamepadButton SDL_GetGamepadButtonFromString(char const * str)} */
    public static @NativeType("SDL_GamepadButton") int SDL_GetGamepadButtonFromString(@NativeType("char const *") CharSequence str) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(str, true);
            var strEncoded = stack.getPointerAddress();
            return $.GetGamepadButtonFromString(strEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetGamepadStringForButton ] ---

    /** {@code char const * SDL_GetGamepadStringForButton(SDL_GamepadButton button)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadStringForButton(@NativeType("SDL_GamepadButton") int button) {
        var __result = $.GetGamepadStringForButton(button);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GamepadHasButton ] ---

    /** {@code bool SDL_GamepadHasButton(SDL_Gamepad * gamepad, SDL_GamepadButton button)} */
    public static @NativeType("bool") boolean SDL_GamepadHasButton(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadButton") int button) {
        return $.GamepadHasButton(gamepad, button);
    }

    // --- [ SDL_GetGamepadButton ] ---

    /** {@code bool SDL_GetGamepadButton(SDL_Gamepad * gamepad, SDL_GamepadButton button)} */
    public static @NativeType("bool") boolean SDL_GetGamepadButton(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadButton") int button) {
        return $.GetGamepadButton(gamepad, button);
    }

    // --- [ SDL_GetGamepadButtonLabelForType ] ---

    /** {@code SDL_GamepadButtonLabel SDL_GetGamepadButtonLabelForType(SDL_GamepadType type, SDL_GamepadButton button)} */
    public static @NativeType("SDL_GamepadButtonLabel") int SDL_GetGamepadButtonLabelForType(@NativeType("SDL_GamepadType") int type, @NativeType("SDL_GamepadButton") int button) {
        return $.GetGamepadButtonLabelForType(type, button);
    }

    // --- [ SDL_GetGamepadButtonLabel ] ---

    /** {@code SDL_GamepadButtonLabel SDL_GetGamepadButtonLabel(SDL_Gamepad * gamepad, SDL_GamepadButton button)} */
    public static @NativeType("SDL_GamepadButtonLabel") int SDL_GetGamepadButtonLabel(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadButton") int button) {
        return $.GetGamepadButtonLabel(gamepad, button);
    }

    // --- [ SDL_GetNumGamepadTouchpads ] ---

    /** {@code int SDL_GetNumGamepadTouchpads(SDL_Gamepad * gamepad)} */
    public static int SDL_GetNumGamepadTouchpads(@NativeType("SDL_Gamepad *") long gamepad) {
        return $.GetNumGamepadTouchpads(gamepad);
    }

    // --- [ SDL_GetNumGamepadTouchpadFingers ] ---

    /** {@code int SDL_GetNumGamepadTouchpadFingers(SDL_Gamepad * gamepad, int touchpad)} */
    public static int SDL_GetNumGamepadTouchpadFingers(@NativeType("SDL_Gamepad *") long gamepad, int touchpad) {
        return $.GetNumGamepadTouchpadFingers(gamepad, touchpad);
    }

    // --- [ SDL_GetGamepadTouchpadFinger ] ---

    /** {@code bool SDL_GetGamepadTouchpadFinger(SDL_Gamepad * gamepad, int touchpad, int finger, bool * down, float * x, float * y, float * pressure)} */
    public static @NativeType("bool") boolean SDL_GetGamepadTouchpadFinger(@NativeType("SDL_Gamepad *") long gamepad, int touchpad, int finger, @Nullable @NativeType("bool *") ByteBuffer down, @Nullable @NativeType("float *") FloatBuffer x, @Nullable @NativeType("float *") FloatBuffer y, @Nullable @NativeType("float *") FloatBuffer pressure) {
        if (CHECKS) {
            checkSafe(down, 1);
            checkSafe(x, 1);
            checkSafe(y, 1);
            checkSafe(pressure, 1);
        }
        return $.GetGamepadTouchpadFinger(gamepad, touchpad, finger, memAddressSafe(down), memAddressSafe(x), memAddressSafe(y), memAddressSafe(pressure));
    }

    // --- [ SDL_GamepadHasSensor ] ---

    /** {@code bool SDL_GamepadHasSensor(SDL_Gamepad * gamepad, SDL_SensorType type)} */
    public static @NativeType("bool") boolean SDL_GamepadHasSensor(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_SensorType") int type) {
        return $.GamepadHasSensor(gamepad, type);
    }

    // --- [ SDL_SetGamepadSensorEnabled ] ---

    /** {@code bool SDL_SetGamepadSensorEnabled(SDL_Gamepad * gamepad, SDL_SensorType type, bool enabled)} */
    public static @NativeType("bool") boolean SDL_SetGamepadSensorEnabled(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_SensorType") int type, @NativeType("bool") boolean enabled) {
        return $.SetGamepadSensorEnabled(gamepad, type, enabled);
    }

    // --- [ SDL_GamepadSensorEnabled ] ---

    /** {@code bool SDL_GamepadSensorEnabled(SDL_Gamepad * gamepad, SDL_SensorType type)} */
    public static @NativeType("bool") boolean SDL_GamepadSensorEnabled(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_SensorType") int type) {
        return $.GamepadSensorEnabled(gamepad, type);
    }

    // --- [ SDL_GetGamepadSensorDataRate ] ---

    /** {@code float SDL_GetGamepadSensorDataRate(SDL_Gamepad * gamepad, SDL_SensorType type)} */
    public static float SDL_GetGamepadSensorDataRate(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_SensorType") int type) {
        return $.GetGamepadSensorDataRate(gamepad, type);
    }

    // --- [ SDL_GetGamepadSensorData ] ---

    /** {@code bool SDL_GetGamepadSensorData(SDL_Gamepad * gamepad, SDL_SensorType type, float * data, int num_values)} */
    public static @NativeType("bool") boolean SDL_GetGamepadSensorData(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_SensorType") int type, @NativeType("float *") FloatBuffer data) {
        return $.GetGamepadSensorData(gamepad, type, memAddress(data), data.remaining());
    }

    // --- [ SDL_RumbleGamepad ] ---

    /** {@code bool SDL_RumbleGamepad(SDL_Gamepad * gamepad, Uint16 low_frequency_rumble, Uint16 high_frequency_rumble, Uint32 duration_ms)} */
    public static @NativeType("bool") boolean SDL_RumbleGamepad(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("Uint16") short low_frequency_rumble, @NativeType("Uint16") short high_frequency_rumble, @NativeType("Uint32") int duration_ms) {
        return $.RumbleGamepad(gamepad, low_frequency_rumble, high_frequency_rumble, duration_ms);
    }

    // --- [ SDL_RumbleGamepadTriggers ] ---

    /** {@code bool SDL_RumbleGamepadTriggers(SDL_Gamepad * gamepad, Uint16 left_rumble, Uint16 right_rumble, Uint32 duration_ms)} */
    public static @NativeType("bool") boolean SDL_RumbleGamepadTriggers(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("Uint16") short left_rumble, @NativeType("Uint16") short right_rumble, @NativeType("Uint32") int duration_ms) {
        return $.RumbleGamepadTriggers(gamepad, left_rumble, right_rumble, duration_ms);
    }

    // --- [ SDL_SetGamepadLED ] ---

    /** {@code bool SDL_SetGamepadLED(SDL_Gamepad * gamepad, Uint8 red, Uint8 green, Uint8 blue)} */
    public static @NativeType("bool") boolean SDL_SetGamepadLED(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("Uint8") byte red, @NativeType("Uint8") byte green, @NativeType("Uint8") byte blue) {
        return $.SetGamepadLED(gamepad, red, green, blue);
    }

    // --- [ SDL_SendGamepadEffect ] ---

    /** {@code bool SDL_SendGamepadEffect(SDL_Gamepad * gamepad, void const * data, int size)} */
    public static @NativeType("bool") boolean SDL_SendGamepadEffect(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("void const *") ByteBuffer data) {
        return $.SendGamepadEffect(gamepad, memAddress(data), data.remaining());
    }

    // --- [ SDL_CloseGamepad ] ---

    /** {@code void SDL_CloseGamepad(SDL_Gamepad * gamepad)} */
    public static void SDL_CloseGamepad(@NativeType("SDL_Gamepad *") long gamepad) {
        $.CloseGamepad(gamepad);
    }

    // --- [ SDL_GetGamepadAppleSFSymbolsNameForButton ] ---

    /** {@code char const * SDL_GetGamepadAppleSFSymbolsNameForButton(SDL_Gamepad * gamepad, SDL_GamepadButton button)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadAppleSFSymbolsNameForButton(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadButton") int button) {
        var __result = $.GetGamepadAppleSFSymbolsNameForButton(gamepad, button);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetGamepadAppleSFSymbolsNameForAxis ] ---

    /** {@code char const * SDL_GetGamepadAppleSFSymbolsNameForAxis(SDL_Gamepad * gamepad, SDL_GamepadAxis axis)} */
    public static @Nullable @NativeType("char const *") String SDL_GetGamepadAppleSFSymbolsNameForAxis(@NativeType("SDL_Gamepad *") long gamepad, @NativeType("SDL_GamepadAxis") int axis) {
        var __result = $.GetGamepadAppleSFSymbolsNameForAxis(gamepad, axis);
        return memUTF8Safe(__result);
    }

}