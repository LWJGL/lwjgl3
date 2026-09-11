/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.freebsd;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class DynamicLinkLoader {

    public static final Binding $ = ffmGenerate(Binding.class, CoreNative.LIBRARY_CONFIG);

    @FFMPrefix("lwjgl_DynamicLinkLoader_")
    public interface Binding {
        @FFMAddress @FFMPointer long dlopen(@FFMNullable @FFMPointer long filename, int mode);
        @FFMAddress @FFMPointer long dlerror();
        @FFMAddress @FFMPointer long dlsym(@FFMPointer long handle, @FFMPointer long name);
        @FFMAddress int dlclose(@FFMPointer long handle);
        @FFMAddress int dlinfo(@FFMPointer long handle, int request, @FFMPointer long info);
    }

    public static final int
        RTLD_LAZY     = 1,
        RTLD_NOW      = 2,
        RTLD_MODEMASK = 0x3,
        RTLD_GLOBAL   = 0x100,
        RTLD_LOCAL    = 0,
        RTLD_TRACE    = 0x200,
        RTLD_NODELETE = 0x1000,
        RTLD_NOLOAD   = 0x2000,
        RTLD_DEEPBIND = 0x4000;

    public static final int RTLD_DI_LINKMAP = 2;

    protected DynamicLinkLoader() {
        throw new UnsupportedOperationException();
    }

    // --- [ dlopen ] ---

    /** {@code void * dlopen(char const * filename, int mode)} */
    public static long ndlopen(long filename, int mode) {
        return $.dlopen(filename, mode);
    }

    /** {@code void * dlopen(char const * filename, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") ByteBuffer filename, int mode) {
        if (CHECKS) {
            checkNT1Safe(filename);
        }
        return ndlopen(memAddressSafe(filename), mode);
    }

    /** {@code void * dlopen(char const * filename, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") CharSequence filename, int mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(filename, true);
            var filenameEncoded = filename == null ? NULL : stack.getPointerAddress();
            return ndlopen(filenameEncoded, mode);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ dlerror ] ---

    /** {@code char * dlerror(void)} */
    public static long ndlerror() {
        return $.dlerror();
    }

    /** {@code char * dlerror(void)} */
    public static @Nullable @NativeType("char *") String dlerror() {
        var __result = ndlerror();
        return memUTF8Safe(__result);
    }

    // --- [ dlsym ] ---

    /** {@code void * dlsym(void * handle, char const * name)} */
    public static long ndlsym(long handle, long name) {
        return $.dlsym(handle, name);
    }

    /** {@code void * dlsym(void * handle, char const * name)} */
    public static @NativeType("void *") long dlsym(@NativeType("void *") long handle, @NativeType("char const *") ByteBuffer name) {
        if (CHECKS) {
            checkNT1(name);
        }
        return ndlsym(handle, memAddress(name));
    }

    /** {@code void * dlsym(void * handle, char const * name)} */
    public static @NativeType("void *") long dlsym(@NativeType("void *") long handle, @NativeType("char const *") CharSequence name) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return ndlsym(handle, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ dlclose ] ---

    /** {@code int dlclose(void * handle)} */
    public static int ndlclose(long handle) {
        return $.dlclose(handle);
    }

    /** {@code int dlclose(void * handle)} */
    public static int dlclose(@NativeType("void *") long handle) {
        return ndlclose(handle);
    }

    // --- [ dlinfo ] ---

    /** {@code int dlinfo(void * handle, int request, void * info)} */
    public static int ndlinfo(long handle, int request, long info) {
        return $.dlinfo(handle, request, info);
    }

    /** {@code int dlinfo(void * handle, int request, void * info)} */
    public static int dlinfo(@NativeType("void *") long handle, int request, @NativeType("void *") long info) {
        return ndlinfo(handle, request, info);
    }

}