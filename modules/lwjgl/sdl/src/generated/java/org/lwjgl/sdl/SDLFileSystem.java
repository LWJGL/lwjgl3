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

public class SDLFileSystem {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long GetBasePath();
        @FFMPointer long GetPrefPath(@FFMPointer long org, @FFMPointer long app);
        @FFMPointer long GetUserFolder(@FFMUnsigned int folder);
        boolean CreateDirectory(@FFMPointer long path);
        boolean EnumerateDirectory(@FFMPointer long path, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean RemovePath(@FFMPointer long path);
        boolean RenamePath(@FFMPointer long oldpath, @FFMPointer long newpath);
        boolean CopyFile(@FFMPointer long oldpath, @FFMPointer long newpath);
        boolean GetPathInfo(@FFMPointer long path, @FFMNullable @FFMPointer long info);
        @FFMPointer long GlobDirectory(@FFMPointer long path, @FFMNullable @FFMPointer long pattern, @FFMUnsigned int flags, @FFMPointer long count);
        @FFMPointer long GetCurrentDirectory();
    }

    public static final int
        SDL_FOLDER_HOME        = 0,
        SDL_FOLDER_DESKTOP     = 1,
        SDL_FOLDER_DOCUMENTS   = 2,
        SDL_FOLDER_DOWNLOADS   = 3,
        SDL_FOLDER_MUSIC       = 4,
        SDL_FOLDER_PICTURES    = 5,
        SDL_FOLDER_PUBLICSHARE = 6,
        SDL_FOLDER_SAVEDGAMES  = 7,
        SDL_FOLDER_SCREENSHOTS = 8,
        SDL_FOLDER_TEMPLATES   = 9,
        SDL_FOLDER_VIDEOS      = 10,
        SDL_FOLDER_COUNT       = 11;

    public static final int
        SDL_PATHTYPE_NONE      = 0,
        SDL_PATHTYPE_FILE      = 1,
        SDL_PATHTYPE_DIRECTORY = 2,
        SDL_PATHTYPE_OTHER     = 3;

    public static final int SDL_GLOB_CASEINSENSITIVE = 1 << 0;

    public static final int
        SDL_ENUM_CONTINUE = 0,
        SDL_ENUM_SUCCESS  = 1,
        SDL_ENUM_FAILURE  = 2;

