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

public class WLCreateWaylandBufferFromImage {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateWaylandBufferFromImageWL(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image);
    }

    protected WLCreateWaylandBufferFromImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateWaylandBufferFromImageWL ] ---

    /** {@code struct wl_buffer * eglCreateWaylandBufferFromImageWL(EGLDisplay dpy, EGLImageKHR image)} */
    public static @NativeType("struct wl_buffer *") long eglCreateWaylandBufferFromImageWL(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImageKHR") long image) {
        var __functionAddress = EGL.getCapabilities().eglCreateWaylandBufferFromImageWL;
        return $.CreateWaylandBufferFromImageWL(__functionAddress, dpy, image);
    }

}