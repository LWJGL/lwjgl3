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

public class KHRReusableSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateSyncKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMUnsigned int type, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroySyncKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync);
        int ClientWaitSyncKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int flags, long timeout);
        @FFMBooleanInt boolean SignalSyncKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, @FFMUnsigned int mode);
        @FFMBooleanInt boolean GetSyncAttribKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int attribute, @FFMPointer long value);
    }

    public static final int
        EGL_SYNC_STATUS_KHR             = 0x30F1,
        EGL_SIGNALED_KHR                = 0x30F2,
        EGL_UNSIGNALED_KHR              = 0x30F3,
        EGL_TIMEOUT_EXPIRED_KHR         = 0x30F5,
        EGL_CONDITION_SATISFIED_KHR     = 0x30F6,
        EGL_SYNC_TYPE_KHR               = 0x30F7,
        EGL_SYNC_REUSABLE_KHR           = 0x30FA,
        EGL_SYNC_FLUSH_COMMANDS_BIT_KHR = 0x1;

    public static final long
        EGL_FOREVER_KHR = 0xFFFFFFFFFFFFFFFFL,
        EGL_NO_SYNC_KHR = 0x0L;

    protected KHRReusableSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateSyncKHR ] ---

    /** {@code EGLSyncKHR eglCreateSyncKHR(EGLDisplay dpy, EGLenum type, EGLint const * attrib_list)} */
    public static long neglCreateSyncKHR(long dpy, int type, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateSyncKHR;
        return $.CreateSyncKHR(__functionAddress, dpy, type, attrib_list);
    }

    /** {@code EGLSyncKHR eglCreateSyncKHR(EGLDisplay dpy, EGLenum type, EGLint const * attrib_list)} */
    public static @NativeType("EGLSyncKHR") long eglCreateSyncKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLenum") int type, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateSyncKHR(dpy, type, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroySyncKHR ] ---

    /** {@code EGLBoolean eglDestroySyncKHR(EGLDisplay dpy, EGLSyncKHR sync)} */
    public static @NativeType("EGLBoolean") boolean eglDestroySyncKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync) {
        var __functionAddress = EGL.getCapabilities().eglDestroySyncKHR;
        return $.DestroySyncKHR(__functionAddress, dpy, sync);
    }

    // --- [ eglClientWaitSyncKHR ] ---

    /** {@code EGLint eglClientWaitSyncKHR(EGLDisplay dpy, EGLSyncKHR sync, EGLint flags, EGLTimeKHR timeout)} */
    public static @NativeType("EGLint") int eglClientWaitSyncKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync, @NativeType("EGLint") int flags, @NativeType("EGLTimeKHR") long timeout) {
        var __functionAddress = EGL.getCapabilities().eglClientWaitSyncKHR;
        return $.ClientWaitSyncKHR(__functionAddress, dpy, sync, flags, timeout);
    }

    // --- [ eglSignalSyncKHR ] ---

    /** {@code EGLBoolean eglSignalSyncKHR(EGLDisplay dpy, EGLSyncKHR sync, EGLenum mode)} */
    public static @NativeType("EGLBoolean") boolean eglSignalSyncKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync, @NativeType("EGLenum") int mode) {
        var __functionAddress = EGL.getCapabilities().eglSignalSyncKHR;
        return $.SignalSyncKHR(__functionAddress, dpy, sync, mode);
    }

    // --- [ eglGetSyncAttribKHR ] ---

    /** {@code EGLBoolean eglGetSyncAttribKHR(EGLDisplay dpy, EGLSyncKHR sync, EGLint attribute, EGLint * value)} */
    public static int neglGetSyncAttribKHR(long dpy, long sync, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglGetSyncAttribKHR;
        return $.GetSyncAttribKHR(__functionAddress, dpy, sync, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetSyncAttribKHR(EGLDisplay dpy, EGLSyncKHR sync, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglGetSyncAttribKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglGetSyncAttribKHR(dpy, sync, attribute, memAddress(value)) != 0;
    }

}