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

public class NVSystemTime {

    public static final Binding $ = ffmGenerate(Binding.class, EGL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("egl")
    public interface Binding {
        long GetSystemTimeFrequencyNV(MemorySegment __functionAddress);
        long GetSystemTimeNV(MemorySegment __functionAddress);
    }

    protected NVSystemTime() {
        throw new UnsupportedOperationException();
    }

    // --- [ eglGetSystemTimeFrequencyNV ] ---

    /** {@code EGLuint64NV eglGetSystemTimeFrequencyNV(void)} */
    public static @NativeType("EGLuint64NV") long eglGetSystemTimeFrequencyNV() {
        var __functionAddress = EGL.getCapabilities().eglGetSystemTimeFrequencyNV;
        return $.GetSystemTimeFrequencyNV(__functionAddress);
    }

    // --- [ eglGetSystemTimeNV ] ---

    /** {@code EGLuint64NV eglGetSystemTimeNV(void)} */
    public static @NativeType("EGLuint64NV") long eglGetSystemTimeNV() {
        var __functionAddress = EGL.getCapabilities().eglGetSystemTimeNV;
        return $.GetSystemTimeNV(__functionAddress);
    }

}