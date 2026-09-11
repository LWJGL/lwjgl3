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

public class GLXNVCopyImage {

    public static final Binding $ = ffmGenerate(Binding.class, GL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("glX")
    public interface Binding {
        void CopyImageSubDataNV(MemorySegment __functionAddress, @FFMPointer long display, @FFMNullable @FFMPointer long srcCtx, @FFMUnsigned int srcName, @FFMUnsigned int srcTarget, int srcLevel, int srcX, int srcY, int srcZ, @FFMNullable @FFMPointer long dstCtx, @FFMUnsigned int dstName, @FFMUnsigned int dstTarget, int dstLevel, int dstX, int dstY, int dstZ, int width, int height, int depth);
    }

    protected GLXNVCopyImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ glXCopyImageSubDataNV ] ---

    /** {@code void glXCopyImageSubDataNV(Display * display, GLXContext srcCtx, GLuint srcName, GLenum srcTarget, GLint srcLevel, GLint srcX, GLint srcY, GLint srcZ, GLXContext dstCtx, GLuint dstName, GLenum dstTarget, GLint dstLevel, GLint dstX, GLint dstY, GLint dstZ, GLsizei width, GLsizei height, GLsizei depth)} */
    public static void glXCopyImageSubDataNV(@NativeType("Display *") long display, @NativeType("GLXContext") long srcCtx, @NativeType("GLuint") int srcName, @NativeType("GLenum") int srcTarget, @NativeType("GLint") int srcLevel, @NativeType("GLint") int srcX, @NativeType("GLint") int srcY, @NativeType("GLint") int srcZ, @NativeType("GLXContext") long dstCtx, @NativeType("GLuint") int dstName, @NativeType("GLenum") int dstTarget, @NativeType("GLint") int dstLevel, @NativeType("GLint") int dstX, @NativeType("GLint") int dstY, @NativeType("GLint") int dstZ, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLsizei") int depth) {
        var __functionAddress = GL.getCapabilitiesGLXClient().glXCopyImageSubDataNV;
        $.CopyImageSubDataNV(__functionAddress, display, srcCtx, srcName, srcTarget, srcLevel, srcX, srcY, srcZ, dstCtx, dstName, dstTarget, dstLevel, dstX, dstY, dstZ, width, height, depth);
    }

}