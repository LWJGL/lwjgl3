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

public class SDLTime {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean GetDateTimeLocalePreferences(@FFMNullable @FFMPointer long dateFormat, @FFMNullable @FFMPointer long timeFormat);
        boolean GetCurrentTime(@FFMPointer long ticks);
        boolean TimeToDateTime(long ticks, @FFMPointer long dt, boolean localTime);
        boolean DateTimeToTime(@FFMPointer long dt, @FFMPointer long ticks);
        void TimeToWindows(long ticks, @FFMNullable @FFMPointer long dwLowDateTime, @FFMNullable @FFMPointer long dwHighDateTime);
        long TimeFromWindows(@FFMUnsigned int dwLowDateTime, @FFMUnsigned int dwHighDateTime);
        int GetDaysInMonth(int year, int month);
        int GetDayOfYear(int year, int month, int day);
        int GetDayOfWeek(int year, int month, int day);
    }

    public static final int
        SDL_DATE_FORMAT_YYYYMMDD = 0,
        SDL_DATE_FORMAT_DDMMYYYY = 1,
        SDL_DATE_FORMAT_MMDDYYYY = 2;

    public static final int
        SDL_TIME_FORMAT_24HR = 0,
        SDL_TIME_FORMAT_12HR = 1;

    protected SDLTime() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetDateTimeLocalePreferences ] ---

    /** {@code bool SDL_GetDateTimeLocalePreferences(SDL_DateFormat * dateFormat, SDL_TimeFormat * timeFormat)} */
    public static @NativeType("bool") boolean SDL_GetDateTimeLocalePreferences(@Nullable @NativeType("SDL_DateFormat *") IntBuffer dateFormat, @Nullable @NativeType("SDL_TimeFormat *") IntBuffer timeFormat) {
        if (CHECKS) {
            checkSafe(dateFormat, 1);
            checkSafe(timeFormat, 1);
        }
        return $.GetDateTimeLocalePreferences(memAddressSafe(dateFormat), memAddressSafe(timeFormat));
    }

    // --- [ SDL_GetCurrentTime ] ---

    /** {@code bool SDL_GetCurrentTime(SDL_Time * ticks)} */
    public static @NativeType("bool") boolean SDL_GetCurrentTime(@NativeType("SDL_Time *") LongBuffer ticks) {
        if (CHECKS) {
            check(ticks, 1);
        }
        return $.GetCurrentTime(memAddress(ticks));
    }

    // --- [ SDL_TimeToDateTime ] ---

    /** {@code bool SDL_TimeToDateTime(SDL_Time ticks, SDL_DateTime * dt, bool localTime)} */
    public static @NativeType("bool") boolean SDL_TimeToDateTime(@NativeType("SDL_Time") long ticks, @NativeType("SDL_DateTime *") SDL_DateTime dt, @NativeType("bool") boolean localTime) {
        return $.TimeToDateTime(ticks, dt.address(), localTime);
    }

    // --- [ SDL_DateTimeToTime ] ---

    /** {@code bool SDL_DateTimeToTime(SDL_DateTime const * dt, SDL_Time * ticks)} */
    public static @NativeType("bool") boolean SDL_DateTimeToTime(@NativeType("SDL_DateTime const *") SDL_DateTime dt, @NativeType("SDL_Time *") LongBuffer ticks) {
        if (CHECKS) {
            check(ticks, 1);
        }
        return $.DateTimeToTime(dt.address(), memAddress(ticks));
    }

    // --- [ SDL_TimeToWindows ] ---

    /** {@code void SDL_TimeToWindows(SDL_Time ticks, Uint32 * dwLowDateTime, Uint32 * dwHighDateTime)} */
    public static void SDL_TimeToWindows(@NativeType("SDL_Time") long ticks, @Nullable @NativeType("Uint32 *") IntBuffer dwLowDateTime, @Nullable @NativeType("Uint32 *") IntBuffer dwHighDateTime) {
        if (CHECKS) {
            checkSafe(dwLowDateTime, 1);
            checkSafe(dwHighDateTime, 1);
        }
        $.TimeToWindows(ticks, memAddressSafe(dwLowDateTime), memAddressSafe(dwHighDateTime));
    }

    // --- [ SDL_TimeFromWindows ] ---

    /** {@code SDL_Time SDL_TimeFromWindows(Uint32 dwLowDateTime, Uint32 dwHighDateTime)} */
    public static @NativeType("SDL_Time") long SDL_TimeFromWindows(@NativeType("Uint32") int dwLowDateTime, @NativeType("Uint32") int dwHighDateTime) {
        return $.TimeFromWindows(dwLowDateTime, dwHighDateTime);
    }

    // --- [ SDL_GetDaysInMonth ] ---

    /** {@code int SDL_GetDaysInMonth(int year, int month)} */
    public static int SDL_GetDaysInMonth(int year, int month) {
        return $.GetDaysInMonth(year, month);
    }

    // --- [ SDL_GetDayOfYear ] ---

    /** {@code int SDL_GetDayOfYear(int year, int month, int day)} */
    public static int SDL_GetDayOfYear(int year, int month, int day) {
        return $.GetDayOfYear(year, month, day);
    }

    // --- [ SDL_GetDayOfWeek ] ---

    /** {@code int SDL_GetDayOfWeek(int year, int month, int day)} */
    public static int SDL_GetDayOfWeek(int year, int month, int day) {
        return $.GetDayOfWeek(year, month, day);
    }

}