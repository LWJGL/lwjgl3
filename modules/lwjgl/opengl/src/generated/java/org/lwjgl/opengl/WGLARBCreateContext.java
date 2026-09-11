/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLARBCreateContext {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long CreateContextAttribsARB(MemorySegment __functionAddress, @FFMPointer long hdc, @FFMNullable @FFMPointer long shareContext, @FFMNullable @FFMPointer long attribList);
    }

    public static final int
        WGL_CONTEXT_MAJOR_VERSION_ARB = 0x2091,
        WGL_CONTEXT_MINOR_VERSION_ARB = 0x2092,
        WGL_CONTEXT_LAYER_PLANE_ARB   = 0x2093,
        WGL_CONTEXT_FLAGS_ARB         = 0x2094;

    public static final int
        WGL_CONTEXT_DEBUG_BIT_ARB              = 0x1,
        WGL_CONTEXT_FORWARD_COMPATIBLE_BIT_ARB = 0x2;

    public static final int ERROR_INVALID_VERSION_ARB = 0x2095;

    protected WGLARBCreateContext() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglCreateContextAttribsARB ] ---

    /** {@code HGLRC wglCreateContextAttribsARB(HDC hdc, HGLRC shareContext, int const * attribList)} */
    public static long nwglCreateContextAttribsARB(long hdc, long shareContext, long attribList) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreateContextAttribsARB;
        return $.CreateContextAttribsARB(__functionAddress, hdc, shareContext, attribList);
    }

    /** {@code HGLRC wglCreateContextAttribsARB(HDC hdc, HGLRC shareContext, int const * attribList)} */
    public static @NativeType("HGLRC") long wglCreateContextAttribsARB(@NativeType("HDC") long hdc, @NativeType("HGLRC") long shareContext, @Nullable @NativeType("int const *") IntBuffer attribList) {
        if (CHECKS) {
            checkNTSafe(attribList);
        }
        return nwglCreateContextAttribsARB(hdc, shareContext, memAddressSafe(attribList));
    }

}