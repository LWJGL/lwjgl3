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
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.Pointer.*;
import static org.lwjgl.system.ffm.FFM.*;

public class LOADERInfo {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int GetICDLoaderInfoOCLICD(MemorySegment __functionAddress, @FFMUnsigned int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
    }

    public static final int
        CL_ICDL_OCL_VERSION = 1,
        CL_ICDL_VERSION     = 2,
        CL_ICDL_NAME        = 3,
        CL_ICDL_VENDOR      = 4;

    protected LOADERInfo() {
        throw new UnsupportedOperationException();
    }

    // --- [ clGetICDLoaderInfoOCLICD ] ---

    /** {@code cl_int clGetICDLoaderInfoOCLICD(cl_icdl_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetICDLoaderInfoOCLICD(int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetICDLoaderInfoOCLICD;
        return $.GetICDLoaderInfoOCLICD(__functionAddress, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetICDLoaderInfoOCLICD(cl_icdl_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetICDLoaderInfoOCLICD(@NativeType("cl_icdl_info") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetICDLoaderInfoOCLICD(param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetICDLoaderInfoOCLICD(cl_icdl_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetICDLoaderInfoOCLICD(@NativeType("cl_icdl_info") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetICDLoaderInfoOCLICD(param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetICDLoaderInfoOCLICD(cl_icdl_info param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetICDLoaderInfoOCLICD(@NativeType("cl_icdl_info") int param_name, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetICDLoaderInfoOCLICD(param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

}