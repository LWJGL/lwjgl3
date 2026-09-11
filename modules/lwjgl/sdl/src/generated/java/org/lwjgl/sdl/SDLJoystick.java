/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLJoystick {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void LockJoysticks();
        void UnlockJoysticks();
        boolean HasJoystick();
        @FFMPointer long GetJoysticks(@FFMPointer long count);
        @FFMPointer long GetJoystickNameForID(@FFMUnsigned int instance_id);
        @FFMPointer long GetJoystickPathForID(@FFMUnsigned int instance_id);
        int GetJoystickPlayerIndexForID(@FFMUnsigned int instance_id);
        @FFMByValue SDL_GUID.FFM GetJoystickGUIDForID(SegmentAllocator __allocator, @FFMUnsigned int instance_id);
        short GetJoystickVendorForID(@FFMUnsigned int instance_id);
        short GetJoystickProductForID(@FFMUnsigned int instance_id);
        short GetJoystickProductVersionForID(@FFMUnsigned int instance_id);
        int GetJoystickTypeForID(@FFMUnsigned int instance_id);
        @FFMPointer long OpenJoystick(@FFMUnsigned int instance_id);
        @FFMPointer long GetJoystickFromID(@FFMUnsigned int instance_id);
        @FFMPointer long GetJoystickFromPlayerIndex(int player_index);
        int AttachVirtualJoystick(@FFMPointer long desc);
        boolean DetachVirtualJoystick(@FFMUnsigned int instance_id);
        boolean IsJoystickVirtual(@FFMUnsigned int instance_id);
        boolean SetJoystickVirtualAxis(@FFMPointer long joystick, int axis, short value);
        boolean SetJoystickVirtualBall(@FFMPointer long joystick, int ball, short xrel, short yrel);
        boolean SetJoystickVirtualButton(@FFMPointer long joystick, int button, boolean down);
        boolean SetJoystickVirtualHat(@FFMPointer long joystick, int hat, @FFMUnsigned byte value);
        boolean SetJoystickVirtualTouchpad(@FFMPointer long joystick, int touchpad, int finger, boolean down, float x, float y, float pressure);
        boolean SendJoystickVirtualSensorData(@FFMPointer long joystick, int type, long sensor_timestamp, @FFMPointer long data, int num_values);
        int GetJoystickProperties(@FFMPointer long joystick);
        @FFMPointer long GetJoystickName(@FFMPointer long joystick);
        @FFMPointer long GetJoystickPath(@FFMPointer long joystick);
        int GetJoystickPlayerIndex(@FFMPointer long joystick);
        boolean SetJoystickPlayerIndex(@FFMPointer long joystick, int player_index);
        @FFMByValue SDL_GUID.FFM GetJoystickGUID(SegmentAllocator __allocator, @FFMPointer long joystick);
        short GetJoystickVendor(@FFMPointer long joystick);
        short GetJoystickProduct(@FFMPointer long joystick);
        short GetJoystickProductVersion(@FFMPointer long joystick);
        short GetJoystickFirmwareVersion(@FFMPointer long joystick);
        @FFMPointer long GetJoystickSerial(@FFMPointer long joystick);
        int GetJoystickType(@FFMPointer long joystick);
        void GetJoystickGUIDInfo(@FFMByValue SDL_GUID.FFM guid, @FFMNullable @FFMPointer long vendor, @FFMNullable @FFMPointer long product, @FFMNullable @FFMPointer long version, @FFMNullable @FFMPointer long crc16);
        boolean JoystickConnected(@FFMPointer long joystick);
        int GetJoystickID(@FFMPointer long joystick);
        int GetNumJoystickAxes(@FFMPointer long joystick);
        int GetNumJoystickBalls(@FFMPointer long joystick);
        int GetNumJoystickHats(@FFMPointer long joystick);
        int GetNumJoystickButtons(@FFMPointer long joystick);
        void SetJoystickEventsEnabled(boolean enabled);
        boolean JoystickEventsEnabled();
        void UpdateJoysticks();
        short GetJoystickAxis(@FFMPointer long joystick, int axis);
        boolean GetJoystickAxisInitialState(@FFMPointer long joystick, int axis, @FFMNullable @FFMPointer long state);
        boolean GetJoystickBall(@FFMPointer long joystick, int ball, @FFMNullable @FFMPointer long dx, @FFMNullable @FFMPointer long dy);
        byte GetJoystickHat(@FFMPointer long joystick, int hat);
        boolean GetJoystickButton(@FFMPointer long joystick, int button);
        boolean RumbleJoystick(@FFMPointer long joystick, @FFMUnsigned short low_frequency_rumble, @FFMUnsigned short high_frequency_rumble, @FFMUnsigned int duration_ms);
        boolean RumbleJoystickTriggers(@FFMPointer long joystick, @FFMUnsigned short left_rumble, @FFMUnsigned short right_rumble, @FFMUnsigned int duration_ms);
        boolean SetJoystickLED(@FFMPointer long joystick, @FFMUnsigned byte red, @FFMUnsigned byte green, @FFMUnsigned byte blue);
        boolean SendJoystickEffect(@FFMPointer long joystick, @FFMPointer long data, int size);
        void CloseJoystick(@FFMPointer long joystick);
        int GetJoystickConnectionState(@FFMPointer long joystick);
        int GetJoystickPowerInfo(@FFMPointer long joystick, @FFMNullable @FFMPointer long percent);
    }

    public static final int
        SDL_JOYSTICK_TYPE_UNKNOWN      = 0,
        SDL_JOYSTICK_TYPE_GAMEPAD      = 1,
        SDL_JOYSTICK_TYPE_WHEEL        = 2,
        SDL_JOYSTICK_TYPE_ARCADE_STICK = 3,
        SDL_JOYSTICK_TYPE_FLIGHT_STICK = 4,
        SDL_JOYSTICK_TYPE_DANCE_PAD    = 5,
        SDL_JOYSTICK_TYPE_GUITAR       = 6,
        SDL_JOYSTICK_TYPE_DRUM_KIT     = 7,
        SDL_JOYSTICK_TYPE_ARCADE_PAD   = 8,
        SDL_JOYSTICK_TYPE_THROTTLE     = 9,
        SDL_JOYSTICK_TYPE_COUNT        = 10;

    public static final int
        SDL_JOYSTICK_CONNECTION_INVALID  = -1,
        SDL_JOYSTICK_CONNECTION_UNKNOWN  = 0,
        SDL_JOYSTICK_CONNECTION_WIRED    = 1,
        SDL_JOYSTICK_CONNECTION_WIRELESS = 2;

    public static final int
        SDL_JOYSTICK_AXIS_MAX = 32767,
        SDL_JOYSTICK_AXIS_MIN = -32768;

    public static final String
        SDL_PROP_JOYSTICK_CAP_MONO_LED_BOOLEAN       = "SDL.joystick.cap.mono_led",
        SDL_PROP_JOYSTICK_CAP_RGB_LED_BOOLEAN        = "SDL.joystick.cap.rgb_led",
        SDL_PROP_JOYSTICK_CAP_PLAYER_LED_BOOLEAN     = "SDL.joystick.cap.player_led",
        SDL_PROP_JOYSTICK_CAP_RUMBLE_BOOLEAN         = "SDL.joystick.cap.rumble",
        SDL_PROP_JOYSTICK_CAP_TRIGGER_RUMBLE_BOOLEAN = "SDL.joystick.cap.trigger_rumble";

    public static final int
        SDL_HAT_CENTERED  = 0x00,
        SDL_HAT_UP        = 0x01,
        SDL_HAT_RIGHT     = 0x02,
        SDL_HAT_DOWN      = 0x04,
        SDL_HAT_LEFT      = 0x08,
        SDL_HAT_RIGHTUP   = (SDL_HAT_RIGHT|SDL_HAT_UP),
        SDL_HAT_RIGHTDOWN = (SDL_HAT_RIGHT|SDL_HAT_DOWN),
        SDL_HAT_LEFTUP    = (SDL_HAT_LEFT|SDL_HAT_UP),
        SDL_HAT_LEFTDOWN  = (SDL_HAT_LEFT|SDL_HAT_DOWN);

    protected SDLJoystick() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LockJoysticks ] ---

    /** {@code void SDL_LockJoysticks(void)} */
    public static void SDL_LockJoysticks() {
        $.LockJoysticks();
    }

    // --- [ SDL_UnlockJoysticks ] ---

    /** {@code void SDL_UnlockJoysticks(void)} */
    public static void SDL_UnlockJoysticks() {
        $.UnlockJoysticks();
    }

    // --- [ SDL_HasJoystick ] ---

    /** {@code bool SDL_HasJoystick(void)} */
    public static @NativeType("bool") boolean SDL_HasJoystick() {
        return $.HasJoystick();
    }

    // --- [ SDL_GetJoysticks ] ---

    /** {@code SDL_JoystickID * SDL_GetJoysticks(int * count)} */
    public static @Nullable @NativeType("SDL_JoystickID *") IntBuffer SDL_GetJoysticks() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetJoysticks(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetJoystickNameForID ] ---

    /** {@code char const * SDL_GetJoystickNameForID(SDL_JoystickID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetJoystickNameForID(@NativeType("SDL_JoystickID") int instance_id) {
        var __result = $.GetJoystickNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetJoystickPathForID ] ---

    /** {@code char const * SDL_GetJoystickPathForID(SDL_JoystickID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetJoystickPathForID(@NativeType("SDL_JoystickID") int instance_id) {
        var __result = $.GetJoystickPathForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetJoystickPlayerIndexForID ] ---

    /** {@code int SDL_GetJoystickPlayerIndexForID(SDL_JoystickID instance_id)} */
    public static int SDL_GetJoystickPlayerIndexForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickPlayerIndexForID(instance_id);
    }

    // --- [ SDL_GetJoystickGUIDForID ] ---

    /** {@code SDL_GUID SDL_GetJoystickGUIDForID(SDL_JoystickID instance_id)} */
    public static void nSDL_GetJoystickGUIDForID(int instance_id, long __result) {
        $.GetJoystickGUIDForID((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), instance_id);
    }

    /** {@code SDL_GUID SDL_GetJoystickGUIDForID(SDL_JoystickID instance_id)} */
    public static SDL_GUID SDL_GetJoystickGUIDForID(@NativeType("SDL_JoystickID") int instance_id, SDL_GUID __result) {
        nSDL_GetJoystickGUIDForID(instance_id, __result.address());
        return __result;
    }

    // --- [ SDL_GetJoystickVendorForID ] ---

    /** {@code Uint16 SDL_GetJoystickVendorForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetJoystickVendorForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickVendorForID(instance_id);
    }

    // --- [ SDL_GetJoystickProductForID ] ---

    /** {@code Uint16 SDL_GetJoystickProductForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetJoystickProductForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickProductForID(instance_id);
    }

    // --- [ SDL_GetJoystickProductVersionForID ] ---

    /** {@code Uint16 SDL_GetJoystickProductVersionForID(SDL_JoystickID instance_id)} */
    public static @NativeType("Uint16") short SDL_GetJoystickProductVersionForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickProductVersionForID(instance_id);
    }

    // --- [ SDL_GetJoystickTypeForID ] ---

    /** {@code SDL_JoystickType SDL_GetJoystickTypeForID(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_JoystickType") int SDL_GetJoystickTypeForID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickTypeForID(instance_id);
    }

    // --- [ SDL_OpenJoystick ] ---

    /** {@code SDL_Joystick * SDL_OpenJoystick(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_Joystick *") long SDL_OpenJoystick(@NativeType("SDL_JoystickID") int instance_id) {
        return $.OpenJoystick(instance_id);
    }

    // --- [ SDL_GetJoystickFromID ] ---

    /** {@code SDL_Joystick * SDL_GetJoystickFromID(SDL_JoystickID instance_id)} */
    public static @NativeType("SDL_Joystick *") long SDL_GetJoystickFromID(@NativeType("SDL_JoystickID") int instance_id) {
        return $.GetJoystickFromID(instance_id);
    }

    // --- [ SDL_GetJoystickFromPlayerIndex ] ---

    /** {@code SDL_Joystick * SDL_GetJoystickFromPlayerIndex(int player_index)} */
    public static @NativeType("SDL_Joystick *") long SDL_GetJoystickFromPlayerIndex(int player_index) {
        return $.GetJoystickFromPlayerIndex(player_index);
    }

    // --- [ SDL_AttachVirtualJoystick ] ---

    /** {@code SDL_JoystickID SDL_AttachVirtualJoystick(SDL_VirtualJoystickDesc const * desc)} */
    public static int nSDL_AttachVirtualJoystick(long desc) {
        if (CHECKS) {
            SDL_VirtualJoystickDesc.validate(desc);
        }
        return $.AttachVirtualJoystick(desc);
    }

    /** {@code SDL_JoystickID SDL_AttachVirtualJoystick(SDL_VirtualJoystickDesc const * desc)} */
    public static @NativeType("SDL_JoystickID") int SDL_AttachVirtualJoystick(@NativeType("SDL_VirtualJoystickDesc const *") SDL_VirtualJoystickDesc desc) {
        return nSDL_AttachVirtualJoystick(desc.address());
    }

    // --- [ SDL_DetachVirtualJoystick ] ---

    /** {@code bool SDL_DetachVirtualJoystick(SDL_JoystickID instance_id)} */
    public static @NativeType("bool") boolean SDL_DetachVirtualJoystick(@NativeType("SDL_JoystickID") int instance_id) {
        return $.DetachVirtualJoystick(instance_id);
    }

    // --- [ SDL_IsJoystickVirtual ] ---

    /** {@code bool SDL_IsJoystickVirtual(SDL_JoystickID instance_id)} */
    public static @NativeType("bool") boolean SDL_IsJoystickVirtual(@NativeType("SDL_JoystickID") int instance_id) {
        return $.IsJoystickVirtual(instance_id);
    }

    // --- [ SDL_SetJoystickVirtualAxis ] ---

    /** {@code bool SDL_SetJoystickVirtualAxis(SDL_Joystick * joystick, int axis, Sint16 value)} */
    public static @NativeType("bool") boolean SDL_SetJoystickVirtualAxis(@NativeType("SDL_Joystick *") long joystick, int axis, @NativeType("Sint16") short value) {
        return $.SetJoystickVirtualAxis(joystick, axis, value);
    }

    // --- [ SDL_SetJoystickVirtualBall ] ---

    /** {@code bool SDL_SetJoystickVirtualBall(SDL_Joystick * joystick, int ball, Sint16 xrel, Sint16 yrel)} */
    public static @NativeType("bool") boolean SDL_SetJoystickVirtualBall(@NativeType("SDL_Joystick *") long joystick, int ball, @NativeType("Sint16") short xrel, @NativeType("Sint16") short yrel) {
        return $.SetJoystickVirtualBall(joystick, ball, xrel, yrel);
    }

    // --- [ SDL_SetJoystickVirtualButton ] ---

    /** {@code bool SDL_SetJoystickVirtualButton(SDL_Joystick * joystick, int button, bool down)} */
    public static @NativeType("bool") boolean SDL_SetJoystickVirtualButton(@NativeType("SDL_Joystick *") long joystick, int button, @NativeType("bool") boolean down) {
        return $.SetJoystickVirtualButton(joystick, button, down);
    }

    // --- [ SDL_SetJoystickVirtualHat ] ---

    /** {@code bool SDL_SetJoystickVirtualHat(SDL_Joystick * joystick, int hat, Uint8 value)} */
    public static @NativeType("bool") boolean SDL_SetJoystickVirtualHat(@NativeType("SDL_Joystick *") long joystick, int hat, @NativeType("Uint8") byte value) {
        return $.SetJoystickVirtualHat(joystick, hat, value);
    }

    // --- [ SDL_SetJoystickVirtualTouchpad ] ---

    /** {@code bool SDL_SetJoystickVirtualTouchpad(SDL_Joystick * joystick, int touchpad, int finger, bool down, float x, float y, float pressure)} */
    public static @NativeType("bool") boolean SDL_SetJoystickVirtualTouchpad(@NativeType("SDL_Joystick *") long joystick, int touchpad, int finger, @NativeType("bool") boolean down, float x, float y, float pressure) {
        return $.SetJoystickVirtualTouchpad(joystick, touchpad, finger, down, x, y, pressure);
    }

    // --- [ SDL_SendJoystickVirtualSensorData ] ---

    /** {@code bool SDL_SendJoystickVirtualSensorData(SDL_Joystick * joystick, SDL_SensorType type, Uint64 sensor_timestamp, float const * data, int num_values)} */
    public static @NativeType("bool") boolean SDL_SendJoystickVirtualSensorData(@NativeType("SDL_Joystick *") long joystick, @NativeType("SDL_SensorType") int type, @NativeType("Uint64") long sensor_timestamp, @NativeType("float const *") FloatBuffer data) {
        return $.SendJoystickVirtualSensorData(joystick, type, sensor_timestamp, memAddress(data), data.remaining());
    }

    // --- [ SDL_GetJoystickProperties ] ---

    /** {@code SDL_PropertiesID SDL_GetJoystickProperties(SDL_Joystick * joystick)} */
    public static @NativeType("SDL_PropertiesID") int SDL_GetJoystickProperties(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickProperties(joystick);
    }

    // --- [ SDL_GetJoystickName ] ---

    /** {@code char const * SDL_GetJoystickName(SDL_Joystick * joystick)} */
    public static @Nullable @NativeType("char const *") String SDL_GetJoystickName(@NativeType("SDL_Joystick *") long joystick) {
        var __result = $.GetJoystickName(joystick);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetJoystickPath ] ---

    /** {@code char const * SDL_GetJoystickPath(SDL_Joystick * joystick)} */
    public static @Nullable @NativeType("char const *") String SDL_GetJoystickPath(@NativeType("SDL_Joystick *") long joystick) {
        var __result = $.GetJoystickPath(joystick);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetJoystickPlayerIndex ] ---

    /** {@code int SDL_GetJoystickPlayerIndex(SDL_Joystick * joystick)} */
    public static int SDL_GetJoystickPlayerIndex(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickPlayerIndex(joystick);
    }

    // --- [ SDL_SetJoystickPlayerIndex ] ---

    /** {@code bool SDL_SetJoystickPlayerIndex(SDL_Joystick * joystick, int player_index)} */
    public static @NativeType("bool") boolean SDL_SetJoystickPlayerIndex(@NativeType("SDL_Joystick *") long joystick, int player_index) {
        return $.SetJoystickPlayerIndex(joystick, player_index);
    }

    // --- [ SDL_GetJoystickGUID ] ---

    /** {@code SDL_GUID SDL_GetJoystickGUID(SDL_Joystick * joystick)} */
    public static void nSDL_GetJoystickGUID(long joystick, long __result) {
        $.GetJoystickGUID((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), joystick);
    }

    /** {@code SDL_GUID SDL_GetJoystickGUID(SDL_Joystick * joystick)} */
    public static SDL_GUID SDL_GetJoystickGUID(@NativeType("SDL_Joystick *") long joystick, SDL_GUID __result) {
        nSDL_GetJoystickGUID(joystick, __result.address());
        return __result;
    }

    // --- [ SDL_GetJoystickVendor ] ---

    /** {@code Uint16 SDL_GetJoystickVendor(SDL_Joystick * joystick)} */
    public static @NativeType("Uint16") short SDL_GetJoystickVendor(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickVendor(joystick);
    }

    // --- [ SDL_GetJoystickProduct ] ---

    /** {@code Uint16 SDL_GetJoystickProduct(SDL_Joystick * joystick)} */
    public static @NativeType("Uint16") short SDL_GetJoystickProduct(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickProduct(joystick);
    }

    // --- [ SDL_GetJoystickProductVersion ] ---

    /** {@code Uint16 SDL_GetJoystickProductVersion(SDL_Joystick * joystick)} */
    public static @NativeType("Uint16") short SDL_GetJoystickProductVersion(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickProductVersion(joystick);
    }

    // --- [ SDL_GetJoystickFirmwareVersion ] ---

    /** {@code Uint16 SDL_GetJoystickFirmwareVersion(SDL_Joystick * joystick)} */
    public static @NativeType("Uint16") short SDL_GetJoystickFirmwareVersion(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickFirmwareVersion(joystick);
    }

    // --- [ SDL_GetJoystickSerial ] ---

    /** {@code char const * SDL_GetJoystickSerial(SDL_Joystick * joystick)} */
    public static @Nullable @NativeType("char const *") String SDL_GetJoystickSerial(@NativeType("SDL_Joystick *") long joystick) {
        var __result = $.GetJoystickSerial(joystick);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetJoystickType ] ---

    /** {@code SDL_JoystickType SDL_GetJoystickType(SDL_Joystick * joystick)} */
    public static @NativeType("SDL_JoystickType") int SDL_GetJoystickType(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickType(joystick);
    }

    // --- [ SDL_GetJoystickGUIDInfo ] ---

    /** {@code void SDL_GetJoystickGUIDInfo(SDL_GUID guid, Uint16 * vendor, Uint16 * product, Uint16 * version, Uint16 * crc16)} */
    public static void nSDL_GetJoystickGUIDInfo(long guid, long vendor, long product, long version, long crc16) {
        $.GetJoystickGUIDInfo(SDL_GUID.$.ofAddress(guid), vendor, product, version, crc16);
    }

    /** {@code void SDL_GetJoystickGUIDInfo(SDL_GUID guid, Uint16 * vendor, Uint16 * product, Uint16 * version, Uint16 * crc16)} */
    public static void SDL_GetJoystickGUIDInfo(SDL_GUID guid, @Nullable @NativeType("Uint16 *") ShortBuffer vendor, @Nullable @NativeType("Uint16 *") ShortBuffer product, @Nullable @NativeType("Uint16 *") ShortBuffer version, @Nullable @NativeType("Uint16 *") ShortBuffer crc16) {
        if (CHECKS) {
            checkSafe(vendor, 1);
            checkSafe(product, 1);
            checkSafe(version, 1);
            checkSafe(crc16, 1);
        }
        nSDL_GetJoystickGUIDInfo(guid.address(), memAddressSafe(vendor), memAddressSafe(product), memAddressSafe(version), memAddressSafe(crc16));
    }

    // --- [ SDL_JoystickConnected ] ---

    /** {@code bool SDL_JoystickConnected(SDL_Joystick * joystick)} */
    public static @NativeType("bool") boolean SDL_JoystickConnected(@NativeType("SDL_Joystick *") long joystick) {
        return $.JoystickConnected(joystick);
    }

    // --- [ SDL_GetJoystickID ] ---

    /** {@code SDL_JoystickID SDL_GetJoystickID(SDL_Joystick * joystick)} */
    public static @NativeType("SDL_JoystickID") int SDL_GetJoystickID(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickID(joystick);
    }

    // --- [ SDL_GetNumJoystickAxes ] ---

    /** {@code int SDL_GetNumJoystickAxes(SDL_Joystick * joystick)} */
    public static int SDL_GetNumJoystickAxes(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetNumJoystickAxes(joystick);
    }

    // --- [ SDL_GetNumJoystickBalls ] ---

    /** {@code int SDL_GetNumJoystickBalls(SDL_Joystick * joystick)} */
    public static int SDL_GetNumJoystickBalls(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetNumJoystickBalls(joystick);
    }

    // --- [ SDL_GetNumJoystickHats ] ---

    /** {@code int SDL_GetNumJoystickHats(SDL_Joystick * joystick)} */
    public static int SDL_GetNumJoystickHats(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetNumJoystickHats(joystick);
    }

    // --- [ SDL_GetNumJoystickButtons ] ---

    /** {@code int SDL_GetNumJoystickButtons(SDL_Joystick * joystick)} */
    public static int SDL_GetNumJoystickButtons(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetNumJoystickButtons(joystick);
    }

    // --- [ SDL_SetJoystickEventsEnabled ] ---

    /** {@code void SDL_SetJoystickEventsEnabled(bool enabled)} */
    public static void SDL_SetJoystickEventsEnabled(@NativeType("bool") boolean enabled) {
        $.SetJoystickEventsEnabled(enabled);
    }

    // --- [ SDL_JoystickEventsEnabled ] ---

    /** {@code bool SDL_JoystickEventsEnabled(void)} */
    public static @NativeType("bool") boolean SDL_JoystickEventsEnabled() {
        return $.JoystickEventsEnabled();
    }

    // --- [ SDL_UpdateJoysticks ] ---

    /** {@code void SDL_UpdateJoysticks(void)} */
    public static void SDL_UpdateJoysticks() {
        $.UpdateJoysticks();
    }

    // --- [ SDL_GetJoystickAxis ] ---

    /** {@code Sint16 SDL_GetJoystickAxis(SDL_Joystick * joystick, int axis)} */
    public static @NativeType("Sint16") short SDL_GetJoystickAxis(@NativeType("SDL_Joystick *") long joystick, int axis) {
        return $.GetJoystickAxis(joystick, axis);
    }

    // --- [ SDL_GetJoystickAxisInitialState ] ---

    /** {@code bool SDL_GetJoystickAxisInitialState(SDL_Joystick * joystick, int axis, Sint16 * state)} */
    public static @NativeType("bool") boolean SDL_GetJoystickAxisInitialState(@NativeType("SDL_Joystick *") long joystick, int axis, @Nullable @NativeType("Sint16 *") ShortBuffer state) {
        if (CHECKS) {
            checkSafe(state, 1);
        }
        return $.GetJoystickAxisInitialState(joystick, axis, memAddressSafe(state));
    }

    // --- [ SDL_GetJoystickBall ] ---

    /** {@code bool SDL_GetJoystickBall(SDL_Joystick * joystick, int ball, int * dx, int * dy)} */
    public static @NativeType("bool") boolean SDL_GetJoystickBall(@NativeType("SDL_Joystick *") long joystick, int ball, @Nullable @NativeType("int *") IntBuffer dx, @Nullable @NativeType("int *") IntBuffer dy) {
        if (CHECKS) {
            checkSafe(dx, 1);
            checkSafe(dy, 1);
        }
        return $.GetJoystickBall(joystick, ball, memAddressSafe(dx), memAddressSafe(dy));
    }

    // --- [ SDL_GetJoystickHat ] ---

    /** {@code Uint8 SDL_GetJoystickHat(SDL_Joystick * joystick, int hat)} */
    public static @NativeType("Uint8") byte SDL_GetJoystickHat(@NativeType("SDL_Joystick *") long joystick, int hat) {
        return $.GetJoystickHat(joystick, hat);
    }

    // --- [ SDL_GetJoystickButton ] ---

    /** {@code bool SDL_GetJoystickButton(SDL_Joystick * joystick, int button)} */
    public static @NativeType("bool") boolean SDL_GetJoystickButton(@NativeType("SDL_Joystick *") long joystick, int button) {
        return $.GetJoystickButton(joystick, button);
    }

    // --- [ SDL_RumbleJoystick ] ---

    /** {@code bool SDL_RumbleJoystick(SDL_Joystick * joystick, Uint16 low_frequency_rumble, Uint16 high_frequency_rumble, Uint32 duration_ms)} */
    public static @NativeType("bool") boolean SDL_RumbleJoystick(@NativeType("SDL_Joystick *") long joystick, @NativeType("Uint16") short low_frequency_rumble, @NativeType("Uint16") short high_frequency_rumble, @NativeType("Uint32") int duration_ms) {
        return $.RumbleJoystick(joystick, low_frequency_rumble, high_frequency_rumble, duration_ms);
    }

    // --- [ SDL_RumbleJoystickTriggers ] ---

    /** {@code bool SDL_RumbleJoystickTriggers(SDL_Joystick * joystick, Uint16 left_rumble, Uint16 right_rumble, Uint32 duration_ms)} */
    public static @NativeType("bool") boolean SDL_RumbleJoystickTriggers(@NativeType("SDL_Joystick *") long joystick, @NativeType("Uint16") short left_rumble, @NativeType("Uint16") short right_rumble, @NativeType("Uint32") int duration_ms) {
        return $.RumbleJoystickTriggers(joystick, left_rumble, right_rumble, duration_ms);
    }

    // --- [ SDL_SetJoystickLED ] ---

    /** {@code bool SDL_SetJoystickLED(SDL_Joystick * joystick, Uint8 red, Uint8 green, Uint8 blue)} */
    public static @NativeType("bool") boolean SDL_SetJoystickLED(@NativeType("SDL_Joystick *") long joystick, @NativeType("Uint8") byte red, @NativeType("Uint8") byte green, @NativeType("Uint8") byte blue) {
        return $.SetJoystickLED(joystick, red, green, blue);
    }

    // --- [ SDL_SendJoystickEffect ] ---

    /** {@code bool SDL_SendJoystickEffect(SDL_Joystick * joystick, void const * data, int size)} */
    public static @NativeType("bool") boolean SDL_SendJoystickEffect(@NativeType("SDL_Joystick *") long joystick, @NativeType("void const *") ByteBuffer data) {
        return $.SendJoystickEffect(joystick, memAddress(data), data.remaining());
    }

    // --- [ SDL_CloseJoystick ] ---

    /** {@code void SDL_CloseJoystick(SDL_Joystick * joystick)} */
    public static void SDL_CloseJoystick(@NativeType("SDL_Joystick *") long joystick) {
        $.CloseJoystick(joystick);
    }

    // --- [ SDL_GetJoystickConnectionState ] ---

    /** {@code SDL_JoystickConnectionState SDL_GetJoystickConnectionState(SDL_Joystick * joystick)} */
    public static @NativeType("SDL_JoystickConnectionState") int SDL_GetJoystickConnectionState(@NativeType("SDL_Joystick *") long joystick) {
        return $.GetJoystickConnectionState(joystick);
    }

    // --- [ SDL_GetJoystickPowerInfo ] ---

    /** {@code SDL_PowerState SDL_GetJoystickPowerInfo(SDL_Joystick * joystick, int * percent)} */
    public static @NativeType("SDL_PowerState") int SDL_GetJoystickPowerInfo(@NativeType("SDL_Joystick *") long joystick, @Nullable @NativeType("int *") IntBuffer percent) {
        if (CHECKS) {
            checkSafe(percent, 1);
        }
        return $.GetJoystickPowerInfo(joystick, memAddressSafe(percent));
    }

    /** {@code void SDL_INIT_INTERFACE(SDL_VirtualJoystickDesc * iface)} */
    public static void SDL_INIT_INTERFACE(SDL_VirtualJoystickDesc iface) {
        iface.clear();
        iface.version(SDL_VirtualJoystickDesc.SIZEOF);
    }

}