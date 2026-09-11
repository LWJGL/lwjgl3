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

public class KHRStreamProducerEGLSurface {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateStreamProducerSurfaceKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long stream, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int EGL_STREAM_BIT_KHR = 0x800;

    protected KHRStreamProducerEGLSurface() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateStreamProducerSurfaceKHR ] ---

    /** {@code EGLSurface eglCreateStreamProducerSurfaceKHR(EGLDisplay dpy, EGLConfig config, EGLStreamKHR stream, EGLint const * attrib_list)} */
    public static long neglCreateStreamProducerSurfaceKHR(long dpy, long config, long stream, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateStreamProducerSurfaceKHR;
        return $.CreateStreamProducerSurfaceKHR(__functionAddress, dpy, config, stream, attrib_list);
    }

    /** {@code EGLSurface eglCreateStreamProducerSurfaceKHR(EGLDisplay dpy, EGLConfig config, EGLStreamKHR stream, EGLint const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreateStreamProducerSurfaceKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("EGLStreamKHR") long stream, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateStreamProducerSurfaceKHR(dpy, config, stream, memAddressSafe(attrib_list));
    }

}