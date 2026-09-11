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

public class OESVertexArrayObject {

    static { GLES.initialize(); }

    public static final int GL_VERTEX_ARRAY_BINDING_OES = 0x85B5;

    protected OESVertexArrayObject() {
        throw new UnsupportedOperationException();
    }

    // --- [ glBindVertexArrayOES ] ---

    /** {@code void glBindVertexArrayOES(GLuint array)} */
    public static native void glBindVertexArrayOES(@NativeType("GLuint") int array);

    // --- [ glDeleteVertexArraysOES ] ---

    /** {@code void glDeleteVertexArraysOES(GLsizei n, GLuint const * arrays)} */
    public static native void nglDeleteVertexArraysOES(int n, long arrays);

    /** {@code void glDeleteVertexArraysOES(GLsizei n, GLuint const * arrays)} */
    public static void glDeleteVertexArraysOES(@NativeType("GLuint const *") IntBuffer arrays) {
        nglDeleteVertexArraysOES(arrays.remaining(), memAddress(arrays));
    }

    /** {@code void glDeleteVertexArraysOES(GLsizei n, GLuint const * arrays)} */
    public static void glDeleteVertexArraysOES(@NativeType("GLuint const *") int array) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var arrays = stack.ints(array);
            nglDeleteVertexArraysOES(1, memAddress(arrays));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGenVertexArraysOES ] ---

    /** {@code void glGenVertexArraysOES(GLsizei n, GLuint * arrays)} */
    public static native void nglGenVertexArraysOES(int n, long arrays);

    /** {@code void glGenVertexArraysOES(GLsizei n, GLuint * arrays)} */
    public static void glGenVertexArraysOES(@NativeType("GLuint *") IntBuffer arrays) {
        if (CHECKS) {
            check(arrays, 1);
        }
        nglGenVertexArraysOES(arrays.remaining(), memAddress(arrays));
    }

    /** {@code void glGenVertexArraysOES(GLsizei n, GLuint * arrays)} */
    public static @NativeType("void") int glGenVertexArraysOES() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var arrays = stack.callocInt(1);
            nglGenVertexArraysOES(1, memAddress(arrays));
            return arrays.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glIsVertexArrayOES ] ---

    /** {@code GLboolean glIsVertexArrayOES(GLuint array)} */
    public static native @NativeType("GLboolean") boolean glIsVertexArrayOES(@NativeType("GLuint") int array);

}