/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class EGL11 extends EGL10 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean BindTexImage(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int buffer);
        @FFMBooleanInt boolean ReleaseTexImage(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int buffer);
        @FFMBooleanInt boolean SurfaceAttrib(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int attribute, int value);
        @FFMBooleanInt boolean SwapInterval(MemorySegment __functionAddress, @FFMPointer long dpy, int interval);
    }

    public static final int
        EGL_BACK_BUFFER          = 0x3084,
        EGL_BIND_TO_TEXTURE_RGB  = 0x3039,
        EGL_BIND_TO_TEXTURE_RGBA = 0x303A,
        EGL_CONTEXT_LOST         = 0x300E,
        EGL_MIN_SWAP_INTERVAL    = 0x303B,
        EGL_MAX_SWAP_INTERVAL    = 0x303C,
        EGL_MIPMAP_TEXTURE       = 0x3082,
        EGL_MIPMAP_LEVEL         = 0x3083,
        EGL_NO_TEXTURE           = 0x305C,
        EGL_TEXTURE_2D           = 0x305F,
        EGL_TEXTURE_FORMAT       = 0x3080,
        EGL_TEXTURE_RGB          = 0x305D,
        EGL_TEXTURE_RGBA         = 0x305E,
        EGL_TEXTURE_TARGET       = 0x3081;

    protected EGL11() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglBindTexImage ] ---

    /** {@code EGLBoolean eglBindTexImage(EGLDisplay dpy, EGLSurface surface, EGLint buffer)} */
    public static @NativeType("EGLBoolean") boolean eglBindTexImage(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int buffer) {
        var __functionAddress = EGL.getCapabilities().eglBindTexImage;
        return $.BindTexImage(__functionAddress, dpy, surface, buffer);
    }

    // --- [ eglReleaseTexImage ] ---

    /** {@code EGLBoolean eglReleaseTexImage(EGLDisplay dpy, EGLSurface surface, EGLint buffer)} */
    public static @NativeType("EGLBoolean") boolean eglReleaseTexImage(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int buffer) {
        var __functionAddress = EGL.getCapabilities().eglReleaseTexImage;
        return $.ReleaseTexImage(__functionAddress, dpy, surface, buffer);
    }

    // --- [ eglSurfaceAttrib ] ---

    /** {@code EGLBoolean eglSurfaceAttrib(EGLDisplay dpy, EGLSurface surface, EGLint attribute, EGLint value)} */
    public static @NativeType("EGLBoolean") boolean eglSurfaceAttrib(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int attribute, @NativeType("EGLint") int value) {
        var __functionAddress = EGL.getCapabilities().eglSurfaceAttrib;
        return $.SurfaceAttrib(__functionAddress, dpy, surface, attribute, value);
    }

    // --- [ eglSwapInterval ] ---

    /** {@code EGLBoolean eglSwapInterval(EGLDisplay dpy, EGLint interval)} */
    public static @NativeType("EGLBoolean") boolean eglSwapInterval(@NativeType("EGLDisplay") long dpy, @NativeType("EGLint") int interval) {
        var __functionAddress = EGL.getCapabilities().eglSwapInterval;
        return $.SwapInterval(__functionAddress, dpy, interval);
    }

}