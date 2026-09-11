/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.windows;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Kernel32 {

    private static final SharedLibrary KERNEL32 = new WindowsLibrary("kernel32.dll", WindowsLibrary.GetModuleHandleBootstrap("kernel32"));

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(KERNEL32, MethodHandles.lookup());

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    public interface Binding {
        @FFMName("GetModuleHandleW")
        @FFMPointer long GetModuleHandle(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMNullable @FFMPointer long moduleName);
        @FFMName("GetModuleFileNameW")
        int GetModuleFileName(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMNullable @FFMPointer long hModule, @FFMPointer long lpFilename, int nSize);
        @FFMName("LoadLibraryW")
        @FFMPointer long LoadLibrary(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long name);
        @FFMPointer long GetProcAddress(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long handle, @FFMPointer long name);
        @FFMBooleanInt boolean FreeLibrary(@FFMCaptureCallState("GetLastError") MemorySegment _GetLastError, @FFMPointer long handle);
    }

    /** Returns the kernel32 {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return KERNEL32;
    }

    protected Kernel32() {
        throw new UnsupportedOperationException();
    }

    // --- [ GetModuleHandle ] ---

    /** {@code HMODULE GetModuleHandle(LPCTSTR moduleName)} */
    public static long nGetModuleHandle(long _GetLastError, long moduleName) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.GetModuleHandle(__state, moduleName);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code HMODULE GetModuleHandle(LPCTSTR moduleName)} */
    public static @NativeType("HMODULE") long GetModuleHandle(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @Nullable @NativeType("LPCTSTR") ByteBuffer moduleName) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
            checkNT2Safe(moduleName);
        }
        return nGetModuleHandle(memAddressSafe(_GetLastError), memAddressSafe(moduleName));
    }

    /** {@code HMODULE GetModuleHandle(LPCTSTR moduleName)} */
    public static @NativeType("HMODULE") long GetModuleHandle(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @Nullable @NativeType("LPCTSTR") CharSequence moduleName) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF16Safe(moduleName, true);
            var moduleNameEncoded = moduleName == null ? NULL : stack.getPointerAddress();
            return nGetModuleHandle(memAddressSafe(_GetLastError), moduleNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ GetModuleFileName ] ---

    /** {@code DWORD GetModuleFileName(HMODULE hModule, LPTSTR lpFilename, DWORD nSize)} */
    public static int nGetModuleFileName(long _GetLastError, long hModule, long lpFilename, int nSize) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.GetModuleFileName(__state, hModule, lpFilename, nSize);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code DWORD GetModuleFileName(HMODULE hModule, LPTSTR lpFilename, DWORD nSize)} */
    public static @NativeType("DWORD") int GetModuleFileName(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HMODULE") long hModule, @NativeType("LPTSTR") ByteBuffer lpFilename) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nGetModuleFileName(memAddressSafe(_GetLastError), hModule, memAddress(lpFilename), lpFilename.remaining() >> 1);
    }

    /** {@code DWORD GetModuleFileName(HMODULE hModule, LPTSTR lpFilename, DWORD nSize)} */
    public static @NativeType("DWORD") String GetModuleFileName(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HMODULE") long hModule, @NativeType("DWORD") int nSize) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var lpFilename = stack.malloc(nSize << 1);
            var __result = nGetModuleFileName(memAddressSafe(_GetLastError), hModule, memAddress(lpFilename), nSize);
            return memUTF16(lpFilename, __result);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ LoadLibrary ] ---

    /** {@code HMODULE LoadLibrary(LPCTSTR name)} */
    public static long nLoadLibrary(long _GetLastError, long name) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.LoadLibrary(__state, name);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code HMODULE LoadLibrary(LPCTSTR name)} */
    public static @NativeType("HMODULE") long LoadLibrary(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("LPCTSTR") ByteBuffer name) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
            checkNT2(name);
        }
        return nLoadLibrary(memAddressSafe(_GetLastError), memAddress(name));
    }

    /** {@code HMODULE LoadLibrary(LPCTSTR name)} */
    public static @NativeType("HMODULE") long LoadLibrary(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("LPCTSTR") CharSequence name) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF16(name, true);
            var nameEncoded = stack.getPointerAddress();
            return nLoadLibrary(memAddressSafe(_GetLastError), nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ GetProcAddress ] ---

    /** {@code FARPROC GetProcAddress(HMODULE handle, LPCSTR name)} */
    public static long nGetProcAddress(long _GetLastError, long handle, long name) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            long __result = $.GetProcAddress(__state, handle, name);
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code FARPROC GetProcAddress(HMODULE handle, LPCSTR name)} */
    public static @NativeType("FARPROC") long GetProcAddress(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HMODULE") long handle, @NativeType("LPCSTR") ByteBuffer name) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
            checkNT1(name);
        }
        return nGetProcAddress(memAddressSafe(_GetLastError), handle, memAddress(name));
    }

    /** {@code FARPROC GetProcAddress(HMODULE handle, LPCSTR name)} */
    public static @NativeType("FARPROC") long GetProcAddress(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HMODULE") long handle, @NativeType("LPCSTR") CharSequence name) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(name, true);
            var nameEncoded = stack.getPointerAddress();
            return nGetProcAddress(memAddressSafe(_GetLastError), handle, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ FreeLibrary ] ---

    /** {@code BOOL FreeLibrary(HMODULE handle)} */
    public static int nFreeLibrary(long _GetLastError, long handle) {
        try (var stack = stackPush()) {
            var __state = MemorySegment.ofAddress(stack.nmalloc(CAPTURE_STATE_LAYOUT_ALIGNMENT, CAPTURE_STATE_LAYOUT_SIZE)).reinterpret(CAPTURE_STATE_LAYOUT_SIZE);
            int __result = $.FreeLibrary(__state, handle) ? 1 : 0;
            if (_GetLastError != NULL) {
                memPutInt(_GetLastError, memGetInt(__state.address() + CAPTURE_STATE_OFFSET_GetLastError));
            }
            return __result;
        }
    }

    /** {@code BOOL FreeLibrary(HMODULE handle)} */
    public static @NativeType("BOOL") boolean FreeLibrary(@Nullable @NativeType("DWORD *") IntBuffer _GetLastError, @NativeType("HMODULE") long handle) {
        if (CHECKS) {
            checkSafe(_GetLastError, 1);
        }
        return nFreeLibrary(memAddressSafe(_GetLastError), handle) != 0;
    }

}