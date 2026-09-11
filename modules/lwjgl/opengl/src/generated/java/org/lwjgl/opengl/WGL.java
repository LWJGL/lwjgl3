/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGL {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMPrefix("wgl")
    public interface Binding {
        @FFMPointer long CreateContext(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long hdc);
        @FFMPointer long CreateLayerContext(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long hdc, int layerPlane);
        @FFMBooleanInt boolean CopyContext(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long src, @FFMPointer long dst, @FFMUnsigned int mask);
        @FFMBooleanInt boolean DeleteContext(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long context);
        @FFMPointer long GetCurrentContext(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError);
        @FFMPointer long GetCurrentDC();
        @FFMPointer long GetProcAddress(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long proc);
        @FFMBooleanInt boolean MakeCurrent(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMNullable @FFMPointer long hdc, @FFMNullable @FFMPointer long hglrc);
        @FFMBooleanInt boolean ShareLists(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long hglrc1, @FFMPointer long hglrc2);
    }

    public static final int
        WGL_FONT_LINES    = 0,
        WGL_FONT_POLYGONS = 1;

    public static final int
        WGL_SWAP_MAIN_PLANE = 0x1,
        WGL_SWAP_OVERLAY1   = 0x2,
        WGL_SWAP_OVERLAY2   = 0x4,
        WGL_SWAP_OVERLAY3   = 0x8,
        WGL_SWAP_OVERLAY4   = 0x10,
        WGL_SWAP_OVERLAY5   = 0x20,
        WGL_SWAP_OVERLAY6   = 0x40,
        WGL_SWAP_OVERLAY7   = 0x80,
        WGL_SWAP_OVERLAY8   = 0x100,
        WGL_SWAP_OVERLAY9   = 0x200,
        WGL_SWAP_OVERLAY10  = 0x400,
        WGL_SWAP_OVERLAY11  = 0x800,
        WGL_SWAP_OVERLAY12  = 0x1000,
        WGL_SWAP_OVERLAY13  = 0x2000,
        WGL_SWAP_OVERLAY14  = 0x4000,
        WGL_SWAP_OVERLAY15  = 0x8000,
        WGL_SWAP_UNDERLAY1  = 0x10000,
        WGL_SWAP_UNDERLAY2  = 0x20000,
        WGL_SWAP_UNDERLAY3  = 0x40000,
        WGL_SWAP_UNDERLAY4  = 0x80000,
        WGL_SWAP_UNDERLAY5  = 0x100000,
        WGL_SWAP_UNDERLAY6  = 0x200000,
        WGL_SWAP_UNDERLAY7  = 0x400000,
        WGL_SWAP_UNDERLAY8  = 0x800000,
        WGL_SWAP_UNDERLAY9  = 0x1000000,
        WGL_SWAP_UNDERLAY10 = 0x2000000,
        WGL_SWAP_UNDERLAY11 = 0x4000000,
        WGL_SWAP_UNDERLAY12 = 0x8000000,
        WGL_SWAP_UNDERLAY13 = 0x10000000,
        WGL_SWAP_UNDERLAY14 = 0x20000000,
        WGL_SWAP_UNDERLAY15 = 0x40000000;

    protected WGL() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglCreateContext ] ---

    /** {@code HGLRC wglCreateContext(HDC hdc)} */
    public static long nwglCreateContext(long _GetLastError, long hdc) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.CreateContext(__state, hdc);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code HGLRC wglCreateContext(HDC hdc)} */
    public static @NativeType("HGLRC") long wglCreateContext(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HDC") long hdc) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglCreateContext(memAddressSafe(_GetLastError), hdc);
    }

    // --- [ wglCreateLayerContext ] ---

    /** {@code HGLRC wglCreateLayerContext(HDC hdc, int layerPlane)} */
    public static long nwglCreateLayerContext(long _GetLastError, long hdc, int layerPlane) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.CreateLayerContext(__state, hdc, layerPlane);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code HGLRC wglCreateLayerContext(HDC hdc, int layerPlane)} */
    public static @NativeType("HGLRC") long wglCreateLayerContext(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HDC") long hdc, int layerPlane) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglCreateLayerContext(memAddressSafe(_GetLastError), hdc, layerPlane);
    }

    // --- [ wglCopyContext ] ---

    /** {@code BOOL wglCopyContext(HGLRC src, HGLRC dst, UINT mask)} */
    public static int nwglCopyContext(long _GetLastError, long src, long dst, int mask) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.CopyContext(__state, src, dst, mask) ? 1 : 0;
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code BOOL wglCopyContext(HGLRC src, HGLRC dst, UINT mask)} */
    public static @NativeType("BOOL") boolean wglCopyContext(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HGLRC") long src, @NativeType("HGLRC") long dst, @NativeType("UINT") int mask) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglCopyContext(memAddressSafe(_GetLastError), src, dst, mask) != 0;
    }

    // --- [ wglDeleteContext ] ---

    /** {@code BOOL wglDeleteContext(HGLRC context)} */
    public static int nwglDeleteContext(long _GetLastError, long context) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.DeleteContext(__state, context) ? 1 : 0;
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code BOOL wglDeleteContext(HGLRC context)} */
    public static @NativeType("BOOL") boolean wglDeleteContext(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HGLRC") long context) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglDeleteContext(memAddressSafe(_GetLastError), context) != 0;
    }

    // --- [ wglGetCurrentContext ] ---

    /** {@code HGLRC wglGetCurrentContext(void)} */
    public static long nwglGetCurrentContext(long _GetLastError) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.GetCurrentContext(__state);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code HGLRC wglGetCurrentContext(void)} */
    public static @NativeType("HGLRC") long wglGetCurrentContext(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglGetCurrentContext(memAddressSafe(_GetLastError));
    }

    // --- [ wglGetCurrentDC ] ---

    /** {@code HDC wglGetCurrentDC(void)} */
    public static @NativeType("HDC") long wglGetCurrentDC() {
        return $.GetCurrentDC();
    }

    // --- [ wglGetProcAddress ] ---

    /** {@code PROC wglGetProcAddress(LPCSTR proc)} */
    public static long nwglGetProcAddress(long _GetLastError, long proc) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.GetProcAddress(__state, proc);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code PROC wglGetProcAddress(LPCSTR proc)} */
    public static @NativeType("PROC") long wglGetProcAddress(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("LPCSTR") ByteBuffer proc) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
            checkNT1(proc);
        }
        return nwglGetProcAddress(memAddressSafe(_GetLastError), memAddress(proc));
    }

    /** {@code PROC wglGetProcAddress(LPCSTR proc)} */
    public static @NativeType("PROC") long wglGetProcAddress(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("LPCSTR") CharSequence proc) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(proc, true);
            var procEncoded = stack.getPointerAddress();
            return nwglGetProcAddress(memAddressSafe(_GetLastError), procEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ wglMakeCurrent ] ---

    /** {@code BOOL wglMakeCurrent(HDC hdc, HGLRC hglrc)} */
    public static int nwglMakeCurrent(long _GetLastError, long hdc, long hglrc) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.MakeCurrent(__state, hdc, hglrc) ? 1 : 0;
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code BOOL wglMakeCurrent(HDC hdc, HGLRC hglrc)} */
    public static @NativeType("BOOL") boolean wglMakeCurrent(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HDC") long hdc, @NativeType("HGLRC") long hglrc) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglMakeCurrent(memAddressSafe(_GetLastError), hdc, hglrc) != 0;
    }

    // --- [ wglShareLists ] ---

    /** {@code BOOL wglShareLists(HGLRC hglrc1, HGLRC hglrc2)} */
    public static int nwglShareLists(long _GetLastError, long hglrc1, long hglrc2) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.ShareLists(__state, hglrc1, hglrc2) ? 1 : 0;
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code BOOL wglShareLists(HGLRC hglrc1, HGLRC hglrc2)} */
    public static @NativeType("BOOL") boolean wglShareLists(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HGLRC") long hglrc1, @NativeType("HGLRC") long hglrc2) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nwglShareLists(memAddressSafe(_GetLastError), hglrc1, hglrc2) != 0;
    }

}