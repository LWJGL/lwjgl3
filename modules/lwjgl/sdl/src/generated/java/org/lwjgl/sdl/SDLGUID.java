/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLGUID {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        void GUIDToString(@FFMByValue SDL_GUID.FFM guid, @FFMPointer long pszGUID, int cbGUID);
        @FFMByValue SDL_GUID.FFM StringToGUID(SegmentAllocator __allocator, @FFMPointer long pchGUID);
    }

    protected SDLGUID() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_GUIDToString ] ---

    /** {@code void SDL_GUIDToString(SDL_GUID guid, char * pszGUID, int cbGUID)} */
    public static void nSDL_GUIDToString(long guid, long pszGUID, int cbGUID) {
        $.GUIDToString(SDL_GUID.$.ofAddress(guid), pszGUID, cbGUID);
    }

    /** {@code void SDL_GUIDToString(SDL_GUID guid, char * pszGUID, int cbGUID)} */
    public static void SDL_GUIDToString(SDL_GUID guid, @NativeType("char *") ByteBuffer pszGUID) {
        if (CHECKS) {
            check(pszGUID, 33);
        }
        nSDL_GUIDToString(guid.address(), memAddress(pszGUID), pszGUID.remaining());
    }

    // --- [ SDL_StringToGUID ] ---

    /** {@code SDL_GUID SDL_StringToGUID(char const * pchGUID)} */
    public static void nSDL_StringToGUID(long pchGUID, long __result) {
        $.StringToGUID((__size, _) -> MemorySegment.ofAddress(__result).reinterpret(__size), pchGUID);
    }

    /** {@code SDL_GUID SDL_StringToGUID(char const * pchGUID)} */
    public static SDL_GUID SDL_StringToGUID(@NativeType("char const *") ByteBuffer pchGUID, SDL_GUID __result) {
        if (CHECKS) {
            checkNT1(pchGUID);
        }
        nSDL_StringToGUID(memAddress(pchGUID), __result.address());
        return __result;
    }

    /** {@code SDL_GUID SDL_StringToGUID(char const * pchGUID)} */
    public static SDL_GUID SDL_StringToGUID(@NativeType("char const *") CharSequence pchGUID, SDL_GUID __result) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(pchGUID, true);
            var pchGUIDEncoded = stack.getPointerAddress();
            nSDL_StringToGUID(pchGUIDEncoded, __result.address());
            return __result;
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}