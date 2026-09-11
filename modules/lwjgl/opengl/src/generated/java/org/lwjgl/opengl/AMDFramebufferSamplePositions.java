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
import static org.lwjgl.system.MemoryUtil.*;

public class AMDFramebufferSamplePositions {

    static { GL.initialize(); }

    public static final int
        GL_SUBSAMPLE_DISTANCE_AMD          = 0x883F,
        GL_PIXELS_PER_SAMPLE_PATTERN_X_AMD = 0x91AE,
        GL_PIXELS_PER_SAMPLE_PATTERN_Y_AMD = 0x91AF,
        GL_ALL_PIXELS_AMD                  = 0xFFFFFFFF;

    protected AMDFramebufferSamplePositions() {
        throw new UnsupportedOperationException();
    }

    // --- [ glFramebufferSamplePositionsfvAMD ] ---

    /** {@code void glFramebufferSamplePositionsfvAMD(GLenum target, GLuint numsamples, GLuint pixelindex, GLfloat const * values)} */
    public static native void nglFramebufferSamplePositionsfvAMD(int target, int numsamples, int pixelindex, long values);

    /** {@code void glFramebufferSamplePositionsfvAMD(GLenum target, GLuint numsamples, GLuint pixelindex, GLfloat const * values)} */
    public static void glFramebufferSamplePositionsfvAMD(@NativeType("GLenum") int target, @NativeType("GLuint") int pixelindex, @Nullable @NativeType("GLfloat const *") FloatBuffer values) {
        nglFramebufferSamplePositionsfvAMD(target, remainingSafe(values) >> 1, pixelindex, memAddressSafe(values));
    }

    // --- [ glNamedFramebufferSamplePositionsfvAMD ] ---

    /** {@code void glNamedFramebufferSamplePositionsfvAMD(GLuint framebuffer, GLuint numsamples, GLuint pixelindex, GLfloat const * values)} */
    public static native void nglNamedFramebufferSamplePositionsfvAMD(int framebuffer, int numsamples, int pixelindex, long values);

    /** {@code void glNamedFramebufferSamplePositionsfvAMD(GLuint framebuffer, GLuint numsamples, GLuint pixelindex, GLfloat const * values)} */
    public static void glNamedFramebufferSamplePositionsfvAMD(@NativeType("GLuint") int framebuffer, @NativeType("GLuint") int pixelindex, @Nullable @NativeType("GLfloat const *") FloatBuffer values) {
        nglNamedFramebufferSamplePositionsfvAMD(framebuffer, remainingSafe(values) >> 1, pixelindex, memAddressSafe(values));
    }

    // --- [ glGetFramebufferParameterfvAMD ] ---

    /** {@code void glGetFramebufferParameterfvAMD(GLenum target, GLenum pname, GLuint numsamples, GLuint pixelindex, GLsizei size, GLfloat * values)} */
    public static native void nglGetFramebufferParameterfvAMD(int target, int pname, int numsamples, int pixelindex, int size, long values);

    /** {@code void glGetFramebufferParameterfvAMD(GLenum target, GLenum pname, GLuint numsamples, GLuint pixelindex, GLsizei size, GLfloat * values)} */
    public static void glGetFramebufferParameterfvAMD(@NativeType("GLenum") int target, @NativeType("GLenum") int pname, @NativeType("GLuint") int numsamples, @NativeType("GLuint") int pixelindex, @NativeType("GLfloat *") FloatBuffer values) {
        nglGetFramebufferParameterfvAMD(target, pname, numsamples, pixelindex, values.remaining() << 2, memAddress(values));
    }

    // --- [ glGetNamedFramebufferParameterfvAMD ] ---

    /** {@code void glGetNamedFramebufferParameterfvAMD(GLuint framebuffer, GLenum pname, GLuint numsamples, GLuint pixelindex, GLsizei size, GLfloat * values)} */
    public static native void nglGetNamedFramebufferParameterfvAMD(int framebuffer, int pname, int numsamples, int pixelindex, int size, long values);

    /** {@code void glGetNamedFramebufferParameterfvAMD(GLuint framebuffer, GLenum pname, GLuint numsamples, GLuint pixelindex, GLsizei size, GLfloat * values)} */
    public static void glGetNamedFramebufferParameterfvAMD(@NativeType("GLuint") int framebuffer, @NativeType("GLenum") int pname, @NativeType("GLuint") int numsamples, @NativeType("GLuint") int pixelindex, @NativeType("GLfloat *") FloatBuffer values) {
        nglGetNamedFramebufferParameterfvAMD(framebuffer, pname, numsamples, pixelindex, values.remaining() << 2, memAddress(values));
    }

}