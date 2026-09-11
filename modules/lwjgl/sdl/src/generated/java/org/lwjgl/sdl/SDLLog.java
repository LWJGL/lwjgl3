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
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLLog {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void SetLogPriorities(@FFMUnsigned int priority);
        void SetLogPriority(int category, @FFMUnsigned int priority);
        int GetLogPriority(int category);
        void ResetLogPriorities();
        boolean SetLogPriorityPrefix(@FFMUnsigned int priority, @FFMNullable @FFMPointer long prefix);
        @FFMPointer long GetDefaultLogOutputFunction();
        void GetLogOutputFunction(@FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        void SetLogOutputFunction(@FFMNullable @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
    }

    public static final int
        SDL_LOG_CATEGORY_APPLICATION = 0,
        SDL_LOG_CATEGORY_ERROR       = 1,
        SDL_LOG_CATEGORY_ASSERT      = 2,
        SDL_LOG_CATEGORY_SYSTEM      = 3,
        SDL_LOG_CATEGORY_AUDIO       = 4,
        SDL_LOG_CATEGORY_VIDEO       = 5,
        SDL_LOG_CATEGORY_RENDER      = 6,
        SDL_LOG_CATEGORY_INPUT       = 7,
        SDL_LOG_CATEGORY_TEST        = 8,
        SDL_LOG_CATEGORY_GPU         = 9,
        SDL_LOG_CATEGORY_RESERVED2   = 10,
        SDL_LOG_CATEGORY_RESERVED3   = 11,
        SDL_LOG_CATEGORY_RESERVED4   = 12,
        SDL_LOG_CATEGORY_RESERVED5   = 13,
        SDL_LOG_CATEGORY_RESERVED6   = 14,
        SDL_LOG_CATEGORY_RESERVED7   = 15,
        SDL_LOG_CATEGORY_RESERVED8   = 16,
        SDL_LOG_CATEGORY_RESERVED9   = 17,
        SDL_LOG_CATEGORY_RESERVED10  = 18,
        SDL_LOG_CATEGORY_CUSTOM      = 19;

    public static final int
        SDL_LOG_PRIORITY_INVALID  = 0,
        SDL_LOG_PRIORITY_TRACE    = 1,
        SDL_LOG_PRIORITY_VERBOSE  = 2,
        SDL_LOG_PRIORITY_DEBUG    = 3,
        SDL_LOG_PRIORITY_INFO     = 4,
        SDL_LOG_PRIORITY_WARN     = 5,
        SDL_LOG_PRIORITY_ERROR    = 6,
        SDL_LOG_PRIORITY_CRITICAL = 7,
        SDL_LOG_PRIORITY_COUNT    = 8;

    protected SDLLog() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetLogPriorities ] ---

    /** {@code void SDL_SetLogPriorities(SDL_LogPriority priority)} */
    public static void SDL_SetLogPriorities(@NativeType("SDL_LogPriority") int priority) {
        $.SetLogPriorities(priority);
    }

    // --- [ SDL_SetLogPriority ] ---

    /** {@code void SDL_SetLogPriority(int category, SDL_LogPriority priority)} */
    public static void SDL_SetLogPriority(int category, @NativeType("SDL_LogPriority") int priority) {
        $.SetLogPriority(category, priority);
    }

    // --- [ SDL_GetLogPriority ] ---

    /** {@code SDL_LogPriority SDL_GetLogPriority(int category)} */
    public static @NativeType("SDL_LogPriority") int SDL_GetLogPriority(int category) {
        return $.GetLogPriority(category);
    }

    // --- [ SDL_ResetLogPriorities ] ---

    /** {@code void SDL_ResetLogPriorities(void)} */
    public static void SDL_ResetLogPriorities() {
        $.ResetLogPriorities();
    }

    // --- [ SDL_SetLogPriorityPrefix ] ---

    /** {@code bool SDL_SetLogPriorityPrefix(SDL_LogPriority priority, char const * prefix)} */
    public static @NativeType("bool") boolean SDL_SetLogPriorityPrefix(@NativeType("SDL_LogPriority") int priority, @Nullable @NativeType("char const *") ByteBuffer prefix) {
        if (CHECKS) {
            checkNT1Safe(prefix);
        }
        return $.SetLogPriorityPrefix(priority, memAddressSafe(prefix));
    }

    /** {@code bool SDL_SetLogPriorityPrefix(SDL_LogPriority priority, char const * prefix)} */
    public static @NativeType("bool") boolean SDL_SetLogPriorityPrefix(@NativeType("SDL_LogPriority") int priority, @Nullable @NativeType("char const *") CharSequence prefix) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(prefix, true);
            var prefixEncoded = prefix == null ? NULL : stack.getPointerAddress();
            return $.SetLogPriorityPrefix(priority, prefixEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_Log ] ---

    /** {@code void SDL_Log(char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_Log(@NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogTrace ] ---

    /** {@code void SDL_LogTrace(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogTrace(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogVerbose ] ---

    /** {@code void SDL_LogVerbose(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogVerbose(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogDebug ] ---

    /** {@code void SDL_LogDebug(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogDebug(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogInfo ] ---

    /** {@code void SDL_LogInfo(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogInfo(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogWarn ] ---

    /** {@code void SDL_LogWarn(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogWarn(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogError ] ---

    /** {@code void SDL_LogError(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogError(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogCritical ] ---

    /** {@code void SDL_LogCritical(int category, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogCritical(int category, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_LogMessage ] ---

    /** {@code void SDL_LogMessage(int category, SDL_LogPriority priority, char const * fmt, ...)} */
    @UnboundVariadic
    public static void SDL_LogMessage(int category, @NativeType("SDL_LogPriority") int priority, @NativeType("char const *") ByteBuffer fmt) {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetDefaultLogOutputFunction ] ---

    /** {@code SDL_LogOutputFunction SDL_GetDefaultLogOutputFunction(void)} */
    public static @NativeType("SDL_LogOutputFunction") long SDL_GetDefaultLogOutputFunction() {
        return $.GetDefaultLogOutputFunction();
    }

    // --- [ SDL_GetLogOutputFunction ] ---

    /** {@code void SDL_GetLogOutputFunction(SDL_LogOutputFunction * callback, void ** userdata)} */
    public static void SDL_GetLogOutputFunction(@Nullable @NativeType("SDL_LogOutputFunction *") PointerBuffer callback, @Nullable @NativeType("void **") PointerBuffer userdata) {
        if (CHECKS) {
            checkSafe(callback, 1);
            checkSafe(userdata, 1);
        }
        $.GetLogOutputFunction(memAddressSafe(callback), memAddressSafe(userdata));
    }

    // --- [ SDL_SetLogOutputFunction ] ---

    /** {@code void SDL_SetLogOutputFunction(SDL_LogOutputFunction callback, void * userdata)} */
    public static void SDL_SetLogOutputFunction(@Nullable SDL_LogOutputFunction callback, @NativeType("void *") long userdata) {
        $.SetLogOutputFunction(memAddressSafe(callback), userdata);
    }

}