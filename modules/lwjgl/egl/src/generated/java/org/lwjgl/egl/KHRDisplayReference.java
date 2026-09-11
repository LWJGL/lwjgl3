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

public class KHRDisplayReference {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryDisplayAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, int name, @FFMPointer long value);
    }

    public static final int EGL_TRACK_REFERENCES_KHR = 0x3352;

    protected KHRDisplayReference() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryDisplayAttribKHR ] ---

    /** {@code EGLBoolean eglQueryDisplayAttribKHR(EGLDisplay dpy, EGLint name, EGLAttrib * value)} */
    public static int neglQueryDisplayAttribKHR(long dpy, int name, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryDisplayAttribKHR;
        return $.QueryDisplayAttribKHR(__functionAddress, dpy, name, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDisplayAttribKHR(EGLDisplay dpy, EGLint name, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDisplayAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLint") int name, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryDisplayAttribKHR(dpy, name, memAddress(value)) != 0;
    }

}