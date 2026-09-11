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

public class EXTImageDMABufImportModifiers {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean QueryDmaBufFormatsEXT(MemorySegment __functionAddress, @FFMPointer long dpy, int max_formats, @FFMNullable @FFMPointer long formats, @FFMPointer long num_formats);
        @FFMBooleanInt boolean QueryDmaBufModifiersEXT(MemorySegment __functionAddress, @FFMPointer long dpy, int format, int max_modifiers, @FFMNullable @FFMPointer long modifiers, @FFMNullable @FFMPointer long external_only, @FFMPointer long num_modifiers);
    }

    public static final int
        EGL_DMA_BUF_PLANE0_MODIFIER_LO_EXT = 0x3443,
        EGL_DMA_BUF_PLANE0_MODIFIER_HI_EXT = 0x3444,
        EGL_DMA_BUF_PLANE1_MODIFIER_LO_EXT = 0x3445,
        EGL_DMA_BUF_PLANE1_MODIFIER_HI_EXT = 0x3446,
        EGL_DMA_BUF_PLANE2_MODIFIER_LO_EXT = 0x3447,
        EGL_DMA_BUF_PLANE2_MODIFIER_HI_EXT = 0x3448,
        EGL_DMA_BUF_PLANE3_FD_EXT          = 0x3440,
        EGL_DMA_BUF_PLANE3_OFFSET_EXT      = 0x3441,
        EGL_DMA_BUF_PLANE3_PITCH_EXT       = 0x3442,
        EGL_DMA_BUF_PLANE3_MODIFIER_LO_EXT = 0x3449,
        EGL_DMA_BUF_PLANE3_MODIFIER_HI_EXT = 0x344A;

    protected EXTImageDMABufImportModifiers() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglQueryDmaBufFormatsEXT ] ---

    /** {@code EGLBoolean eglQueryDmaBufFormatsEXT(EGLDisplay dpy, EGLint max_formats, EGLint * formats, EGLint * num_formats)} */
    public static int neglQueryDmaBufFormatsEXT(long dpy, int max_formats, long formats, long num_formats) {
        var __functionAddress = EGL.getCapabilities().eglQueryDmaBufFormatsEXT;
        return $.QueryDmaBufFormatsEXT(__functionAddress, dpy, max_formats, formats, num_formats) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDmaBufFormatsEXT(EGLDisplay dpy, EGLint max_formats, EGLint * formats, EGLint * num_formats)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDmaBufFormatsEXT(@NativeType("EGLDisplay") long dpy, @Nullable @NativeType("EGLint *") IntBuffer formats, @NativeType("EGLint *") IntBuffer num_formats) {
        if (CHECKS) {
            check(num_formats, 1);
        }
        return neglQueryDmaBufFormatsEXT(dpy, remainingSafe(formats), memAddressSafe(formats), memAddress(num_formats)) != 0;
    }

    // --- [ eglQueryDmaBufModifiersEXT ] ---

    /** {@code EGLBoolean eglQueryDmaBufModifiersEXT(EGLDisplay dpy, EGLint format, EGLint max_modifiers, EGLuint64KHR * modifiers, EGLBoolean * external_only, EGLint * num_modifiers)} */
    public static int neglQueryDmaBufModifiersEXT(long dpy, int format, int max_modifiers, long modifiers, long external_only, long num_modifiers) {
        var __functionAddress = EGL.getCapabilities().eglQueryDmaBufModifiersEXT;
        return $.QueryDmaBufModifiersEXT(__functionAddress, dpy, format, max_modifiers, modifiers, external_only, num_modifiers) ? 1 : 0;
    }

    /** {@code EGLBoolean eglQueryDmaBufModifiersEXT(EGLDisplay dpy, EGLint format, EGLint max_modifiers, EGLuint64KHR * modifiers, EGLBoolean * external_only, EGLint * num_modifiers)} */
    public static @NativeType("EGLBoolean") boolean eglQueryDmaBufModifiersEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLint") int format, @Nullable @NativeType("EGLuint64KHR *") LongBuffer modifiers, @Nullable @NativeType("EGLBoolean *") IntBuffer external_only, @NativeType("EGLint *") IntBuffer num_modifiers) {
        if (CHECKS) {
            checkSafe(external_only, remainingSafe(modifiers));
            check(num_modifiers, 1);
        }
        return neglQueryDmaBufModifiersEXT(dpy, format, remainingSafe(modifiers), memAddressSafe(modifiers), memAddressSafe(external_only), memAddress(num_modifiers)) != 0;
    }

}