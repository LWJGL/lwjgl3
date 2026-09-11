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

public class ANDROIDCreateNativeClientBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateNativeClientBufferANDROID(MemorySegment __functionAddress, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int EGL_NATIVE_BUFFER_USAGE_ANDROID = 0x3143;

    public static final int
        EGL_NATIVE_BUFFER_USAGE_PROTECTED_BIT_ANDROID    = 0x1,
        EGL_NATIVE_BUFFER_USAGE_RENDERBUFFER_BIT_ANDROID = 0x2,
        EGL_NATIVE_BUFFER_USAGE_TEXTURE_BIT_ANDROID      = 0x4;

    protected ANDROIDCreateNativeClientBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateNativeClientBufferANDROID ] ---

    /** {@code EGLClientBuffer eglCreateNativeClientBufferANDROID(EGLint const * attrib_list)} */
    public static long neglCreateNativeClientBufferANDROID(long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateNativeClientBufferANDROID;
        return $.CreateNativeClientBufferANDROID(__functionAddress, attrib_list);
    }

    /** {@code EGLClientBuffer eglCreateNativeClientBufferANDROID(EGLint const * attrib_list)} */
    public static @NativeType("EGLClientBuffer") long eglCreateNativeClientBufferANDROID(@Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateNativeClientBufferANDROID(memAddressSafe(attrib_list));
    }

}