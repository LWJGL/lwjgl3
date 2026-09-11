/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTPlatformBase {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long GetPlatformDisplayEXT(MemorySegment __functionAddress, @FFMUnsigned int platform, @FFMPointer long native_display, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePlatformWindowSurfaceEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long native_window, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePlatformPixmapSurfaceEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long native_pixmap, @FFMNullable @FFMPointer long attrib_list);
    }

    protected EXTPlatformBase() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetPlatformDisplayEXT ] ---

    /** {@code EGLDisplay eglGetPlatformDisplayEXT(EGLenum platform, void * native_display, EGLint const * attrib_list)} */
    public static long neglGetPlatformDisplayEXT(int platform, long native_display, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglGetPlatformDisplayEXT;
        return $.GetPlatformDisplayEXT(__functionAddress, platform, native_display, attrib_list);
    }

    /** {@code EGLDisplay eglGetPlatformDisplayEXT(EGLenum platform, void * native_display, EGLint const * attrib_list)} */
    public static @NativeType("EGLDisplay") long eglGetPlatformDisplayEXT(@NativeType("EGLenum") int platform, @NativeType("void *") long native_display, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglGetPlatformDisplayEXT(platform, native_display, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePlatformWindowSurfaceEXT ] ---

    /** {@code EGLSurface eglCreatePlatformWindowSurfaceEXT(EGLDisplay dpy, EGLConfig config, void * native_window, EGLint const * attrib_list)} */
    public static long neglCreatePlatformWindowSurfaceEXT(long dpy, long config, long native_window, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePlatformWindowSurfaceEXT;
        return $.CreatePlatformWindowSurfaceEXT(__functionAddress, dpy, config, native_window, attrib_list);
    }

    /** {@code EGLSurface eglCreatePlatformWindowSurfaceEXT(EGLDisplay dpy, EGLConfig config, void * native_window, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePlatformWindowSurfaceEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("void *") long native_window, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePlatformWindowSurfaceEXT(dpy, config, native_window, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePlatformPixmapSurfaceEXT ] ---

    /** {@code EGLSurface eglCreatePlatformPixmapSurfaceEXT(EGLDisplay dpy, EGLConfig config, void * native_pixmap, EGLint const * attrib_list)} */
    public static long neglCreatePlatformPixmapSurfaceEXT(long dpy, long config, long native_pixmap, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePlatformPixmapSurfaceEXT;
        return $.CreatePlatformPixmapSurfaceEXT(__functionAddress, dpy, config, native_pixmap, attrib_list);
    }

    /** {@code EGLSurface eglCreatePlatformPixmapSurfaceEXT(EGLDisplay dpy, EGLConfig config, void * native_pixmap, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePlatformPixmapSurfaceEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("void *") long native_pixmap, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePlatformPixmapSurfaceEXT(dpy, config, native_pixmap, memAddressSafe(attrib_list));
    }

}