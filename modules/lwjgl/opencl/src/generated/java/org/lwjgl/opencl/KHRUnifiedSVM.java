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

public class KHRUnifiedSVM {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long SVMAllocWithPropertiesKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long properties, @FFMUnsigned int svm_type_index, long size, @FFMNullable @FFMPointer long errcode_ret);
        int SVMFreeWithPropertiesKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMNullable @FFMPointer long properties, long flags, @FFMPointer long ptr);
        int GetSVMPointerInfoKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long device, @FFMPointer long ptr, @FFMUnsigned int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
        int GetSVMSuggestedTypeIndexKHR(MemorySegment __functionAddress, @FFMPointer long context, long required_capabilities, long desired_capabilities, @FFMNullable @FFMPointer long properties, long size, @FFMPointer long suggested_svm_type_index);
    }

    public static final int CL_PLATFORM_SVM_TYPE_CAPABILITIES_KHR = 0x909;

    public static final int CL_DEVICE_SVM_TYPE_CAPABILITIES_KHR = 0x1077;

    public static final long
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR     = 1L << 0,
        CL_SVM_CAPABILITY_SYSTEM_ALLOCATED_KHR         = 1L << 1,
        CL_SVM_CAPABILITY_DEVICE_OWNED_KHR             = 1L << 2,
        CL_SVM_CAPABILITY_DEVICE_UNASSOCIATED_KHR      = 1L << 3,
        CL_SVM_CAPABILITY_CONTEXT_ACCESS_KHR           = 1L << 4,
        CL_SVM_CAPABILITY_HOST_OWNED_KHR               = 1L << 5,
        CL_SVM_CAPABILITY_HOST_READ_KHR                = 1L << 6,
        CL_SVM_CAPABILITY_HOST_WRITE_KHR               = 1L << 7,
        CL_SVM_CAPABILITY_HOST_MAP_KHR                 = 1L << 8,
        CL_SVM_CAPABILITY_DEVICE_READ_KHR              = 1L << 9,
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR             = 1L << 10,
        CL_SVM_CAPABILITY_DEVICE_ATOMIC_ACCESS_KHR     = 1L << 11,
        CL_SVM_CAPABILITY_CONCURRENT_ACCESS_KHR        = 1L << 12,
        CL_SVM_CAPABILITY_CONCURRENT_ATOMIC_ACCESS_KHR = 1L << 13,
        CL_SVM_CAPABILITY_INDIRECT_ACCESS_KHR          = 1L << 14;

    public static final int
        CL_SVM_ALLOC_ASSOCIATED_DEVICE_HANDLE_KHR = 0x2078,
        CL_SVM_ALLOC_ACCESS_FLAGS_KHR             = 0x2079,
        CL_SVM_ALLOC_ALIGNMENT_KHR                = 0x207A;

    public static final long
        CL_SVM_ALLOC_ACCESS_HOST_NOREAD_KHR    = 1L << 0,
        CL_SVM_ALLOC_ACCESS_HOST_NOWRITE_KHR   = 1L << 1,
        CL_SVM_ALLOC_ACCESS_DEVICE_NOREAD_KHR  = 1L << 8,
        CL_SVM_ALLOC_ACCESS_DEVICE_NOWRITE_KHR = 1L << 9;

    public static final int
        CL_SVM_INFO_TYPE_INDEX_KHR               = 0x2088,
        CL_SVM_INFO_CAPABILITIES_KHR             = 0x2089,
        CL_SVM_INFO_PROPERTIES_KHR               = 0x208A,
        CL_SVM_INFO_ACCESS_FLAGS_KHR             = 0x208B,
        CL_SVM_INFO_BASE_PTR_KHR                 = 0x419B,
        CL_SVM_INFO_SIZE_KHR                     = 0x419C,
        CL_SVM_INFO_ASSOCIATED_DEVICE_HANDLE_KHR = 0x419D;

    public static final int CL_KERNEL_EXEC_INFO_SVM_INDIRECT_ACCESS_KHR = 0x11BB;

    public static final long
        CL_SVM_TYPE_MACRO_COARSE_GRAIN_BUFFER_KHR  = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_DEVICE_UNASSOCIATED_KHR |
        CL_SVM_CAPABILITY_CONTEXT_ACCESS_KHR      |
        CL_SVM_CAPABILITY_HOST_MAP_KHR            |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR         |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR        |
        CL_SVM_CAPABILITY_DEVICE_ATOMIC_ACCESS_KHR,
        CL_SVM_TYPE_MACRO_FINE_GRAIN_BUFFER_KHR    = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_DEVICE_UNASSOCIATED_KHR  |
        CL_SVM_CAPABILITY_CONTEXT_ACCESS_KHR       |
        CL_SVM_CAPABILITY_HOST_READ_KHR            |
        CL_SVM_CAPABILITY_HOST_WRITE_KHR           |
        CL_SVM_CAPABILITY_HOST_MAP_KHR             |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR          |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR         |
        CL_SVM_CAPABILITY_DEVICE_ATOMIC_ACCESS_KHR |
        CL_SVM_CAPABILITY_CONCURRENT_ACCESS_KHR,
        CL_SVM_TYPE_MACRO_DEVICE_KHR               = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_DEVICE_OWNED_KHR         |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR          |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR         |
        CL_SVM_CAPABILITY_DEVICE_ATOMIC_ACCESS_KHR |
        CL_SVM_CAPABILITY_INDIRECT_ACCESS_KHR,
        CL_SVM_TYPE_MACRO_HOST_KHR                 = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_DEVICE_UNASSOCIATED_KHR  |
        CL_SVM_CAPABILITY_CONTEXT_ACCESS_KHR       |
        CL_SVM_CAPABILITY_HOST_OWNED_KHR           |
        CL_SVM_CAPABILITY_HOST_READ_KHR            |
        CL_SVM_CAPABILITY_HOST_WRITE_KHR           |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR          |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR         |
        CL_SVM_CAPABILITY_INDIRECT_ACCESS_KHR,
        CL_SVM_TYPE_MACRO_SINGLE_DEVICE_SHARED_KHR = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_HOST_READ_KHR            |
        CL_SVM_CAPABILITY_HOST_WRITE_KHR           |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR          |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR         |
        CL_SVM_CAPABILITY_INDIRECT_ACCESS_KHR,
        CL_SVM_TYPE_MACRO_SYSTEM_KHR               = 
        CL_SVM_CAPABILITY_SINGLE_ADDRESS_SPACE_KHR |
        CL_SVM_CAPABILITY_SYSTEM_ALLOCATED_KHR     |
        CL_SVM_CAPABILITY_DEVICE_UNASSOCIATED_KHR  |
        CL_SVM_CAPABILITY_CONTEXT_ACCESS_KHR       |
        CL_SVM_CAPABILITY_HOST_READ_KHR            |
        CL_SVM_CAPABILITY_HOST_WRITE_KHR           |
        CL_SVM_CAPABILITY_HOST_MAP_KHR             |
        CL_SVM_CAPABILITY_DEVICE_READ_KHR          |
        CL_SVM_CAPABILITY_DEVICE_WRITE_KHR         |
        CL_SVM_CAPABILITY_DEVICE_ATOMIC_ACCESS_KHR |
        CL_SVM_CAPABILITY_CONCURRENT_ACCESS_KHR    |
        CL_SVM_CAPABILITY_CONCURRENT_ATOMIC_ACCESS_KHR |
        CL_SVM_CAPABILITY_INDIRECT_ACCESS_KHR;

    protected KHRUnifiedSVM() {
        throw new UnsupportedOperationException();
    }

    // --- [ clSVMAllocWithPropertiesKHR ] ---

    /** {@code void * clSVMAllocWithPropertiesKHR(cl_context context, cl_svm_alloc_properties_khr const * properties, cl_uint svm_type_index, size_t size, cl_int * errcode_ret)} */
    public static long nclSVMAllocWithPropertiesKHR(long context, long properties, int svm_type_index, long size, long errcode_ret) {
        var __functionAddress = CL.getICD().clSVMAllocWithPropertiesKHR;
        return $.SVMAllocWithPropertiesKHR(__functionAddress, context, properties, svm_type_index, size, errcode_ret);
    }

    /** {@code void * clSVMAllocWithPropertiesKHR(cl_context context, cl_svm_alloc_properties_khr const * properties, cl_uint svm_type_index, size_t size, cl_int * errcode_ret)} */
    public static @Nullable @NativeType("void *") ByteBuffer clSVMAllocWithPropertiesKHR(@NativeType("cl_context") long context, @Nullable @NativeType("cl_svm_alloc_properties_khr const *") LongBuffer properties, @NativeType("cl_uint") int svm_type_index, @NativeType("size_t") long size, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        var __result = nclSVMAllocWithPropertiesKHR(context, memAddressSafe(properties), svm_type_index, size, memAddressSafe(errcode_ret));
        return memByteBufferSafe(__result, (int)size);
    }

    // --- [ clSVMFreeWithPropertiesKHR ] ---

    /** {@code cl_int clSVMFreeWithPropertiesKHR(cl_context context, cl_svm_free_properties_khr const * properties, cl_svm_free_flags_khr flags, void * ptr)} */
    public static int nclSVMFreeWithPropertiesKHR(long context, long properties, long flags, long ptr) {
        var __functionAddress = CL.getICD().clSVMFreeWithPropertiesKHR;
        return $.SVMFreeWithPropertiesKHR(__functionAddress, context, properties, flags, ptr);
    }

    /** {@code cl_int clSVMFreeWithPropertiesKHR(cl_context context, cl_svm_free_properties_khr const * properties, cl_svm_free_flags_khr flags, void * ptr)} */
    public static @NativeType("cl_int") int clSVMFreeWithPropertiesKHR(@NativeType("cl_context") long context, @Nullable @NativeType("cl_svm_free_properties_khr const *") LongBuffer properties, @NativeType("cl_svm_free_flags_khr") long flags, @NativeType("void *") ByteBuffer ptr) {
        if (CHECKS) {
            checkNTSafe(properties);
        }
        return nclSVMFreeWithPropertiesKHR(context, memAddressSafe(properties), flags, memAddress(ptr));
    }

    // --- [ clGetSVMPointerInfoKHR ] ---

    /** {@code cl_int clGetSVMPointerInfoKHR(cl_context context, cl_device_id device, void const * ptr, cl_svm_pointer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetSVMPointerInfoKHR(long context, long device, long ptr, int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetSVMPointerInfoKHR;
        return $.GetSVMPointerInfoKHR(__functionAddress, context, device, ptr, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetSVMPointerInfoKHR(cl_context context, cl_device_id device, void const * ptr, cl_svm_pointer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetSVMPointerInfoKHR(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @NativeType("void const *") ByteBuffer ptr, @NativeType("cl_svm_pointer_info_khr") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetSVMPointerInfoKHR(context, device, memAddress(ptr), param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetSVMPointerInfoKHR(cl_context context, cl_device_id device, void const * ptr, cl_svm_pointer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetSVMPointerInfoKHR(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @NativeType("void const *") ByteBuffer ptr, @NativeType("cl_svm_pointer_info_khr") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetSVMPointerInfoKHR(context, device, memAddress(ptr), param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetSVMPointerInfoKHR(cl_context context, cl_device_id device, void const * ptr, cl_svm_pointer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetSVMPointerInfoKHR(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @NativeType("void const *") ByteBuffer ptr, @NativeType("cl_svm_pointer_info_khr") int param_name, @Nullable @NativeType("void *") LongBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetSVMPointerInfoKHR(context, device, memAddress(ptr), param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 3, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetSVMPointerInfoKHR(cl_context context, cl_device_id device, void const * ptr, cl_svm_pointer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetSVMPointerInfoKHR(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @NativeType("void const *") ByteBuffer ptr, @NativeType("cl_svm_pointer_info_khr") int param_name, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetSVMPointerInfoKHR(context, device, memAddress(ptr), param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    // --- [ clGetSVMSuggestedTypeIndexKHR ] ---

    /** {@code cl_int clGetSVMSuggestedTypeIndexKHR(cl_context context, cl_svm_capabilities_khr required_capabilities, cl_svm_capabilities_khr desired_capabilities, cl_svm_alloc_properties_khr const * properties, size_t size, cl_uint * suggested_svm_type_index)} */
    public static int nclGetSVMSuggestedTypeIndexKHR(long context, long required_capabilities, long desired_capabilities, long properties, long size, long suggested_svm_type_index) {
        var __functionAddress = CL.getICD().clGetSVMSuggestedTypeIndexKHR;
        return $.GetSVMSuggestedTypeIndexKHR(__functionAddress, context, required_capabilities, desired_capabilities, properties, size, suggested_svm_type_index);
    }

    /** {@code cl_int clGetSVMSuggestedTypeIndexKHR(cl_context context, cl_svm_capabilities_khr required_capabilities, cl_svm_capabilities_khr desired_capabilities, cl_svm_alloc_properties_khr const * properties, size_t size, cl_uint * suggested_svm_type_index)} */
    public static @NativeType("cl_int") int clGetSVMSuggestedTypeIndexKHR(@NativeType("cl_context") long context, @NativeType("cl_svm_capabilities_khr") long required_capabilities, @NativeType("cl_svm_capabilities_khr") long desired_capabilities, @Nullable @NativeType("cl_svm_alloc_properties_khr const *") LongBuffer properties, @NativeType("size_t") long size, @NativeType("cl_uint *") IntBuffer suggested_svm_type_index) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(suggested_svm_type_index, 1);
        }
        return nclGetSVMSuggestedTypeIndexKHR(context, required_capabilities, desired_capabilities, memAddressSafe(properties), size, memAddress(suggested_svm_type_index));
    }

}