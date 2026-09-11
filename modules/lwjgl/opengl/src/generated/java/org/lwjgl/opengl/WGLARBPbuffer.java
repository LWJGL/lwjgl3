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

public class WGLARBPbuffer {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long CreatePbufferARB(MemorySegment __functionAddress, @FFMPointer long hdc, int pixelFormat, int width, int height, @FFMNullable @FFMPointer long attribList);
        @FFMPointer long GetPbufferDCARB(MemorySegment __functionAddress, @FFMPointer long pbuffer);
        int ReleasePbufferDCARB(MemorySegment __functionAddress, @FFMPointer long pbuffer, @FFMPointer long hdc);
        @FFMBooleanInt boolean DestroyPbufferARB(MemorySegment __functionAddress, @FFMPointer long pbuffer);
        @FFMBooleanInt boolean QueryPbufferARB(MemorySegment __functionAddress, @FFMPointer long pbuffer, int attribute, @FFMPointer long value);
    }

    public static final int WGL_DRAW_TO_PBUFFER_ARB = 0x202D;

    public static final int
        WGL_MAX_PBUFFER_PIXELS_ARB = 0x202E,
        WGL_MAX_PBUFFER_WIDTH_ARB  = 0x202F,
        WGL_MAX_PBUFFER_HEIGHT_ARB = 0x2030;

    public static final int WGL_PBUFFER_LARGEST_ARB = 0x2033;

    public static final int
        WGL_PBUFFER_WIDTH_ARB  = 0x2034,
        WGL_PBUFFER_HEIGHT_ARB = 0x2035,
        WGL_PBUFFER_LOST_ARB   = 0x2036;

    protected WGLARBPbuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglCreatePbufferARB ] ---

    /** {@code HPBUFFERARB wglCreatePbufferARB(HDC hdc, int pixelFormat, int width, int height, int const * attribList)} */
    public static long nwglCreatePbufferARB(long hdc, int pixelFormat, int width, int height, long attribList) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreatePbufferARB;
        return $.CreatePbufferARB(__functionAddress, hdc, pixelFormat, width, height, attribList);
    }

    /** {@code HPBUFFERARB wglCreatePbufferARB(HDC hdc, int pixelFormat, int width, int height, int const * attribList)} */
    public static @NativeType("HPBUFFERARB") long wglCreatePbufferARB(@NativeType("HDC") long hdc, int pixelFormat, int width, int height, @Nullable @NativeType("int const *") IntBuffer attribList) {
        if (CHECKS) {
            checkNTSafe(attribList);
        }
        return nwglCreatePbufferARB(hdc, pixelFormat, width, height, memAddressSafe(attribList));
    }

    // --- [ wglGetPbufferDCARB ] ---

    /** {@code HDC wglGetPbufferDCARB(HPBUFFERARB pbuffer)} */
    public static @NativeType("HDC") long wglGetPbufferDCARB(@NativeType("HPBUFFERARB") long pbuffer) {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetPbufferDCARB;
        return $.GetPbufferDCARB(__functionAddress, pbuffer);
    }

    // --- [ wglReleasePbufferDCARB ] ---

    /** {@code int wglReleasePbufferDCARB(HPBUFFERARB pbuffer, HDC hdc)} */
    public static int wglReleasePbufferDCARB(@NativeType("HPBUFFERARB") long pbuffer, @NativeType("HDC") long hdc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglReleasePbufferDCARB;
        return $.ReleasePbufferDCARB(__functionAddress, pbuffer, hdc);
    }

    // --- [ wglDestroyPbufferARB ] ---

    /** {@code BOOL wglDestroyPbufferARB(HPBUFFERARB pbuffer)} */
    public static @NativeType("BOOL") boolean wglDestroyPbufferARB(@NativeType("HPBUFFERARB") long pbuffer) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDestroyPbufferARB;
        return $.DestroyPbufferARB(__functionAddress, pbuffer);
    }

    // --- [ wglQueryPbufferARB ] ---

    /** {@code BOOL wglQueryPbufferARB(HPBUFFERARB pbuffer, int attribute, int * value)} */
    public static int nwglQueryPbufferARB(long pbuffer, int attribute, long value) {
        var __functionAddress = GL.getCapabilitiesWGL().wglQueryPbufferARB;
        return $.QueryPbufferARB(__functionAddress, pbuffer, attribute, value) ? 1 : 0;
    }

    /** {@code BOOL wglQueryPbufferARB(HPBUFFERARB pbuffer, int attribute, int * value)} */
    public static @NativeType("BOOL") boolean wglQueryPbufferARB(@NativeType("HPBUFFERARB") long pbuffer, int attribute, @NativeType("int *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return nwglQueryPbufferARB(pbuffer, attribute, memAddress(value)) != 0;
    }

}