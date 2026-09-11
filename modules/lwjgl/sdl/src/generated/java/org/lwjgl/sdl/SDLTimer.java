/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SDLTimer {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        long GetTicks();
        long GetTicksNS();
        long GetPerformanceCounter();
        long GetPerformanceFrequency();
        void Delay(@FFMUnsigned int ms);
        void DelayNS(long ns);
        void DelayPrecise(long ns);
        int AddTimer(@FFMUnsigned int interval, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        int AddTimerNS(long interval, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean RemoveTimer(@FFMUnsigned int id);
    }

    public static final int
        SDL_MS_PER_SECOND = 1000,
        SDL_US_PER_SECOND = 1000000;

    public static final long SDL_NS_PER_SECOND = 1000000000L;

    public static final int
        SDL_NS_PER_MS = 1000000,
        SDL_NS_PER_US = 1000;

    protected SDLTimer() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetTicks ] ---

    /** {@code Uint64 SDL_GetTicks(void)} */
    public static @NativeType("Uint64") long SDL_GetTicks() {
        return $.GetTicks();
    }

    // --- [ SDL_GetTicksNS ] ---

    /** {@code Uint64 SDL_GetTicksNS(void)} */
    public static @NativeType("Uint64") long SDL_GetTicksNS() {
        return $.GetTicksNS();
    }

    // --- [ SDL_GetPerformanceCounter ] ---

    /** {@code Uint64 SDL_GetPerformanceCounter(void)} */
    public static @NativeType("Uint64") long SDL_GetPerformanceCounter() {
        return $.GetPerformanceCounter();
    }

    // --- [ SDL_GetPerformanceFrequency ] ---

    /** {@code Uint64 SDL_GetPerformanceFrequency(void)} */
    public static @NativeType("Uint64") long SDL_GetPerformanceFrequency() {
        return $.GetPerformanceFrequency();
    }

    // --- [ SDL_Delay ] ---

    /** {@code void SDL_Delay(Uint32 ms)} */
    public static void SDL_Delay(@NativeType("Uint32") int ms) {
        $.Delay(ms);
    }

    // --- [ SDL_DelayNS ] ---

    /** {@code void SDL_DelayNS(Uint64 ns)} */
    public static void SDL_DelayNS(@NativeType("Uint64") long ns) {
        $.DelayNS(ns);
    }

    // --- [ SDL_DelayPrecise ] ---

    /** {@code void SDL_DelayPrecise(Uint64 ns)} */
    public static void SDL_DelayPrecise(@NativeType("Uint64") long ns) {
        $.DelayPrecise(ns);
    }

    // --- [ SDL_AddTimer ] ---

    /** {@code SDL_TimerID SDL_AddTimer(Uint32 interval, SDL_TimerCallback callback, void * userdata)} */
    public static @NativeType("SDL_TimerID") int SDL_AddTimer(@NativeType("Uint32") int interval, SDL_TimerCallback callback, @NativeType("void *") long userdata) {
        return $.AddTimer(interval, callback.address(), userdata);
    }

    // --- [ SDL_AddTimerNS ] ---

    /** {@code SDL_TimerID SDL_AddTimerNS(Uint64 interval, SDL_NSTimerCallback callback, void * userdata)} */
    public static @NativeType("SDL_TimerID") int SDL_AddTimerNS(@NativeType("Uint64") long interval, SDL_NSTimerCallback callback, @NativeType("void *") long userdata) {
        return $.AddTimerNS(interval, callback.address(), userdata);
    }

    // --- [ SDL_RemoveTimer ] ---

    /** {@code bool SDL_RemoveTimer(SDL_TimerID id)} */
    public static @NativeType("bool") boolean SDL_RemoveTimer(@NativeType("SDL_TimerID") int id) {
        return $.RemoveTimer(id);
    }

    // --- [ SDL_SECONDS_TO_NS ] ---

    /** {@code Uint64 SDL_SECONDS_TO_NS(Uint64 S)} */
    public static @NativeType("Uint64") long SDL_SECONDS_TO_NS(@NativeType("Uint64") long S) {
        return S * SDL_NS_PER_SECOND;
    }

    // --- [ SDL_NS_TO_SECONDS ] ---

    /** {@code Uint64 SDL_NS_TO_SECONDS(Uint64 NS)} */
    public static @NativeType("Uint64") long SDL_NS_TO_SECONDS(@NativeType("Uint64") long NS) {
        return NS / SDL_NS_PER_SECOND;
    }

    // --- [ SDL_MS_TO_NS ] ---

    /** {@code Uint64 SDL_MS_TO_NS(Uint64 MS)} */
    public static @NativeType("Uint64") long SDL_MS_TO_NS(@NativeType("Uint64") long MS) {
        return MS * SDL_NS_PER_MS;
    }

    // --- [ SDL_NS_TO_MS ] ---

    /** {@code Uint64 SDL_NS_TO_MS(Uint64 NS)} */
    public static @NativeType("Uint64") long SDL_NS_TO_MS(@NativeType("Uint64") long NS) {
        return NS / SDL_NS_PER_MS;
    }

    // --- [ SDL_US_TO_NS ] ---

    /** {@code Uint64 SDL_US_TO_NS(Uint64 US)} */
    public static @NativeType("Uint64") long SDL_US_TO_NS(@NativeType("Uint64") long US) {
        return US * SDL_NS_PER_US;
    }

    // --- [ SDL_NS_TO_US ] ---

    /** {@code Uint64 SDL_NS_TO_US(Uint64 NS)} */
    public static @NativeType("Uint64") long SDL_NS_TO_US(@NativeType("Uint64") long NS) {
        return NS / SDL_NS_PER_US;
    }

}