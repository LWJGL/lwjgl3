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

public class EGL15 extends EGL14 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateSync(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMUnsigned int type, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroySync(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync);
        int ClientWaitSync(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int flags, long timeout);
        @FFMBooleanInt boolean GetSyncAttrib(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int attribute, @FFMPointer long value);
        @FFMPointer long CreateImage(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMNullable @FFMPointer long ctx, @FFMUnsigned int target, @FFMNullable @FFMPointer long buffer, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroyImage(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long image);
        @FFMPointer long GetPlatformDisplay(MemorySegment __functionAddress, @FFMUnsigned int platform, @FFMNullable @FFMPointer long native_display, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePlatformWindowSurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long native_window, @FFMNullable @FFMPointer long attrib_list);
        @FFMPointer long CreatePlatformPixmapSurface(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long config, @FFMPointer long native_pixmap, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean WaitSync(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int flags);
    }

    public static final int
        EGL_CONTEXT_MAJOR_VERSION                      = 0x3098,
        EGL_CONTEXT_MINOR_VERSION                      = 0x30FB,
        EGL_CONTEXT_OPENGL_PROFILE_MASK                = 0x30FD,
        EGL_CONTEXT_OPENGL_RESET_NOTIFICATION_STRATEGY = 0x31BD,
        EGL_NO_RESET_NOTIFICATION                      = 0x31BE,
        EGL_LOSE_CONTEXT_ON_RESET                      = 0x31BF,
        EGL_CONTEXT_OPENGL_CORE_PROFILE_BIT            = 0x1,
        EGL_CONTEXT_OPENGL_COMPATIBILITY_PROFILE_BIT   = 0x2,
        EGL_CONTEXT_OPENGL_DEBUG                       = 0x31B0,
        EGL_CONTEXT_OPENGL_FORWARD_COMPATIBLE          = 0x31B1,
        EGL_CONTEXT_OPENGL_ROBUST_ACCESS               = 0x31B2,
        EGL_OPENGL_ES3_BIT                             = 0x40,
        EGL_CL_EVENT_HANDLE                            = 0x309C,
        EGL_SYNC_CL_EVENT                              = 0x30FE,
        EGL_SYNC_CL_EVENT_COMPLETE                     = 0x30FF,
        EGL_SYNC_PRIOR_COMMANDS_COMPLETE               = 0x30F0,
        EGL_SYNC_TYPE                                  = 0x30F7,
        EGL_SYNC_STATUS                                = 0x30F1,
        EGL_SYNC_CONDITION                             = 0x30F8,
        EGL_SIGNALED                                   = 0x30F2,
        EGL_UNSIGNALED                                 = 0x30F3,
        EGL_SYNC_FLUSH_COMMANDS_BIT                    = 0x1,
        EGL_TIMEOUT_EXPIRED                            = 0x30F5,
        EGL_CONDITION_SATISFIED                        = 0x30F6,
        EGL_SYNC_FENCE                                 = 0x30F9,
        EGL_GL_COLORSPACE                              = 0x309D,
        EGL_GL_COLORSPACE_SRGB                         = 0x3089,
        EGL_GL_COLORSPACE_LINEAR                       = 0x308A,
        EGL_GL_RENDERBUFFER                            = 0x30B9,
        EGL_GL_TEXTURE_2D                              = 0x30B1,
        EGL_GL_TEXTURE_LEVEL                           = 0x30BC,
        EGL_GL_TEXTURE_3D                              = 0x30B2,
        EGL_GL_TEXTURE_ZOFFSET                         = 0x30BD,
        EGL_GL_TEXTURE_CUBE_MAP_POSITIVE_X             = 0x30B3,
        EGL_GL_TEXTURE_CUBE_MAP_NEGATIVE_X             = 0x30B4,
        EGL_GL_TEXTURE_CUBE_MAP_POSITIVE_Y             = 0x30B5,
        EGL_GL_TEXTURE_CUBE_MAP_NEGATIVE_Y             = 0x30B6,
        EGL_GL_TEXTURE_CUBE_MAP_POSITIVE_Z             = 0x30B7,
        EGL_GL_TEXTURE_CUBE_MAP_NEGATIVE_Z             = 0x30B8,
        EGL_IMAGE_PRESERVED                            = 0x30D2;

    public static final long
        EGL_FOREVER  = 0xFFFFFFFFFFFFFFFFL,
        EGL_NO_SYNC  = 0x0L,
        EGL_NO_IMAGE = 0x0L;

    protected EGL15() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateSync ] ---

    /** {@code EGLSync eglCreateSync(EGLDisplay dpy, EGLenum type, EGLAttrib const * attrib_list)} */
    public static long neglCreateSync(long dpy, int type, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateSync;
        return $.CreateSync(__functionAddress, dpy, type, attrib_list);
    }

    /** {@code EGLSync eglCreateSync(EGLDisplay dpy, EGLenum type, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLSync") long eglCreateSync(@NativeType("EGLDisplay") long dpy, @NativeType("EGLenum") int type, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateSync(dpy, type, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroySync ] ---

    /** {@code EGLBoolean eglDestroySync(EGLDisplay dpy, EGLSync sync)} */
    public static @NativeType("EGLBoolean") boolean eglDestroySync(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync) {
        var __functionAddress = EGL.getCapabilities().eglDestroySync;
        return $.DestroySync(__functionAddress, dpy, sync);
    }

    // --- [ eglClientWaitSync ] ---

    /** {@code EGLint eglClientWaitSync(EGLDisplay dpy, EGLSync sync, EGLint flags, EGLTime timeout)} */
    public static @NativeType("EGLint") int eglClientWaitSync(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync, @NativeType("EGLint") int flags, @NativeType("EGLTime") long timeout) {
        var __functionAddress = EGL.getCapabilities().eglClientWaitSync;
        return $.ClientWaitSync(__functionAddress, dpy, sync, flags, timeout);
    }

    // --- [ eglGetSyncAttrib ] ---

    /** {@code EGLBoolean eglGetSyncAttrib(EGLDisplay dpy, EGLSync sync, EGLint attribute, EGLAttrib const * value)} */
    public static int neglGetSyncAttrib(long dpy, long sync, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglGetSyncAttrib;
        return $.GetSyncAttrib(__functionAddress, dpy, sync, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetSyncAttrib(EGLDisplay dpy, EGLSync sync, EGLint attribute, EGLAttrib const * value)} */
    public static @NativeType("EGLBoolean") boolean eglGetSyncAttrib(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync, @NativeType("EGLint") int attribute, @NativeType("EGLAttrib const *") PointerBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglGetSyncAttrib(dpy, sync, attribute, memAddress(value)) != 0;
    }

    // --- [ eglCreateImage ] ---

    /** {@code EGLImage eglCreateImage(EGLDisplay dpy, EGLContext ctx, EGLenum target, EGLClientBuffer buffer, EGLAttrib const * attrib_list)} */
    public static long neglCreateImage(long dpy, long ctx, int target, long buffer, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateImage;
        return $.CreateImage(__functionAddress, dpy, ctx, target, buffer, attrib_list);
    }

    /** {@code EGLImage eglCreateImage(EGLDisplay dpy, EGLContext ctx, EGLenum target, EGLClientBuffer buffer, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLImage") long eglCreateImage(@NativeType("EGLDisplay") long dpy, @NativeType("EGLContext") long ctx, @NativeType("EGLenum") int target, @NativeType("EGLClientBuffer") long buffer, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateImage(dpy, ctx, target, buffer, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroyImage ] ---

    /** {@code EGLBoolean eglDestroyImage(EGLDisplay dpy, EGLImage image)} */
    public static @NativeType("EGLBoolean") boolean eglDestroyImage(@NativeType("EGLDisplay") long dpy, @NativeType("EGLImage") long image) {
        var __functionAddress = EGL.getCapabilities().eglDestroyImage;
        return $.DestroyImage(__functionAddress, dpy, image);
    }

    // --- [ eglGetPlatformDisplay ] ---

    /** {@code EGLDisplay eglGetPlatformDisplay(EGLenum platform, void * native_display, EGLAttrib const * attrib_list)} */
    public static long neglGetPlatformDisplay(int platform, long native_display, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglGetPlatformDisplay;
        return $.GetPlatformDisplay(__functionAddress, platform, native_display, attrib_list);
    }

    /** {@code EGLDisplay eglGetPlatformDisplay(EGLenum platform, void * native_display, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLDisplay") long eglGetPlatformDisplay(@NativeType("EGLenum") int platform, @NativeType("void *") long native_display, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglGetPlatformDisplay(platform, native_display, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePlatformWindowSurface ] ---

    /** {@code EGLSurface eglCreatePlatformWindowSurface(EGLDisplay dpy, EGLConfig config, void * native_window, EGLAttrib const * attrib_list)} */
    public static long neglCreatePlatformWindowSurface(long dpy, long config, long native_window, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePlatformWindowSurface;
        return $.CreatePlatformWindowSurface(__functionAddress, dpy, config, native_window, attrib_list);
    }

    /** {@code EGLSurface eglCreatePlatformWindowSurface(EGLDisplay dpy, EGLConfig config, void * native_window, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePlatformWindowSurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("void *") long native_window, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePlatformWindowSurface(dpy, config, native_window, memAddressSafe(attrib_list));
    }

    // --- [ eglCreatePlatformPixmapSurface ] ---

    /** {@code EGLSurface eglCreatePlatformPixmapSurface(EGLDisplay dpy, EGLConfig config, void * native_pixmap, EGLAttrib const * attrib_list)} */
    public static long neglCreatePlatformPixmapSurface(long dpy, long config, long native_pixmap, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreatePlatformPixmapSurface;
        return $.CreatePlatformPixmapSurface(__functionAddress, dpy, config, native_pixmap, attrib_list);
    }

    /** {@code EGLSurface eglCreatePlatformPixmapSurface(EGLDisplay dpy, EGLConfig config, void * native_pixmap, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLSurface") long eglCreatePlatformPixmapSurface(@NativeType("EGLDisplay") long dpy, @NativeType("EGLConfig") long config, @NativeType("void *") long native_pixmap, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreatePlatformPixmapSurface(dpy, config, native_pixmap, memAddressSafe(attrib_list));
    }

    // --- [ eglWaitSync ] ---

    /** {@code EGLBoolean eglWaitSync(EGLDisplay dpy, EGLSync sync, EGLint flags)} */
    public static @NativeType("EGLBoolean") boolean eglWaitSync(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync, @NativeType("EGLint") int flags) {
        var __functionAddress = EGL.getCapabilities().eglWaitSync;
        return $.WaitSync(__functionAddress, dpy, sync, flags);
    }

}