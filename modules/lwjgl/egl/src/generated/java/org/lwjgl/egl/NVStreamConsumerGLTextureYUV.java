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

public class NVStreamConsumerGLTextureYUV {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean StreamConsumerGLTextureExternalAttribsNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int
        EGL_YUV_PLANE0_TEXTURE_UNIT_NV = 0x332C,
        EGL_YUV_PLANE1_TEXTURE_UNIT_NV = 0x332D,
        EGL_YUV_PLANE2_TEXTURE_UNIT_NV = 0x332E;

    public static final int EGL_YUV_NUMBER_OF_PLANES_EXT = 0x3311;

    public static final int EGL_YUV_BUFFER_EXT = 0x3300;

    protected NVStreamConsumerGLTextureYUV() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglStreamConsumerGLTextureExternalAttribsNV ] ---

    /** {@code EGLBoolean eglStreamConsumerGLTextureExternalAttribsNV(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static int neglStreamConsumerGLTextureExternalAttribsNV(long dpy, long stream, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerGLTextureExternalAttribsNV;
        return $.StreamConsumerGLTextureExternalAttribsNV(__functionAddress, dpy, stream, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglStreamConsumerGLTextureExternalAttribsNV(EGLDisplay dpy, EGLStreamKHR stream, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerGLTextureExternalAttribsNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglStreamConsumerGLTextureExternalAttribsNV(dpy, stream, memAddressSafe(attrib_list)) != 0;
    }

}