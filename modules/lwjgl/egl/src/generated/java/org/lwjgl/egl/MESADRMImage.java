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

public class MESADRMImage {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateDRMImageMESA(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean ExportDRMImageMESA(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image, @FFMNullable @FFMPointer long name, @FFMNullable @FFMPointer long handle, @FFMNullable @FFMPointer long stride);
    }

    public static final int
        EGL_DRM_BUFFER_FORMAT_MESA        = 0x31D0,
        EGL_DRM_BUFFER_USE_MESA           = 0x31D1,
        EGL_DRM_BUFFER_FORMAT_ARGB32_MESA = 0x31D2,
        EGL_DRM_BUFFER_MESA               = 0x31D3,
        EGL_DRM_BUFFER_STRIDE_MESA        = 0x31D4,
        EGL_DRM_BUFFER_USE_SCANOUT_MESA   = 0x1,
        EGL_DRM_BUFFER_USE_SHARE_MESA     = 0x2;

    protected MESADRMImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateDRMImageMESA ] ---

    /** {@code EGLImageKHR eglCreateDRMImageMESA(EGLDisplay dpy, EGLint const * attrib_list)} */
    public static long neglCreateDRMImageMESA(long dpy, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateDRMImageMESA;
        return $.CreateDRMImageMESA(__functionAddress, dpy, attrib_list);
    }

    /** {@code EGLImageKHR eglCreateDRMImageMESA(EGLDisplay dpy, EGLint const * attrib_list)} */
    public static @NativeType("EGLImageKHR") long eglCreateDRMImageMESA(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateDRMImageMESA(dpy, memAddressSafe(attrib_list));
    }

    // --- [ eglExportDRMImageMESA ] ---

    /** {@code EGLBoolean eglExportDRMImageMESA(EGLDisplay dpy, EGLImageKHR image, EGLint * name, EGLint * handle, EGLint * stride)} */
    public static int neglExportDRMImageMESA(long dpy, long image, long name, long handle, long stride) {
        var __functionAddress = EGL.getCapabilities().eglExportDRMImageMESA;
        return $.ExportDRMImageMESA(__functionAddress, dpy, image, name, handle, stride) ? 1 : 0;
    }

    /** {@code EGLBoolean eglExportDRMImageMESA(EGLDisplay dpy, EGLImageKHR image, EGLint * name, EGLint * handle, EGLint * stride)} */
    public static @NativeType("EGLBoolean") boolean eglExportDRMImageMESA(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImageKHR") long image, @Nullable @NativeType("EGLint *") IntBuffer name, @Nullable @NativeType("EGLint *") IntBuffer handle, @Nullable @NativeType("EGLint *") IntBuffer stride) {
        if (CHECKS) {
            checkSafe(name, 1);
            checkSafe(handle, 1);
            checkSafe(stride, 1);
        }
        return neglExportDRMImageMESA(dpy, image, memAddressSafe(name), memAddressSafe(handle), memAddressSafe(stride)) != 0;
    }

}