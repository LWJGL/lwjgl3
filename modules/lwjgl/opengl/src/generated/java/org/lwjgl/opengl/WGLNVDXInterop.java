/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLNVDXInterop {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean DXSetResourceShareHandleNV(MemorySegment __functionAddress, @FFMPointer long dxObject, @FFMPointer long shareHandle);
        @FFMPointer long DXOpenDeviceNV(MemorySegment __functionAddress, @FFMPointer long dxDevice);
        @FFMBooleanInt boolean DXCloseDeviceNV(MemorySegment __functionAddress, @FFMPointer long device);
        @FFMPointer long DXRegisterObjectNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long dxResource, @FFMUnsigned int name, @FFMUnsigned int type, @FFMUnsigned int access);
        @FFMBooleanInt boolean DXUnregisterObjectNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long object);
        @FFMBooleanInt boolean DXObjectAccessNV(MemorySegment __functionAddress, @FFMPointer long object, @FFMUnsigned int access);
        @FFMBooleanInt boolean DXLockObjectsNV(MemorySegment __functionAddress, @FFMPointer long device, int count, @FFMPointer long objects);
        @FFMBooleanInt boolean DXUnlockObjectsNV(MemorySegment __functionAddress, @FFMPointer long device, int count, @FFMPointer long objects);
    }

    public static final int
        WGL_ACCESS_READ_ONLY_NV     = 0x0,
        WGL_ACCESS_READ_WRITE_NV    = 0x1,
        WGL_ACCESS_WRITE_DISCARD_NV = 0x2;

    protected WGLNVDXInterop() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglDXSetResourceShareHandleNV ] ---

    /** {@code BOOL wglDXSetResourceShareHandleNV(void * dxObject, HANDLE shareHandle)} */
    public static @NativeType("BOOL") boolean wglDXSetResourceShareHandleNV(@NativeType("void *") long dxObject, @NativeType("HANDLE") long shareHandle) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXSetResourceShareHandleNV;
        return $.DXSetResourceShareHandleNV(__functionAddress, dxObject, shareHandle);
    }

    // --- [ wglDXOpenDeviceNV ] ---

    /** {@code HANDLE wglDXOpenDeviceNV(void * dxDevice)} */
    public static @NativeType("HANDLE") long wglDXOpenDeviceNV(@NativeType("void *") long dxDevice) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXOpenDeviceNV;
        return $.DXOpenDeviceNV(__functionAddress, dxDevice);
    }

    // --- [ wglDXCloseDeviceNV ] ---

    /** {@code BOOL wglDXCloseDeviceNV(HANDLE device)} */
    public static @NativeType("BOOL") boolean wglDXCloseDeviceNV(@NativeType("HANDLE") long device) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXCloseDeviceNV;
        return $.DXCloseDeviceNV(__functionAddress, device);
    }

    // --- [ wglDXRegisterObjectNV ] ---

    /** {@code HANDLE wglDXRegisterObjectNV(HANDLE device, void * dxResource, GLuint name, GLenum type, GLenum access)} */
    public static @NativeType("HANDLE") long wglDXRegisterObjectNV(@NativeType("HANDLE") long device, @NativeType("void *") long dxResource, @NativeType("GLuint") int name, @NativeType("GLenum") int type, @NativeType("GLenum") int access) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXRegisterObjectNV;
        return $.DXRegisterObjectNV(__functionAddress, device, dxResource, name, type, access);
    }

    // --- [ wglDXUnregisterObjectNV ] ---

    /** {@code BOOL wglDXUnregisterObjectNV(HANDLE device, HANDLE object)} */
    public static @NativeType("BOOL") boolean wglDXUnregisterObjectNV(@NativeType("HANDLE") long device, @NativeType("HANDLE") long object) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXUnregisterObjectNV;
        return $.DXUnregisterObjectNV(__functionAddress, device, object);
    }

    // --- [ wglDXObjectAccessNV ] ---

    /** {@code BOOL wglDXObjectAccessNV(HANDLE object, GLenum access)} */
    public static @NativeType("BOOL") boolean wglDXObjectAccessNV(@NativeType("HANDLE") long object, @NativeType("GLenum") int access) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXObjectAccessNV;
        return $.DXObjectAccessNV(__functionAddress, object, access);
    }

    // --- [ wglDXLockObjectsNV ] ---

    /** {@code BOOL wglDXLockObjectsNV(HANDLE device, GLint count, HANDLE * objects)} */
    public static int nwglDXLockObjectsNV(long device, int count, long objects) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXLockObjectsNV;
        return $.DXLockObjectsNV(__functionAddress, device, count, objects) ? 1 : 0;
    }

    /** {@code BOOL wglDXLockObjectsNV(HANDLE device, GLint count, HANDLE * objects)} */
    public static @NativeType("BOOL") boolean wglDXLockObjectsNV(@NativeType("HANDLE") long device, @NativeType("HANDLE *") PointerBuffer objects) {
        return nwglDXLockObjectsNV(device, objects.remaining(), memAddress(objects)) != 0;
    }

    // --- [ wglDXUnlockObjectsNV ] ---

    /** {@code BOOL wglDXUnlockObjectsNV(HANDLE device, GLint count, HANDLE * objects)} */
    public static int nwglDXUnlockObjectsNV(long device, int count, long objects) {
        var __functionAddress = GL.getCapabilitiesWGL().wglDXUnlockObjectsNV;
        return $.DXUnlockObjectsNV(__functionAddress, device, count, objects) ? 1 : 0;
    }

    /** {@code BOOL wglDXUnlockObjectsNV(HANDLE device, GLint count, HANDLE * objects)} */
    public static @NativeType("BOOL") boolean wglDXUnlockObjectsNV(@NativeType("HANDLE") long device, @NativeType("HANDLE *") PointerBuffer objects) {
        return nwglDXUnlockObjectsNV(device, objects.remaining(), memAddress(objects)) != 0;
    }

}