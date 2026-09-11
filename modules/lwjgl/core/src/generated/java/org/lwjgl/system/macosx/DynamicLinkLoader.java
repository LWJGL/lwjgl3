/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.macosx;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class DynamicLinkLoader {

    private static final SymbolLookup LOOKUP = SymbolLookup.libraryLookup("/usr/lib/libSystem.B.dylib", Arena.global());

    static final FFMConfig LIBRARY_CONFIG = ObjCRuntime.LazyInit.BINDER_CONFIG.withSymbolLookup(LOOKUP);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        @FFMPointer long dlopen(@FFMNullable @FFMPointer long path, int mode);
        @FFMPointer long dlerror();
        @FFMPointer long dlsym(@FFMPointer long handle, @FFMPointer long name);
        int dlclose(@FFMPointer long handle);
    }

    public static final int
        RTLD_LAZY   = 0x1,
        RTLD_NOW    = 0x2,
        RTLD_LOCAL  = 0x4,
        RTLD_GLOBAL = 0x8;

    public static final int
        RTLD_NOLOAD   = 0x10,
        RTLD_NODELETE = 0x80,
        RTLD_FIRST    = 0x100;

    public static final long
        RTLD_NEXT      = 0xFFFFFFFFFFFFFFFFL,
        RTLD_DEFAULT   = 0xFFFFFFFFFFFFFFFEL,
        RTLD_SELF      = 0xFFFFFFFFFFFFFFFDL,
        RTLD_MAIN_ONLY = 0xFFFFFFFFFFFFFFFBL;

    protected DynamicLinkLoader() {
        throw new UnsupportedOperationException();
    }

    // --- [ dlopen ] ---

    /** {@code void * dlopen(char const * path, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") ByteBuffer path, int mode) {
        if (CHECKS) {
            checkNT1Safe(path);
        }
        return $.dlopen(memAddressSafe(path), mode);
    }

    /** {@code void * dlopen(char const * path, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") CharSequence path, int mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(path, true);
            var pathEncoded = path == null ? NULL : stack.getPointerAddress();
            return $.dlopen(pathEncoded, mode);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ dlerror ] ---

    /** {@code char * dlerror(void)} */
    public static @Nullable @NativeType("char *") String dlerror() {
        var __result = $.dlerror();
        return memUTF8Safe(__result);
    }

    // --- [ dlsym ] ---

    /** {@code void * dlsym(void * handle, char const * name)} */
    public static @NativeType("void *") long dlsym(@NativeType("void *") long handle, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return $.dlsym(handle, memAddress(name));
    }

    /** {@code void * dlsym(void * handle, char const * name)} */
    public static @NativeType("void *") long dlsym(@NativeType("void *") long handle, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return $.dlsym(handle, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ dlclose ] ---

    /** {@code int dlclose(void * handle)} */
    public static int dlclose(@NativeType("void *") long handle) {
        return $.dlclose(handle);
    }

}