/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class NVFence {

    static { GLES.initialize(); }

    public static final int GL_ALL_COMPLETED_NV = 0x84F2;

    public static final int
        GL_FENCE_STATUS_NV    = 0x84F3,
        GL_FENCE_CONDITION_NV = 0x84F4;

    protected NVFence() {
        throw new UnsupportedOperationException();
    }

    // --- [ glDeleteFencesNV ] ---

    /** {@code void glDeleteFencesNV(GLsizei n, GLuint const * fences)} */
    public static native void nglDeleteFencesNV(int n, long fences);

    /** {@code void glDeleteFencesNV(GLsizei n, GLuint const * fences)} */
    public static void glDeleteFencesNV(@NativeType("GLuint const *") IntBuffer fences) {
        nglDeleteFencesNV(fences.remaining(), memAddress(fences));
    }

    /** {@code void glDeleteFencesNV(GLsizei n, GLuint const * fences)} */
    public static void glDeleteFencesNV(@NativeType("GLuint const *") int fence) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var fences = stack.ints(fence);
            nglDeleteFencesNV(1, memAddress(fences));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGenFencesNV ] ---

    /** {@code void glGenFencesNV(GLsizei n, GLuint * fences)} */
    public static native void nglGenFencesNV(int n, long fences);

    /** {@code void glGenFencesNV(GLsizei n, GLuint * fences)} */
    public static void glGenFencesNV(@NativeType("GLuint *") IntBuffer fences) {
        nglGenFencesNV(fences.remaining(), memAddress(fences));
    }

    /** {@code void glGenFencesNV(GLsizei n, GLuint * fences)} */
    public static @NativeType("void") int glGenFencesNV() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var fences = stack.callocInt(1);
            nglGenFencesNV(1, memAddress(fences));
            return fences.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glIsFenceNV ] ---

    /** {@code GLboolean glIsFenceNV(GLuint fence)} */
    public static native @NativeType("GLboolean") boolean glIsFenceNV(@NativeType("GLuint") int fence);

    // --- [ glTestFenceNV ] ---

    /** {@code GLboolean glTestFenceNV(GLuint fence)} */
    public static native @NativeType("GLboolean") boolean glTestFenceNV(@NativeType("GLuint") int fence);

    // --- [ glGetFenceivNV ] ---

    /** {@code void glGetFenceivNV(GLuint fence, GLenum pname, GLint * params)} */
    public static native void nglGetFenceivNV(int fence, int pname, long params);

    /** {@code void glGetFenceivNV(GLuint fence, GLenum pname, GLint * params)} */
    public static void glGetFenceivNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (CHECKS) {
            check(params, 1);
        }
        nglGetFenceivNV(fence, pname, memAddress(params));
    }

    /** {@code void glGetFenceivNV(GLuint fence, GLenum pname, GLint * params)} */
    public static @NativeType("void") int glGetFenceiNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int pname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocInt(1);
            nglGetFenceivNV(fence, pname, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glFinishFenceNV ] ---

    /** {@code void glFinishFenceNV(GLuint fence)} */
    public static native void glFinishFenceNV(@NativeType("GLuint") int fence);

    // --- [ glSetFenceNV ] ---

    /** {@code void glSetFenceNV(GLuint fence, GLenum condition)} */
    public static native void glSetFenceNV(@NativeType("GLuint") int fence, @NativeType("GLenum") int condition);

}