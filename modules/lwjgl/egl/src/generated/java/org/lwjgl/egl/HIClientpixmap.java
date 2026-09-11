/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class HIClientpixmap {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreatePixmapSurfaceHI(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long pixmap);
    }

    public static final int EGL_CLIENT_PIXMAP_POINTER_HI = 0x8F74;

    protected HIClientpixmap() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreatePixmapSurfaceHI ] ---

    /** {@code EGLSurface eglCreatePixmapSurfaceHI(EGLDisplay dpy, EGLConfig config, struct EGLClientPixmapHI * pixmap)} */
    public static long neglCreatePixmapSurfaceHI(long dpy, long config, long pixmap) {
        var __functionAddress = EGL.getCapabilities().eglCreatePixmapSurfaceHI;
        if (CHECKS) {
            EGLClientPixmapHI.validate(pixmap);
        }
        return $.CreatePixmapSurfaceHI(__functionAddress, dpy, config, pixmap);
    }

    /** {@code EGLSurface eglCreatePixmapSurfaceHI(EGLDisplay dpy, EGLConfig config, struct EGLClientPixmapHI * pixmap)} */
    public static @NativeType("EGLSurface") long eglCreatePixmapSurfaceHI(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("struct EGLClientPixmapHI *") EGLClientPixmapHI pixmap) {
        return neglCreatePixmapSurfaceHI(dpy, config, pixmap.address());
    }

}