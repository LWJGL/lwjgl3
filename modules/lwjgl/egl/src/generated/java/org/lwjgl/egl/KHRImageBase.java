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

public class KHRImageBase {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateImageKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long ctx, @FFMUnsigned int target, @FFMNullable @FFMPointer long buffer, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroyImageKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image);
    }

    public static final int EGL_IMAGE_PRESERVED_KHR = 0x30D2;

    public static final long EGL_NO_IMAGE_KHR = 0x0L;

    protected KHRImageBase() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateImageKHR ] ---

    /** {@code EGLImageKHR eglCreateImageKHR(EGLDisplay dpy, EGLContext ctx, EGLenum target, EGLClientBuffer buffer, EGLint const * attrib_list)} */
    public static long neglCreateImageKHR(long dpy, long ctx, int target, long buffer, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateImageKHR;
        return $.CreateImageKHR(__functionAddress, dpy, ctx, target, buffer, attrib_list);
    }

    /** {@code EGLImageKHR eglCreateImageKHR(EGLDisplay dpy, EGLContext ctx, EGLenum target, EGLClientBuffer buffer, EGLint const * attrib_list)} */
    public static @NativeType("EGLImageKHR") long eglCreateImageKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLContext") long ctx, @NativeType("EGLenum") int target, @NativeType("EGLClientBuffer") long buffer, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateImageKHR(dpy, ctx, target, buffer, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroyImageKHR ] ---

    /** {@code EGLBoolean eglDestroyImageKHR(EGLDisplay dpy, EGLImageKHR image)} */
    public static @NativeType("EGLBoolean") boolean eglDestroyImageKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImageKHR") long image) {
        var __functionAddress = EGL.getCapabilities().eglDestroyImageKHR;
        return $.DestroyImageKHR(__functionAddress, dpy, image);
    }

}