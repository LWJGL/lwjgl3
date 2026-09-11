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

public class GLXNVSwapGroup {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        @FFMBooleanInt boolean JoinSwapGroupNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, @FFMUnsigned int group);
        @FFMBooleanInt boolean BindSwapBarrierNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMUnsigned int group, @FFMUnsigned int barrier);
        @FFMBooleanInt boolean QuerySwapGroupNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMPointer long drawable, @FFMPointer long group, @FFMPointer long barrier);
        @FFMBooleanInt boolean QueryMaxSwapGroupsNV(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMPointer long maxGroups, @FFMPointer long maxBarriers);
        @FFMBooleanInt boolean QueryFrameCountNV(MemorySegment __functionAddress, @FFMPointer long display, int screen, @FFMPointer long count);
        @FFMBooleanInt boolean ResetFrameCountNV(MemorySegment __functionAddress, @FFMPointer long display, int screen);
    }

    protected GLXNVSwapGroup() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXJoinSwapGroupNV ] ---

    /** {@code Bool glXJoinSwapGroupNV(Display * display, GLXDrawable drawable, GLuint group)} */
    public static @NativeType("Bool") boolean glXJoinSwapGroupNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLuint") int group) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXJoinSwapGroupNV;
        return $.JoinSwapGroupNV(__functionAddress, display, drawable, group);
    }

    // --- [ glXBindSwapBarrierNV ] ---

    /** {@code Bool glXBindSwapBarrierNV(Display * display, GLuint group, GLuint barrier)} */
    public static @NativeType("Bool") boolean glXBindSwapBarrierNV(@NativeType("Display *") long display, @NativeType("GLuint") int group, @NativeType("GLuint") int barrier) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXBindSwapBarrierNV;
        return $.BindSwapBarrierNV(__functionAddress, display, group, barrier);
    }

    // --- [ glXQuerySwapGroupNV ] ---

    /** {@code Bool glXQuerySwapGroupNV(Display * display, GLXDrawable drawable, GLuint * group, GLuint * barrier)} */
    public static int nglXQuerySwapGroupNV(long display, long drawable, long group, long barrier) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQuerySwapGroupNV;
        return $.QuerySwapGroupNV(__functionAddress, display, drawable, group, barrier) ? 1 : 0;
    }

    /** {@code Bool glXQuerySwapGroupNV(Display * display, GLXDrawable drawable, GLuint * group, GLuint * barrier)} */
    public static @NativeType("Bool") boolean glXQuerySwapGroupNV(@NativeType("Display *") long display, @NativeType("GLXDrawable") long drawable, @NativeType("GLuint *") IntBuffer group, @NativeType("GLuint *") IntBuffer barrier) {
        if (CHECKS) {
            check(group, 1);
            check(barrier, 1);
        }
        return nglXQuerySwapGroupNV(display, drawable, memAddress(group), memAddress(barrier)) != 0;
    }

    // --- [ glXQueryMaxSwapGroupsNV ] ---

    /** {@code Bool glXQueryMaxSwapGroupsNV(Display * display, int screen, GLuint * maxGroups, GLuint * maxBarriers)} */
    public static int nglXQueryMaxSwapGroupsNV(long display, int screen, long maxGroups, long maxBarriers) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryMaxSwapGroupsNV;
        return $.QueryMaxSwapGroupsNV(__functionAddress, display, screen, maxGroups, maxBarriers) ? 1 : 0;
    }

    /** {@code Bool glXQueryMaxSwapGroupsNV(Display * display, int screen, GLuint * maxGroups, GLuint * maxBarriers)} */
    public static @NativeType("Bool") boolean glXQueryMaxSwapGroupsNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") IntBuffer maxGroups, @NativeType("GLuint *") IntBuffer maxBarriers) {
        if (CHECKS) {
            check(maxGroups, 1);
            check(maxBarriers, 1);
        }
        return nglXQueryMaxSwapGroupsNV(display, screen, memAddress(maxGroups), memAddress(maxBarriers)) != 0;
    }

    // --- [ glXQueryFrameCountNV ] ---

    /** {@code Bool glXQueryFrameCountNV(Display * display, int screen, GLuint * count)} */
    public static int nglXQueryFrameCountNV(long display, int screen, long count) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXQueryFrameCountNV;
        return $.QueryFrameCountNV(__functionAddress, display, screen, count) ? 1 : 0;
    }

    /** {@code Bool glXQueryFrameCountNV(Display * display, int screen, GLuint * count)} */
    public static @NativeType("Bool") boolean glXQueryFrameCountNV(@NativeType("Display *") long display, int screen, @NativeType("GLuint *") IntBuffer count) {
        if (CHECKS) {
            check(count, 1);
        }
        return nglXQueryFrameCountNV(display, screen, memAddress(count)) != 0;
    }

    // --- [ glXResetFrameCountNV ] ---

    /** {@code Bool glXResetFrameCountNV(Display * display, int screen)} */
    public static @NativeType("Bool") boolean glXResetFrameCountNV(@NativeType("Display *") long display, int screen) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXResetFrameCountNV;
        return $.ResetFrameCountNV(__functionAddress, display, screen);
    }

}