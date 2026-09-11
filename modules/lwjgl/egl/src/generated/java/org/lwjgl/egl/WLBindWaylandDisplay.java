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

public class WLBindWaylandDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean BindWaylandDisplayWL(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long display);
        @FFMBooleanInt boolean UnbindWaylandDisplayWL(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long display);
        @FFMBooleanInt boolean QueryWaylandBufferWL(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long buffer, int attribute, @FFMPointer long value);
    }

    protected WLBindWaylandDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglBindWaylandDisplayWL ] ---

    /** {@code EGLBoolean eglBindWaylandDisplayWL(EGLDisplay dpy, struct wl_display * display)} */
    public static @NativeType("EGLBoolean") boolean eglBindWaylandDisplayWL(@NativeType("EGLDisplay") long dpy, @NativeType("struct wl_display *") long display) {
        var __functionAddress = EGL.getCapabilities().eglBindWaylandDisplayWL;
        return $.BindWaylandDisplayWL(__functionAddress, dpy, display);
    }

    // --- [ eglUnbindWaylandDisplayWL ] ---

    /** {@code EGLBoolean eglUnbindWaylandDisplayWL(EGLDisplay dpy, struct wl_display * display)} */
    public static @NativeType("EGLBoolean") boolean eglUnbindWaylandDisplayWL(@NativeType("EGLDisplay") long dpy, @NativeType("struct wl_display *") long display) {
        var __functionAddress = EGL.getCapabilities().eglUnbindWaylandDisplayWL;
        return $.UnbindWaylandDisplayWL(__functionAddress, dpy, display);
    }

    // --- [ eglQueryWaylandBufferWL ] ---

    /** {@code EGLBoolean eglQueryWaylandBufferWL(EGLDisplay dpy, struct wl_resource * buffer, EGLint attribute, EGLint * value)} */
    public static int neglQueryWaylandBufferWL(long dpy, long buffer, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryWaylandBufferWL;
        return $.QueryWaylandBufferWL(__functionAddress, dpy, buffer, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryWaylandBufferWL(EGLDisplay dpy, struct wl_resource * buffer, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryWaylandBufferWL(@NativeType("EGLDisplay") long dpy, @NativeType("struct wl_resource *") long buffer, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryWaylandBufferWL(dpy, buffer, attribute, memAddress(value)) != 0;
    }

}