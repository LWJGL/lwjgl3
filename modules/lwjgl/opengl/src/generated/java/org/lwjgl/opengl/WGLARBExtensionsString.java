/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLARBExtensionsString {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long GetExtensionsStringARB(MemorySegment __functionAddress, @FFMPointer long hdc);
    }

    protected WGLARBExtensionsString() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglGetExtensionsStringARB ] ---

    /** {@code char const * wglGetExtensionsStringARB(HDC hdc)} */
    public static long nwglGetExtensionsStringARB(long hdc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetExtensionsStringARB;
        return $.GetExtensionsStringARB(__functionAddress, hdc);
    }

    /** {@code char const * wglGetExtensionsStringARB(HDC hdc)} */
    public static @Nullable @NativeType("char const *") String wglGetExtensionsStringARB(@NativeType("HDC") long hdc) {
        var __result = nwglGetExtensionsStringARB(hdc);
        return memASCIISafe(__result);
    }

}