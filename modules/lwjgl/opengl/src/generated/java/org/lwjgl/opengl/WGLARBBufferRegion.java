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

public class WGLARBBufferRegion {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long CreateBufferRegionARB(MemorySegment __functionAddress, @FFMPointer long hdc, int layerPlane, @FFMUnsigned int type);
        void DeleteBufferRegionARB(MemorySegment __functionAddress, @FFMPointer long region);
        @FFMBooleanInt boolean SaveBufferRegionARB(MemorySegment __functionAddress, @FFMPointer long region, int x, int y, int width, int height);
        @FFMBooleanInt boolean RestoreBufferRegionARB(MemorySegment __functionAddress, @FFMPointer long region, int x, int y, int width, int height, int xSrc, int ySrc);
    }

    public static final int
        WGL_FRONT_COLOR_BUFFER_BIT_ARB = 0x1,
        WGL_BACK_COLOR_BUFFER_BIT_ARB  = 0x2,
        WGL_DEPTH_BUFFER_BIT_ARB       = 0x4,
        WGL_STENCIL_BUFFER_BIT_ARB     = 0x8;

    protected WGLARBBufferRegion() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglCreateBufferRegionARB ] ---

    /** {@code HANDLE wglCreateBufferRegionARB(HDC hdc, int layerPlane, UINT type)} */
    public static @NativeType("HANDLE") long wglCreateBufferRegionARB(@NativeType("HDC") long hdc, int layerPlane, @NativeType("UINT") int type) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCreateBufferRegionARB;
        return $.CreateBufferRegionARB(__functionAddress, hdc, layerPlane, type);
    }

    // --- [ wglDeleteBufferRegionARB ] ---

    /** {@code VOID wglDeleteBufferRegionARB(HANDLE region)} */
    public static @NativeType("VOID") void wglDeleteBufferRegionARB(@NativeType("HANDLE") long region) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDeleteBufferRegionARB;
        $.DeleteBufferRegionARB(__functionAddress, region);
    }

    // --- [ wglSaveBufferRegionARB ] ---

    /** {@code BOOL wglSaveBufferRegionARB(HANDLE region, int x, int y, int width, int height)} */
    public static @NativeType("BOOL") boolean wglSaveBufferRegionARB(@NativeType("HANDLE") long region, int x, int y, int width, int height) {
        var __functionAddress = GL.getCapabilitiesWGL().wglSaveBufferRegionARB;
        return $.SaveBufferRegionARB(__functionAddress, region, x, y, width, height);
    }

    // --- [ wglRestoreBufferRegionARB ] ---

    /** {@code BOOL wglRestoreBufferRegionARB(HANDLE region, int x, int y, int width, int height, int xSrc, int ySrc)} */
    public static @NativeType("BOOL") boolean wglRestoreBufferRegionARB(@NativeType("HANDLE") long region, int x, int y, int width, int height, int xSrc, int ySrc) {
        var __functionAddress = GL.getCapabilitiesWGL().wglRestoreBufferRegionARB;
        return $.RestoreBufferRegionARB(__functionAddress, region, x, y, width, height, xSrc, ySrc);
    }

}