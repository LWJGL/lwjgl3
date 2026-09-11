/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class WGLNVSwapGroup {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean JoinSwapGroupNV(MemorySegment __functionAddress, @FFMPointer long hDC, @FFMUnsigned int group);
        @FFMBooleanInt boolean BindSwapBarrierNV(MemorySegment __functionAddress, @FFMUnsigned int group, @FFMUnsigned int barrier);
        @FFMBooleanInt boolean QuerySwapGroupNV(MemorySegment __functionAddress, @FFMPointer long hDC, @FFMPointer long group, @FFMPointer long barrier);
        @FFMBooleanInt boolean QueryMaxSwapGroupsNV(MemorySegment __functionAddress, @FFMPointer long hDC, @FFMPointer long maxGroups, @FFMPointer long maxBarriers);
        @FFMBooleanInt boolean QueryFrameCountNV(MemorySegment __functionAddress, @FFMPointer long hDC, @FFMPointer long count);
        @FFMBooleanInt boolean ResetFrameCountNV(MemorySegment __functionAddress, @FFMPointer long hDC);
    }

    protected WGLNVSwapGroup() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglJoinSwapGroupNV ] ---

    /** {@code BOOL wglJoinSwapGroupNV(HDC hDC, GLuint group)} */
    public static @NativeType("BOOL") boolean wglJoinSwapGroupNV(@NativeType("HDC") long hDC, @NativeType("GLuint") int group) {
        var __functionAddress = GL.getCapabilitiesWGL().wglJoinSwapGroupNV;
        return $.JoinSwapGroupNV(__functionAddress, hDC, group);
    }

    // --- [ wglBindSwapBarrierNV ] ---

    /** {@code BOOL wglBindSwapBarrierNV(GLuint group, GLuint barrier)} */
    public static @NativeType("BOOL") boolean wglBindSwapBarrierNV(@NativeType("GLuint") int group, @NativeType("GLuint") int barrier) {
        var __functionAddress = GL.getCapabilitiesWGL().wglBindSwapBarrierNV;
        return $.BindSwapBarrierNV(__functionAddress, group, barrier);
    }

    // --- [ wglQuerySwapGroupNV ] ---

    /** {@code BOOL wglQuerySwapGroupNV(HDC hDC, GLuint * group, GLuint * barrier)} */
    public static int nwglQuerySwapGroupNV(long hDC, long group, long barrier) {
        var __functionAddress = GL.getCapabilitiesWGL().wglQuerySwapGroupNV;
        return $.QuerySwapGroupNV(__functionAddress, hDC, group, barrier) ? 1 : 0;
    }

    /** {@code BOOL wglQuerySwapGroupNV(HDC hDC, GLuint * group, GLuint * barrier)} */
    public static @NativeType("BOOL") boolean wglQuerySwapGroupNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer group, @NativeType("GLuint *") IntBuffer barrier) {
        if (CHECKS) {
            check(group, 1);
            check(barrier, 1);
        }
        return nwglQuerySwapGroupNV(hDC, memAddress(group), memAddress(barrier)) != 0;
    }

    // --- [ wglQueryMaxSwapGroupsNV ] ---

    /** {@code BOOL wglQueryMaxSwapGroupsNV(HDC hDC, GLuint * maxGroups, GLuint * maxBarriers)} */
    public static int nwglQueryMaxSwapGroupsNV(long hDC, long maxGroups, long maxBarriers) {
        var __functionAddress = GL.getCapabilitiesWGL().wglQueryMaxSwapGroupsNV;
        return $.QueryMaxSwapGroupsNV(__functionAddress, hDC, maxGroups, maxBarriers) ? 1 : 0;
    }

    /** {@code BOOL wglQueryMaxSwapGroupsNV(HDC hDC, GLuint * maxGroups, GLuint * maxBarriers)} */
    public static @NativeType("BOOL") boolean wglQueryMaxSwapGroupsNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer maxGroups, @NativeType("GLuint *") IntBuffer maxBarriers) {
        if (CHECKS) {
            check(maxGroups, 1);
            check(maxBarriers, 1);
        }
        return nwglQueryMaxSwapGroupsNV(hDC, memAddress(maxGroups), memAddress(maxBarriers)) != 0;
    }

    // --- [ wglQueryFrameCountNV ] ---

    /** {@code BOOL wglQueryFrameCountNV(HDC hDC, GLuint * count)} */
    public static int nwglQueryFrameCountNV(long hDC, long count) {
        var __functionAddress = GL.getCapabilitiesWGL().wglQueryFrameCountNV;
        return $.QueryFrameCountNV(__functionAddress, hDC, count) ? 1 : 0;
    }

    /** {@code BOOL wglQueryFrameCountNV(HDC hDC, GLuint * count)} */
    public static @NativeType("BOOL") boolean wglQueryFrameCountNV(@NativeType("HDC") long hDC, @NativeType("GLuint *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return nwglQueryFrameCountNV(hDC, memAddress(count)) != 0;
    }

    // --- [ wglResetFrameCountNV ] ---

    /** {@code BOOL wglResetFrameCountNV(HDC hDC)} */
    public static @NativeType("BOOL") boolean wglResetFrameCountNV(@NativeType("HDC") long hDC) {
        var __functionAddress = GL.getCapabilitiesWGL().wglResetFrameCountNV;
        return $.ResetFrameCountNV(__functionAddress, hDC);
    }

}