/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.egl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NVStreamConsumerEGLImage {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean StreamImageConsumerConnectNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, int num_modifiers, @FFMPointer long modifiers, @FFMNullable @FFMPointer long attrib_list);
        int QueryStreamConsumerEventNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, long timeout, @FFMPointer long event, @FFMPointer long aux);
        @FFMBooleanInt boolean StreamAcquireImageNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMPointer long pImage, @FFMPointer long sync);
        @FFMBooleanInt boolean StreamReleaseImageNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMPointer long image, @FFMPointer long sync);
    }

    public static final int EGL_STREAM_CONSUMER_IMAGE_NV = 0x3373;

    public static final int
        EGL_STREAM_IMAGE_ADD_NV       = 0x3374,
        EGL_STREAM_IMAGE_REMOVE_NV    = 0x3375,
        EGL_STREAM_IMAGE_AVAILABLE_NV = 0x3376;

    protected NVStreamConsumerEGLImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglStreamImageConsumerConnectNV ] ---

    /** {@code EGLBoolean eglStreamImageConsumerConnectNV(EGLDisplay dpy, EGLStreamKHR stream, EGLint num_modifiers, EGLuint64KHR const * modifiers, EGLAttrib const * attrib_list)} */
    public static int neglStreamImageConsumerConnectNV(long dpy, long stream, int num_modifiers, long modifiers, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglStreamImageConsumerConnectNV;
        return $.StreamImageConsumerConnectNV(__functionAddress, dpy, stream, num_modifiers, modifiers, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglStreamImageConsumerConnectNV(EGLDisplay dpy, EGLStreamKHR stream, EGLint num_modifiers, EGLuint64KHR const * modifiers, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglStreamImageConsumerConnectNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLuint64KHR const *") LongBuffer modifiers, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglStreamImageConsumerConnectNV(dpy, stream, modifiers.remaining(), memAddress(modifiers), memAddressSafe(attrib_list)) != 0;
    }

    // --- [ eglQueryStreamConsumerEventNV ] ---

    /** {@code EGLint eglQueryStreamConsumerEventNV(EGLDisplay dpy, EGLStreamKHR stream, EGLTime timeout, EGLenum * event, EGLAttrib * aux)} */
    public static int neglQueryStreamConsumerEventNV(long dpy, long stream, long timeout, long event, long aux) {
        var __functionAddress = EGL.getCapabilities().eglQueryStreamConsumerEventNV;
        return $.QueryStreamConsumerEventNV(__functionAddress, dpy, stream, timeout, event, aux);
    }

    /** {@code EGLint eglQueryStreamConsumerEventNV(EGLDisplay dpy, EGLStreamKHR stream, EGLTime timeout, EGLenum * event, EGLAttrib * aux)} */
    public static @NativeType("EGLint") int eglQueryStreamConsumerEventNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLTime") long timeout, @NativeType("EGLenum *") IntBuffer event, @NativeType("EGLAttrib *") PointerBuffer aux) {
        if (CHECKS) {
            check(event, 1);
            check(aux, 1);
        }
        return neglQueryStreamConsumerEventNV(dpy, stream, timeout, memAddress(event), memAddress(aux));
    }

    // --- [ eglStreamAcquireImageNV ] ---

    /** {@code EGLBoolean eglStreamAcquireImageNV(EGLDisplay dpy, EGLStreamKHR stream, EGLImage * pImage, EGLSync sync)} */
    public static int neglStreamAcquireImageNV(long dpy, long stream, long pImage, long sync) {
        var __functionAddress = EGL.getCapabilities().eglStreamAcquireImageNV;
        return $.StreamAcquireImageNV(__functionAddress, dpy, stream, pImage, sync) ? 1 : 0;
    }

    /** {@code EGLBoolean eglStreamAcquireImageNV(EGLDisplay dpy, EGLStreamKHR stream, EGLImage * pImage, EGLSync sync)} */
    public static @NativeType("EGLBoolean") boolean eglStreamAcquireImageNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLImage *") PointerBuffer pImage, @NativeType("EGLSync") long sync) {
        if (CHECKS) {
            check(pImage, 1);
        }
        return neglStreamAcquireImageNV(dpy, stream, memAddress(pImage), sync) != 0;
    }

    // --- [ eglStreamReleaseImageNV ] ---

    /** {@code EGLBoolean eglStreamReleaseImageNV(EGLDisplay dpy, EGLStreamKHR stream, EGLImage image, EGLSync sync)} */
    public static @NativeType("EGLBoolean") boolean eglStreamReleaseImageNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLImage") long image, @NativeType("EGLSync") long sync) {
        var __functionAddress = EGL.getCapabilities().eglStreamReleaseImageNV;
        return $.StreamReleaseImageNV(__functionAddress, dpy, stream, image, sync);
    }

}