/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class CL10GL {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateFromGLBuffer(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int bufobj, @FFMNullable @FFMPointer long errcode_ret);
        @FFMPointer long CreateFromGLTexture2D(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int texture_target, int miplevel, @FFMUnsigned int texture, @FFMNullable @FFMPointer long errcode_ret);
        @FFMPointer long CreateFromGLTexture3D(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int texture_target, int miplevel, @FFMUnsigned int texture, @FFMNullable @FFMPointer long errcode_ret);
        @FFMPointer long CreateFromGLRenderbuffer(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMUnsigned int renderbuffer, @FFMNullable @FFMPointer long errcode_ret);
        int GetGLObjectInfo(MemorySegment __functionAddress, @FFMPointer long memobj, @FFMNullable @FFMPointer long gl_object_type, @FFMNullable @FFMPointer long gl_object_name);
        int GetGLTextureInfo(MemorySegment __functionAddress, @FFMPointer long memobj, int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
        int EnqueueAcquireGLObjects(MemorySegment __functionAddress, @FFMPointer long command_queue, @FFMUnsigned int num_objects, @FFMPointer long mem_objects, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
        int EnqueueReleaseGLObjects(MemorySegment __functionAddress, @FFMPointer long command_queue, @FFMUnsigned int num_objects, @FFMPointer long mem_objects, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
    }

    public static final int
        CL_INVALID_GL_OBJECT = -60,
        CL_INVALID_MIP_LEVEL = -62;

    public static final int
        CL_GL_OBJECT_BUFFER       = 0x2000,
        CL_GL_OBJECT_TEXTURE2D    = 0x2001,
        CL_GL_OBJECT_TEXTURE3D    = 0x2002,
        CL_GL_OBJECT_RENDERBUFFER = 0x2003;

    public static final int
        CL_GL_TEXTURE_TARGET = 0x2004,
        CL_GL_MIPMAP_LEVEL   = 0x2005;

    protected CL10GL() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateFromGLBuffer ] ---

    /** {@code cl_mem clCreateFromGLBuffer(cl_context context, cl_mem_flags flags, GLuint bufobj, cl_int * errcode_ret)} */
    public static long nclCreateFromGLBuffer(long context, long flags, int bufobj, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateFromGLBuffer;
        return $.CreateFromGLBuffer(__functionAddress, context, flags, bufobj, errcode_ret);
    }

    /** {@code cl_mem clCreateFromGLBuffer(cl_context context, cl_mem_flags flags, GLuint bufobj, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateFromGLBuffer(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("GLuint") int bufobj, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateFromGLBuffer(context, flags, bufobj, memAddressSafe(errcode_ret));
    }

    // --- [ clCreateFromGLTexture2D ] ---

    /** {@code cl_mem clCreateFromGLTexture2D(cl_context context, cl_mem_flags flags, GLenum texture_target, GLint miplevel, GLuint texture, cl_int * errcode_ret)} */
    public static long nclCreateFromGLTexture2D(long context, long flags, int texture_target, int miplevel, int texture, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateFromGLTexture2D;
        return $.CreateFromGLTexture2D(__functionAddress, context, flags, texture_target, miplevel, texture, errcode_ret);
    }

    /** {@code cl_mem clCreateFromGLTexture2D(cl_context context, cl_mem_flags flags, GLenum texture_target, GLint miplevel, GLuint texture, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateFromGLTexture2D(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("GLenum") int texture_target, @NativeType("GLint") int miplevel, @NativeType("GLuint") int texture, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateFromGLTexture2D(context, flags, texture_target, miplevel, texture, memAddressSafe(errcode_ret));
    }

    // --- [ clCreateFromGLTexture3D ] ---

    /** {@code cl_mem clCreateFromGLTexture3D(cl_context context, cl_mem_flags flags, GLenum texture_target, GLint miplevel, GLuint texture, cl_int * errcode_ret)} */
    public static long nclCreateFromGLTexture3D(long context, long flags, int texture_target, int miplevel, int texture, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateFromGLTexture3D;
        return $.CreateFromGLTexture3D(__functionAddress, context, flags, texture_target, miplevel, texture, errcode_ret);
    }

    /** {@code cl_mem clCreateFromGLTexture3D(cl_context context, cl_mem_flags flags, GLenum texture_target, GLint miplevel, GLuint texture, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateFromGLTexture3D(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("GLenum") int texture_target, @NativeType("GLint") int miplevel, @NativeType("GLuint") int texture, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateFromGLTexture3D(context, flags, texture_target, miplevel, texture, memAddressSafe(errcode_ret));
    }

    // --- [ clCreateFromGLRenderbuffer ] ---

    /** {@code cl_mem clCreateFromGLRenderbuffer(cl_context context, cl_mem_flags flags, GLuint renderbuffer, cl_int * errcode_ret)} */
    public static long nclCreateFromGLRenderbuffer(long context, long flags, int renderbuffer, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateFromGLRenderbuffer;
        return $.CreateFromGLRenderbuffer(__functionAddress, context, flags, renderbuffer, errcode_ret);
    }

    /** {@code cl_mem clCreateFromGLRenderbuffer(cl_context context, cl_mem_flags flags, GLuint renderbuffer, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateFromGLRenderbuffer(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("GLuint") int renderbuffer, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateFromGLRenderbuffer(context, flags, renderbuffer, memAddressSafe(errcode_ret));
    }

    // --- [ clGetGLObjectInfo ] ---

    /** {@code cl_int clGetGLObjectInfo(cl_mem memobj, cl_gl_object_type * gl_object_type, GLuint * gl_object_name)} */
    public static int nclGetGLObjectInfo(long memobj, long gl_object_type, long gl_object_name) {
        var __functionAddress = CL.getICD().clGetGLObjectInfo;
        return $.GetGLObjectInfo(__functionAddress, memobj, gl_object_type, gl_object_name);
    }

    /** {@code cl_int clGetGLObjectInfo(cl_mem memobj, cl_gl_object_type * gl_object_type, GLuint * gl_object_name)} */
    public static @NativeType("cl_int") int clGetGLObjectInfo(@NativeType("cl_mem") long memobj, @Nullable @NativeType("cl_gl_object_type *") IntBuffer gl_object_type, @Nullable @NativeType("GLuint *") IntBuffer gl_object_name) {
        if (CHECKS) {
            checkSafe(gl_object_type, 1);
            checkSafe(gl_object_name, 1);
        }
        return nclGetGLObjectInfo(memobj, memAddressSafe(gl_object_type), memAddressSafe(gl_object_name));
    }

    // --- [ clGetGLTextureInfo ] ---

    /** {@code cl_int clGetGLTextureInfo(cl_mem memobj, cl_gl_texture_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetGLTextureInfo(long memobj, int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetGLTextureInfo;
        return $.GetGLTextureInfo(__functionAddress, memobj, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetGLTextureInfo(cl_mem memobj, cl_gl_texture_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetGLTextureInfo(@NativeType("cl_mem") long memobj, @NativeType("cl_gl_texture_info") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetGLTextureInfo(memobj, param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetGLTextureInfo(cl_mem memobj, cl_gl_texture_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetGLTextureInfo(@NativeType("cl_mem") long memobj, @NativeType("cl_gl_texture_info") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetGLTextureInfo(memobj, param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    // --- [ clEnqueueAcquireGLObjects ] ---

    /** {@code cl_int clEnqueueAcquireGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueAcquireGLObjects(long command_queue, int num_objects, long mem_objects, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueAcquireGLObjects;
        return $.EnqueueAcquireGLObjects(__functionAddress, command_queue, num_objects, mem_objects, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueAcquireGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueAcquireGLObjects(@NativeType("cl_command_queue") long command_queue, @NativeType("cl_mem const *") PointerBuffer mem_objects, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        return nclEnqueueAcquireGLObjects(command_queue, mem_objects.remaining(), memAddress(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

    /** {@code cl_int clEnqueueAcquireGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueAcquireGLObjects(@NativeType("cl_command_queue") long command_queue, @NativeType("cl_mem const *") long mem_object, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var mem_objects = stack.pointers(mem_object);
            return nclEnqueueAcquireGLObjects(command_queue, 1, memAddress(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ clEnqueueReleaseGLObjects ] ---

    /** {@code cl_int clEnqueueReleaseGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueReleaseGLObjects(long command_queue, int num_objects, long mem_objects, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueReleaseGLObjects;
        return $.EnqueueReleaseGLObjects(__functionAddress, command_queue, num_objects, mem_objects, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueReleaseGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueReleaseGLObjects(@NativeType("cl_command_queue") long command_queue, @NativeType("cl_mem const *") PointerBuffer mem_objects, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        return nclEnqueueReleaseGLObjects(command_queue, mem_objects.remaining(), memAddress(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

    /** {@code cl_int clEnqueueReleaseGLObjects(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueReleaseGLObjects(@NativeType("cl_command_queue") long command_queue, @NativeType("cl_mem const *") long mem_object, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            var mem_objects = stack.pointers(mem_object);
            return nclEnqueueReleaseGLObjects(command_queue, 1, memAddress(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

}