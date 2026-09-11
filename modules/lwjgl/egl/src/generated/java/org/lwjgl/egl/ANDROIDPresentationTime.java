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

public class ANDROIDPresentationTime {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMBooleanInt boolean PresentationTimeANDROID(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long surface, long time);
    }

    protected ANDROIDPresentationTime() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglPresentationTimeANDROID ] ---

    /** {@code EGLBoolean eglPresentationTimeANDROID(EGLDisplay dpy, EGLSurface surface, EGLnsecsANDROID time)} */
    public static @NativeType("EGLBoolean") boolean eglPresentationTimeANDROID(@NativeType("EGLDisplay") long dpy, @NativeType("EGLSurface") long surface, @NativeType("EGLnsecsANDROID") long time) {
        var __functionAddress = EGL.getCapabilities().eglPresentationTimeANDROID;
        return $.PresentationTimeANDROID(__functionAddress, dpy, surface, time);
    }

}