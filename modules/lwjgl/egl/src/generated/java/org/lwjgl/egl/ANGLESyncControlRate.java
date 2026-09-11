/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANGLESyncControlRate {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean GetMscRateANGLE(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, @FFMPointer long numerator, @FFMPointer long denominator);
    }

    protected ANGLESyncControlRate() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetMscRateANGLE ] ---

    /** {@code EGLBoolean eglGetMscRateANGLE(EGLDisplay dpy, EGLSurface surface, int32_t * numerator, int32_t * denominator)} */
    public static int neglGetMscRateANGLE(long dpy, long surface, long numerator, long denominator) {
        var __functionAddress = EGL.getCapabilities().eglGetMscRateANGLE;
        return $.GetMscRateANGLE(__functionAddress, dpy, surface, numerator, denominator) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetMscRateANGLE(EGLDisplay dpy, EGLSurface surface, int32_t * numerator, int32_t * denominator)} */
    public static @NativeType("EGLBoolean") boolean eglGetMscRateANGLE(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("int32_t *") IntBuffer numerator, @NativeType("int32_t *") IntBuffer denominator) {
        if (CHECKS) {
            check(numerator, 1);
            check(denominator, 1);
        }
        return neglGetMscRateANGLE(dpy, surface, memAddress(numerator), memAddress(denominator)) != 0;
    }

}