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

public class EGL14 extends EGL13 {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        @FFMPointer long GetCurrentContext(MemorySegment __functionAddress);
    }

    public static final int
        EGL_MULTISAMPLE_RESOLVE_BOX_BIT = 0x200,
        EGL_MULTISAMPLE_RESOLVE         = 0x3099,
        EGL_MULTISAMPLE_RESOLVE_DEFAULT = 0x309A,
        EGL_MULTISAMPLE_RESOLVE_BOX     = 0x309B,
        EGL_OPENGL_API                  = 0x30A2,
        EGL_OPENGL_BIT                  = 0x8,
        EGL_SWAP_BEHAVIOR_PRESERVED_BIT = 0x400;

    public static final long EGL_DEFAULT_DISPLAY = 0x0L;

    protected EGL14() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetCurrentContext ] ---

    /** {@code EGLContext eglGetCurrentContext(void)} */
    public static @NativeType("EGLContext") long eglGetCurrentContext() {
        var __functionAddress = EGL.getCapabilities().eglGetCurrentContext;
        return $.GetCurrentContext(__functionAddress);
    }

}