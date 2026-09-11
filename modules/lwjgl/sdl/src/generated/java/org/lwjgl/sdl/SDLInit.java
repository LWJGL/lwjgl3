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

public class SDLInit {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean Init(@FFMUnsigned int flags);
        boolean InitSubSystem(@FFMUnsigned int flags);
        void QuitSubSystem(@FFMUnsigned int flags);
        int WasInit(@FFMUnsigned int flags);
        void Quit();
        boolean IsMainThread();
        boolean RunOnMainThread(@FFMPointer long callback, @FFMNullable @FFMPointer long userdata, boolean wait_complete);
        boolean SetAppMetadata(@FFMNullable @FFMPointer long appname, @FFMNullable @FFMPointer long appversion, @FFMNullable @FFMPointer long appidentifier);
        boolean SetAppMetadataProperty(@FFMPointer long name, @FFMPointer long value);
        @FFMPointer long GetAppMetadataProperty(@FFMPointer long name);
    }

    public static final int
        SDL_INIT_AUDIO    = 0x00000010,
        SDL_INIT_VIDEO    = 0x00000020,
        SDL_INIT_JOYSTICK = 0x00000200,
        SDL_INIT_HAPTIC   = 0x00001000,
        SDL_INIT_GAMEPAD  = 0x00002000,
        SDL_INIT_EVENTS   = 0x00004000,
        SDL_INIT_SENSOR   = 0x00008000,
        SDL_INIT_CAMERA   = 0x00010000;

    public static final int
        SDL_APP_CONTINUE = 0,
        SDL_APP_SUCCESS  = 1,
        SDL_APP_FAILURE  = 2;

    public static final String
        SDL_PROP_APP_METADATA_NAME_STRING       = "SDL.app.metadata.name",
        SDL_PROP_APP_METADATA_VERSION_STRING    = "SDL.app.metadata.version",
        SDL_PROP_APP_METADATA_IDENTIFIER_STRING = "SDL.app.metadata.identifier",
        SDL_PROP_APP_METADATA_CREATOR_STRING    = "SDL.app.metadata.creator",
        SDL_PROP_APP_METADATA_COPYRIGHT_STRING  = "SDL.app.metadata.copyright",
        SDL_PROP_APP_METADATA_URL_STRING        = "SDL.app.metadata.url",
        SDL_PROP_APP_METADATA_TYPE_STRING       = "SDL.app.metadata.type";

    protected SDLInit() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_Init ] ---

    /** {@code bool SDL_Init(SDL_InitFlags flags)} */
    public static @NativeType("bool") boolean SDL_Init(@NativeType("SDL_InitFlags") int flags) {
        return $.Init(flags);
    }

    // --- [ SDL_InitSubSystem ] ---

    /** {@code bool SDL_InitSubSystem(SDL_InitFlags flags)} */
    public static @NativeType("bool") boolean SDL_InitSubSystem(@NativeType("SDL_InitFlags") int flags) {
        return $.InitSubSystem(flags);
    }

    // --- [ SDL_QuitSubSystem ] ---

    /** {@code void SDL_QuitSubSystem(SDL_InitFlags flags)} */
    public static void SDL_QuitSubSystem(@NativeType("SDL_InitFlags") int flags) {
        $.QuitSubSystem(flags);
    }

    // --- [ SDL_WasInit ] ---

    /** {@code SDL_InitFlags SDL_WasInit(SDL_InitFlags flags)} */
    public static @NativeType("SDL_InitFlags") int SDL_WasInit(@NativeType("SDL_InitFlags") int flags) {
        return $.WasInit(flags);
    }

    // --- [ SDL_Quit ] ---

    /** {@code void SDL_Quit(void)} */
    public static void SDL_Quit() {
        $.Quit();
    }

    // --- [ SDL_IsMainThread ] ---

    /** {@code bool SDL_IsMainThread(void)} */
    public static @NativeType("bool") boolean SDL_IsMainThread() {
        return $.IsMainThread();
    }

    // --- [ SDL_RunOnMainThread ] ---

    /** {@code bool SDL_RunOnMainThread(SDL_MainThreadCallback callback, void * userdata, bool wait_complete)} */
    public static @NativeType("bool") boolean SDL_RunOnMainThread(SDL_MainThreadCallback callback, @NativeType("void *") long userdata, @NativeType("bool") boolean wait_complete) {
        return $.RunOnMainThread(callback.address(), userdata, wait_complete);
    }

    // --- [ SDL_SetAppMetadata ] ---

    /** {@code bool SDL_SetAppMetadata(char const * appname, char const * appversion, char const * appidentifier)} */
    public static @NativeType("bool") boolean SDL_SetAppMetadata(@Nullable @NativeType("char const *") ByteBuffer appname, @Nullable @NativeType("char const *") ByteBuffer appversion, @Nullable @NativeType("char const *") ByteBuffer appidentifier) {
        if (CHECKS) {
            checkNT1Safe(appname);
            checkNT1Safe(appversion);
            checkNT1Safe(appidentifier);
        }
        return $.SetAppMetadata(memAddressSafe(appname), memAddressSafe(appversion), memAddressSafe(appidentifier));
    }

    /** {@code bool SDL_SetAppMetadata(char const * appname, char const * appversion, char const * appidentifier)} */
    public static @NativeType("bool") boolean SDL_SetAppMetadata(@Nullable @NativeType("char const *") CharSequence appname, @Nullable @NativeType("char const *") CharSequence appversion, @Nullable @NativeType("char const *") CharSequence appidentifier) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(appname, true);
            var appnameEncoded = appname == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(appversion, true);
            var appversionEncoded = appversion == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(appidentifier, true);
            var appidentifierEncoded = appidentifier == null ? NULL : stack.getPointerAddress();
            return $.SetAppMetadata(appnameEncoded, appversionEncoded, appidentifierEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_SetAppMetadataProperty ] ---

    /** {@code bool SDL_SetAppMetadataProperty(char const * name, char const * value)} */
    public static @NativeType("bool") boolean SDL_SetAppMetadataProperty(@NativeType("char const *") ByteBuffer name, @NativeType("char const *") ByteBuffer value) {
        if (CHECKS) {
            checkNT1(name);
            checkNT1(value);
        }
        return $.SetAppMetadataProperty(memAddress(name), memAddress(value));
    }

    /** {@code bool SDL_SetAppMetadataProperty(char const * name, char const * value)} */
    public static @NativeType("bool") boolean SDL_SetAppMetadataProperty(@NativeType("char const *") CharSequence name, @NativeType("char const *") CharSequence value) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            stack.nUTF8(value, true);
            var valueEncoded = stack.getPointerAddress();
            return $.SetAppMetadataProperty(nameEncoded, valueEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetAppMetadataProperty ] ---

    /** {@code char const * SDL_GetAppMetadataProperty(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_GetAppMetadataProperty(@NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        var __result = $.GetAppMetadataProperty(memAddress(name));
        return memUTF8Safe(__result);
    }

    /** {@code char const * SDL_GetAppMetadataProperty(char const * name)} */
    public static @Nullable @NativeType("char const *") String SDL_GetAppMetadataProperty(@NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            var __result = $.GetAppMetadataProperty(nameEncoded);
            return memUTF8Safe(__result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}