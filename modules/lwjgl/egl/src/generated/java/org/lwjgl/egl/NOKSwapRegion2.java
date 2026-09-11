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

public class NOKSwapRegion2 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean SwapBuffersRegion2NOK(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int numRects, @FFMNullable @FFMPointer long rects);
    }

    protected NOKSwapRegion2() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglSwapBuffersRegion2NOK ] ---

    /** {@code EGLBoolean eglSwapBuffersRegion2NOK(EGLDisplay dpy, EGLSurface surface, EGLint numRects, EGLint const * rects)} */
    public static int neglSwapBuffersRegion2NOK(long dpy, long surface, int numRects, long rects) {
        var __functionAddress = EGL.getCapabilities().eglSwapBuffersRegion2NOK;
        return $.SwapBuffersRegion2NOK(__functionAddress, dpy, surface, numRects, rects) ? 1 : 0;
    }

    /** {@code EGLBoolean eglSwapBuffersRegion2NOK(EGLDisplay dpy, EGLSurface surface, EGLint numRects, EGLint const * rects)} */
    public static @NativeType("EGLBoolean") boolean eglSwapBuffersRegion2NOK(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @Nullable @NativeType("EGLint const *") IntBuffer rects) {
        return neglSwapBuffersRegion2NOK(dpy, surface, remainingSafe(rects), memAddressSafe(rects)) != 0;
    }

}