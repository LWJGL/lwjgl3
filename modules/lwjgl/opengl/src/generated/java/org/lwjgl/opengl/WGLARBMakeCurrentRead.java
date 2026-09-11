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

public class WGLARBMakeCurrentRead {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean MakeContextCurrentARB(MemorySegment __functionAddress, @FFMPointer long drawDC, @FFMPointer long readDC, @FFMPointer long hglrc);
        @FFMPointer long GetCurrentReadDCARB(MemorySegment __functionAddress);
    }

    public static final int
        ERROR_INVALID_PIXEL_TYPE_ARB           = 0x2043,
        ERROR_INCOMPATIBLE_DEVICE_CONTEXTS_ARB = 0x2054;

    protected WGLARBMakeCurrentRead() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglMakeContextCurrentARB ] ---

    /** {@code BOOL wglMakeContextCurrentARB(HDC drawDC, HDC readDC, HGLRC hglrc)} */
    public static @NativeType("BOOL") boolean wglMakeContextCurrentARB(@NativeType("HDC") long drawDC, @NativeType("HDC") long readDC, @NativeType("HGLRC") long hglrc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglMakeContextCurrentARB;
        return $.MakeContextCurrentARB(__functionAddress, drawDC, readDC, hglrc);
    }

    // --- [ wglGetCurrentReadDCARB ] ---

    /** {@code HDC wglGetCurrentReadDCARB(void)} */
    public static @NativeType("HDC") long wglGetCurrentReadDCARB() {
        var __functionAddress = GL.getCapabilitiesWGL().wglGetCurrentReadDCARB;
        return $.GetCurrentReadDCARB(__functionAddress);
    }

}