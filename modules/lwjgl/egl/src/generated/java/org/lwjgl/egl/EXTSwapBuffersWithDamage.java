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

public class EXTSwapBuffersWithDamage {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean SwapBuffersWithDamageEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, @FFMNullable @FFMPointer long rects, int n_rects);
    }

    protected EXTSwapBuffersWithDamage() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglSwapBuffersWithDamageEXT ] ---

    /** {@code EGLBoolean eglSwapBuffersWithDamageEXT(EGLDisplay dpy, EGLSurface surface, EGLint * rects, EGLint n_rects)} */
    public static int neglSwapBuffersWithDamageEXT(long dpy, long surface, long rects, int n_rects) {
        var __functionAddress = EGL.getCapabilities().eglSwapBuffersWithDamageEXT;
        return $.SwapBuffersWithDamageEXT(__functionAddress, dpy, surface, rects, n_rects) ? 1 : 0;
    }

    /** {@code EGLBoolean eglSwapBuffersWithDamageEXT(EGLDisplay dpy, EGLSurface surface, EGLint * rects, EGLint n_rects)} */
    public static @NativeType("EGLBoolean") boolean eglSwapBuffersWithDamageEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @Nullable @NativeType("EGLint *") IntBuffer rects) {
        return neglSwapBuffersWithDamageEXT(dpy, surface, memAddressSafe(rects), remainingSafe(rects)) != 0;
    }

}