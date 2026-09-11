/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opengl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class ARBShaderObjectsAPPLE {

    static { GL.initialize(); }

    public static final int GL_PROGRAM_OBJECT_ARB = 0x8B40;

    public static final int
        GL_OBJECT_TYPE_ARB                      = 0x8B4E,
        GL_OBJECT_SUBTYPE_ARB                   = 0x8B4F,
        GL_OBJECT_DELETE_STATUS_ARB             = 0x8B80,
        GL_OBJECT_COMPILE_STATUS_ARB            = 0x8B81,
        GL_OBJECT_LINK_STATUS_ARB               = 0x8B82,
        GL_OBJECT_VALIDATE_STATUS_ARB           = 0x8B83,
        GL_OBJECT_INFO_LOG_LENGTH_ARB           = 0x8B84,
        GL_OBJECT_ATTACHED_OBJECTS_ARB          = 0x8B85,
        GL_OBJECT_ACTIVE_UNIFORMS_ARB           = 0x8B86,
        GL_OBJECT_ACTIVE_UNIFORM_MAX_LENGTH_ARB = 0x8B87,
        GL_OBJECT_SHADER_SOURCE_LENGTH_ARB      = 0x8B88;

    public static final int GL_SHADER_OBJECT_ARB = 0x8B48;

    public static final int
        GL_FLOAT_VEC2_ARB             = 0x8B50,
        GL_FLOAT_VEC3_ARB             = 0x8B51,
        GL_FLOAT_VEC4_ARB             = 0x8B52,
        GL_INT_VEC2_ARB               = 0x8B53,
        GL_INT_VEC3_ARB               = 0x8B54,
        GL_INT_VEC4_ARB               = 0x8B55,
        GL_BOOL_ARB                   = 0x8B56,
        GL_BOOL_VEC2_ARB              = 0x8B57,
        GL_BOOL_VEC3_ARB              = 0x8B58,
        GL_BOOL_VEC4_ARB              = 0x8B59,
        GL_FLOAT_MAT2_ARB             = 0x8B5A,
        GL_FLOAT_MAT3_ARB             = 0x8B5B,
        GL_FLOAT_MAT4_ARB             = 0x8B5C,
        GL_SAMPLER_1D_ARB             = 0x8B5D,
        GL_SAMPLER_2D_ARB             = 0x8B5E,
        GL_SAMPLER_3D_ARB             = 0x8B5F,
        GL_SAMPLER_CUBE_ARB           = 0x8B60,
        GL_SAMPLER_1D_SHADOW_ARB      = 0x8B61,
        GL_SAMPLER_2D_SHADOW_ARB      = 0x8B62,
        GL_SAMPLER_2D_RECT_ARB        = 0x8B63,
        GL_SAMPLER_2D_RECT_SHADOW_ARB = 0x8B64;

    protected ARBShaderObjectsAPPLE() {
        throw new UnsupportedOperationException();
    }

    // --- [ glDeleteObjectARB ] ---

    /** {@code void glDeleteObjectARB(GLhandleARB obj)} */
    public static native void nglDeleteObjectARB(long obj);

    /** {@code void glDeleteObjectARB(GLhandleARB obj)} */
    public static void glDeleteObjectARB(@NativeType("GLhandleARB") long obj) {
        if (CHECKS) {
            check(obj);
        }
        nglDeleteObjectARB(obj);
    }

    // --- [ glGetHandleARB ] ---

    /** {@code GLhandleARB glGetHandleARB(GLenum pname)} */
    public static native @NativeType("GLhandleARB") long glGetHandleARB(@NativeType("GLenum") int pname);

    // --- [ glDetachObjectARB ] ---

    /** {@code void glDetachObjectARB(GLhandleARB containerObj, GLhandleARB attachedObj)} */
    public static native void nglDetachObjectARB(long containerObj, long attachedObj);

    /** {@code void glDetachObjectARB(GLhandleARB containerObj, GLhandleARB attachedObj)} */
    public static void glDetachObjectARB(@NativeType("GLhandleARB") long containerObj, @NativeType("GLhandleARB") long attachedObj) {
        if (CHECKS) {
            check(containerObj);
            check(attachedObj);
        }
        nglDetachObjectARB(containerObj, attachedObj);
    }

    // --- [ glCreateShaderObjectARB ] ---

    /** {@code GLhandleARB glCreateShaderObjectARB(GLenum shaderType)} */
    public static native @NativeType("GLhandleARB") long glCreateShaderObjectARB(@NativeType("GLenum") int shaderType);

    // --- [ glShaderSourceARB ] ---

    /** {@code void glShaderSourceARB(GLhandleARB shaderObj, GLsizei count, GLcharARB const ** string, GLint const * length)} */
    public static native void nglShaderSourceARB(long shaderObj, int count, long string, long length);

    /** {@code void glShaderSourceARB(GLhandleARB shaderObj, GLsizei count, GLcharARB const ** string, GLint const * length)} */
    public static void glShaderSourceARB(@NativeType("GLhandleARB") long shaderObj, @NativeType("GLcharARB const **") PointerBuffer string, @Nullable @NativeType("GLint const *") IntBuffer length) {
        if (CHECKS) {
            check(shaderObj);
            checkSafe(length, string.remaining());
        }
        nglShaderSourceARB(shaderObj, string.remaining(), memAddress(string), memAddressSafe(length));
    }

    /** {@code void glShaderSourceARB(GLhandleARB shaderObj, GLsizei count, GLcharARB const ** string, GLint const * length)} */
    public static void glShaderSourceARB(@NativeType("GLhandleARB") long shaderObj, @NativeType("GLcharARB const **") CharSequence... string) {
        if (CHECKS) {
            check(shaderObj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringAddress = apiArrayi(stack, MemoryUtil::memUTF8, string);
            nglShaderSourceARB(shaderObj, string.length, stringAddress, stringAddress - (string.length << 2));
            apiArrayFree(stringAddress, string.length);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void glShaderSourceARB(GLhandleARB shaderObj, GLsizei count, GLcharARB const ** string, GLint const * length)} */
    public static void glShaderSourceARB(@NativeType("GLhandleARB") long shaderObj, @NativeType("GLcharARB const **") CharSequence string) {
        if (CHECKS) {
            check(shaderObj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var stringAddress = apiArrayi(stack, MemoryUtil::memUTF8, string);
            nglShaderSourceARB(shaderObj, 1, stringAddress, stringAddress - 4);
            apiArrayFree(stringAddress, 1);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glCompileShaderARB ] ---

    /** {@code void glCompileShaderARB(GLhandleARB shaderObj)} */
    public static native void nglCompileShaderARB(long shaderObj);

    /** {@code void glCompileShaderARB(GLhandleARB shaderObj)} */
    public static void glCompileShaderARB(@NativeType("GLhandleARB") long shaderObj) {
        if (CHECKS) {
            check(shaderObj);
        }
        nglCompileShaderARB(shaderObj);
    }

    // --- [ glCreateProgramObjectARB ] ---

    /** {@code GLhandleARB glCreateProgramObjectARB(void)} */
    public static native @NativeType("GLhandleARB") long glCreateProgramObjectARB();

    // --- [ glAttachObjectARB ] ---

    /** {@code void glAttachObjectARB(GLhandleARB containerObj, GLhandleARB obj)} */
    public static native void nglAttachObjectARB(long containerObj, long obj);

    /** {@code void glAttachObjectARB(GLhandleARB containerObj, GLhandleARB obj)} */
    public static void glAttachObjectARB(@NativeType("GLhandleARB") long containerObj, @NativeType("GLhandleARB") long obj) {
        if (CHECKS) {
            check(containerObj);
            check(obj);
        }
        nglAttachObjectARB(containerObj, obj);
    }

    // --- [ glLinkProgramARB ] ---

    /** {@code void glLinkProgramARB(GLhandleARB programObj)} */
    public static native void nglLinkProgramARB(long programObj);

    /** {@code void glLinkProgramARB(GLhandleARB programObj)} */
    public static void glLinkProgramARB(@NativeType("GLhandleARB") long programObj) {
        if (CHECKS) {
            check(programObj);
        }
        nglLinkProgramARB(programObj);
    }

    // --- [ glUseProgramObjectARB ] ---

    /** {@code void glUseProgramObjectARB(GLhandleARB programObj)} */
    public static native void nglUseProgramObjectARB(long programObj);

    /** {@code void glUseProgramObjectARB(GLhandleARB programObj)} */
    public static void glUseProgramObjectARB(@NativeType("GLhandleARB") long programObj) {
        if (CHECKS) {
            check(programObj);
        }
        nglUseProgramObjectARB(programObj);
    }

    // --- [ glValidateProgramARB ] ---

    /** {@code void glValidateProgramARB(GLhandleARB programObj)} */
    public static native void nglValidateProgramARB(long programObj);

    /** {@code void glValidateProgramARB(GLhandleARB programObj)} */
    public static void glValidateProgramARB(@NativeType("GLhandleARB") long programObj) {
        if (CHECKS) {
            check(programObj);
        }
        nglValidateProgramARB(programObj);
    }

    // --- [ glUniform1fARB ] ---

    /** {@code void glUniform1fARB(GLint location, GLfloat v0)} */
    public static native void glUniform1fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0);

    // --- [ glUniform2fARB ] ---

    /** {@code void glUniform2fARB(GLint location, GLfloat v0, GLfloat v1)} */
    public static native void glUniform2fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1);

    // --- [ glUniform3fARB ] ---

    /** {@code void glUniform3fARB(GLint location, GLfloat v0, GLfloat v1, GLfloat v2)} */
    public static native void glUniform3fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2);

    // --- [ glUniform4fARB ] ---

    /** {@code void glUniform4fARB(GLint location, GLfloat v0, GLfloat v1, GLfloat v2, GLfloat v3)} */
    public static native void glUniform4fARB(@NativeType("GLint") int location, @NativeType("GLfloat") float v0, @NativeType("GLfloat") float v1, @NativeType("GLfloat") float v2, @NativeType("GLfloat") float v3);

    // --- [ glUniform1iARB ] ---

    /** {@code void glUniform1iARB(GLint location, GLint v0)} */
    public static native void glUniform1iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0);

    // --- [ glUniform2iARB ] ---

    /** {@code void glUniform2iARB(GLint location, GLint v0, GLint v1)} */
    public static native void glUniform2iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1);

    // --- [ glUniform3iARB ] ---

    /** {@code void glUniform3iARB(GLint location, GLint v0, GLint v1, GLint v2)} */
    public static native void glUniform3iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1, @NativeType("GLint") int v2);

    // --- [ glUniform4iARB ] ---

    /** {@code void glUniform4iARB(GLint location, GLint v0, GLint v1, GLint v2, GLint v3)} */
    public static native void glUniform4iARB(@NativeType("GLint") int location, @NativeType("GLint") int v0, @NativeType("GLint") int v1, @NativeType("GLint") int v2, @NativeType("GLint") int v3);

    // --- [ glUniform1fvARB ] ---

    /** {@code void glUniform1fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static native void nglUniform1fvARB(int location, int count, long value);

    /** {@code void glUniform1fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static void glUniform1fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniform1fvARB(location, value.remaining(), memAddress(value));
    }

    // --- [ glUniform2fvARB ] ---

    /** {@code void glUniform2fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static native void nglUniform2fvARB(int location, int count, long value);

    /** {@code void glUniform2fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static void glUniform2fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniform2fvARB(location, value.remaining() >> 1, memAddress(value));
    }

    // --- [ glUniform3fvARB ] ---

    /** {@code void glUniform3fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static native void nglUniform3fvARB(int location, int count, long value);

    /** {@code void glUniform3fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static void glUniform3fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniform3fvARB(location, value.remaining() / 3, memAddress(value));
    }

    // --- [ glUniform4fvARB ] ---

    /** {@code void glUniform4fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static native void nglUniform4fvARB(int location, int count, long value);

    /** {@code void glUniform4fvARB(GLint location, GLsizei count, GLfloat const * value)} */
    public static void glUniform4fvARB(@NativeType("GLint") int location, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniform4fvARB(location, value.remaining() >> 2, memAddress(value));
    }

    // --- [ glUniform1ivARB ] ---

    /** {@code void glUniform1ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static native void nglUniform1ivARB(int location, int count, long value);

    /** {@code void glUniform1ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static void glUniform1ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        nglUniform1ivARB(location, value.remaining(), memAddress(value));
    }

    // --- [ glUniform2ivARB ] ---

    /** {@code void glUniform2ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static native void nglUniform2ivARB(int location, int count, long value);

    /** {@code void glUniform2ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static void glUniform2ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        nglUniform2ivARB(location, value.remaining() >> 1, memAddress(value));
    }

    // --- [ glUniform3ivARB ] ---

    /** {@code void glUniform3ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static native void nglUniform3ivARB(int location, int count, long value);

    /** {@code void glUniform3ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static void glUniform3ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        nglUniform3ivARB(location, value.remaining() / 3, memAddress(value));
    }

    // --- [ glUniform4ivARB ] ---

    /** {@code void glUniform4ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static native void nglUniform4ivARB(int location, int count, long value);

    /** {@code void glUniform4ivARB(GLint location, GLsizei count, GLint const * value)} */
    public static void glUniform4ivARB(@NativeType("GLint") int location, @NativeType("GLint const *") IntBuffer value) {
        nglUniform4ivARB(location, value.remaining() >> 2, memAddress(value));
    }

    // --- [ glUniformMatrix2fvARB ] ---

    /** {@code void glUniformMatrix2fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static native void nglUniformMatrix2fvARB(int location, int count, boolean transpose, long value);

    /** {@code void glUniformMatrix2fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static void glUniformMatrix2fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniformMatrix2fvARB(location, value.remaining() >> 2, transpose, memAddress(value));
    }

    // --- [ glUniformMatrix3fvARB ] ---

    /** {@code void glUniformMatrix3fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static native void nglUniformMatrix3fvARB(int location, int count, boolean transpose, long value);

    /** {@code void glUniformMatrix3fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static void glUniformMatrix3fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniformMatrix3fvARB(location, value.remaining() / 9, transpose, memAddress(value));
    }

    // --- [ glUniformMatrix4fvARB ] ---

    /** {@code void glUniformMatrix4fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static native void nglUniformMatrix4fvARB(int location, int count, boolean transpose, long value);

    /** {@code void glUniformMatrix4fvARB(GLint location, GLsizei count, GLboolean transpose, GLfloat const * value)} */
    public static void glUniformMatrix4fvARB(@NativeType("GLint") int location, @NativeType("GLboolean") boolean transpose, @NativeType("GLfloat const *") FloatBuffer value) {
        nglUniformMatrix4fvARB(location, value.remaining() >> 4, transpose, memAddress(value));
    }

    // --- [ glGetObjectParameterfvARB ] ---

    /** {@code void glGetObjectParameterfvARB(GLhandleARB obj, GLenum pname, GLfloat * params)} */
    public static native void nglGetObjectParameterfvARB(long obj, int pname, long params);

    /** {@code void glGetObjectParameterfvARB(GLhandleARB obj, GLenum pname, GLfloat * params)} */
    public static void glGetObjectParameterfvARB(@NativeType("GLhandleARB") long obj, @NativeType("GLenum") int pname, @NativeType("GLfloat *") FloatBuffer params) {
        if (CHECKS) {
            check(obj);
            check(params, 1);
        }
        nglGetObjectParameterfvARB(obj, pname, memAddress(params));
    }

    // --- [ glGetObjectParameterivARB ] ---

    /** {@code void glGetObjectParameterivARB(GLhandleARB obj, GLenum pname, GLint * params)} */
    public static native void nglGetObjectParameterivARB(long obj, int pname, long params);

    /** {@code void glGetObjectParameterivARB(GLhandleARB obj, GLenum pname, GLint * params)} */
    public static void glGetObjectParameterivARB(@NativeType("GLhandleARB") long obj, @NativeType("GLenum") int pname, @NativeType("GLint *") IntBuffer params) {
        if (CHECKS) {
            check(obj);
            check(params, 1);
        }
        nglGetObjectParameterivARB(obj, pname, memAddress(params));
    }

    /** {@code void glGetObjectParameterivARB(GLhandleARB obj, GLenum pname, GLint * params)} */
    public static @NativeType("void") int glGetObjectParameteriARB(@NativeType("GLhandleARB") long obj, @NativeType("GLenum") int pname) {
        if (CHECKS) {
            check(obj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocInt(1);
            nglGetObjectParameterivARB(obj, pname, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetInfoLogARB ] ---

    /** {@code void glGetInfoLogARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * infoLog)} */
    public static native void nglGetInfoLogARB(long obj, int maxLength, long length, long infoLog);

    /** {@code void glGetInfoLogARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * infoLog)} */
    public static void glGetInfoLogARB(@NativeType("GLhandleARB") long obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer infoLog) {
        if (CHECKS) {
            check(obj);
            checkSafe(length, 1);
        }
        nglGetInfoLogARB(obj, infoLog.remaining(), memAddressSafe(length), memAddress(infoLog));
    }

    /** {@code void glGetInfoLogARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * infoLog)} */
    public static @NativeType("void") String glGetInfoLogARB(@NativeType("GLhandleARB") long obj, @NativeType("GLsizei") int maxLength) {
        if (CHECKS) {
            check(obj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var infoLog = memAlloc(maxLength);
        try {
            var length = stack.ints(0);
            nglGetInfoLogARB(obj, maxLength, memAddress(length), memAddress(infoLog));
            return memUTF8(infoLog, length.get(0));
        } finally {
            memFree(infoLog);
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void glGetInfoLogARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * infoLog)} */
    public static @NativeType("void") String glGetInfoLogARB(@NativeType("GLhandleARB") long obj) {
        return glGetInfoLogARB(obj, glGetObjectParameteriARB(obj, GL_OBJECT_INFO_LOG_LENGTH_ARB));
    }

    // --- [ glGetAttachedObjectsARB ] ---

    /** {@code void glGetAttachedObjectsARB(GLhandleARB containerObj, GLsizei maxCount, GLsizei * count, GLhandleARB * obj)} */
    public static native void nglGetAttachedObjectsARB(long containerObj, int maxCount, long count, long obj);

    /** {@code void glGetAttachedObjectsARB(GLhandleARB containerObj, GLsizei maxCount, GLsizei * count, GLhandleARB * obj)} */
    public static void glGetAttachedObjectsARB(@NativeType("GLhandleARB") long containerObj, @Nullable @NativeType("GLsizei *") IntBuffer count, @NativeType("GLhandleARB *") PointerBuffer obj) {
        if (CHECKS) {
            check(containerObj);
            checkSafe(count, 1);
        }
        nglGetAttachedObjectsARB(containerObj, obj.remaining(), memAddressSafe(count), memAddress(obj));
    }

    // --- [ glGetUniformLocationARB ] ---

    /** {@code GLint glGetUniformLocationARB(GLhandleARB programObj, GLcharARB const * name)} */
    public static native int nglGetUniformLocationARB(long programObj, long name);

    /** {@code GLint glGetUniformLocationARB(GLhandleARB programObj, GLcharARB const * name)} */
    public static @NativeType("GLint") int glGetUniformLocationARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLcharARB const *") ByteBuffer name) {
        if (CHECKS) {
            check(programObj);
            checkNT1(name);
        }
        return nglGetUniformLocationARB(programObj, memAddress(name));
    }

    /** {@code GLint glGetUniformLocationARB(GLhandleARB programObj, GLcharARB const * name)} */
    public static @NativeType("GLint") int glGetUniformLocationARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLcharARB const *") CharSequence name) {
        if (CHECKS) {
            check(programObj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            return nglGetUniformLocationARB(programObj, nameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetActiveUniformARB ] ---

    /** {@code void glGetActiveUniformARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei * length, GLint * size, GLenum * type, GLcharARB * name)} */
    public static native void nglGetActiveUniformARB(long programObj, int index, int maxLength, long length, long size, long type, long name);

    /** {@code void glGetActiveUniformARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei * length, GLint * size, GLenum * type, GLcharARB * name)} */
    public static void glGetActiveUniformARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLuint") int index, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type, @NativeType("GLcharARB *") ByteBuffer name) {
        if (CHECKS) {
            check(programObj);
            checkSafe(length, 1);
            check(size, 1);
            check(type, 1);
        }
        nglGetActiveUniformARB(programObj, index, name.remaining(), memAddressSafe(length), memAddress(size), memAddress(type), memAddress(name));
    }

    /** {@code void glGetActiveUniformARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei * length, GLint * size, GLenum * type, GLcharARB * name)} */
    public static @NativeType("void") String glGetActiveUniformARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLuint") int index, @NativeType("GLsizei") int maxLength, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        if (CHECKS) {
            check(programObj);
            check(size, 1);
            check(type, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var length = stack.ints(0);
            var name = stack.malloc(maxLength);
            nglGetActiveUniformARB(programObj, index, maxLength, memAddress(length), memAddress(size), memAddress(type), memAddress(name));
            return memUTF8(name, length.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void glGetActiveUniformARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei * length, GLint * size, GLenum * type, GLcharARB * name)} */
    public static @NativeType("void") String glGetActiveUniformARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLuint") int index, @NativeType("GLint *") IntBuffer size, @NativeType("GLenum *") IntBuffer type) {
        return glGetActiveUniformARB(programObj, index, glGetObjectParameteriARB(programObj, GL_OBJECT_ACTIVE_UNIFORM_MAX_LENGTH_ARB), size, type);
    }

    // --- [ glGetUniformfvARB ] ---

    /** {@code void glGetUniformfvARB(GLhandleARB programObj, GLint location, GLfloat * params)} */
    public static native void nglGetUniformfvARB(long programObj, int location, long params);

    /** {@code void glGetUniformfvARB(GLhandleARB programObj, GLint location, GLfloat * params)} */
    public static void glGetUniformfvARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLint") int location, @NativeType("GLfloat *") FloatBuffer params) {
        if (CHECKS) {
            check(programObj);
            check(params, 1);
        }
        nglGetUniformfvARB(programObj, location, memAddress(params));
    }

    /** {@code void glGetUniformfvARB(GLhandleARB programObj, GLint location, GLfloat * params)} */
    public static @NativeType("void") float glGetUniformfARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLint") int location) {
        if (CHECKS) {
            check(programObj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocFloat(1);
            nglGetUniformfvARB(programObj, location, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetUniformivARB ] ---

    /** {@code void glGetUniformivARB(GLhandleARB programObj, GLint location, GLint * params)} */
    public static native void nglGetUniformivARB(long programObj, int location, long params);

    /** {@code void glGetUniformivARB(GLhandleARB programObj, GLint location, GLint * params)} */
    public static void glGetUniformivARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLint") int location, @NativeType("GLint *") IntBuffer params) {
        if (CHECKS) {
            check(programObj);
            check(params, 1);
        }
        nglGetUniformivARB(programObj, location, memAddress(params));
    }

    /** {@code void glGetUniformivARB(GLhandleARB programObj, GLint location, GLint * params)} */
    public static @NativeType("void") int glGetUniformiARB(@NativeType("GLhandleARB") long programObj, @NativeType("GLint") int location) {
        if (CHECKS) {
            check(programObj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var params = stack.callocInt(1);
            nglGetUniformivARB(programObj, location, memAddress(params));
            return params.get(0);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glGetShaderSourceARB ] ---

    /** {@code void glGetShaderSourceARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * source)} */
    public static native void nglGetShaderSourceARB(long obj, int maxLength, long length, long source);

    /** {@code void glGetShaderSourceARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * source)} */
    public static void glGetShaderSourceARB(@NativeType("GLhandleARB") long obj, @Nullable @NativeType("GLsizei *") IntBuffer length, @NativeType("GLcharARB *") ByteBuffer source) {
        if (CHECKS) {
            check(obj);
            checkSafe(length, 1);
        }
        nglGetShaderSourceARB(obj, source.remaining(), memAddressSafe(length), memAddress(source));
    }

    /** {@code void glGetShaderSourceARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * source)} */
    public static @NativeType("void") String glGetShaderSourceARB(@NativeType("GLhandleARB") long obj, @NativeType("GLsizei") int maxLength) {
        if (CHECKS) {
            check(obj);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var source = memAlloc(maxLength);
        try {
            var length = stack.ints(0);
            nglGetShaderSourceARB(obj, maxLength, memAddress(length), memAddress(source));
            return memUTF8(source, length.get(0));
        } finally {
            memFree(source);
            stack.setPointer(stackPointer);
        }
    }

    /** {@code void glGetShaderSourceARB(GLhandleARB obj, GLsizei maxLength, GLsizei * length, GLcharARB * source)} */
    public static @NativeType("void") String glGetShaderSourceARB(@NativeType("GLhandleARB") long obj) {
        return glGetShaderSourceARB(obj, glGetObjectParameteriARB(obj, GL_OBJECT_SHADER_SOURCE_LENGTH_ARB));
    }

}