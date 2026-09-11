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

public class NVNativeQuery {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryNativeDisplayNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long display_id);
        @FFMBooleanInt boolean QueryNativeWindowNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surf, @FFMPointer long window);
        @FFMBooleanInt boolean QueryNativePixmapNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surf, @FFMPointer long pixmap);
    }

    protected NVNativeQuery() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryNativeDisplayNV ] ---

    /** {@code EGLBoolean eglQueryNativeDisplayNV(EGLDisplay dpy, EGLNativeDisplayType * display_id)} */
    public static int neglQueryNativeDisplayNV(long dpy, long display_id) {
        var __functionAddress = EGL.getCapabilities().eglQueryNativeDisplayNV;
        return $.QueryNativeDisplayNV(__functionAddress, dpy, display_id) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryNativeDisplayNV(EGLDisplay dpy, EGLNativeDisplayType * display_id)} */
    public static @NativeType("EGLBoolean") boolean eglQueryNativeDisplayNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLNativeDisplayType *") PointerBuffer display_id) {
        if (CHECKS) {
            check(display_id, 1);
        }
        return neglQueryNativeDisplayNV(dpy, memAddress(display_id)) != 0;
    }

    // --- [ eglQueryNativeWindowNV ] ---

    /** {@code EGLBoolean eglQueryNativeWindowNV(EGLDisplay dpy, EGLSurface surf, EGLNativeWindowType * window)} */
    public static int neglQueryNativeWindowNV(long dpy, long surf, long window) {
        var __functionAddress = EGL.getCapabilities().eglQueryNativeWindowNV;
        return $.QueryNativeWindowNV(__functionAddress, dpy, surf, window) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryNativeWindowNV(EGLDisplay dpy, EGLSurface surf, EGLNativeWindowType * window)} */
    public static @NativeType("EGLBoolean") boolean eglQueryNativeWindowNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surf, @NativeType("EGLNativeWindowType *") PointerBuffer window) {
        if (CHECKS) {
            check(window, 1);
        }
        return neglQueryNativeWindowNV(dpy, surf, memAddress(window)) != 0;
    }

    // --- [ eglQueryNativePixmapNV ] ---

    /** {@code EGLBoolean eglQueryNativePixmapNV(EGLDisplay dpy, EGLSurface surf, EGLNativePixmapType * pixmap)} */
    public static int neglQueryNativePixmapNV(long dpy, long surf, long pixmap) {
        var __functionAddress = EGL.getCapabilities().eglQueryNativePixmapNV;
        return $.QueryNativePixmapNV(__functionAddress, dpy, surf, pixmap) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryNativePixmapNV(EGLDisplay dpy, EGLSurface surf, EGLNativePixmapType * pixmap)} */
    public static @NativeType("EGLBoolean") boolean eglQueryNativePixmapNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surf, @NativeType("EGLNativePixmapType *") PointerBuffer pixmap) {
        if (CHECKS) {
            check(pixmap, 1);
        }
        return neglQueryNativePixmapNV(dpy, surf, memAddress(pixmap)) != 0;
    }

}