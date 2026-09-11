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

public class NVStreamFlush {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean StreamFlushNV(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream);
    }

    protected NVStreamFlush() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglStreamFlushNV ] ---

    /** {@code EGLBoolean eglStreamFlushNV(EGLDisplay dpy, EGLStreamKHR stream)} */
    public static @NativeType("EGLBoolean") boolean eglStreamFlushNV(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream) {
        var __functionAddress = EGL.getCapabilities().eglStreamFlushNV;
        return $.StreamFlushNV(__functionAddress, dpy, stream);
    }

}