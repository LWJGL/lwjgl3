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

public class NVSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long CreateFenceSyncNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMUnsigned int condition, @FFMNullable @FFMPointer long attrib_list);
        @FFMBooleanInt boolean DestroySyncNV(MemorySegment __functionAddress, @FFMPointer long sync);
        @FFMBooleanInt boolean FenceNV(MemorySegment __functionAddress, @FFMPointer long sync);
        int ClientWaitSyncNV(MemorySegment __functionAddress, @FFMPointer long sync, int flags, long timeout);
        @FFMBooleanInt boolean SignalSyncNV(MemorySegment __functionAddress, @FFMPointer long sync, @FFMUnsigned int mode);
        @FFMBooleanInt boolean GetSyncAttribNV(MemorySegment __functionAddress, @FFMPointer long sync, int attribute, @FFMPointer long value);
    }

    public static final int
        EGL_SYNC_PRIOR_COMMANDS_COMPLETE_NV = 0x30E6,
        EGL_SYNC_STATUS_NV                  = 0x30E7,
        EGL_SIGNALED_NV                     = 0x30E8,
        EGL_UNSIGNALED_NV                   = 0x30E9,
        EGL_SYNC_FLUSH_COMMANDS_BIT_NV      = 0x1,
        EGL_ALREADY_SIGNALED_NV             = 0x30EA,
        EGL_TIMEOUT_EXPIRED_NV              = 0x30EB,
        EGL_CONDITION_SATISFIED_NV          = 0x30EC,
        EGL_SYNC_TYPE_NV                    = 0x30ED,
        EGL_SYNC_CONDITION_NV               = 0x30EE,
        EGL_SYNC_FENCE_NV                   = 0x30EF;

    public static final long
        EGL_FOREVER_NV = 0xFFFFFFFFFFFFFFFFL,
        EGL_NO_SYNC_NV = 0x0L;

    protected NVSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglCreateFenceSyncNV ] ---

    /** {@code EGLSyncNV eglCreateFenceSyncNV(EGLDisplay dpy, EGLenum condition, EGLint const * attrib_list)} */
    public static long neglCreateFenceSyncNV(long dpy, int condition, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglCreateFenceSyncNV;
        return $.CreateFenceSyncNV(__functionAddress, dpy, condition, attrib_list);
    }

    /** {@code EGLSyncNV eglCreateFenceSyncNV(EGLDisplay dpy, EGLenum condition, EGLint const * attrib_list)} */
    public static @NativeType("EGLSyncNV") long eglCreateFenceSyncNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLenum") int condition, @Nullable @NativeType("EGLint const *") IntBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglCreateFenceSyncNV(dpy, condition, memAddressSafe(attrib_list));
    }

    // --- [ eglDestroySyncNV ] ---

    /** {@code EGLBoolean eglDestroySyncNV(EGLSyncNV sync)} */
    public static @NativeType("EGLBoolean") boolean eglDestroySyncNV(@NativeType("EGLSyncNV") long sync) {
        var __functionAddress = EGL.getCapabilities().eglDestroySyncNV;
        return $.DestroySyncNV(__functionAddress, sync);
    }

    // --- [ eglFenceNV ] ---

    /** {@code EGLBoolean eglFenceNV(EGLSyncNV sync)} */
    public static @NativeType("EGLBoolean") boolean eglFenceNV(@NativeType("EGLSyncNV") long sync) {
        var __functionAddress = EGL.getCapabilities().eglFenceNV;
        return $.FenceNV(__functionAddress, sync);
    }

    // --- [ eglClientWaitSyncNV ] ---

    /** {@code EGLint eglClientWaitSyncNV(EGLSyncNV sync, EGLint flags, EGLTimeNV timeout)} */
    public static @NativeType("EGLint") int eglClientWaitSyncNV(@NativeType("EGLSyncNV") long sync, @NativeType("EGLint") int flags, @NativeType("EGLTimeNV") long timeout) {
        var __functionAddress = EGL.getCapabilities().eglClientWaitSyncNV;
        return $.ClientWaitSyncNV(__functionAddress, sync, flags, timeout);
    }

    // --- [ eglSignalSyncNV ] ---

    /** {@code EGLBoolean eglSignalSyncNV(EGLSyncNV sync, EGLenum mode)} */
    public static @NativeType("EGLBoolean") boolean eglSignalSyncNV(@NativeType("EGLSyncNV") long sync, @NativeType("EGLenum") int mode) {
        var __functionAddress = EGL.getCapabilities().eglSignalSyncNV;
        return $.SignalSyncNV(__functionAddress, sync, mode);
    }

    // --- [ eglGetSyncAttribNV ] ---

    /** {@code EGLBoolean eglGetSyncAttribNV(EGLSyncNV sync, EGLint attribute, EGLint * value)} */
    public static int neglGetSyncAttribNV(long sync, int attribute, long value) {
        var __functionAddress = EGL.getCapabilities().eglGetSyncAttribNV;
        return $.GetSyncAttribNV(__functionAddress, sync, attribute, value) ? 1 : 0;
    }

    /** {@code EGLBoolean eglGetSyncAttribNV(EGLSyncNV sync, EGLint attribute, EGLint * value)} */
    public static @NativeType("EGLBoolean") boolean eglGetSyncAttribNV(@NativeType("EGLSyncNV") long sync, @NativeType("EGLint") int attribute, @NativeType("EGLint *") IntBuffer value) {
        if (CHECKS) {
            check(value, 1);
        }
        return neglGetSyncAttribNV(sync, attribute, memAddress(value)) != 0;
    }

}