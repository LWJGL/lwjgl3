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

public class KHRExternalSemaphore {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int GetSemaphoreHandleForTypeKHR(MemorySegment __functionAddress, @FFMPointer long sema_object, @FFMPointer long device, @FFMUnsigned int handle_type, long handle_size, @FFMNullable @FFMPointer long handle_ptr, @FFMNullable @FFMPointer long handle_size_ret);
    }

    public static final int
        CL_PLATFORM_SEMAPHORE_IMPORT_HANDLE_TYPES_KHR = 0x2037,
        CL_PLATFORM_SEMAPHORE_EXPORT_HANDLE_TYPES_KHR = 0x2038;

    public static final int
        CL_DEVICE_SEMAPHORE_IMPORT_HANDLE_TYPES_KHR = 0x204D,
        CL_DEVICE_SEMAPHORE_EXPORT_HANDLE_TYPES_KHR = 0x204E;

    public static final long
        CL_SEMAPHORE_EXPORT_HANDLE_TYPES_KHR          = 0x203FL,
        CL_SEMAPHORE_EXPORT_HANDLE_TYPES_LIST_END_KHR = 0L;

    public static final int CL_SEMAPHORE_EXPORTABLE_KHR = 0x2054;

    protected KHRExternalSemaphore() {
        throw new UnsupportedOperationException();
    }

    // --- [ clGetSemaphoreHandleForTypeKHR ] ---

    /** {@code cl_int clGetSemaphoreHandleForTypeKHR(cl_semaphore_khr sema_object, cl_device_id device, cl_external_semaphore_handle_type_khr handle_type, size_t handle_size, void * handle_ptr, size_t * handle_size_ret)} */
    public static int nclGetSemaphoreHandleForTypeKHR(long sema_object, long device, int handle_type, long handle_size, long handle_ptr, long handle_size_ret) {
        var __functionAddress = CL.getICD().clGetSemaphoreHandleForTypeKHR;
        return $.GetSemaphoreHandleForTypeKHR(__functionAddress, sema_object, device, handle_type, handle_size, handle_ptr, handle_size_ret);
    }

    /** {@code cl_int clGetSemaphoreHandleForTypeKHR(cl_semaphore_khr sema_object, cl_device_id device, cl_external_semaphore_handle_type_khr handle_type, size_t handle_size, void * handle_ptr, size_t * handle_size_ret)} */
    public static @NativeType("cl_int") int clGetSemaphoreHandleForTypeKHR(@NativeType("cl_semaphore_khr") long sema_object, @NativeType("cl_device_id") long device, @NativeType("cl_external_semaphore_handle_type_khr") int handle_type, @Nullable @NativeType("void *") ByteBuffer handle_ptr, @Nullable @NativeType("size_t *") PointerBuffer handle_size_ret) {
        if (CHECKS) {
            checkSafe(handle_size_ret, 1);
        }
        return nclGetSemaphoreHandleForTypeKHR(sema_object, device, handle_type, remainingSafe(handle_ptr), memAddressSafe(handle_ptr), memAddressSafe(handle_size_ret));
    }

}