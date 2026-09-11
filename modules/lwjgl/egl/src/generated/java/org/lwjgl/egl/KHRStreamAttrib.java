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

public class KHRStreamAttrib {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateStreamAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean SetStreamAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, long value);
        @FFMBooleanInt boolean QueryStreamAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMUnsigned int attribute, @FFMPointer long value);
        @FFMBooleanInt boolean StreamConsumerAcquireAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean StreamConsumerReleaseAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMNullable @FFMPointer long attrib_list);
    }

    protected KHRStreamAttrib() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateStreamAttribKHR ] ---

    /** {@code EGLStreamKHR eglCreateStreamAttribKHR(EGLDisplay dpy, EGLAttrib const * attrib_list)} */
    public static long neglCreateStreamAttribKHR(long dpy, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateStreamAttribKHR;
        return $.CreateStreamAttribKHR(__functionAddress, dpy, attrib_list);
    }

    /** {@code EGLStreamKHR eglCreateStreamAttribKHR(EGLDisplay dpy, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLStreamKHR") long eglCreateStreamAttribKHR(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateStreamAttribKHR(dpy, memAddressSafe(attrib_list));
    }

    // --- [ eglSetStreamAttribKHR ] ---

    /** {@code EGLBoolean eglSetStreamAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLAttrib value)} */
    public static @NativeType("EGLBoolean") boolean eglSetStreamAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLAttrib") long value) {
        var __functionAddress = EGL.getCapabilities().eglSetStreamAttribKHR;
        return $.SetStreamAttribKHR(__functionAddress, dpy, stream, attribute, value);
    }

    // --- [ eglQueryStreamAttribKHR ] ---

    /** {@code EGLBoolean eglQueryStreamAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLAttrib * value)} */
    public static int neglQueryStreamAttribKHR(long dpy, long stream, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglQueryStreamAttribKHR;
        return $.QueryStreamAttribKHR(__functionAddress, dpy, stream, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryStreamAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLenum attribute, EGLAttrib * value)} */
    public static @NativeType("EGLBoolean") boolean eglQueryStreamAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLenum") int attribute, @NativeType("EGLAttrib *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglQueryStreamAttribKHR(dpy, stream, attribute, memAddress(value)) != 0;
    }

    // --- [ eglStreamConsumerAcquireAttribKHR ] ---

    /** {@code EGLBoolean eglStreamConsumerAcquireAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static int neglStreamConsumerAcquireAttribKHR(long dpy, long stream, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerAcquireAttribKHR;
        return $.StreamConsumerAcquireAttribKHR(__functionAddress, dpy, stream, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglStreamConsumerAcquireAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerAcquireAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglStreamConsumerAcquireAttribKHR(dpy, stream, memAddressSafe(attrib_list)) != 0;
    }

    // --- [ eglStreamConsumerReleaseAttribKHR ] ---

    /** {@code EGLBoolean eglStreamConsumerReleaseAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static int neglStreamConsumerReleaseAttribKHR(long dpy, long stream, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerReleaseAttribKHR;
        return $.StreamConsumerReleaseAttribKHR(__functionAddress, dpy, stream, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglStreamConsumerReleaseAttribKHR(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerReleaseAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglStreamConsumerReleaseAttribKHR(dpy, stream, memAddressSafe(attrib_list)) != 0;
    }

}