/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANGLEQuerySurfacePointer {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QuerySurfacePointerANGLE(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int attribute, @FFMPointer long value);
    }

    protected ANGLEQuerySurfacePointer() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQuerySurfacePointerANGLE ] ---

    /** {@code EGLBoolean eglQuerySurfacePointerANGLE(EGLDisplay dpy, EGLSurface surface, EGLint attribute, void ** value)} */
    public static int neglQuerySurfacePointerANGLE(long dpy, long surface, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQuerySurfacePointerANGLE;
        return $.QuerySurfacePointerANGLE(__functionAddress, dpy, surface, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQuerySurfacePointerANGLE(EGLDisplay dpy, EGLSurface surface, EGLint attribute, void ** value)} */
    public static @NativeType("EGLBoolean") boolean eglQuerySurfacePointerANGLE(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int attribute, @NativeType("void **") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQuerySurfacePointerANGLE(dpy, surface, attribute, memAddress(value)) != 0;
    }

}