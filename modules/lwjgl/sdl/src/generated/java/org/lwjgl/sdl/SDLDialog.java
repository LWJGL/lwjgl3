/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLDialog {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void ShowOpenFileDialog(@FFMPointer long callback, @FFMNullable @FFMPointer long userdata, @FFMNullable @FFMPointer long window, @FFMNullable @FFMPointer long filters, int nfilters, @FFMNullable @FFMPointer long default_location, boolean allow_many);
        void ShowSaveFileDialog(@FFMPointer long callback, @FFMNullable @FFMPointer long userdata, @FFMNullable @FFMPointer long window, @FFMNullable @FFMPointer long filters, int nfilters, @FFMNullable @FFMPointer long default_location);
        void ShowOpenFolderDialog(@FFMPointer long callback, @FFMNullable @FFMPointer long userdata, @FFMNullable @FFMPointer long window, @FFMNullable @FFMPointer long default_location, boolean allow_many);
        void ShowFileDialogWithProperties(@FFMUnsigned int type, @FFMPointer long callback, @FFMNullable @FFMPointer long userdata, @FFMUnsigned int props);
    }

    public static final String
        SDL_PROP_FILE_DIALOG_FILTERS_POINTER = "SDL.filedialog.filters",
        SDL_PROP_FILE_DIALOG_NFILTERS_NUMBER = "SDL.filedialog.nfilters",
        SDL_PROP_FILE_DIALOG_WINDOW_POINTER  = "SDL.filedialog.window",
        SDL_PROP_FILE_DIALOG_LOCATION_STRING = "SDL.filedialog.location",
        SDL_PROP_FILE_DIALOG_MANY_BOOLEAN    = "SDL.filedialog.many",
        SDL_PROP_FILE_DIALOG_TITLE_STRING    = "SDL.filedialog.title",
        SDL_PROP_FILE_DIALOG_ACCEPT_STRING   = "SDL.filedialog.accept",
        SDL_PROP_FILE_DIALOG_CANCEL_STRING   = "SDL.filedialog.cancel";

    public static final int
        SDL_FILEDIALOG_OPENFILE   = 0,
        SDL_FILEDIALOG_SAVEFILE   = 1,
        SDL_FILEDIALOG_OPENFOLDER = 2;

    protected SDLDialog() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_ShowOpenFileDialog ] ---

    /** {@code void SDL_ShowOpenFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location, bool allow_many)} */
    public static void nSDL_ShowOpenFileDialog(long callback, long userdata, long window, long filters, int nfilters, long default_location, boolean allow_many) {
        if (CHECKS) {
            if (filters != NULL) {
                Struct.validate(filters, nfilters, SDL_DialogFileFilter.SIZEOF, SDL_DialogFileFilter::validate);
            }
        }
        $.ShowOpenFileDialog(callback, userdata, window, filters, nfilters, default_location, allow_many);
    }

    /** {@code void SDL_ShowOpenFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location, bool allow_many)} */
    public static void SDL_ShowOpenFileDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @NativeType("SDL_DialogFileFilter const *") SDL_DialogFileFilter.@Nullable Buffer filters, @Nullable @NativeType("char const *") ByteBuffer default_location, @NativeType("bool") boolean allow_many) {
        if (CHECKS) {
            checkNT1Safe(default_location);
        }
        nSDL_ShowOpenFileDialog(callback.address(), userdata, window, memAddressSafe(filters), remainingSafe(filters), memAddressSafe(default_location), allow_many);
    }

    /** {@code void SDL_ShowOpenFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location, bool allow_many)} */
    public static void SDL_ShowOpenFileDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @NativeType("SDL_DialogFileFilter const *") SDL_DialogFileFilter.@Nullable Buffer filters, @Nullable @NativeType("char const *") CharSequence default_location, @NativeType("bool") boolean allow_many) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(default_location, true);
            var default_locationEncoded = default_location == null ? NULL : stack.getPointerAddress();
            nSDL_ShowOpenFileDialog(callback.address(), userdata, window, memAddressSafe(filters), remainingSafe(filters), default_locationEncoded, allow_many);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ShowSaveFileDialog ] ---

    /** {@code void SDL_ShowSaveFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location)} */
    public static void nSDL_ShowSaveFileDialog(long callback, long userdata, long window, long filters, int nfilters, long default_location) {
        if (CHECKS) {
            if (filters != NULL) {
                Struct.validate(filters, nfilters, SDL_DialogFileFilter.SIZEOF, SDL_DialogFileFilter::validate);
            }
        }
        $.ShowSaveFileDialog(callback, userdata, window, filters, nfilters, default_location);
    }

    /** {@code void SDL_ShowSaveFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location)} */
    public static void SDL_ShowSaveFileDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @NativeType("SDL_DialogFileFilter const *") SDL_DialogFileFilter.@Nullable Buffer filters, @Nullable @NativeType("char const *") ByteBuffer default_location) {
        if (CHECKS) {
            checkNT1Safe(default_location);
        }
        nSDL_ShowSaveFileDialog(callback.address(), userdata, window, memAddressSafe(filters), remainingSafe(filters), memAddressSafe(default_location));
    }

    /** {@code void SDL_ShowSaveFileDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, SDL_DialogFileFilter const * filters, int nfilters, char const * default_location)} */
    public static void SDL_ShowSaveFileDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @NativeType("SDL_DialogFileFilter const *") SDL_DialogFileFilter.@Nullable Buffer filters, @Nullable @NativeType("char const *") CharSequence default_location) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(default_location, true);
            var default_locationEncoded = default_location == null ? NULL : stack.getPointerAddress();
            nSDL_ShowSaveFileDialog(callback.address(), userdata, window, memAddressSafe(filters), remainingSafe(filters), default_locationEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ShowOpenFolderDialog ] ---

    /** {@code void SDL_ShowOpenFolderDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, char const * default_location, bool allow_many)} */
    public static void SDL_ShowOpenFolderDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @Nullable @NativeType("char const *") ByteBuffer default_location, @NativeType("bool") boolean allow_many) {
        if (CHECKS) {
            checkNT1Safe(default_location);
        }
        $.ShowOpenFolderDialog(callback.address(), userdata, window, memAddressSafe(default_location), allow_many);
    }

    /** {@code void SDL_ShowOpenFolderDialog(SDL_DialogFileCallback callback, void * userdata, SDL_Window * window, char const * default_location, bool allow_many)} */
    public static void SDL_ShowOpenFolderDialog(SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_Window *") long window, @Nullable @NativeType("char const *") CharSequence default_location, @NativeType("bool") boolean allow_many) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(default_location, true);
            var default_locationEncoded = default_location == null ? NULL : stack.getPointerAddress();
            $.ShowOpenFolderDialog(callback.address(), userdata, window, default_locationEncoded, allow_many);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_ShowFileDialogWithProperties ] ---

    /** {@code void SDL_ShowFileDialogWithProperties(SDL_FileDialogType type, SDL_DialogFileCallback callback, void * userdata, SDL_PropertiesID props)} */
    public static void SDL_ShowFileDialogWithProperties(@NativeType("SDL_FileDialogType") int type, SDL_DialogFileCallback callback, @NativeType("void *") long userdata, @NativeType("SDL_PropertiesID") int props) {
        $.ShowFileDialogWithProperties(type, callback.address(), userdata, props);
    }

}