    protected SDLFileSystem() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GetBasePath ] ---

    /** {@code char const * SDL_GetBasePath(void)} */
    public static @Nullable @NativeType("char const *") String SDL_GetBasePath() {
        var __result = $.GetBasePath();
        return memUTF8Safe(__result);
    }

    // --- [ SDL_GetPrefPath ] ---

    /** {@code char * SDL_GetPrefPath(char const * org, char const * app)} */
    public static @Nullable @NativeType("char *") String SDL_GetPrefPath(@NativeType("char const *") ByteBuffer org, @NativeType("char const *") ByteBuffer app) {
        if (CHECKS) {
            checkNT1(org);
            checkNT1(app);
        }
        var __result = NULL;
        try {
            __result = $.GetPrefPath(memAddress(org), memAddress(app));
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    /** {@code char * SDL_GetPrefPath(char const * org, char const * app)} */
    public static @Nullable @NativeType("char *") String SDL_GetPrefPath(@NativeType("char const *") CharSequence org, @NativeType("char const *") CharSequence app) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var __result = NULL;
        try {
            stack.nUTF8(org, true);
            var orgEncoded = stack.getPointerAddress();
            stack.nUTF8(app, true);
            var appEncoded = stack.getPointerAddress();
            __result = $.GetPrefPath(orgEncoded, appEncoded);
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetUserFolder ] ---

    /** {@code char const * SDL_GetUserFolder(SDL_Folder folder)} */
    public static @Nullable @NativeType("char const *") String SDL_GetUserFolder(@NativeType("SDL_Folder") int folder) {
        var __result = $.GetUserFolder(folder);
        return memUTF8Safe(__result);
    }

    // --- [ SDL_CreateDirectory ] ---

    /** {@code bool SDL_CreateDirectory(char const * path)} */
    public static @NativeType("bool") boolean SDL_CreateDirectory(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.CreateDirectory(memAddress(path));
    }

    /** {@code bool SDL_CreateDirectory(char const * path)} */
    public static @NativeType("bool") boolean SDL_CreateDirectory(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.CreateDirectory(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_EnumerateDirectory ] ---

    /** {@code bool SDL_EnumerateDirectory(char const * path, SDL_EnumerateDirectoryCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_EnumerateDirectory(@NativeType("char const *") ByteBuffer path, SDL_EnumerateDirectoryCallback callback, @NativeType("void *") long userdata) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.EnumerateDirectory(memAddress(path), callback.address(), userdata);
    }

    /** {@code bool SDL_EnumerateDirectory(char const * path, SDL_EnumerateDirectoryCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_EnumerateDirectory(@NativeType("char const *") CharSequence path, SDL_EnumerateDirectoryCallback callback, @NativeType("void *") long userdata) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.EnumerateDirectory(pathEncoded, callback.address(), userdata);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RemovePath ] ---

    /** {@code bool SDL_RemovePath(char const * path)} */
    public static @NativeType("bool") boolean SDL_RemovePath(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.RemovePath(memAddress(path));
    }

    /** {@code bool SDL_RemovePath(char const * path)} */
    public static @NativeType("bool") boolean SDL_RemovePath(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.RemovePath(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RenamePath ] ---

    /** {@code bool SDL_RenamePath(char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_RenamePath(@NativeType("char const *") ByteBuffer oldpath, @NativeType("char const *") ByteBuffer newpath) {
        if (CHECKS) {
            checkNT1(oldpath);
            checkNT1(newpath);
        }
        return $.RenamePath(memAddress(oldpath), memAddress(newpath));
    }

    /** {@code bool SDL_RenamePath(char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_RenamePath(@NativeType("char const *") CharSequence oldpath, @NativeType("char const *") CharSequence newpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(oldpath, true);
            var oldpathEncoded = stack.getPointerAddress();
            stack.nUTF8(newpath, true);
            var newpathEncoded = stack.getPointerAddress();
            return $.RenamePath(oldpathEncoded, newpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CopyFile ] ---

    /** {@code bool SDL_CopyFile(char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_CopyFile(@NativeType("char const *") ByteBuffer oldpath, @NativeType("char const *") ByteBuffer newpath) {
        if (CHECKS) {
            checkNT1(oldpath);
            checkNT1(newpath);
        }
        return $.CopyFile(memAddress(oldpath), memAddress(newpath));
    }

    /** {@code bool SDL_CopyFile(char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_CopyFile(@NativeType("char const *") CharSequence oldpath, @NativeType("char const *") CharSequence newpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(oldpath, true);
            var oldpathEncoded = stack.getPointerAddress();
            stack.nUTF8(newpath, true);
            var newpathEncoded = stack.getPointerAddress();
            return $.CopyFile(oldpathEncoded, newpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetPathInfo ] ---

    /** {@code bool SDL_GetPathInfo(char const * path, SDL_PathInfo * info)} */
    public static @NativeType("bool") boolean SDL_GetPathInfo(@NativeType("char const *") ByteBuffer path, @Nullable @NativeType("SDL_PathInfo *") SDL_PathInfo info) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.GetPathInfo(memAddress(path), memAddressSafe(info));
    }

    /** {@code bool SDL_GetPathInfo(char const * path, SDL_PathInfo * info)} */
    public static @NativeType("bool") boolean SDL_GetPathInfo(@NativeType("char const *") CharSequence path, @Nullable @NativeType("SDL_PathInfo *") SDL_PathInfo info) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.GetPathInfo(pathEncoded, memAddressSafe(info));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GlobDirectory ] ---

    /** {@code char ** SDL_GlobDirectory(char const * path, char const * pattern, SDL_GlobFlags flags, int * count)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GlobDirectory(@NativeType("char const *") ByteBuffer path, @Nullable @NativeType("char const *") ByteBuffer pattern, @NativeType("SDL_GlobFlags") int flags) {
        if (CHECKS) {
            checkNT1(path);
            checkNT1Safe(pattern);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GlobDirectory(memAddress(path), memAddressSafe(pattern), flags, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code char ** SDL_GlobDirectory(char const * path, char const * pattern, SDL_GlobFlags flags, int * count)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GlobDirectory(@NativeType("char const *") CharSequence path, @Nullable @NativeType("char const *") CharSequence pattern, @NativeType("SDL_GlobFlags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var count = stack.callocInt(1);
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            stack.nUTF8Safe(pattern, true);
            var patternEncoded = pattern == null ? NULL : stack.getPointerAddress();
            var __result = $.GlobDirectory(pathEncoded, patternEncoded, flags, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetCurrentDirectory ] ---

    /** {@code char * SDL_GetCurrentDirectory(void)} */
    public static @Nullable @NativeType("char *") String SDL_GetCurrentDirectory() {
        var __result = NULL;
        try {
            __result = $.GetCurrentDirectory();
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

}