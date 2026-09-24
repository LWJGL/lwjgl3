/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package opengl.templates

import org.lwjgl.generator.*
import opengl.*
import opengl.BufferType.*

val GL31C = "GL31C".nativeClassGL("GL31C") {
    extends = GL30C

    ints(
        "R8_SNORM"..0x8F94,
        "RG8_SNORM"..0x8F95,
        "RGB8_SNORM"..0x8F96,
        "RGBA8_SNORM"..0x8F97,
        "R16_SNORM"..0x8F98,
        "RG16_SNORM"..0x8F99,
        "RGB16_SNORM"..0x8F9A,
        "RGBA16_SNORM"..0x8F9B
    )

    ints(
        "SIGNED_NORMALIZED"..0x8F9C
    )

    ints(
        "SAMPLER_BUFFER"..0x8DC2,
        "INT_SAMPLER_2D_RECT"..0x8DCD,
        "INT_SAMPLER_BUFFER"..0x8DD0,
        "UNSIGNED_INT_SAMPLER_2D_RECT"..0x8DD5,
        "UNSIGNED_INT_SAMPLER_BUFFER"..0x8DD8
    )

    // ARB_draw_instanced

    void(
        "DrawArraysInstanced",

        GLenum("mode"),
        GLint("first"),
        GLsizei("count"),
        GLsizei("primcount")
    )

    void(
        "DrawElementsInstanced",

        GLenum("mode"),
        AutoSizeShr("GLChecks.typeToByteShift(type)", "indices")..GLsizei("count"),
        AutoType("indices", GL_UNSIGNED_BYTE, GL_UNSIGNED_SHORT, GL_UNSIGNED_INT)..GLenum("type"),
        RawPointer..void.const.p("indices"),
        GLsizei("primcount")
    )

    // ARB_copy_buffer

    ints(
        "COPY_READ_BUFFER"..0x8F36,
        "COPY_WRITE_BUFFER"..0x8F37
    )

    void(
        "CopyBufferSubData",

        GLenum("readTarget"),
        GLenum("writeTarget"),
        GLintptr("readOffset"),
        GLintptr("writeOffset"),
        GLsizeiptr("size")
    )

    // NV_primitive_restart

    ints(
        "PRIMITIVE_RESTART"..0x8F9D
    )

    ints(
        "PRIMITIVE_RESTART_INDEX"..0x8F9E
    )

    void(
        "PrimitiveRestartIndex",

        GLuint("index")
    )

    // ARB_texture_buffer_object

    ints(
        "TEXTURE_BUFFER"..0x8C2A
    )

    ints(
        "MAX_TEXTURE_BUFFER_SIZE"..0x8C2B,
        "TEXTURE_BINDING_BUFFER"..0x8C2C,
        "TEXTURE_BUFFER_DATA_STORE_BINDING"..0x8C2D
    )

    void(
        "TexBuffer",

        GLenum("target"),
        GLenum("internalformat"),
        GLuint("buffer")
    )

    // ARB_texture_rectangle

    ints(
        "TEXTURE_RECTANGLE"..0x84F5
    )

    ints(
        "TEXTURE_BINDING_RECTANGLE"..0x84F6
    )

    ints(
        "PROXY_TEXTURE_RECTANGLE"..0x84F7
    )

    ints(
        "MAX_RECTANGLE_TEXTURE_SIZE"..0x84F8
    )

    ints(
        "SAMPLER_2D_RECT"..0x8B63
    )

    ints(
        "SAMPLER_2D_RECT_SHADOW"..0x8B64
    )

    // ARB_uniform_buffer_object

    ints(
        "UNIFORM_BUFFER"..0x8A11
    )

    ints(
        "UNIFORM_BUFFER_BINDING"..0x8A28
    )

    ints(
        "UNIFORM_BUFFER_START"..0x8A29,
        "UNIFORM_BUFFER_SIZE"..0x8A2A
    )

    ints(
        "MAX_VERTEX_UNIFORM_BLOCKS"..0x8A2B,
        "MAX_GEOMETRY_UNIFORM_BLOCKS"..0x8A2C,
        "MAX_FRAGMENT_UNIFORM_BLOCKS"..0x8A2D,
        "MAX_COMBINED_UNIFORM_BLOCKS"..0x8A2E,
        "MAX_UNIFORM_BUFFER_BINDINGS"..0x8A2F,
        "MAX_UNIFORM_BLOCK_SIZE"..0x8A30,
        "MAX_COMBINED_VERTEX_UNIFORM_COMPONENTS"..0x8A31,
        "MAX_COMBINED_GEOMETRY_UNIFORM_COMPONENTS"..0x8A32,
        "MAX_COMBINED_FRAGMENT_UNIFORM_COMPONENTS"..0x8A33,
        "UNIFORM_BUFFER_OFFSET_ALIGNMENT"..0x8A34
    )

    ints(
        "ACTIVE_UNIFORM_BLOCK_MAX_NAME_LENGTH"..0x8A35,
        "ACTIVE_UNIFORM_BLOCKS"..0x8A36
    )

    ints(
        "UNIFORM_TYPE"..0x8A37,
        "UNIFORM_SIZE"..0x8A38,
        "UNIFORM_NAME_LENGTH"..0x8A39,
        "UNIFORM_BLOCK_INDEX"..0x8A3A,
        "UNIFORM_OFFSET"..0x8A3B,
        "UNIFORM_ARRAY_STRIDE"..0x8A3C,
        "UNIFORM_MATRIX_STRIDE"..0x8A3D,
        "UNIFORM_IS_ROW_MAJOR"..0x8A3E
    )

    ints(
        "UNIFORM_BLOCK_BINDING"..0x8A3F,
        "UNIFORM_BLOCK_DATA_SIZE"..0x8A40,
        "UNIFORM_BLOCK_NAME_LENGTH"..0x8A41,
        "UNIFORM_BLOCK_ACTIVE_UNIFORMS"..0x8A42,
        "UNIFORM_BLOCK_ACTIVE_UNIFORM_INDICES"..0x8A43,
        "UNIFORM_BLOCK_REFERENCED_BY_VERTEX_SHADER"..0x8A44,
        "UNIFORM_BLOCK_REFERENCED_BY_GEOMETRY_SHADER"..0x8A45,
        "UNIFORM_BLOCK_REFERENCED_BY_FRAGMENT_SHADER"..0x8A46
    )

    ints(
        "INVALID_INDEX"..0xFFFFFFFF.i
    )

    void(
        "GetUniformIndices",

        GLuint("program"),
        AutoSize("uniformNames", "uniformIndices")..GLsizei("uniformCount"),
        PointerArray(GLcharASCII.p, "uniformName")..GLcharASCII.const.p.const.p("uniformNames"),
        ReturnParam..GLuint.p("uniformIndices")
    )

    void(
        "GetActiveUniformsiv",

        GLuint("program"),
        AutoSize("uniformIndices", "params")..GLsizei("uniformCount"),
        SingleValue("uniformIndex")..GLuint.const.p("uniformIndices"),
        GLenum("pname"),
        ReturnParam..GLint.p("params")
    )

    void(
        "GetActiveUniformName",

        GLuint("program"),
        GLuint("uniformIndex"),
        AutoSize("uniformName")..GLsizei("bufSize"),
        Check(1)..nullable..GLsizei.p("length"),
        Return("length", "glGetActiveUniformsi(program, uniformIndex, GL_UNIFORM_NAME_LENGTH)")..GLcharASCII.p("uniformName")
    )

    GLuint(
        "GetUniformBlockIndex",

        GLuint("program"),
        GLcharASCII.const.p("uniformBlockName")
    )

    void(
        "GetActiveUniformBlockiv",

        GLuint("program"),
        GLuint("uniformBlockIndex"),
        GLenum("pname"),
        Check(1)..ReturnParam..GLint.p("params")
    )

    void(
        "GetActiveUniformBlockName",

        GLuint("program"),
        GLuint("uniformBlockIndex"),
        AutoSize("uniformBlockName")..GLsizei("bufSize"),
        Check(1)..nullable..GLsizei.p("length"),
        Return("length", "glGetActiveUniformBlocki(program, uniformBlockIndex, GL_UNIFORM_BLOCK_NAME_LENGTH)")..GLcharASCII.p("uniformBlockName")
    )

    void(
        "UniformBlockBinding",

        GLuint("program"),
        GLuint("uniformBlockIndex"),
        GLuint("uniformBlockBinding")
    )
}