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

public class KHRStreamConsumerGLTexture {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean StreamConsumerGLTextureExternalKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
        @FFMBooleanInt boolean StreamConsumerAcquireKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
        @FFMBooleanInt boolean StreamConsumerReleaseKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
    }

    public static final int EGL_CONSUMER_ACQUIRE_TIMEOUT_USEC_KHR = 0x321E;

    protected KHRStreamConsumerGLTexture() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglStreamConsumerGLTextureExternalKHR ] ---

    /** {@code EGLBoolean eglStreamConsumerGLTextureExternalKHR(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerGLTextureExternalKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerGLTextureExternalKHR;
        return $.StreamConsumerGLTextureExternalKHR(__functionAddress, dpy, stream);
    }

    // --- [ eglStreamConsumerAcquireKHR ] ---

    /** {@code EGLBoolean eglStreamConsumerAcquireKHR(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerAcquireKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerAcquireKHR;
        return $.StreamConsumerAcquireKHR(__functionAddress, dpy, stream);
    }

    // --- [ eglStreamConsumerReleaseKHR ] ---

    /** {@code EGLBoolean eglStreamConsumerReleaseKHR(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerReleaseKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerReleaseKHR;
        return $.StreamConsumerReleaseKHR(__functionAddress, dpy, stream);
    }

}