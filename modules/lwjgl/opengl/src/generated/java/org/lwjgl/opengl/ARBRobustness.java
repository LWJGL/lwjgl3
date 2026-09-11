/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class ARBRobustness {

    static { GL.initialize(); }

    public static final int
        GL_GUILTY_CONTEXT_RESET_ARB   = 0x8253,
        GL_INNOCENT_CONTEXT_RESET_ARB = 0x8254,
        GL_UNKNOWN_CONTEXT_RESET_ARB  = 0x8255;

    public static final int GL_RESET_NOTIFICATION_STRATEGY_ARB = 0x8256;

    public static final int
        GL_LOSE_CONTEXT_ON_RESET_ARB = 0x8252,
        GL_NO_RESET_NOTIFICATION_ARB = 0x8261;

    public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT_ARB = 0x4;

    protected ARBRobustness() {
        throw new UnsupportedOperationException();
    }

    // --- [ glGetGraphicsResetStatusARB ] ---

    /** {@code GLenum glGetGraphicsResetStatusARB(void)} */
    public static native @NativeType("GLenum") int glGetGraphicsResetStatusARB();

    // --- [ glGetnMapdvARB ] ---

    /** {@code void glGetnMapdvARB(GLenum target, GLenum query, GLsizei bufSize, GLdouble * data)} */
    public static native void nglGetnMapdvARB(int target, int query, int bufSize, long data);

    /** {@code void glGetnMapdvARB(GLenum target, GLenum query, GLsizei bufSize, GLdouble * data)} */
    public static void glGetnMapdvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLdouble *") DoubleBuffer data) {
        nglGetnMapdvARB(target, query, data.remaining(), memAddress(data));
    }

    /** {@code void glGetnMapdvARB(GLenum target, GLenum query, GLsizei bufSize, GLdouble * data)} */
    public static @NativeType("void") double glGetnMapdARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var data = stack.callocDouble(1);
            nglGetnMapdvARB(target, query, 1, memAddress(data));
            return data.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnMapfvARB ] ---

    /** {@code void glGetnMapfvARB(GLenum target, GLenum query, GLsizei bufSize, GLfloat * data)} */
    public static native void nglGetnMapfvARB(int target, int query, int bufSize, long data);

    /** {@code void glGetnMapfvARB(GLenum target, GLenum query, GLsizei bufSize, GLfloat * data)} */
    public static void glGetnMapfvARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLfloat *") FloatBuffer data) {
        nglGetnMapfvARB(target, query, data.remaining(), memAddress(data));
    }

    /** {@code void glGetnMapfvARB(GLenum target, GLenum query, GLsizei bufSize, GLfloat * data)} */
    public static @NativeType("void") float glGetnMapfARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var data = stack.callocFloat(1);
            nglGetnMapfvARB(target, query, 1, memAddress(data));
            return data.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnMapivARB ] ---

    /** {@code void glGetnMapivARB(GLenum target, GLenum query, GLsizei bufSize, GLint * data)} */
    public static native void nglGetnMapivARB(int target, int query, int bufSize, long data);

    /** {@code void glGetnMapivARB(GLenum target, GLenum query, GLsizei bufSize, GLint * data)} */
    public static void glGetnMapivARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query, @NativeType("GLint *") IntBuffer data) {
        nglGetnMapivARB(target, query, data.remaining(), memAddress(data));
    }

    /** {@code void glGetnMapivARB(GLenum target, GLenum query, GLsizei bufSize, GLint * data)} */
    public static @NativeType("void") int glGetnMapiARB(@NativeType("GLenum") int target, @NativeType("GLenum") int query) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var data = stack.callocInt(1);
            nglGetnMapivARB(target, query, 1, memAddress(data));
            return data.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnPixelMapfvARB ] ---

    /** {@code void glGetnPixelMapfvARB(GLenum map, GLsizei bufSize, GLfloat * data)} */
    public static native void nglGetnPixelMapfvARB(int map, int bufSize, long data);

    /** {@code void glGetnPixelMapfvARB(GLenum map, GLsizei bufSize, GLfloat * data)} */
    public static void glGetnPixelMapfvARB(@NativeType("GLenum") int map, @NativeType("GLfloat *") FloatBuffer data) {
        nglGetnPixelMapfvARB(map, data.remaining(), memAddress(data));
    }

    // --- [ glGetnPixelMapuivARB ] ---

    /** {@code void glGetnPixelMapuivARB(GLenum map, GLsizei bufSize, GLuint * data)} */
    public static native void nglGetnPixelMapuivARB(int map, int bufSize, long data);

    /** {@code void glGetnPixelMapuivARB(GLenum map, GLsizei bufSize, GLuint * data)} */
    public static void glGetnPixelMapuivARB(@NativeType("GLenum") int map, @NativeType("GLuint *") IntBuffer data) {
        nglGetnPixelMapuivARB(map, data.remaining(), memAddress(data));
    }

    // --- [ glGetnPixelMapusvARB ] ---

    /** {@code void glGetnPixelMapusvARB(GLenum map, GLsizei bufSize, GLushort * data)} */
    public static native void nglGetnPixelMapusvARB(int map, int bufSize, long data);

    /** {@code void glGetnPixelMapusvARB(GLenum map, GLsizei bufSize, GLushort * data)} */
    public static void glGetnPixelMapusvARB(@NativeType("GLenum") int map, @NativeType("GLushort *") ShortBuffer data) {
        nglGetnPixelMapusvARB(map, data.remaining(), memAddress(data));
    }

    // --- [ glGetnPolygonStippleARB ] ---

    /** {@code void glGetnPolygonStippleARB(GLsizei bufSize, GLubyte * pattern)} */
    public static native void nglGetnPolygonStippleARB(int bufSize, long pattern);

    /** {@code void glGetnPolygonStippleARB(GLsizei bufSize, GLubyte * pattern)} */
    public static void glGetnPolygonStippleARB(@NativeType("GLsizei") int bufSize, @NativeType("GLubyte *") long pattern) {
        nglGetnPolygonStippleARB(bufSize, pattern);
    }

    /** {@code void glGetnPolygonStippleARB(GLsizei bufSize, GLubyte * pattern)} */
    public static void glGetnPolygonStippleARB(@NativeType("GLubyte *") ByteBuffer pattern) {
        nglGetnPolygonStippleARB(pattern.remaining(), memAddress(pattern));
    }

    // --- [ glGetnTexImageARB ] ---

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static native void nglGetnTexImageARB(int tex, int level, int format, int type, int bufSize, long img);

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long img) {
        nglGetnTexImageARB(tex, level, format, type, bufSize, img);
    }

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer img) {
        nglGetnTexImageARB(tex, level, format, type, img.remaining(), memAddress(img));
    }

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer img) {
        nglGetnTexImageARB(tex, level, format, type, img.remaining() << 1, memAddress(img));
    }

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer img) {
        nglGetnTexImageARB(tex, level, format, type, img.remaining() << 2, memAddress(img));
    }

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer img) {
        nglGetnTexImageARB(tex, level, format, type, img.remaining() << 2, memAddress(img));
    }

    /** {@code void glGetnTexImageARB(GLenum tex, GLint level, GLenum format, GLenum type, GLsizei bufSize, void * img)} */
    public static void glGetnTexImageARB(@NativeType("GLenum") int tex, @NativeType("GLint") int level, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") DoubleBuffer img) {
        nglGetnTexImageARB(tex, level, format, type, img.remaining() << 3, memAddress(img));
    }

    // --- [ glReadnPixelsARB ] ---

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static native void nglReadnPixelsARB(int x, int y, int width, int height, int format, int type, int bufSize, long data);

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long data) {
        nglReadnPixelsARB(x, y, width, height, format, type, bufSize, data);
    }

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer data) {
        nglReadnPixelsARB(x, y, width, height, format, type, data.remaining(), memAddress(data));
    }

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer data) {
        nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 1, memAddress(data));
    }

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer data) {
        nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 2, memAddress(data));
    }

    /** {@code void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void * data)} */
    public static void glReadnPixelsARB(@NativeType("GLint") int x, @NativeType("GLint") int y, @NativeType("GLsizei") int width, @NativeType("GLsizei") int height, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer data) {
        nglReadnPixelsARB(x, y, width, height, format, type, data.remaining() << 2, memAddress(data));
    }

    // --- [ glGetnColorTableARB ] ---

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static native void nglGetnColorTableARB(int target, int format, int type, int bufSize, long table);

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long table) {
        nglGetnColorTableARB(target, format, type, bufSize, table);
    }

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer table) {
        nglGetnColorTableARB(target, format, type, table.remaining(), memAddress(table));
    }

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ShortBuffer table) {
        nglGetnColorTableARB(target, format, type, table.remaining() << 1, memAddress(table));
    }

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") IntBuffer table) {
        nglGetnColorTableARB(target, format, type, table.remaining() << 2, memAddress(table));
    }

    /** {@code void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * table)} */
    public static void glGetnColorTableARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") FloatBuffer table) {
        nglGetnColorTableARB(target, format, type, table.remaining() << 2, memAddress(table));
    }

    // --- [ glGetnConvolutionFilterARB ] ---

    /** {@code void glGetnConvolutionFilterARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * image)} */
    public static native void nglGetnConvolutionFilterARB(int target, int format, int type, int bufSize, long image);

    /** {@code void glGetnConvolutionFilterARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * image)} */
    public static void glGetnConvolutionFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long image) {
        nglGetnConvolutionFilterARB(target, format, type, bufSize, image);
    }

    /** {@code void glGetnConvolutionFilterARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void * image)} */
    public static void glGetnConvolutionFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer image) {
        nglGetnConvolutionFilterARB(target, format, type, image.remaining(), memAddress(image));
    }

    // --- [ glGetnSeparableFilterARB ] ---

    /** {@code void glGetnSeparableFilterARB(GLenum target, GLenum format, GLenum type, GLsizei rowBufSize, void * row, GLsizei columnBufSize, void * column, void * span)} */
    public static native void nglGetnSeparableFilterARB(int target, int format, int type, int rowBufSize, long row, int columnBufSize, long column, long span);

    /** {@code void glGetnSeparableFilterARB(GLenum target, GLenum format, GLenum type, GLsizei rowBufSize, void * row, GLsizei columnBufSize, void * column, void * span)} */
    public static void glGetnSeparableFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int rowBufSize, @NativeType("void *") long row, @NativeType("GLsizei") int columnBufSize, @NativeType("void *") long column, @Nullable @NativeType("void *") ByteBuffer span) {
        nglGetnSeparableFilterARB(target, format, type, rowBufSize, row, columnBufSize, column, memAddressSafe(span));
    }

    /** {@code void glGetnSeparableFilterARB(GLenum target, GLenum format, GLenum type, GLsizei rowBufSize, void * row, GLsizei columnBufSize, void * column, void * span)} */
    public static void glGetnSeparableFilterARB(@NativeType("GLenum") int target, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer row, @NativeType("void *") ByteBuffer column, @Nullable @NativeType("void *") ByteBuffer span) {
        nglGetnSeparableFilterARB(target, format, type, row.remaining(), memAddress(row), column.remaining(), memAddress(column), memAddressSafe(span));
    }

    // --- [ glGetnHistogramARB ] ---

    /** {@code void glGetnHistogramARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static native void nglGetnHistogramARB(int target, boolean reset, int format, int type, int bufSize, long values);

    /** {@code void glGetnHistogramARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static void glGetnHistogramARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long values) {
        nglGetnHistogramARB(target, reset, format, type, bufSize, values);
    }

    /** {@code void glGetnHistogramARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static void glGetnHistogramARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer values) {
        nglGetnHistogramARB(target, reset, format, type, values.remaining(), memAddress(values));
    }

    // --- [ glGetnMinmaxARB ] ---

    /** {@code void glGetnMinmaxARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static native void nglGetnMinmaxARB(int target, boolean reset, int format, int type, int bufSize, long values);

    /** {@code void glGetnMinmaxARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static void glGetnMinmaxARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("GLsizei") int bufSize, @NativeType("void *") long values) {
        nglGetnMinmaxARB(target, reset, format, type, bufSize, values);
    }

    /** {@code void glGetnMinmaxARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void * values)} */
    public static void glGetnMinmaxARB(@NativeType("GLenum") int target, @NativeType("GLboolean") boolean reset, @NativeType("GLenum") int format, @NativeType("GLenum") int type, @NativeType("void *") ByteBuffer values) {
        nglGetnMinmaxARB(target, reset, format, type, values.remaining(), memAddress(values));
    }

    // --- [ glGetnCompressedTexImageARB ] ---

    /** {@code void glGetnCompressedTexImageARB(GLenum target, GLint level, GLsizei bufSize, void * img)} */
    public static native void nglGetnCompressedTexImageARB(int target, int level, int bufSize, long img);

    /** {@code void glGetnCompressedTexImageARB(GLenum target, GLint level, GLsizei bufSize, void * img)} */
    public static void glGetnCompressedTexImageARB(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("GLsizei") int bufSize, @NativeType("void *") long img) {
        nglGetnCompressedTexImageARB(target, level, bufSize, img);
    }

    /** {@code void glGetnCompressedTexImageARB(GLenum target, GLint level, GLsizei bufSize, void * img)} */
    public static void glGetnCompressedTexImageARB(@NativeType("GLenum") int target, @NativeType("GLint") int level, @NativeType("void *") ByteBuffer img) {
        if (CHECKS) {
            if (DEBUG) {
                check(img, GL11.glGetTexLevelParameteri(target, level, GL13.GL_TEXTURE_COMPRESSED_IMAGE_SIZE));
            }
        }
        nglGetnCompressedTexImageARB(target, level, img.remaining(), memAddress(img));
    }

    // --- [ glGetnUniformfvARB ] ---

    /** {@code void glGetnUniformfvARB(GLuint program, GLint location, GLsizei bufSize, GLfloat * params)} */
    public static native void nglGetnUniformfvARB(int program, int location, int bufSize, long params);

    /** {@code void glGetnUniformfvARB(GLuint program, GLint location, GLsizei bufSize, GLfloat * params)} */
    public static void glGetnUniformfvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
        nglGetnUniformfvARB(program, location, params.remaining() << 2, memAddress(params));
    }

    /** {@code void glGetnUniformfvARB(GLuint program, GLint location, GLsizei bufSize, GLfloat * params)} */
    public static @NativeType("void") float glGetnUniformfARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocFloat(1);
            nglGetnUniformfvARB(program, location, 1 << 2, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnUniformivARB ] ---

    /** {@code void glGetnUniformivARB(GLuint program, GLint location, GLsizei bufSize, GLint * params)} */
    public static native void nglGetnUniformivARB(int program, int location, int bufSize, long params);

    /** {@code void glGetnUniformivARB(GLuint program, GLint location, GLsizei bufSize, GLint * params)} */
    public static void glGetnUniformivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
        nglGetnUniformivARB(program, location, params.remaining() << 2, memAddress(params));
    }

    /** {@code void glGetnUniformivARB(GLuint program, GLint location, GLsizei bufSize, GLint * params)} */
    public static @NativeType("void") int glGetnUniformiARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocInt(1);
            nglGetnUniformivARB(program, location, 1 << 2, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnUniformuivARB ] ---

    /** {@code void glGetnUniformuivARB(GLuint program, GLint location, GLsizei bufSize, GLuint * params)} */
    public static native void nglGetnUniformuivARB(int program, int location, int bufSize, long params);

    /** {@code void glGetnUniformuivARB(GLuint program, GLint location, GLsizei bufSize, GLuint * params)} */
    public static void glGetnUniformuivARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLuint *") IntBuffer params) {
        nglGetnUniformuivARB(program, location, params.remaining() << 2, memAddress(params));
    }

    /** {@code void glGetnUniformuivARB(GLuint program, GLint location, GLsizei bufSize, GLuint * params)} */
    public static @NativeType("void") int glGetnUniformuiARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocInt(1);
            nglGetnUniformuivARB(program, location, 1 << 2, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetnUniformdvARB ] ---

    /** {@code void glGetnUniformdvARB(GLuint program, GLint location, GLsizei bufSize, GLdouble * params)} */
    public static native void nglGetnUniformdvARB(int program, int location, int bufSize, long params);

    /** {@code void glGetnUniformdvARB(GLuint program, GLint location, GLsizei bufSize, GLdouble * params)} */
    public static void glGetnUniformdvARB(@NativeType("GLuint") int program, @NativeType("GLint") int location, @NativeType("GLdouble *") DoubleBuffer params) {
        nglGetnUniformdvARB(program, location, params.remaining() << 3, memAddress(params));
    }

    /** {@code void glGetnUniformdvARB(GLuint program, GLint location, GLsizei bufSize, GLdouble * params)} */
    public static @NativeType("void") double glGetnUniformdARB(@NativeType("GLuint") int program, @NativeType("GLint") int location) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocDouble(1);
            nglGetnUniformdvARB(program, location, 1 << 3, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}