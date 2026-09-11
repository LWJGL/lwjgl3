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

public class INTELCreateBufferWithProperties {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateBufferWithPropertiesINTEL(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long properties, long flags, long size, @FFMNullable @FFMPointer long host_ptr, @FFMNullable @FFMPointer long errcode_ret);
    }

    protected INTELCreateBufferWithProperties() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateBufferWithPropertiesINTEL ] ---

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static long nclCreateBufferWithPropertiesINTEL(long context, long properties, long flags, long size, long host_ptr, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateBufferWithPropertiesINTEL;
        return $.CreateBufferWithPropertiesINTEL(__functionAddress, context, properties, flags, size, host_ptr, errcode_ret);
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("size_t") long size, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, size, NULL, memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("void *") ByteBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, host_ptr.remaining(), memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("void *") ShortBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, Integer.toUnsignedLong(host_ptr.remaining()) << 1, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("void *") IntBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, Integer.toUnsignedLong(host_ptr.remaining()) << 2, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("void *") FloatBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, Integer.toUnsignedLong(host_ptr.remaining()) << 2, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

    /** {@code cl_mem clCreateBufferWithPropertiesINTEL(cl_context context, cl_mem_properties_intel const * properties, cl_mem_flags flags, size_t size, void * host_ptr, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clCreateBufferWithPropertiesINTEL(@NativeType("cl_context") long context, @Nullable @NativeType("cl_mem_properties_intel const *") LongBuffer properties, @NativeType("cl_mem_flags") long flags, @NativeType("void *") DoubleBuffer host_ptr, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateBufferWithPropertiesINTEL(context, memAddressSafe(properties), flags, Integer.toUnsignedLong(host_ptr.remaining()) << 3, memAddress(host_ptr), memAddressSafe(errcode_ret));
    }

}