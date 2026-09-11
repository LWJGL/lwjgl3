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

public class EXTClientSync {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean ClientSignalSyncEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long sync, @FFMNullable @FFMPointer long attrib_list);
    }

    public static final int EGL_SYNC_CLIENT_EXT = 0x3364;

    public static final int EGL_SYNC_CLIENT_SIGNAL_EXT = 0x3365;

    protected EXTClientSync() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglClientSignalSyncEXT ] ---

    /** {@code EGLBoolean eglClientSignalSyncEXT(EGLDisplay dpy, EGLSync sync, EGLAttrib const * attrib_list)} */
    public static int neglClientSignalSyncEXT(long dpy, long sync, long attrib_list) {
        var __functionAddress = EGL.getCapabilities().eglClientSignalSyncEXT;
        return $.ClientSignalSyncEXT(__functionAddress, dpy, sync, attrib_list) ? 1 : 0;
    }

    /** {@code EGLBoolean eglClientSignalSyncEXT(EGLDisplay dpy, EGLSync sync, EGLAttrib const * attrib_list)} */
    public static @NativeType("EGLBoolean") boolean eglClientSignalSyncEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSync") long sync, @Nullable @NativeType("EGLAttrib const *") PointerBuffer attrib_list) {
        if (CHECKS) {
            checkNTSafe(attrib_list, EGL10.EGL_NONE);
        }
        return neglClientSignalSyncEXT(dpy, sync, memAddressSafe(attrib_list)) != 0;
    }

}