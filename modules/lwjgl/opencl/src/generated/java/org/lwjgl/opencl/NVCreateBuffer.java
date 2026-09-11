/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class NVCreateBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateBufferNV(MemorySegment __functionAddress, @FFMPointer long context, long flags, long flags_NV, long size, @FFMNullable @FFMPointer long host_ptr, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final long
        CL_MEM_LOCATION_HOST_NV = (1L << 0),
        CL_MEM_PINNED_NV        = (1L << 1);

    protected NVCreateBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateBufferNV ] ---

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static long nclCreateBufferNV(long context, long flags, long flags_NV, long size, long host_ptr, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateBufferNV;
        return $.CreateBufferNV(__functionAddress, context, flags, flags_NV, size, host_ptr, errcode_ret);
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("size_t") long size, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, size, NULL, memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("void *") ByteBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, host_ptr.remaining(), memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("void *") ShortBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, Integer.toUnsignedLong(host_ptr.remaining()) << 1, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("void *") IntBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, Integer.toUnsignedLong(host_ptr.remaining()) << 2, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("void *") FloatBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, Integer.toUnsignedLong(host_ptr.remaining()) << 2, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferNV(cl_context context, cl_mem_flags flags, cl_mem_flags_NV flags_NV, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferNV(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @NativeType("cl_mem_flags_NV") long flags_NV, @NativeType("void *") DoubleBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferNV(context, flags, flags_NV, Integer.toUnsignedLong(host_ptr.remaining()) << 3, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

}