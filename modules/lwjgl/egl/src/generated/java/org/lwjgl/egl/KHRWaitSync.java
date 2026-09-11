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

public class KHRWaitSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        int WaitSyncKHR(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, int flags);
    }

    protected KHRWaitSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglWaitSyncKHR ] ---

    /** {@code EGLint eglWaitSyncKHR(EGLDisplay dpy, EGLSyncKHR sync, EGLint flags)} */
    public static @NativeType("EGLint") int eglWaitSyncKHR(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSyncKHR") long sync, @NativeType("EGLint") int flags) {
        var __functionAddress = EGL.getCapabilities().eglWaitSyncKHR;
        return $.WaitSyncKHR(__functionAddress, dpy, sync, flags);
    }

}