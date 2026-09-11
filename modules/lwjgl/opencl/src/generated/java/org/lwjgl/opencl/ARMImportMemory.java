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
import static org.lwjgl.system.ffm.FFM.*;

public class ARMImportMemory {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long ImportMemoryARM(MemorySegment __functionAddress, @FFMPointer long context, long flags, @FFMNullable @FFMPointer long properties, @FFMPointer long memory, long size, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final long
        CL_IMPORT_TYPE_ARM           = 0x40B2L,
        CL_IMPORT_TYPE_HOST_ARM      = 0x40B3L,
        CL_IMPORT_TYPE_DMA_BUF_ARM   = 0x40B4L,
        CL_IMPORT_TYPE_PROTECTED_ARM = 0x40B5L;

    public static final long
        CL_IMPORT_TYPE_ANDROID_HARDWARE_BUFFER_ARM       = 0x41E2L,
        CL_IMPORT_DMA_BUF_DATA_CONSISTENCY_WITH_HOST_ARM = 0x41E3L;

    public static final long
        CL_IMPORT_ANDROID_HARDWARE_BUFFER_PLANE_INDEX_ARM = 0x41EFL,
        CL_IMPORT_ANDROID_HARDWARE_BUFFER_LAYER_INDEX_ARM = 0x41F0L;

    public static final long CL_IMPORT_MEMORY_WHOLE_ALLOCATION_ARM = -1L;

    protected ARMImportMemory() {
        throw new UnsupportedOperationException();
    }

    // --- [ clImportMemoryARM ] ---

    /** {@code cl_mem clImportMemoryARM(cl_context context, cl_mem_flags flags, cl_import_properties_arm const * properties, void * memory, size_t size, cl_int * errcode_ret)} */
    public static long nclImportMemoryARM(long context, long flags, long properties, long memory, long size, long errcode_ret) {
        var __functionAddress = CL.getICD().clImportMemoryARM;
        return $.ImportMemoryARM(__functionAddress, context, flags, properties, memory, size, errcode_ret);
    }

    /** {@code cl_mem clImportMemoryARM(cl_context context, cl_mem_flags flags, cl_import_properties_arm const * properties, void * memory, size_t size, cl_int * errcode_ret)} */
    public static @NativeType("cl_mem") long clImportMemoryARM(@NativeType("cl_context") long context, @NativeType("cl_mem_flags") long flags, @Nullable @NativeType("cl_import_properties_arm const *") PointerBuffer properties, @NativeType("void *") ByteBuffer memory, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclImportMemoryARM(context, flags, memAddressSafe(properties), memAddress(memory), memory.remaining(), memAddressSafe(errcode_ret));
    }

}