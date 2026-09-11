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

public class NVPostSubBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean PostSubBufferNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, int x, int y, int width, int height);
    }

    public static final int EGL_POST_SUB_BUFFER_SUPPORTED_NV = 0x30BE;

    protected NVPostSubBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglPostSubBufferNV ] ---

    /** {@code EGLBoolean eglPostSubBufferNV(EGLDisplay dpy, EGLSurface surface, EGLint x, EGLint y, EGLint width, EGLint height)} */
    public static @NativeType("EGLBoolean") boolean eglPostSubBufferNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLint") int x, @NativeType("EGLint") int y, @NativeType("EGLint") int width, @NativeType("EGLint") int height) {
        var __functionAddress = EGL.getCapabilities().eglPostSubBufferNV;
        return $.PostSubBufferNV(__functionAddress, dpy, surface, x, y, width, height);
    }

}