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

public class KHRStreamFIFO {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryStreamTimeKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, @FFMPointer long value);
    }

    public static final int
        EGL_STREAM_FIFO_LENGTH_KHR   = 0x31FC,
        EGL_STREAM_TIME_NOW_KHR      = 0x31FD,
        EGL_STREAM_TIME_CONSUMER_KHR = 0x31FE,
        EGL_STREAM_TIME_PRODUCER_KHR = 0x31FF;

    protected KHRStreamFIFO() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryStreamTimeKHR ] ---

    /** {@code EGLBoolean eglQueryStreamTimeKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLTimeKHR * value)} */
    public static int neglQueryStreamTimeKHR(long dpy, long stream, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryStreamTimeKHR;
        return $.QueryStreamTimeKHR(__functionAddress, dpy, stream, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryStreamTimeKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLTimeKHR * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryStreamTimeKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLTimeKHR *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryStreamTimeKHR(dpy, stream, attribute, memAddress(value)) != 0;
    }

}