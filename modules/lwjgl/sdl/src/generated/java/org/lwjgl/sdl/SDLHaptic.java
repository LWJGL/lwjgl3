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

import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLHaptic {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetHaptics(@FFMPointer long count);
        @FFMPointer long GetHapticNameForID(@FFMUnsigned int instance_id);
        @FFMPointer long OpenHaptic(@FFMUnsigned int instance_id);
        @FFMPointer long GetHapticFromID(@FFMUnsigned int instance_id);
        int GetHapticID(@FFMPointer long haptic);
        @FFMPointer long GetHapticName(@FFMPointer long haptic);
        boolean IsMouseHaptic();
        @FFMPointer long OpenHapticFromMouse();
        boolean IsJoystickHaptic(@FFMPointer long joystick);
        @FFMPointer long OpenHapticFromJoystick(@FFMPointer long joystick);
        void CloseHaptic(@FFMPointer long haptic);
        int GetMaxHapticEffects(@FFMPointer long haptic);
        int GetMaxHapticEffectsPlaying(@FFMPointer long haptic);
        int GetHapticFeatures(@FFMPointer long haptic);
        int GetNumHapticAxes(@FFMPointer long haptic);
        boolean HapticEffectSupported(@FFMPointer long haptic, @FFMPointer long effect);
        int CreateHapticEffect(@FFMPointer long haptic, @FFMPointer long effect);
        boolean UpdateHapticEffect(@FFMPointer long haptic, int effect, @FFMPointer long data);
        boolean RunHapticEffect(@FFMPointer long haptic, int effect, @FFMUnsigned int iterations);
        boolean StopHapticEffect(@FFMPointer long haptic, int effect);
        void DestroyHapticEffect(@FFMPointer long haptic, int effect);
        boolean GetHapticEffectStatus(@FFMPointer long haptic, int effect);
        boolean SetHapticGain(@FFMPointer long haptic, int gain);
        boolean SetHapticAutocenter(@FFMPointer long haptic, int autocenter);
        boolean PauseHaptic(@FFMPointer long haptic);
        boolean ResumeHaptic(@FFMPointer long haptic);
        boolean StopHapticEffects(@FFMPointer long haptic);
        boolean HapticRumbleSupported(@FFMPointer long haptic);
        boolean InitHapticRumble(@FFMPointer long haptic);
        boolean PlayHapticRumble(@FFMPointer long haptic, float strength, @FFMUnsigned int length);
        boolean StopHapticRumble(@FFMPointer long haptic);
    }

    public static final int SDL_HAPTIC_INFINITY = 0xffffffff;

    public static final int
        SDL_HAPTIC_CONSTANT     = (1<<0),
        SDL_HAPTIC_SINE         = (1<<1),
        SDL_HAPTIC_SQUARE       = (1<<2),
        SDL_HAPTIC_TRIANGLE     = (1<<3),
        SDL_HAPTIC_SAWTOOTHUP   = (1<<4),
        SDL_HAPTIC_SAWTOOTHDOWN = (1<<5),
        SDL_HAPTIC_RAMP         = (1<<6),
        SDL_HAPTIC_SPRING       = (1<<7),
        SDL_HAPTIC_DAMPER       = (1<<8),
        SDL_HAPTIC_INERTIA      = (1<<9),
        SDL_HAPTIC_FRICTION     = (1<<10),
        SDL_HAPTIC_LEFTRIGHT    = (1<<11),
        SDL_HAPTIC_RESERVED1    = (1<<12),
        SDL_HAPTIC_RESERVED2    = (1<<13),
        SDL_HAPTIC_RESERVED3    = (1<<14),
        SDL_HAPTIC_CUSTOM       = (1<<15),
        SDL_HAPTIC_GAIN         = (1<<16),
        SDL_HAPTIC_AUTOCENTER   = (1<<17),
        SDL_HAPTIC_STATUS       = (1<<18),
        SDL_HAPTIC_PAUSE        = (1<<19);

    public static final int
        SDL_HAPTIC_POLAR         = 0,
        SDL_HAPTIC_CARTESIAN     = 1,
        SDL_HAPTIC_SPHERICAL     = 2,
        SDL_HAPTIC_STEERING_AXIS = 3;

    protected SDLHaptic() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetHaptics ] ---

    /** {@code SDL_HapticID * SDL_GetHaptics(int * count)} */
    public static @Nullable @NativeType("SDL_HapticID *") IntBuffer SDL_GetHaptics() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetHaptics(memAddress(count));
            return memIntBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetHapticNameForID ] ---

    /** {@code char const * SDL_GetHapticNameForID(SDL_HapticID instance_id)} */
    public static @Nullable @NativeType("char const *") String SDL_GetHapticNameForID(@NativeType("SDL_HapticID") int instance_id) {
        var __result = $.GetHapticNameForID(instance_id);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_OpenHaptic ] ---

    /** {@code SDL_Haptic * SDL_OpenHaptic(SDL_HapticID instance_id)} */
    public static @NativeType("SDL_Haptic *") long SDL_OpenHaptic(@NativeType("SDL_HapticID") int instance_id) {
        return $.OpenHaptic(instance_id);
    }

    // --- [ SDL_GetHapticFromID ] ---

    /** {@code SDL_Haptic * SDL_GetHapticFromID(SDL_HapticID instance_id)} */
    public static @NativeType("SDL_Haptic *") long SDL_GetHapticFromID(@NativeType("SDL_HapticID") int instance_id) {
        return $.GetHapticFromID(instance_id);
    }

    // --- [ SDL_GetHapticID ] ---

    /** {@code SDL_HapticID SDL_GetHapticID(SDL_Haptic * haptic)} */
    public static @NativeType("SDL_HapticID") int SDL_GetHapticID(@NativeType("SDL_Haptic *") long haptic) {
        return $.GetHapticID(haptic);
    }

    // --- [ SDL_GetHapticName ] ---

    /** {@code char const * SDL_GetHapticName(SDL_Haptic * haptic)} */
    public static @Nullable @NativeType("char const *") String SDL_GetHapticName(@NativeType("SDL_Haptic *") long haptic) {
        var __result = $.GetHapticName(haptic);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_IsMouseHaptic ] ---

    /** {@code bool SDL_IsMouseHaptic(void)} */
    public static @NativeType("bool") boolean SDL_IsMouseHaptic() {
        return $.IsMouseHaptic();
    }

    // --- [ SDL_OpenHapticFromMouse ] ---

    /** {@code SDL_Haptic * SDL_OpenHapticFromMouse(void)} */
    public static @NativeType("SDL_Haptic *") long SDL_OpenHapticFromMouse() {
        return $.OpenHapticFromMouse();
    }

    // --- [ SDL_IsJoystickHaptic ] ---

    /** {@code bool SDL_IsJoystickHaptic(SDL_Joystick * joystick)} */
    public static @NativeType("bool") boolean SDL_IsJoystickHaptic(@NativeType("SDL_Joystick *") long joystick) {
        return $.IsJoystickHaptic(joystick);
    }

    // --- [ SDL_OpenHapticFromJoystick ] ---

    /** {@code SDL_Haptic * SDL_OpenHapticFromJoystick(SDL_Joystick * joystick)} */
    public static @NativeType("SDL_Haptic *") long SDL_OpenHapticFromJoystick(@NativeType("SDL_Joystick *") long joystick) {
        return $.OpenHapticFromJoystick(joystick);
    }

    // --- [ SDL_CloseHaptic ] ---

    /** {@code void SDL_CloseHaptic(SDL_Haptic * haptic)} */
    public static void SDL_CloseHaptic(@NativeType("SDL_Haptic *") long haptic) {
        $.CloseHaptic(haptic);
    }

    // --- [ SDL_GetMaxHapticEffects ] ---

    /** {@code int SDL_GetMaxHapticEffects(SDL_Haptic * haptic)} */
    public static int SDL_GetMaxHapticEffects(@NativeType("SDL_Haptic *") long haptic) {
        return $.GetMaxHapticEffects(haptic);
    }

    // --- [ SDL_GetMaxHapticEffectsPlaying ] ---

    /** {@code int SDL_GetMaxHapticEffectsPlaying(SDL_Haptic * haptic)} */
    public static int SDL_GetMaxHapticEffectsPlaying(@NativeType("SDL_Haptic *") long haptic) {
        return $.GetMaxHapticEffectsPlaying(haptic);
    }

    // --- [ SDL_GetHapticFeatures ] ---

    /** {@code Uint32 SDL_GetHapticFeatures(SDL_Haptic * haptic)} */
    public static @NativeType("Uint32") int SDL_GetHapticFeatures(@NativeType("SDL_Haptic *") long haptic) {
        return $.GetHapticFeatures(haptic);
    }

    // --- [ SDL_GetNumHapticAxes ] ---

    /** {@code int SDL_GetNumHapticAxes(SDL_Haptic * haptic)} */
    public static int SDL_GetNumHapticAxes(@NativeType("SDL_Haptic *") long haptic) {
        return $.GetNumHapticAxes(haptic);
    }

    // --- [ SDL_HapticEffectSupported ] ---

    /** {@code bool SDL_HapticEffectSupported(SDL_Haptic * haptic, SDL_HapticEffect const * effect)} */
    public static @NativeType("bool") boolean SDL_HapticEffectSupported(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffect const *") SDL_HapticEffect effect) {
        return $.HapticEffectSupported(haptic, effect.address());
    }

    // --- [ SDL_CreateHapticEffect ] ---

    /** {@code SDL_HapticEffectID SDL_CreateHapticEffect(SDL_Haptic * haptic, SDL_HapticEffect const * effect)} */
    public static @NativeType("SDL_HapticEffectID") int SDL_CreateHapticEffect(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffect const *") SDL_HapticEffect effect) {
        return $.CreateHapticEffect(haptic, effect.address());
    }

    // --- [ SDL_UpdateHapticEffect ] ---

    /** {@code bool SDL_UpdateHapticEffect(SDL_Haptic * haptic, SDL_HapticEffectID effect, SDL_HapticEffect const * data)} */
    public static @NativeType("bool") boolean SDL_UpdateHapticEffect(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffectID") int effect, @NativeType("SDL_HapticEffect const *") SDL_HapticEffect data) {
        return $.UpdateHapticEffect(haptic, effect, data.address());
    }

    // --- [ SDL_RunHapticEffect ] ---

    /** {@code bool SDL_RunHapticEffect(SDL_Haptic * haptic, SDL_HapticEffectID effect, Uint32 iterations)} */
    public static @NativeType("bool") boolean SDL_RunHapticEffect(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffectID") int effect, @NativeType("Uint32") int iterations) {
        return $.RunHapticEffect(haptic, effect, iterations);
    }

    // --- [ SDL_StopHapticEffect ] ---

    /** {@code bool SDL_StopHapticEffect(SDL_Haptic * haptic, SDL_HapticEffectID effect)} */
    public static @NativeType("bool") boolean SDL_StopHapticEffect(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffectID") int effect) {
        return $.StopHapticEffect(haptic, effect);
    }

    // --- [ SDL_DestroyHapticEffect ] ---

    /** {@code void SDL_DestroyHapticEffect(SDL_Haptic * haptic, SDL_HapticEffectID effect)} */
    public static void SDL_DestroyHapticEffect(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffectID") int effect) {
        $.DestroyHapticEffect(haptic, effect);
    }

    // --- [ SDL_GetHapticEffectStatus ] ---

    /** {@code bool SDL_GetHapticEffectStatus(SDL_Haptic * haptic, SDL_HapticEffectID effect)} */
    public static @NativeType("bool") boolean SDL_GetHapticEffectStatus(@NativeType("SDL_Haptic *") long haptic, @NativeType("SDL_HapticEffectID") int effect) {
        return $.GetHapticEffectStatus(haptic, effect);
    }

    // --- [ SDL_SetHapticGain ] ---

    /** {@code bool SDL_SetHapticGain(SDL_Haptic * haptic, int gain)} */
    public static @NativeType("bool") boolean SDL_SetHapticGain(@NativeType("SDL_Haptic *") long haptic, int gain) {
        return $.SetHapticGain(haptic, gain);
    }

    // --- [ SDL_SetHapticAutocenter ] ---

    /** {@code bool SDL_SetHapticAutocenter(SDL_Haptic * haptic, int autocenter)} */
    public static @NativeType("bool") boolean SDL_SetHapticAutocenter(@NativeType("SDL_Haptic *") long haptic, int autocenter) {
        return $.SetHapticAutocenter(haptic, autocenter);
    }

    // --- [ SDL_PauseHaptic ] ---

    /** {@code bool SDL_PauseHaptic(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_PauseHaptic(@NativeType("SDL_Haptic *") long haptic) {
        return $.PauseHaptic(haptic);
    }

    // --- [ SDL_ResumeHaptic ] ---

    /** {@code bool SDL_ResumeHaptic(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_ResumeHaptic(@NativeType("SDL_Haptic *") long haptic) {
        return $.ResumeHaptic(haptic);
    }

    // --- [ SDL_StopHapticEffects ] ---

    /** {@code bool SDL_StopHapticEffects(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_StopHapticEffects(@NativeType("SDL_Haptic *") long haptic) {
        return $.StopHapticEffects(haptic);
    }

    // --- [ SDL_HapticRumbleSupported ] ---

    /** {@code bool SDL_HapticRumbleSupported(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_HapticRumbleSupported(@NativeType("SDL_Haptic *") long haptic) {
        return $.HapticRumbleSupported(haptic);
    }

    // --- [ SDL_InitHapticRumble ] ---

    /** {@code bool SDL_InitHapticRumble(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_InitHapticRumble(@NativeType("SDL_Haptic *") long haptic) {
        return $.InitHapticRumble(haptic);
    }

    // --- [ SDL_PlayHapticRumble ] ---

    /** {@code bool SDL_PlayHapticRumble(SDL_Haptic * haptic, float strength, Uint32 length)} */
    public static @NativeType("bool") boolean SDL_PlayHapticRumble(@NativeType("SDL_Haptic *") long haptic, float strength, @NativeType("Uint32") int length) {
        return $.PlayHapticRumble(haptic, strength, length);
    }

    // --- [ SDL_StopHapticRumble ] ---

    /** {@code bool SDL_StopHapticRumble(SDL_Haptic * haptic)} */
    public static @NativeType("bool") boolean SDL_StopHapticRumble(@NativeType("SDL_Haptic *") long haptic) {
        return $.StopHapticRumble(haptic);
    }

}