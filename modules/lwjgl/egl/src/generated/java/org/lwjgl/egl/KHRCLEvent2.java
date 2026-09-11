/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRCLEvent2 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateSync64KHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMUnsigned int type, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int
        EGL_CL_EVENT_HANDLE_KHR        = 0x309C,
        EGL_SYNC_CL_EVENT_KHR          = 0x30FE,
        EGL_SYNC_CL_EVENT_COMPLETE_KHR = 0x30FF;

    protected KHRCLEvent2() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateSync64KHR ] ---

    /** {@code EGLSyncKHR eglCreateSync64KHR(EGLDisplay dpy, EGLenum type, EGLAttribKHR const * attrib_list)} */
    public static long neglCreateSync64KHR(long dpy, int type, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateSync64KHR;
        return $.CreateSync64KHR(__functionAddress, dpy, type, attrib_list);
    }

    /** {@code EGLSyncKHR eglCreateSync64KHR(EGLDisplay dpy, EGLenum type, EGLAttribKHR const * attrib_list)} */
    public static @NativeType("EGLSyncKHR") long eglCreateSync64KHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLenum") int type, @Nullable @NativeType("EGLAttribKHR const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateSync64KHR(dpy, type, memAddressSafe(attrib_list));
    }

}