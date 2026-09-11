/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengles;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;

public class EXTMultiDrawArrays {

    static { GLES.initialize(); }

    protected EXTMultiDrawArrays() {
        throw new UnsupportedOperationException();
    }

    // --- [ glMultiDrawArraysEXT ] ---

    /** {@code void glMultiDrawArraysEXT(GLenum mode, GLint const * first, GLsizei const * count, GLsizei drawcount)} */
    public static native void nglMultiDrawArraysEXT(int mode, long first, long count, int drawcount);

    /** {@code void glMultiDrawArraysEXT(GLenum mode, GLint const * first, GLsizei const * count, GLsizei drawcount)} */
    public static void glMultiDrawArraysEXT(@NativeType("GLenum") int mode, @NativeType("GLint const *") IntBuffer first, @NativeType("GLsizei const *") IntBuffer count) {
        if (CHECKS) {
            check(count, first.remaining());
        }
        nglMultiDrawArraysEXT(mode, memAddress(first), memAddress(count), first.remaining());
    }

    // --- [ glMultiDrawElementsEXT ] ---

    /** {@code void glMultiDrawElementsEXT(GLenum mode, GLsizei const * count, GLenum type, void const * const * indices, GLsizei drawcount)} */
    public static native void nglMultiDrawElementsEXT(int mode, long count, int type, long indices, int drawcount);

    /** {@code void glMultiDrawElementsEXT(GLenum mode, GLsizei const * count, GLenum type, void const * const * indices, GLsizei drawcount)} */
    public static void glMultiDrawElementsEXT(@NativeType("GLenum") int mode, @NativeType("GLsizei const *") IntBuffer count, @NativeType("GLenum") int type, @NativeType("void const * const *") PointerBuffer indices) {
        if (CHECKS) {
            check(indices, count.remaining());
        }
        nglMultiDrawElementsEXT(mode, memAddress(count), type, memAddress(indices), count.remaining());
    }

}