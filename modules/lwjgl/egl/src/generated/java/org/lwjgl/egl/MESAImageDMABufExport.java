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

public class MESAImageDMABufExport {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean ExportDMABUFImageQueryMESA(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image, @FFMNullable @FFMPointer long fourcc, @FFMNullable @FFMPointer long num_planes, @FFMNullable @FFMPointer long modifiers);
        @FFMBooleanInt boolean ExportDMABUFImageMESA(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image, @FFMNullable @FFMPointer long fds, @FFMNullable @FFMPointer long strides, @FFMNullable @FFMPointer long offsets);
    }

    protected MESAImageDMABufExport() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglExportDMABUFImageQueryMESA ] ---

    /** {@code EGLBoolean eglExportDMABUFImageQueryMESA(EGLDisplay dpy, EGLImageKHR image, int * fourcc, int * num_planes, EGLuint64KHR * modifiers)} */
    public static int neglExportDMABUFImageQueryMESA(long dpy, long image, long fourcc, long num_planes, long modifiers) {
        var __functionAddress = EGL.getCapabilities().eglExportDMABUFImageQueryMESA;
        return $.ExportDMABUFImageQueryMESA(__functionAddress, dpy, image, fourcc, num_planes, modifiers) ? 1 : 0;
    }

    /** {@code EGLBoolean eglExportDMABUFImageQueryMESA(EGLDisplay dpy, EGLImageKHR image, int * fourcc, int * num_planes, EGLuint64KHR * modifiers)} */
    public static @NativeType("EGLBoolean") boolean eglExportDMABUFImageQueryMESA(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImageKHR") long image, @Nullable @NativeType("int *") IntBuffer fourcc, @Nullable @NativeType("int *") IntBuffer num_planes, @Nullable @NativeType("EGLuint64KHR *") LongBuffer modifiers) {
        if (CHECKS) {
            checkSafe(fourcc, 1);
            checkSafe(num_planes, 1);
            checkSafe(modifiers, 1);
        }
        return neglExportDMABUFImageQueryMESA(dpy, image, memAddressSafe(fourcc), memAddressSafe(num_planes), memAddressSafe(modifiers)) != 0;
    }

    // --- [ eglExportDMABUFImageMESA ] ---

    /** {@code EGLBoolean eglExportDMABUFImageMESA(EGLDisplay dpy, EGLImageKHR image, int * fds, EGLint * strides, EGLint * offsets)} */
    public static int neglExportDMABUFImageMESA(long dpy, long image, long fds, long strides, long offsets) {
        var __functionAddress = EGL.getCapabilities().eglExportDMABUFImageMESA;
        return $.ExportDMABUFImageMESA(__functionAddress, dpy, image, fds, strides, offsets) ? 1 : 0;
    }

    /** {@code EGLBoolean eglExportDMABUFImageMESA(EGLDisplay dpy, EGLImageKHR image, int * fds, EGLint * strides, EGLint * offsets)} */
    public static @NativeType("EGLBoolean") boolean eglExportDMABUFImageMESA(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImageKHR") long image, @Nullable @NativeType("int *") IntBuffer fds, @Nullable @NativeType("EGLint *") IntBuffer strides, @Nullable @NativeType("EGLint *") IntBuffer offsets) {
        if (CHECKS) {
            checkSafe(fds, 1);
            checkSafe(strides, 1);
            checkSafe(offsets, 1);
        }
        return neglExportDMABUFImageMESA(dpy, image, memAddressSafe(fds), memAddressSafe(strides), memAddressSafe(offsets)) != 0;
    }

}