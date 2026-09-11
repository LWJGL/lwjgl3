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

public class ANDROIDNativeFenceSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        int DupNativeFenceFDANDROID(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync);
    }

    public static final int
        EGL_SYNC_NATIVE_FENCE_ANDROID          = 0x3144,
        EGL_SYNC_NATIVE_FENCE_FD_ANDROID       = 0x3145,
        EGL_SYNC_NATIVE_FENCE_SIGNALED_ANDROID = 0x3146,
        EGL_NO_NATIVE_FENCE_FD_ANDROID         = -1;

    protected ANDROIDNativeFenceSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglDupNativeFenceFDANDROID ] ---

    /** {@code EGLint eglDupNativeFenceFDANDROID(EGLDisplay dpy, EGLSyncKHR sync)} */
    public static @NativeType("EGLint") int eglDupNativeFenceFDANDROID(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync) {
        var __functionAddress = EGL.getCapabilities().eglDupNativeFenceFDANDROID;
        return $.DupNativeFenceFDANDROID(__functionAddress, dpy, sync);
    }

}