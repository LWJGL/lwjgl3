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

public class KHRSwapBuffersWithDamage {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean SwapBuffersWithDamageKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, @FFMNullable @FFMPointer long rects, int n_rects);
    }

    protected KHRSwapBuffersWithDamage() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglSwapBuffersWithDamageKHR ] ---

    /** {@code EGLBoolean eglSwapBuffersWithDamageKHR(EGLDisplay dpy, EGLSurface surface, EGLint * rects, EGLint n_rects)} */
    public static int neglSwapBuffersWithDamageKHR(long dpy, long surface, long rects, int n_rects) {
        var __functionAddress = EGL.getCapabilities().eglSwapBuffersWithDamageKHR;
        return $.SwapBuffersWithDamageKHR(__functionAddress, dpy, surface, rects, n_rects) ? 1 : 0;
    }

    /** {@code EGLBoolean eglSwapBuffersWithDamageKHR(EGLDisplay dpy, EGLSurface surface, EGLint * rects, EGLint n_rects)} */
    public static @NativeType("EGLBoolean") boolean eglSwapBuffersWithDamageKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @Nullable @NativeType("EGLint *") IntBuffer rects) {
        return neglSwapBuffersWithDamageKHR(dpy, surface, memAddressSafe(rects), remainingSafe(rects)) != 0;
    }

}