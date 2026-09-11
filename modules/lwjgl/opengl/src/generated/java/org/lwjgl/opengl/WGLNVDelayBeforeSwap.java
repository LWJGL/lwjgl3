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

public class WGLNVDelayBeforeSwap {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean DelayBeforeSwapNV(MemorySegment __functionAddress, @FFMPointer long hDC, float seconds);
    }

    protected WGLNVDelayBeforeSwap() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglDelayBeforeSwapNV ] ---

    /** {@code BOOL wglDelayBeforeSwapNV(HDC hDC, GLfloat seconds)} */
    public static @NativeType("BOOL") boolean wglDelayBeforeSwapNV(@NativeType("HDC") long hDC, @NativeType("GLfloat") float seconds) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDelayBeforeSwapNV;
        return $.DelayBeforeSwapNV(__functionAddress, hDC, seconds);
    }

}