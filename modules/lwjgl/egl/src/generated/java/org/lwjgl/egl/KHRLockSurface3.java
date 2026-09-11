/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRLockSurface3 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean LockSurfaceKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean UnlockSurfaceKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface);
        @FFMBooleanInt boolean QuerySurface64KHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int attribute, @FFMPointer long value);
    }

    public static final int
        EGL_READ_SURFACE_BIT_KHR              = 0x1,
        EGL_WRITE_SURFACE_BIT_KHR             = 0x2,
        EGL_LOCK_SURFACE_BIT_KHR              = 0x80,
        EGL_OPTIMAL_FORMAT_BIT_KHR            = 0x100,
        EGL_MATCH_FORMAT_KHR                  = 0x3043,
        EGL_FORMAT_RGB_565_EXACT_KHR          = 0x30C0,
        EGL_FORMAT_RGB_565_KHR                = 0x30C1,
        EGL_FORMAT_RGBA_8888_EXACT_KHR        = 0x30C2,
        EGL_FORMAT_RGBA_8888_KHR              = 0x30C3,
        EGL_MAP_PRESERVE_PIXELS_KHR           = 0x30C4,
        EGL_LOCK_USAGE_HINT_KHR               = 0x30C5,
        EGL_BITMAP_PITCH_KHR                  = 0x30C7,
        EGL_BITMAP_ORIGIN_KHR                 = 0x30C8,
        EGL_BITMAP_PIXEL_RED_OFFSET_KHR       = 0x30C9,
        EGL_BITMAP_PIXEL_GREEN_OFFSET_KHR     = 0x30CA,
        EGL_BITMAP_PIXEL_BLUE_OFFSET_KHR      = 0x30CB,
        EGL_BITMAP_PIXEL_ALPHA_OFFSET_KHR     = 0x30CC,
        EGL_BITMAP_PIXEL_LUMINANCE_OFFSET_KHR = 0x30CD,
        EGL_BITMAP_PIXEL_SIZE_KHR             = 0x3110,
        EGL_BITMAP_POINTER_KHR                = 0x30C6,
        EGL_LOWER_LEFT_KHR                    = 0x30CE,
        EGL_UPPER_LEFT_KHR                    = 0x30CF;

    protected KHRLockSurface3() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglLockSurfaceKHR ] ---

    /** {@code EGLBoolean eglLockSurfaceKHR(EGLDisplay dpy, EGLSurface surface, EGLint const * attrib_list)} */
    public static int neglLockSurfaceKHR(long dpy, long surface, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglLockSurfaceKHR;
        return $.LockSurfaceKHR(__functionAddress, dpy, surface, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglLockSurfaceKHR(EGLDisplay dpy, EGLSurface surface, EGLint const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglLockSurfaceKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglLockSurfaceKHR(dpy, surface, memAddressSafe(attrib_list)) != 0;
    }

    // --- [ eglUnlockSurfaceKHR ] ---

    /** {@code EGLBoolean eglUnlockSurfaceKHR(EGLDisplay dpy, EGLSurface surface)} */
    public static @NativeType("EGLBoolean") boolean eglUnlockSurfaceKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface) {
        var __functionAddress = EGL.getCapabilities().eglUnlockSurfaceKHR;
        return $.UnlockSurfaceKHR(__functionAddress, dpy, surface);
    }

    // --- [ eglQuerySurface64KHR ] ---

    /** {@code EGLBoolean eglQuerySurface64KHR(EGLDisplay dpy, EGLSurface surface, EGLint attribute, EGLAttribKHR * value)} */
    public static int neglQuerySurface64KHR(long dpy, long surface, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQuerySurface64KHR;
        return $.QuerySurface64KHR(__functionAddress, dpy, surface, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQuerySurface64KHR(EGLDisplay dpy, EGLSurface surface, EGLint attribute, EGLAttribKHR * value)} */
    public static @NativeType("EGLBoolean") boolean eglQuerySurface64KHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int attribute, @NativeType("EGLAttribKHR *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQuerySurface64KHR(dpy, surface, attribute, memAddress(value)) != 0;
    }

}