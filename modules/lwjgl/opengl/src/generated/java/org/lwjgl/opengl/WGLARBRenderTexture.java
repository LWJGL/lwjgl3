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

public class WGLARBRenderTexture {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean BindTexImageARB(MemorySegment __functionAddress, @FFMPointer long pbuffer, int buffer);
        @FFMBooleanInt boolean ReleaseTexImageARB(MemorySegment __functionAddress, @FFMPointer long pbuffer, int buffer);
        @FFMBooleanInt boolean SetPbufferAttribARB(MemorySegment __functionAddress, @FFMPointer long pbuffer, @FFMNullable @FFMPointer long attribList);
    }

    public static final int
        WGL_BIND_TO_TEXTURE_RGB_ARB  = 0x2070,
        WGL_BIND_TO_TEXTURE_RGBA_ARB = 0x2071;

    public static final int
        WGL_TEXTURE_FORMAT_ARB = 0x2072,
        WGL_TEXTURE_TARGET_ARB = 0x2073,
        WGL_MIPMAP_TEXTURE_ARB = 0x2074;

    public static final int
        WGL_TEXTURE_RGB_ARB  = 0x2075,
        WGL_TEXTURE_RGBA_ARB = 0x2076,
        WGL_NO_TEXTURE_ARB   = 0x2077;

    public static final int
        WGL_TEXTURE_CUBE_MAP_ARB = 0x2078,
        WGL_TEXTURE_1D_ARB       = 0x2079,
        WGL_TEXTURE_2D_ARB       = 0x207A;

    public static final int
        WGL_MIPMAP_LEVEL_ARB  = 0x207B,
        WGL_CUBE_MAP_FACE_ARB = 0x207C;

    public static final int
        WGL_TEXTURE_CUBE_MAP_POSITIVE_X_ARB = 0x207D,
        WGL_TEXTURE_CUBE_MAP_NEGATIVE_X_ARB = 0x207E,
        WGL_TEXTURE_CUBE_MAP_POSITIVE_Y_ARB = 0x207F,
        WGL_TEXTURE_CUBE_MAP_NEGATIVE_Y_ARB = 0x2080,
        WGL_TEXTURE_CUBE_MAP_POSITIVE_Z_ARB = 0x2081,
        WGL_TEXTURE_CUBE_MAP_NEGATIVE_Z_ARB = 0x2082;

    public static final int
        WGL_FRONT_LEFT_ARB  = 0x2083,
        WGL_FRONT_RIGHT_ARB = 0x2084,
        WGL_BACK_LEFT_ARB   = 0x2085,
        WGL_BACK_RIGHT_ARB  = 0x2086,
        WGL_AUX0_ARB        = 0x2087,
        WGL_AUX1_ARB        = 0x2088,
        WGL_AUX2_ARB        = 0x2089,
        WGL_AUX3_ARB        = 0x208A,
        WGL_AUX4_ARB        = 0x208B,
        WGL_AUX5_ARB        = 0x208C,
        WGL_AUX6_ARB        = 0x208D,
        WGL_AUX7_ARB        = 0x208E,
        WGL_AUX8_ARB        = 0x208F,
        WGL_AUX9_ARB        = 0x2090;

    protected WGLARBRenderTexture() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglBindTexImageARB ] ---

    /** {@code BOOL wglBindTexImageARB(HPBUFFERARB pbuffer, int buffer)} */
    public static @NativeType("BOOL") boolean wglBindTexImageARB(@NativeType("HPBUFFERARB") long pbuffer, int buffer) {
        var __functionAddress = GL.getCapabilitiesWGL().wglBindTexImageARB;
        return $.BindTexImageARB(__functionAddress, pbuffer, buffer);
    }

    // --- [ wglReleaseTexImageARB ] ---

    /** {@code BOOL wglReleaseTexImageARB(HPBUFFERARB pbuffer, int buffer)} */
    public static @NativeType("BOOL") boolean wglReleaseTexImageARB(@NativeType("HPBUFFERARB") long pbuffer, int buffer) {
        var __functionAddress = GL.getCapabilitiesWGL().wglReleaseTexImageARB;
        return $.ReleaseTexImageARB(__functionAddress, pbuffer, buffer);
    }

    // --- [ wglSetPbufferAttribARB ] ---

    /** {@code BOOL wglSetPbufferAttribARB(HPBUFFERARB pbuffer, int const * attribList)} */
    public static int nwglSetPbufferAttribARB(long pbuffer, long attribList) {
        var __functionAddress = GL.getCapabilitiesWGL().wglSetPbufferAttribARB;
        return $.SetPbufferAttribARB(__functionAddress, pbuffer, attribList) ? 1 : 0;
    }

    /** {@code BOOL wglSetPbufferAttribARB(HPBUFFERARB pbuffer, int const * attribList)} */
    public static @NativeType("BOOL") boolean wglSetPbufferAttribARB(@NativeType("HPBUFFERARB") long pbuffer, @Nullable @NativeType("int const *") IntBuffer attribList) {
        if (CHECKS) {
            checkNTSafe(attribList);
        }
        return nwglSetPbufferAttribARB(pbuffer, memAddressSafe(attribList)) != 0;
    }

}