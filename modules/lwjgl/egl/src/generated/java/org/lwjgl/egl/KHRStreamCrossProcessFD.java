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

public class KHRStreamCrossProcessFD {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        int GetStreamFileDescriptorKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
        @FFMPointer long CreateStreamFromFileDescriptorKHR(MemorySegment __functionAddress, @FFMPointer long dpy, int file_descriptor);
    }

    public static final int EGL_NO_FILE_DESCRIPTOR_KHR = -1;

    protected KHRStreamCrossProcessFD() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetStreamFileDescriptorKHR ] ---

    /** {@code EGLNativeFileDescriptorKHR eglGetStreamFileDescriptorKHR(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLNativeFileDescriptorKHR") int eglGetStreamFileDescriptorKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglGetStreamFileDescriptorKHR;
        return $.GetStreamFileDescriptorKHR(__functionAddress, dpy, stream);
    }

    // --- [ eglCreateStreamFromFileDescriptorKHR ] ---

    /** {@code EGLStreamKHR eglCreateStreamFromFileDescriptorKHR(EGLDisplay dpy, EGLNativeFileDescriptorKHR file_descriptor)} */
    public static @NativeType("EGLStreamKHR") long eglCreateStreamFromFileDescriptorKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLNativeFileDescriptorKHR") int file_descriptor) {
        var __functionAddress = EGL.getCapabilities().eglCreateStreamFromFileDescriptorKHR;
        return $.CreateStreamFromFileDescriptorKHR(__functionAddress, dpy, file_descriptor);
    }

}