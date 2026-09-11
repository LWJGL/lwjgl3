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

public class SDLClipboard {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean SetClipboardText(@FFMPointer long text);
        @FFMPointer long GetClipboardText();
        boolean HasClipboardText();
        boolean SetPrimarySelectionText(@FFMPointer long text);
        @FFMPointer long GetPrimarySelectionText();
        boolean HasPrimarySelectionText();
        boolean SetClipboardData(@FFMPointer long callback, @FFMPointer long cleanup, @FFMNullable @FFMPointer long userdata, @FFMPointer long mime_types, long num_mime_types);
        boolean ClearClipboardData();
        @FFMPointer long GetClipboardData(@FFMPointer long mime_type, @FFMPointer long size);
        boolean HasClipboardData(@FFMPointer long mime_type);
        @FFMPointer long GetClipboardMimeTypes(@FFMPointer long num_mime_types);
    }

    protected SDLClipboard() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_SetClipboardText ] ---

    /** {@code bool SDL_SetClipboardText(char const * text)} */
    public static @NativeType("bool") boolean SDL_SetClipboardText(@NativeType("char const *") ByteBuffer text) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.SetClipboardText(memAddress(text));
    }

    /** {@code bool SDL_SetClipboardText(char const * text)} */
    public static @NativeType("bool") boolean SDL_SetClipboardText(@NativeType("char const *") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.SetClipboardText(textEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetClipboardText ] ---

    /** {@code char * SDL_GetClipboardText(void)} */
    public static @Nullable @NativeType("char *") String SDL_GetClipboardText() {
        var __result = NULL;
        try {
            __result = $.GetClipboardText();
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    // --- [ SDL_HasClipboardText ] ---

    /** {@code bool SDL_HasClipboardText(void)} */
    public static @NativeType("bool") boolean SDL_HasClipboardText() {
        return $.HasClipboardText();
    }

    // --- [ SDL_SetPrimarySelectionText ] ---

    /** {@code bool SDL_SetPrimarySelectionText(char const * text)} */
    public static @NativeType("bool") boolean SDL_SetPrimarySelectionText(@NativeType("char const *") ByteBuffer text) {
        if (CHECKS) {
            checkNT1(text);
        }
        return $.SetPrimarySelectionText(memAddress(text));
    }

    /** {@code bool SDL_SetPrimarySelectionText(char const * text)} */
    public static @NativeType("bool") boolean SDL_SetPrimarySelectionText(@NativeType("char const *") CharSequence text) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(text, true);
            var textEncoded = stack.getPointerAddress();
            return $.SetPrimarySelectionText(textEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetPrimarySelectionText ] ---

    /** {@code char * SDL_GetPrimarySelectionText(void)} */
    public static @Nullable @NativeType("char *") String SDL_GetPrimarySelectionText() {
        var __result = NULL;
        try {
            __result = $.GetPrimarySelectionText();
            return memUTF8Safe(__result);
        } finally {
            SDLStdinc.$.free(__result);
        }
    }

    // --- [ SDL_HasPrimarySelectionText ] ---

    /** {@code bool SDL_HasPrimarySelectionText(void)} */
    public static @NativeType("bool") boolean SDL_HasPrimarySelectionText() {
        return $.HasPrimarySelectionText();
    }

    // --- [ SDL_SetClipboardData ] ---

    /** {@code bool SDL_SetClipboardData(SDL_ClipboardDataCallback callback, SDL_ClipboardCleanupCallback cleanup, void * userdata, char const * const * mime_types, size_t num_mime_types)} */
    public static @NativeType("bool") boolean SDL_SetClipboardData(SDL_ClipboardDataCallback callback, SDL_ClipboardCleanupCallback cleanup, @NativeType("void *") long userdata, @NativeType("char const * const *") PointerBuffer mime_types) {
        return $.SetClipboardData(callback.address(), cleanup.address(), userdata, memAddress(mime_types), (long)mime_types.remaining());
    }

    // --- [ SDL_ClearClipboardData ] ---

    /** {@code bool SDL_ClearClipboardData(void)} */
    public static @NativeType("bool") boolean SDL_ClearClipboardData() {
        return $.ClearClipboardData();
    }

    // --- [ SDL_GetClipboardData ] ---

    /** {@code void * SDL_GetClipboardData(char const * mime_type, size_t * size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_GetClipboardData(@NativeType("char const *") ByteBuffer mime_type) {
        if (CHECKS) {
            checkNT1(mime_type);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var size = stack.callocPointer(1);
        try {
            var __result = $.GetClipboardData(memAddress(mime_type), memAddress(size));
            return memByteBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void * SDL_GetClipboardData(char const * mime_type, size_t * size)} */
    public static @Nullable @NativeType("void *") ByteBuffer SDL_GetClipboardData(@NativeType("char const *") CharSequence mime_type) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var size = stack.callocPointer(1);
            stack.nASCII(mime_type, true);
            var mime_typeEncoded = stack.getPointerAddress();
            var __result = $.GetClipboardData(mime_typeEncoded, memAddress(size));
            return memByteBufferSafe(__result, (int)size.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_HasClipboardData ] ---

    /** {@code bool SDL_HasClipboardData(char const * mime_type)} */
    public static @NativeType("bool") boolean SDL_HasClipboardData(@NativeType("char const *") ByteBuffer mime_type) {
        if (CHECKS) {
            checkNT1(mime_type);
        }
        return $.HasClipboardData(memAddress(mime_type));
    }

    /** {@code bool SDL_HasClipboardData(char const * mime_type)} */
    public static @NativeType("bool") boolean SDL_HasClipboardData(@NativeType("char const *") CharSequence mime_type) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(mime_type, true);
            var mime_typeEncoded = stack.getPointerAddress();
            return $.HasClipboardData(mime_typeEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_GetClipboardMimeTypes ] ---

    /** {@code char ** SDL_GetClipboardMimeTypes(size_t * num_mime_types)} */
    public static @Nullable @NativeType("char **") PointerBuffer SDL_GetClipboardMimeTypes() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var num_mime_types = stack.callocPointer(1);
        try {
            var __result = $.GetClipboardMimeTypes(memAddress(num_mime_types));
            return memPointerBufferSafe(__result, (int)num_mime_types.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}