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

public class ANDROIDBlobCache {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        void SetBlobCacheFuncsANDROID(MemorySegment __functionAddress, @FFMPointer long dpy, @FFMPointer long set, @FFMPointer long get);
    }

    protected ANDROIDBlobCache() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglSetBlobCacheFuncsANDROID ] ---

    /** {@code void eglSetBlobCacheFuncsANDROID(EGLDisplay dpy, EGLSetBlobFuncANDROID set, EGLGetBlobFuncANDROID get)} */
    public static void neglSetBlobCacheFuncsANDROID(long dpy, long set, long get) {
        var __functionAddress = EGL.getCapabilities().eglSetBlobCacheFuncsANDROID;
        $.SetBlobCacheFuncsANDROID(__functionAddress, dpy, set, get);
    }

    /** {@code void eglSetBlobCacheFuncsANDROID(EGLDisplay dpy, EGLSetBlobFuncANDROID set, EGLGetBlobFuncANDROID get)} */
    public static void eglSetBlobCacheFuncsANDROID(@NativeType("EGLDisplay") long dpy, EGLSetBlobFuncANDROID set, EGLGetBlobFuncANDROID get) {
        neglSetBlobCacheFuncsANDROID(dpy, set.address(), get.address());
    }

}