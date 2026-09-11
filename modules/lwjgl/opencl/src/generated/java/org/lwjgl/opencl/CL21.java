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

public class CL21 extends CL20 {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int SetDefaultDeviceCommandQueue(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long device, @FFMPointer long command_queue);
        int GetDeviceAndHostTimer(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long device_timestamp, @FFMPointer long host_timestamp);
        int GetHostTimer(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long host_timestamp);
        @FFMPointer long CreateProgramWithIL(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long il, long length, @FFMNullable @FFMPointer long errcode_ret);
        @FFMPointer long CloneKernel(MemorySegment __functionAddress, @FFMPointer long source_kernel, @FFMNullable @FFMPointer long errcode_ret);
        int GetKernelSubGroupInfo(MemorySegment __functionAddress, @FFMPointer long kernel, @FFMNullable @FFMPointer long device, @FFMUnsigned int param_name, long input_value_size, @FFMNullable @FFMPointer long input_value, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
        int EnqueueSVMMigrateMem(MemorySegment __functionAddress, @FFMPointer long command_queue, @FFMUnsigned int num_svm_pointers, @FFMPointer long svm_pointers, @FFMNullable @FFMPointer long sizes, long flags, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
    }

    public static final int CL_VERSION_2_1 = 1;

    public static final int CL_PLATFORM_HOST_TIMER_RESOLUTION = 0x905;

    public static final int CL_DEVICE_IL_VERSION = 0x105B;

    public static final int CL_DEVICE_MAX_NUM_SUB_GROUPS = 0x105C;

    public static final int CL_DEVICE_SUB_GROUP_INDEPENDENT_FORWARD_PROGRESS = 0x105D;

    public static final int CL_QUEUE_DEVICE_DEFAULT = 0x1095;

    public static final int CL_UNORM_INT_101010_2 = 0x10E0;

    public static final int CL_PROGRAM_IL = 0x1169;

    public static final int CL_KERNEL_MAX_NUM_SUB_GROUPS = 0x11B9;

    public static final int CL_KERNEL_COMPILE_NUM_SUB_GROUPS = 0x11BA;

    public static final int CL_KERNEL_MAX_SUB_GROUP_SIZE_FOR_NDRANGE = 0x2033;

    public static final int CL_KERNEL_SUB_GROUP_COUNT_FOR_NDRANGE = 0x2034;

    public static final int CL_KERNEL_LOCAL_SIZE_FOR_SUB_GROUP_COUNT = 0x2034;

    protected CL21() {
        throw new UnsupportedOperationException();
    }

    // --- [ clSetDefaultDeviceCommandQueue ] ---

    /** {@code cl_int clSetDefaultDeviceCommandQueue(cl_context context, cl_device_id device, cl_command_queue command_queue)} */
    public static @NativeType("cl_int") int clSetDefaultDeviceCommandQueue(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @NativeType("cl_command_queue") long command_queue) {
        var __functionAddress = CL.getICD().clSetDefaultDeviceCommandQueue;
        return $.SetDefaultDeviceCommandQueue(__functionAddress, context, device, command_queue);
    }

    // --- [ clGetDeviceAndHostTimer ] ---

    /** {@code cl_int clGetDeviceAndHostTimer(cl_device_id device, cl_ulong * device_timestamp, cl_ulong * host_timestamp)} */
    public static int nclGetDeviceAndHostTimer(long device, long device_timestamp, long host_timestamp) {
        var __functionAddress = CL.getICD().clGetDeviceAndHostTimer;
        return $.GetDeviceAndHostTimer(__functionAddress, device, device_timestamp, host_timestamp);
    }

    /** {@code cl_int clGetDeviceAndHostTimer(cl_device_id device, cl_ulong * device_timestamp, cl_ulong * host_timestamp)} */
    public static @NativeType("cl_int") int clGetDeviceAndHostTimer(@NativeType("cl_device_id") long device, @NativeType("cl_ulong *") LongBuffer device_timestamp, @NativeType("cl_ulong *") LongBuffer host_timestamp) {
        if (CHECKS) {
            check(device_timestamp, 1);
            check(host_timestamp, 1);
        }
        return nclGetDeviceAndHostTimer(device, memAddress(device_timestamp), memAddress(host_timestamp));
    }

    // --- [ clGetHostTimer ] ---

    /** {@code cl_int clGetHostTimer(cl_device_id device, cl_ulong * host_timestamp)} */
    public static int nclGetHostTimer(long device, long host_timestamp) {
        var __functionAddress = CL.getICD().clGetHostTimer;
        return $.GetHostTimer(__functionAddress, device, host_timestamp);
    }

    /** {@code cl_int clGetHostTimer(cl_device_id device, cl_ulong * host_timestamp)} */
    public static @NativeType("cl_int") int clGetHostTimer(@NativeType("cl_device_id") long device, @NativeType("cl_ulong *") LongBuffer host_timestamp) {
        if (CHECKS) {
            check(host_timestamp, 1);
        }
        return nclGetHostTimer(device, memAddress(host_timestamp));
    }

    // --- [ clCreateProgramWithIL ] ---

    /** {@code cl_program clCreateProgramWithIL(cl_context context, void const * il, size_t length, cl_int * errcode_ret)} */
    public static long nclCreateProgramWithIL(long context, long il, long length, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateProgramWithIL;
        return $.CreateProgramWithIL(__functionAddress, context, il, length, errcode_ret);
    }

    /** {@code cl_program clCreateProgramWithIL(cl_context context, void const * il, size_t length, cl_int * errcode_ret)} */
    public static @NativeType("cl_program") long clCreateProgramWithIL(@NativeType("cl_context") long context, @NativeType("void const *") ByteBuffer il, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateProgramWithIL(context, memAddress(il), il.remaining(), memAddressSafe(errcode_ret));
    }

    // --- [ clCloneKernel ] ---

    /** {@code cl_kernel clCloneKernel(cl_kernel source_kernel, cl_int * errcode_ret)} */
    public static long nclCloneKernel(long source_kernel, long errcode_ret) {
        var __functionAddress = CL.getICD().clCloneKernel;
        return $.CloneKernel(__functionAddress, source_kernel, errcode_ret);
    }

    /** {@code cl_kernel clCloneKernel(cl_kernel source_kernel, cl_int * errcode_ret)} */
    public static @NativeType("cl_kernel") long clCloneKernel(@NativeType("cl_kernel") long source_kernel, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCloneKernel(source_kernel, memAddressSafe(errcode_ret));
    }

    // --- [ clGetKernelSubGroupInfo ] ---

    /** {@code cl_int clGetKernelSubGroupInfo(cl_kernel kernel, cl_device_id device, cl_kernel_sub_group_info param_name, size_t input_value_size, void const * input_value, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetKernelSubGroupInfo(long kernel, long device, int param_name, long input_value_size, long input_value, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetKernelSubGroupInfo;
        return $.GetKernelSubGroupInfo(__functionAddress, kernel, device, param_name, input_value_size, input_value, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetKernelSubGroupInfo(cl_kernel kernel, cl_device_id device, cl_kernel_sub_group_info param_name, size_t input_value_size, void const * input_value, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetKernelSubGroupInfo(@NativeType("cl_kernel") long kernel, @NativeType("cl_device_id") long device, @NativeType("cl_kernel_sub_group_info") int param_name, @Nullable @NativeType("void const *") ByteBuffer input_value, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetKernelSubGroupInfo(kernel, device, param_name, remainingSafe(input_value), memAddressSafe(input_value), remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetKernelSubGroupInfo(cl_kernel kernel, cl_device_id device, cl_kernel_sub_group_info param_name, size_t input_value_size, void const * input_value, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetKernelSubGroupInfo(@NativeType("cl_kernel") long kernel, @NativeType("cl_device_id") long device, @NativeType("cl_kernel_sub_group_info") int param_name, @Nullable @NativeType("void const *") ByteBuffer input_value, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetKernelSubGroupInfo(kernel, device, param_name, remainingSafe(input_value), memAddressSafe(input_value), Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    // --- [ clEnqueueSVMMigrateMem ] ---

    /** {@code cl_int clEnqueueSVMMigrateMem(cl_command_queue command_queue, cl_uint num_svm_pointers, void const ** svm_pointers, size_t const * sizes, cl_mem_migration_flags flags, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueSVMMigrateMem(long command_queue, int num_svm_pointers, long svm_pointers, long sizes, long flags, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueSVMMigrateMem;
        return $.EnqueueSVMMigrateMem(__functionAddress, command_queue, num_svm_pointers, svm_pointers, sizes, flags, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueSVMMigrateMem(cl_command_queue command_queue, cl_uint num_svm_pointers, void const ** svm_pointers, size_t const * sizes, cl_mem_migration_flags flags, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueSVMMigrateMem(@NativeType("cl_command_queue") long command_queue, @NativeType("void const **") PointerBuffer svm_pointers, @Nullable @NativeType("size_t const *") PointerBuffer sizes, @NativeType("cl_mem_migration_flags") long flags, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(sizes, svm_pointers.remaining());
            checkSafe(event, 1);
        }
        return nclEnqueueSVMMigrateMem(command_queue, svm_pointers.remaining(), memAddress(svm_pointers), memAddressSafe(sizes), flags, remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

}