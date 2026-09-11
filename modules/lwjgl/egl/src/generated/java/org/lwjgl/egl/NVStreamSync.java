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

public class NVStreamSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateStreamSyncNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int type, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int
        EGL_SYNC_TYPE_KHR     = 0x30F7,
        EGL_SYNC_NEW_FRAME_NV = 0x321F;

    protected NVStreamSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateStreamSyncNV ] ---

    /** {@code EGLSyncKHR eglCreateStreamSyncNV(EGLDisplay dpy, EGLStreamKHR stream, EGLenum type, EGLint const * attrib_list)} */
    public static long neglCreateStreamSyncNV(long dpy, long stream, int type, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateStreamSyncNV;
        return $.CreateStreamSyncNV(__functionAddress, dpy, stream, type, attrib_list);
    }

    /** {@code EGLSyncKHR eglCreateStreamSyncNV(EGLDisplay dpy, EGLStreamKHR stream, EGLenum type, EGLint const * attrib_list)} */
    public static @NativeType("EGLSyncKHR") long eglCreateStreamSyncNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int type, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateStreamSyncNV(dpy, stream, type, memAddressSafe(attrib_list));
    }

}