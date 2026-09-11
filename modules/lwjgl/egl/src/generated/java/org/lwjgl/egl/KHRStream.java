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

public class KHRStream {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateStreamKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroyStreamKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
        @FFMBooleanInt boolean StreamAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, int value);
        @FFMBooleanInt boolean QueryStreamKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, @FFMPointer long value);
        @FFMBooleanInt boolean QueryStreamu64KHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, @FFMPointer long value);
    }

    public static final long EGL_NO_STREAM_KHR = 0x0L;

    public static final int
        EGL_CONSUMER_LATENCY_USEC_KHR            = 0x3210,
        EGL_PRODUCER_FRAME_KHR                   = 0x3212,
        EGL_CONSUMER_FRAME_KHR                   = 0x3213,
        EGL_STREAM_STATE_KHR                     = 0x3214,
        EGL_STREAM_STATE_CREATED_KHR             = 0x3215,
        EGL_STREAM_STATE_CONNECTING_KHR          = 0x3216,
        EGL_STREAM_STATE_EMPTY_KHR               = 0x3217,
        EGL_STREAM_STATE_NEW_FRAME_AVAILABLE_KHR = 0x3218,
        EGL_STREAM_STATE_OLD_FRAME_AVAILABLE_KHR = 0x3219,
        EGL_STREAM_STATE_DISCONNECTED_KHR        = 0x321A,
        EGL_BAD_STREAM_KHR                       = 0x321B,
        EGL_BAD_STATE_KHR                        = 0x321C;

    protected KHRStream() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateStreamKHR ] ---

    /** {@code EGLStreamKHR eglCreateStreamKHR(EGLDisplay dpy, EGLint const * attrib_list)} */
    public static long neglCreateStreamKHR(long dpy, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateStreamKHR;
        return $.CreateStreamKHR(__functionAddress, dpy, attrib_list);
    }

    /** {@code EGLStreamKHR eglCreateStreamKHR(EGLDisplay dpy, EGLint const * attrib_list)} */
    public static @NativeType("EGLStreamKHR") long eglCreateStreamKHR(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateStreamKHR(dpy, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroyStreamKHR ] ---

    /** {@code EGLBoolean eglDestroyStreamKHR(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglDestroyStreamKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglDestroyStreamKHR;
        return $.DestroyStreamKHR(__functionAddress, dpy, stream);
    }

    // --- [ eglStreamAttribKHR ] ---

    /** {@code EGLBoolean eglStreamAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLint value)} */
    public static @NativeType("EGLBoolean") boolean eglStreamAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLint") int value) {
        var __functionAddress = EGL.getCapabilities().eglStreamAttribKHR;
        return $.StreamAttribKHR(__functionAddress, dpy, stream, attribute, value);
    }

    // --- [ eglQueryStreamKHR ] ---

    /** {@code EGLBoolean eglQueryStreamKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLint * value)} */
    public static int neglQueryStreamKHR(long dpy, long stream, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryStreamKHR;
        return $.QueryStreamKHR(__functionAddress, dpy, stream, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryStreamKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryStreamKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryStreamKHR(dpy, stream, attribute, memAddress(value)) != 0;
    }

    // --- [ eglQueryStreamu64KHR ] ---

    /** {@code EGLBoolean eglQueryStreamu64KHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLuint64KHR * value)} */
    public static int neglQueryStreamu64KHR(long dpy, long stream, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryStreamu64KHR;
        return $.QueryStreamu64KHR(__functionAddress, dpy, stream, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryStreamu64KHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLuint64KHR * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryStreamu64KHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLuint64KHR *") LongBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryStreamu64KHR(dpy, stream, attribute, memAddress(value)) != 0;
    }

}