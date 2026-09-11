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

public class EXTDisplayAlloc {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean DestroyDisplayEXT(MemorySegment __functionAddress, @FFMPointer long dpy);
    }

    public static final int EGL_ALLOC_NEW_DISPLAY_EXT = 0x3379;

    protected EXTDisplayAlloc() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglDestroyDisplayEXT ] ---

    /** {@code EGLBoolean eglDestroyDisplayEXT(EGLDisplay dpy)} */
    public static @NativeType("EGLBoolean") boolean eglDestroyDisplayEXT(@NativeType("EGLDisplay") long dpy) {
        var __functionAddress = EGL.getCapabilities().eglDestroyDisplayEXT;
        return $.DestroyDisplayEXT(__functionAddress, dpy);
    }

}