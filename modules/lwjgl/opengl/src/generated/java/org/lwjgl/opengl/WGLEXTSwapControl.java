/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class WGLEXTSwapControl {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean SwapIntervalEXT(MemorySegment __functionAddress, int interval);
        int GetSwapIntervalEXT(MemorySegment __functionAddress);
    }

    protected WGLEXTSwapControl() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglSwapIntervalEXT ] ---

    /** {@code BOOL wglSwapIntervalEXT(int interval)} */
    public static @NativeType("BOOL") boolean wglSwapIntervalEXT(int interval) {
        var __functionAddress = GL.getCapabilitiesWGL().wglSwapIntervalEXT;
        return $.SwapIntervalEXT(__functionAddress, interval);
    }

    // --- [ wglGetSwapIntervalEXT ] ---

    /** {@code int wglGetSwapIntervalEXT(void)} */
    public static int wglGetSwapIntervalEXT() {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetSwapIntervalEXT;
        return $.GetSwapIntervalEXT(__functionAddress);
    }

}