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

public class SDLStorage {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        @FFMPointer long OpenTitleStorage(@FFMNullable @FFMPointer long override, @FFMUnsigned int props);
        @FFMPointer long OpenUserStorage(@FFMPointer long org, @FFMPointer long app, @FFMUnsigned int props);
        @FFMPointer long OpenFileStorage(@FFMPointer long path);
        @FFMPointer long OpenStorage(@FFMPointer long iface, @FFMNullable @FFMPointer long userdata);
        boolean CloseStorage(@FFMPointer long storage);
        boolean StorageReady(@FFMPointer long storage);
        boolean GetStorageFileSize(@FFMPointer long storage, @FFMPointer long path, @FFMNullable @FFMPointer long length);
        boolean ReadStorageFile(@FFMPointer long storage, @FFMPointer long path, @FFMPointer long destination, long length);
        boolean WriteStorageFile(@FFMPointer long storage, @FFMPointer long path, @FFMPointer long source, long length);
        boolean CreateStorageDirectory(@FFMPointer long storage, @FFMPointer long path);
        boolean EnumerateStorageDirectory(@FFMPointer long storage, @FFMNullable @FFMPointer long path, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata);
        boolean RemoveStoragePath(@FFMPointer long storage, @FFMPointer long path);
        boolean RenameStoragePath(@FFMPointer long storage, @FFMPointer long oldpath, @FFMPointer long newpath);
        boolean CopyStorageFile(@FFMPointer long storage, @FFMPointer long oldpath, @FFMPointer long newpath);
        boolean GetStoragePathInfo(@FFMPointer long storage, @FFMPointer long path, @FFMNullable @FFMPointer long info);
        long GetStorageSpaceRemaining(@FFMPointer long storage);
        @FFMPointer long GlobStorageDirectory(@FFMPointer long storage, @FFMNullable @FFMPointer long path, @FFMNullable @FFMPointer long pattern, @FFMUnsigned int flags, @FFMPointer long count);
    }

    protected SDLStorage() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_OpenTitleStorage ] ---

    /** {@code SDL_Storage * SDL_OpenTitleStorage(char const * override, SDL_PropertiesID props)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenTitleStorage(@Nullable @NativeType("char const *") ByteBuffer override, @NativeType("SDL_PropertiesID") int props) {
        if (CHECKS) {
            checkNT1Safe(override);
        }
        return $.OpenTitleStorage(memAddressSafe(override), props);
    }

    /** {@code SDL_Storage * SDL_OpenTitleStorage(char const * override, SDL_PropertiesID props)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenTitleStorage(@Nullable @NativeType("char const *") CharSequence override, @NativeType("SDL_PropertiesID") int props) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(override, true);
            var overrideEncoded = override == null ? NULL : stack.getPointerAddress();
            return $.OpenTitleStorage(overrideEncoded, props);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_OpenUserStorage ] ---

    /** {@code SDL_Storage * SDL_OpenUserStorage(char const * org, char const * app, SDL_PropertiesID props)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenUserStorage(@NativeType("char const *") ByteBuffer org, @NativeType("char const *") ByteBuffer app, @NativeType("SDL_PropertiesID") int props) {
        if (CHECKS) {
            checkNT1(org);
            checkNT1(app);
        }
        return $.OpenUserStorage(memAddress(org), memAddress(app), props);
    }

    /** {@code SDL_Storage * SDL_OpenUserStorage(char const * org, char const * app, SDL_PropertiesID props)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenUserStorage(@NativeType("char const *") CharSequence org, @NativeType("char const *") CharSequence app, @NativeType("SDL_PropertiesID") int props) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(org, true);
            var orgEncoded = stack.getPointerAddress();
            stack.nUTF8(app, true);
            var appEncoded = stack.getPointerAddress();
            return $.OpenUserStorage(orgEncoded, appEncoded, props);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_OpenFileStorage ] ---

    /** {@code SDL_Storage * SDL_OpenFileStorage(char const * path)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenFileStorage(@NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.OpenFileStorage(memAddress(path));
    }

    /** {@code SDL_Storage * SDL_OpenFileStorage(char const * path)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenFileStorage(@NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.OpenFileStorage(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_OpenStorage ] ---

    /** {@code SDL_Storage * SDL_OpenStorage(SDL_StorageInterface const * iface, void * userdata)} */
    public static @NativeType("SDL_Storage *") long SDL_OpenStorage(@NativeType("SDL_StorageInterface const *") SDL_StorageInterface iface, @NativeType("void *") long userdata) {
        return $.OpenStorage(iface.address(), userdata);
    }

    // --- [ SDL_CloseStorage ] ---

    /** {@code bool SDL_CloseStorage(SDL_Storage * storage)} */
    public static @NativeType("bool") boolean SDL_CloseStorage(@NativeType("SDL_Storage *") long storage) {
        return $.CloseStorage(storage);
    }

    // --- [ SDL_StorageReady ] ---

    /** {@code bool SDL_StorageReady(SDL_Storage * storage)} */
    public static @NativeType("bool") boolean SDL_StorageReady(@NativeType("SDL_Storage *") long storage) {
        return $.StorageReady(storage);
    }

    // --- [ SDL_GetStorageFileSize ] ---

    /** {@code bool SDL_GetStorageFileSize(SDL_Storage * storage, char const * path, Uint64 * length)} */
    public static @NativeType("bool") boolean SDL_GetStorageFileSize(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path, @Nullable @NativeType("Uint64 *") LongBuffer length) {
        if (CHECKS) {
            checkNT1(path);
            checkSafe(length, 1);
        }
        return $.GetStorageFileSize(storage, memAddress(path), memAddressSafe(length));
    }

    /** {@code bool SDL_GetStorageFileSize(SDL_Storage * storage, char const * path, Uint64 * length)} */
    public static @NativeType("bool") boolean SDL_GetStorageFileSize(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path, @Nullable @NativeType("Uint64 *") LongBuffer length) {
        if (CHECKS) {
            checkSafe(length, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.GetStorageFileSize(storage, pathEncoded, memAddressSafe(length));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ReadStorageFile ] ---

    /** {@code bool SDL_ReadStorageFile(SDL_Storage * storage, char const * path, void * destination, Uint64 length)} */
    public static @NativeType("bool") boolean SDL_ReadStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path, @NativeType("void *") ByteBuffer destination) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.ReadStorageFile(storage, memAddress(path), memAddress(destination), (long)destination.remaining());
    }

    /** {@code bool SDL_ReadStorageFile(SDL_Storage * storage, char const * path, void * destination, Uint64 length)} */
    public static @NativeType("bool") boolean SDL_ReadStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path, @NativeType("void *") ByteBuffer destination) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.ReadStorageFile(storage, pathEncoded, memAddress(destination), (long)destination.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_WriteStorageFile ] ---

    /** {@code bool SDL_WriteStorageFile(SDL_Storage * storage, char const * path, void const * source, Uint64 length)} */
    public static @NativeType("bool") boolean SDL_WriteStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path, @NativeType("void const *") ByteBuffer source) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.WriteStorageFile(storage, memAddress(path), memAddress(source), (long)source.remaining());
    }

    /** {@code bool SDL_WriteStorageFile(SDL_Storage * storage, char const * path, void const * source, Uint64 length)} */
    public static @NativeType("bool") boolean SDL_WriteStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path, @NativeType("void const *") ByteBuffer source) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.WriteStorageFile(storage, pathEncoded, memAddress(source), (long)source.remaining());
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CreateStorageDirectory ] ---

    /** {@code bool SDL_CreateStorageDirectory(SDL_Storage * storage, char const * path)} */
    public static @NativeType("bool") boolean SDL_CreateStorageDirectory(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.CreateStorageDirectory(storage, memAddress(path));
    }

    /** {@code bool SDL_CreateStorageDirectory(SDL_Storage * storage, char const * path)} */
    public static @NativeType("bool") boolean SDL_CreateStorageDirectory(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.CreateStorageDirectory(storage, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_EnumerateStorageDirectory ] ---

    /** {@code bool SDL_EnumerateStorageDirectory(SDL_Storage * storage, char const * path, SDL_EnumerateDirectoryCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_EnumerateStorageDirectory(@NativeType("SDL_Storage *") long storage, @Nullable @NativeType("char const *") ByteBuffer path, SDL_EnumerateDirectoryCallback callback, @NativeType("void *") long userdata) {
        if (CHECKS) {
            checkNT1Safe(path);
        }
        return $.EnumerateStorageDirectory(storage, memAddressSafe(path), callback.address(), userdata);
    }

    /** {@code bool SDL_EnumerateStorageDirectory(SDL_Storage * storage, char const * path, SDL_EnumerateDirectoryCallback callback, void * userdata)} */
    public static @NativeType("bool") boolean SDL_EnumerateStorageDirectory(@NativeType("SDL_Storage *") long storage, @Nullable @NativeType("char const *") CharSequence path, SDL_EnumerateDirectoryCallback callback, @NativeType("void *") long userdata) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(path, true);
            var pathEncoded = path == null ? NULL : stack.getPointerAddress();
            return $.EnumerateStorageDirectory(storage, pathEncoded, callback.address(), userdata);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RemoveStoragePath ] ---

    /** {@code bool SDL_RemoveStoragePath(SDL_Storage * storage, char const * path)} */
    public static @NativeType("bool") boolean SDL_RemoveStoragePath(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.RemoveStoragePath(storage, memAddress(path));
    }

    /** {@code bool SDL_RemoveStoragePath(SDL_Storage * storage, char const * path)} */
    public static @NativeType("bool") boolean SDL_RemoveStoragePath(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.RemoveStoragePath(storage, pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_RenameStoragePath ] ---

    /** {@code bool SDL_RenameStoragePath(SDL_Storage * storage, char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_RenameStoragePath(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer oldpath, @NativeType("char const *") ByteBuffer newpath) {
        if (CHECKS) {
            checkNT1(oldpath);
            checkNT1(newpath);
        }
        return $.RenameStoragePath(storage, memAddress(oldpath), memAddress(newpath));
    }

    /** {@code bool SDL_RenameStoragePath(SDL_Storage * storage, char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_RenameStoragePath(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence oldpath, @NativeType("char const *") CharSequence newpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(oldpath, true);
            var oldpathEncoded = stack.getPointerAddress();
            stack.nUTF8(newpath, true);
            var newpathEncoded = stack.getPointerAddress();
            return $.RenameStoragePath(storage, oldpathEncoded, newpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_CopyStorageFile ] ---

    /** {@code bool SDL_CopyStorageFile(SDL_Storage * storage, char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_CopyStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer oldpath, @NativeType("char const *") ByteBuffer newpath) {
        if (CHECKS) {
            checkNT1(oldpath);
            checkNT1(newpath);
        }
        return $.CopyStorageFile(storage, memAddress(oldpath), memAddress(newpath));
    }

    /** {@code bool SDL_CopyStorageFile(SDL_Storage * storage, char const * oldpath, char const * newpath)} */
    public static @NativeType("bool") boolean SDL_CopyStorageFile(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence oldpath, @NativeType("char const *") CharSequence newpath) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(oldpath, true);
            var oldpathEncoded = stack.getPointerAddress();
            stack.nUTF8(newpath, true);
            var newpathEncoded = stack.getPointerAddress();
            return $.CopyStorageFile(storage, oldpathEncoded, newpathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetStoragePathInfo ] ---

    /** {@code bool SDL_GetStoragePathInfo(SDL_Storage * storage, char const * path, SDL_PathInfo * info)} */
    public static @NativeType("bool") boolean SDL_GetStoragePathInfo(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") ByteBuffer path, @Nullable @NativeType("SDL_PathInfo *") SDL_PathInfo info) {
        if (CHECKS) {
            checkNT1(path);
        }
        return $.GetStoragePathInfo(storage, memAddress(path), memAddressSafe(info));
    }

    /** {@code bool SDL_GetStoragePathInfo(SDL_Storage * storage, char const * path, SDL_PathInfo * info)} */
    public static @NativeType("bool") boolean SDL_GetStoragePathInfo(@NativeType("SDL_Storage *") long storage, @NativeType("char const *") CharSequence path, @Nullable @NativeType("SDL_PathInfo *") SDL_PathInfo info) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(path, true);
            var pathEncoded = stack.getPointerAddress();
            return $.GetStoragePathInfo(storage, pathEncoded, memAddressSafe(info));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetStorageSpaceRemaining ] ---

    /** {@code Uint64 SDL_GetStorageSpaceRemaining(SDL_Storage * storage)} */
    public static @NativeType("Uint64") long SDL_GetStorageSpaceRemaining(@NativeType("SDL_Storage *") long storage) {
        return $.GetStorageSpaceRemaining(storage);
    }

    // --- [ SDL_GlobStorageDirectory ] ---

    /** {@code char ** SDL_GlobStorageDirectory(SDL_Storage * storage, char const * path, char const * pattern, SDL_GlobFlags flags, int * count)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GlobStorageDirectory(@NativeType("SDL_Storage *") long storage, @Nullable @NativeType("char const *") ByteBuffer path, @Nullable @NativeType("char const *") ByteBuffer pattern, @NativeType("SDL_GlobFlags") int flags) {
        if (CHECKS) {
            checkNT1Safe(path);
            checkNT1Safe(pattern);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GlobStorageDirectory(storage, memAddressSafe(path), memAddressSafe(pattern), flags, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code char ** SDL_GlobStorageDirectory(SDL_Storage * storage, char const * path, char const * pattern, SDL_GlobFlags flags, int * count)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GlobStorageDirectory(@NativeType("SDL_Storage *") long storage, @Nullable @NativeType("char const *") CharSequence path, @Nullable @NativeType("char const *") CharSequence pattern, @NativeType("SDL_GlobFlags") int flags) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var count = stack.callocInt(1);
            stack.nUTF8Safe(path, true);
            var pathEncoded = path == null ? NULL : stack.getPointerAddress();
            stack.nUTF8Safe(pattern, true);
            var patternEncoded = pattern == null ? NULL : stack.getPointerAddress();
            var __result = $.GlobStorageDirectory(storage, pathEncoded, patternEncoded, flags, memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void SDL_INIT_INTERFACE(SDL_StorageInterface * iface)} */
    public static void SDL_INIT_INTERFACE(SDL_StorageInterface iface) {
        iface.clear();
        iface.version(SDL_StorageInterface.SIZEOF);
    }

}