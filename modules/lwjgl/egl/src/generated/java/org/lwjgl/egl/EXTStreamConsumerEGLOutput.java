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

public class EXTStreamConsumerEGLOutput {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean StreamConsumerOutputEXT(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long stream, @FFMPointer long layer);
    }

    protected EXTStreamConsumerEGLOutput() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglStreamConsumerOutputEXT ] ---

    /** {@code EGLBoolean eglStreamConsumerOutputEXT(EGLDisplay dpy, EGLStreamKHR stream, EGLOutputLayerEXT layer)} */
    public static @NativeType("EGLBoolean") boolean eglStreamConsumerOutputEXT(@NativeType("EGLDisplay") long dpy, @NativeType("EGLStreamKHR") long stream, @NativeType("EGLOutputLayerEXT") long layer) {
        var __functionAddress = EGL.getCapabilities().eglStreamConsumerOutputEXT;
        return $.StreamConsumerOutputEXT(__functionAddress, dpy, stream, layer);
    }

}