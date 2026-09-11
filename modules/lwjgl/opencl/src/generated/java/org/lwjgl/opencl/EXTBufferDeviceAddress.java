/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class EXTBufferDeviceAddress {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int SetKernelArgDevicePointerEXT(MemorySegment __functionAddress, @FFMPointer long kernel, @FFMUnsigned int arg_index, long arg_value);
    }

    public static final long CL_MEM_DEVICE_PRIVATE_ADDRESS_EXT = 0x5000L;

    public static final int
        CL_MEM_DEVICE_ADDRESS_EXT           = 0x5001,
        CL_KERNEL_EXEC_INFO_DEVICE_PTRS_EXT = 0x5002;

    protected EXTBufferDeviceAddress() {
        throw new UnsupportedOperationException();
    }

    // --- [ clSetKernelArgDevicePointerEXT ] ---

    /** {@code cl_int clSetKernelArgDevicePointerEXT(cl_kernel kernel, cl_uint arg_index, cl_mem_device_address_ext arg_value)} */
    public static @NativeType("cl_int") int clSetKernelArgDevicePointerEXT(@NativeType("cl_kernel") long kernel, @NativeType("cl_uint") int arg_index, @NativeType("cl_mem_device_address_ext") long arg_value) {
        var __functionAddress = CL.getICD().clSetKernelArgDevicePointerEXT;
        return $.SetKernelArgDevicePointerEXT(__functionAddress, kernel, arg_index, arg_value);
    }

}