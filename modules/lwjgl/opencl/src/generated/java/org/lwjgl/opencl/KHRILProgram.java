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

public class KHRILProgram {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateProgramWithILKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long il, long length, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final int CL_DEVICE_IL_VERSION_KHR = 0x105B;

    public static final int CL_PROGRAM_IL_KHR = 0x1169;

    protected KHRILProgram() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateProgramWithILKHR ] ---

    /** {@code cl_program clCreateProgramWithILKHR(cl_context context, void const * il, size_t length, cl_int * errcode_ret)} */
    public static long nclCreateProgramWithILKHR(long context, long il, long length, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateProgramWithILKHR;
        return $.CreateProgramWithILKHR(__functionAddress, context, il, length, errcode_ret);
    }

    /** {@code cl_program clCreateProgramWithILKHR(cl_context context, void const * il, size_t length, cl_int * errcode_ret)} */
    public static @NativeType("cl_program") long clCreateProgramWithILKHR(@NativeType("cl_context") long context, @NativeType("void const *") ByteBuffer il, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateProgramWithILKHR(context, memAddress(il), il.remaining(), memAddressSafe(errcode_ret));
    }

}