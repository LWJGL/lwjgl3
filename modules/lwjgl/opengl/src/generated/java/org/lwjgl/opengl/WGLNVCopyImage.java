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

public class WGLNVCopyImage {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("wgl")
    public interface Binding {
        @FFMBooleanInt boolean CopyImageSubDataNV(MemorySegment __functionAddress, @FFMPointer long srcRC, @FFMUnsigned int srcName, @FFMUnsigned int srcTarget, int srcLevel, int srcX, int srcY, int srcZ, @FFMPointer long dstRC, @FFMUnsigned int dstName, @FFMUnsigned int dstTarget, int dstLevel, int dstX, int dstY, int dstZ, int width, int height, int depth);
    }

    protected WGLNVCopyImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ wglCopyImageSubDataNV ] ---

    /** {@code BOOL wglCopyImageSubDataNV(HGLRC srcRC, GLuint srcName, GLenum srcTarget, GLint srcLevel, GLint srcX, GLint srcY, GLint srcZ, HGLRC dstRC, GLuint dstName, GLenum dstTarget, GLint dstLevel, GLint dstX, GLint dstY, GLint dstZ, GLsizei width, GLsizei height, GLsizei depth)} */
    public static @NativeType("BOOL") boolean wglCopyImageSubDataNV(@NativeType("HGLRC") long srcRC, @NativeType("GLuint") int srcName, @NativeType("GLenum") int srcTarget, @NativeType("GLint") int srcLevel, @NativeType("GLint") int srcX, @NativeType("GLint") int srcY, @NativeType("GLint") int srcZ, @NativeType("HGLRC") long dstRC, @NativeType("GLuint") int dstName, @NativeType("GLenum") int dstTarget, @NativeType("GLint") int dstLevel, @NativeType("GLint") int dstX, @NativeType("GLint") int dstY, @NativeType("GLint") int dstZ, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth) {
        var __functionAddress = GL.getCapabilitiesWGL().wglCopyImageSubDataNV;
        return $.CopyImageSubDataNV(__functionAddress, srcRC, srcName, srcTarget, srcLevel, srcX, srcY, srcZ, dstRC, dstName, dstTarget, dstLevel, dstX, dstY, dstZ, width, height, depth);
    }

}