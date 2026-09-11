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

public class NVStreamReset {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean ResetStreamNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
    }

    public static final int
        EGL_SUPPORT_RESET_NV = 0x3334,
        EGL_SUPPORT_REUSE_NV = 0x3335;

    protected NVStreamReset() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglResetStreamNV ] ---

    /** {@code EGLBoolean eglResetStreamNV(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglResetStreamNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglResetStreamNV;
        return $.ResetStreamNV(__functionAddress, dpy, stream);
    }

}