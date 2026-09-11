/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.linux;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class DynamicLinkLoader {

    private static final SymbolLookup LOOKUP = dlfcn();

    static final FFMConfig LIBRARY_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(LOOKUP).build();

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        @FFMPointer long dlopen(@FFMNullable @FFMPointer long filename, int mode);
        @FFMPointer long dlerror();
        @FFMPointer long dlsym(@FFMNullable @FFMPointer long handle, @FFMPointer long name);
        int dlclose(@FFMPointer long handle);
        int dlinfo(@FFMPointer long handle, int request, @FFMPointer long info);
    }

    public static final int
        RTLD_LAZY         = 0x1,
        RTLD_NOW          = 0x2,
        RTLD_BINDING_MASK = 0x3,
        RTLD_NOLOAD       = 0x4,
        RTLD_DEEPBIND     = 0x8;

    public static final int
        RTLD_GLOBAL   = 0x100,
        RTLD_LOCAL    = 0,
        RTLD_NODELETE = 0x1000;

    public static final int RTLD_DI_LINKMAP = 2;

    protected DynamicLinkLoader() {
        throw new UnsupportedOperationException();
    }

    // --- [ dlopen ] ---

    /** {@code void * dlopen(char const * filename, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") ByteBuffer filename, int mode) {
        if (CHECKS) {
            checkNT1Safe(filename);
        }
        return $.dlopen(memAddressSafe(filename), mode);
    }

    /** {@code void * dlopen(char const * filename, int mode)} */
    public static @NativeType("void *") long dlopen(@Nullable @NativeType("char const *") CharSequence filename, int mode) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(filename, true);
            var filenameEncoded = filename == null ? NULL : stack.getPointerAddress();
            return $.dlopen(filenameEncoded, mode);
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

    // --- [ dlinfo ] ---

    /** {@code int dlinfo(void * handle, int request, void * info)} */
    public static int dlinfo(@NativeType("void *") long handle, int request, @NativeType("void *") long info) {
        return $.dlinfo(handle, request, info);
    }

    /** glibc defines these functions in libc since 2.34, and in libdl.so.2 before that. */
    private static SymbolLookup dlfcn() {
        var libc = SymbolLookup.libraryLookup("libc.so.6", Arena.global());
        return libc.find("dlopen").isPresent()
            ? libc
            : SymbolLookup.libraryLookup("libdl.so.2", Arena.global());
    }

}