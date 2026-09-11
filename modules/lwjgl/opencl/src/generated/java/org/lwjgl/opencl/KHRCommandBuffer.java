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

public class KHRCommandBuffer {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateCommandBufferKHR(MemorySegment __functionAddress, @FFMUnsigned int num_queues, @FFMPointer long queues, @FFMNullable @FFMPointer long properties, @FFMNullable @FFMPointer long errcode_ret);
        int RetainCommandBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer);
        int ReleaseCommandBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer);
        int FinalizeCommandBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer);
        int EnqueueCommandBufferKHR(MemorySegment __functionAddress, @FFMUnsigned int num_queues, @FFMNullable @FFMPointer long queues, @FFMPointer long command_buffer, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
        int CommandBarrierWithWaitListKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandCopyBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long src_buffer, @FFMPointer long dst_buffer, long src_offset, long dst_offset, long size, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandCopyBufferRectKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long src_buffer, @FFMPointer long dst_buffer, @FFMPointer long src_origin, @FFMPointer long dst_origin, @FFMPointer long region, long src_row_pitch, long src_slice_pitch, long dst_row_pitch, long dst_slice_pitch, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandCopyBufferToImageKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long src_buffer, @FFMPointer long dst_image, long src_offset, @FFMPointer long dst_origin, @FFMPointer long region, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandCopyImageKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long src_image, @FFMPointer long dst_image, @FFMPointer long src_origin, @FFMPointer long dst_origin, @FFMPointer long region, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandCopyImageToBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long src_image, @FFMPointer long dst_buffer, @FFMPointer long src_origin, @FFMPointer long region, long dst_offset, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandFillBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long buffer, @FFMPointer long pattern, long pattern_size, long offset, long size, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandFillImageKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long image, @FFMPointer long fill_color, @FFMPointer long origin, @FFMPointer long region, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandNDRangeKernelKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMNullable @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long kernel, @FFMUnsigned int work_dim, @FFMNullable @FFMPointer long global_work_offset, @FFMNullable @FFMPointer long global_work_size, @FFMNullable @FFMPointer long local_work_size, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int GetCommandBufferInfoKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMUnsigned int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
        int CommandSVMMemcpyKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long dst_ptr, @FFMPointer long src_ptr, long size, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
        int CommandSVMMemFillKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMPointer long command_queue, @FFMNullable @FFMPointer long properties, @FFMPointer long svm_ptr, @FFMPointer long pattern, long pattern_size, long size, @FFMUnsigned int num_sync_points_in_wait_list, @FFMNullable @FFMPointer long sync_point_wait_list, @FFMNullable @FFMPointer long sync_point, @FFMNullable @FFMPointer long mutable_handle);
    }

    public static final int
        CL_DEVICE_COMMAND_BUFFER_CAPABILITIES_KHR               = 0x12A9,
        CL_DEVICE_COMMAND_BUFFER_SUPPORTED_QUEUE_PROPERTIES_KHR = 0x129A,
        CL_DEVICE_COMMAND_BUFFER_REQUIRED_QUEUE_PROPERTIES_KHR  = 0x12AA;

    public static final long
        CL_COMMAND_BUFFER_CAPABILITY_KERNEL_PRINTF_KHR       = 1L << 0,
        CL_COMMAND_BUFFER_CAPABILITY_DEVICE_SIDE_ENQUEUE_KHR = 1L << 1;

    public static final int
        CL_COMMAND_BUFFER_STATE_RECORDING_KHR  = 0,
        CL_COMMAND_BUFFER_STATE_EXECUTABLE_KHR = 1;

    public static final int
        CL_INVALID_COMMAND_BUFFER_KHR       = -1138,
        CL_INVALID_SYNC_POINT_WAIT_LIST_KHR = -1139,
        CL_INCOMPATIBLE_COMMAND_QUEUE_KHR   = -1140;

    public static final long CL_COMMAND_BUFFER_FLAGS_KHR = 0x1293L;

    public static final int
        CL_COMMAND_BUFFER_QUEUES_KHR           = 0x1294,
        CL_COMMAND_BUFFER_NUM_QUEUES_KHR       = 0x1295,
        CL_COMMAND_BUFFER_REFERENCE_COUNT_KHR  = 0x1296,
        CL_COMMAND_BUFFER_STATE_KHR            = 0x1297,
        CL_COMMAND_BUFFER_PROPERTIES_ARRAY_KHR = 0x1298,
        CL_COMMAND_BUFFER_CONTEXT_KHR          = 0x1299;

    public static final int CL_COMMAND_COMMAND_BUFFER_KHR = 0x12A8;

    protected KHRCommandBuffer() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateCommandBufferKHR ] ---

    /** {@code cl_command_buffer_khr clCreateCommandBufferKHR(cl_uint num_queues, cl_command_queue const * queues, cl_command_buffer_properties_khr const * properties, cl_int * errcode_ret)} */
    public static long nclCreateCommandBufferKHR(int num_queues, long queues, long properties, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateCommandBufferKHR;
        return $.CreateCommandBufferKHR(__functionAddress, num_queues, queues, properties, errcode_ret);
    }

    /** {@code cl_command_buffer_khr clCreateCommandBufferKHR(cl_uint num_queues, cl_command_queue const * queues, cl_command_buffer_properties_khr const * properties, cl_int * errcode_ret)} */
    public static @NativeType("cl_command_buffer_khr") long clCreateCommandBufferKHR(@NativeType("cl_command_queue const *") PointerBuffer queues, @Nullable @NativeType("cl_command_buffer_properties_khr const *") LongBuffer properties, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateCommandBufferKHR(queues.remaining(), memAddress(queues), memAddressSafe(properties), memAddressSafe(errcode_ret));
    }

    // --- [ clRetainCommandBufferKHR ] ---

    /** {@code cl_int clRetainCommandBufferKHR(cl_command_buffer_khr command_buffer)} */
    public static @NativeType("cl_int") int clRetainCommandBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer) {
        var __functionAddress = CL.getICD().clRetainCommandBufferKHR;
        return $.RetainCommandBufferKHR(__functionAddress, command_buffer);
    }

    // --- [ clReleaseCommandBufferKHR ] ---

    /** {@code cl_int clReleaseCommandBufferKHR(cl_command_buffer_khr command_buffer)} */
    public static @NativeType("cl_int") int clReleaseCommandBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer) {
        var __functionAddress = CL.getICD().clReleaseCommandBufferKHR;
        return $.ReleaseCommandBufferKHR(__functionAddress, command_buffer);
    }

    // --- [ clFinalizeCommandBufferKHR ] ---

    /** {@code cl_int clFinalizeCommandBufferKHR(cl_command_buffer_khr command_buffer)} */
    public static @NativeType("cl_int") int clFinalizeCommandBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer) {
        var __functionAddress = CL.getICD().clFinalizeCommandBufferKHR;
        return $.FinalizeCommandBufferKHR(__functionAddress, command_buffer);
    }

    // --- [ clEnqueueCommandBufferKHR ] ---

    /** {@code cl_int clEnqueueCommandBufferKHR(cl_uint num_queues, cl_command_queue * queues, cl_command_buffer_khr command_buffer, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueCommandBufferKHR(int num_queues, long queues, long command_buffer, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueCommandBufferKHR;
        return $.EnqueueCommandBufferKHR(__functionAddress, num_queues, queues, command_buffer, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueCommandBufferKHR(cl_uint num_queues, cl_command_queue * queues, cl_command_buffer_khr command_buffer, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueCommandBufferKHR(@Nullable @NativeType("cl_command_queue *") PointerBuffer queues, @NativeType("cl_command_buffer_khr") long command_buffer, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        return nclEnqueueCommandBufferKHR(remainingSafe(queues), memAddressSafe(queues), command_buffer, remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

    // --- [ clCommandBarrierWithWaitListKHR ] ---

    /** {@code cl_int clCommandBarrierWithWaitListKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandBarrierWithWaitListKHR(long command_buffer, long command_queue, long properties, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandBarrierWithWaitListKHR;
        return $.CommandBarrierWithWaitListKHR(__functionAddress, command_buffer, command_queue, properties, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandBarrierWithWaitListKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandBarrierWithWaitListKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandBarrierWithWaitListKHR(command_buffer, command_queue, memAddressSafe(properties), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandCopyBufferKHR ] ---

    /** {@code cl_int clCommandCopyBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_buffer, size_t src_offset, size_t dst_offset, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandCopyBufferKHR(long command_buffer, long command_queue, long properties, long src_buffer, long dst_buffer, long src_offset, long dst_offset, long size, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandCopyBufferKHR;
        return $.CommandCopyBufferKHR(__functionAddress, command_buffer, command_queue, properties, src_buffer, dst_buffer, src_offset, dst_offset, size, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandCopyBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_buffer, size_t src_offset, size_t dst_offset, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandCopyBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long src_buffer, @NativeType("cl_mem") long dst_buffer, @NativeType("size_t") long src_offset, @NativeType("size_t") long dst_offset, @NativeType("size_t") long size, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandCopyBufferKHR(command_buffer, command_queue, memAddressSafe(properties), src_buffer, dst_buffer, src_offset, dst_offset, size, remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandCopyBufferRectKHR ] ---

    /** {@code cl_int clCommandCopyBufferRectKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_buffer, size_t const * src_origin, size_t const * dst_origin, size_t const * region, size_t src_row_pitch, size_t src_slice_pitch, size_t dst_row_pitch, size_t dst_slice_pitch, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandCopyBufferRectKHR(long command_buffer, long command_queue, long properties, long src_buffer, long dst_buffer, long src_origin, long dst_origin, long region, long src_row_pitch, long src_slice_pitch, long dst_row_pitch, long dst_slice_pitch, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandCopyBufferRectKHR;
        return $.CommandCopyBufferRectKHR(__functionAddress, command_buffer, command_queue, properties, src_buffer, dst_buffer, src_origin, dst_origin, region, src_row_pitch, src_slice_pitch, dst_row_pitch, dst_slice_pitch, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandCopyBufferRectKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_buffer, size_t const * src_origin, size_t const * dst_origin, size_t const * region, size_t src_row_pitch, size_t src_slice_pitch, size_t dst_row_pitch, size_t dst_slice_pitch, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandCopyBufferRectKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long src_buffer, @NativeType("cl_mem") long dst_buffer, @NativeType("size_t const *") PointerBuffer src_origin, @NativeType("size_t const *") PointerBuffer dst_origin, @NativeType("size_t const *") PointerBuffer region, @NativeType("size_t") long src_row_pitch, @NativeType("size_t") long src_slice_pitch, @NativeType("size_t") long dst_row_pitch, @NativeType("size_t") long dst_slice_pitch, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(src_origin, 3);
            check(dst_origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandCopyBufferRectKHR(command_buffer, command_queue, memAddressSafe(properties), src_buffer, dst_buffer, memAddress(src_origin), memAddress(dst_origin), memAddress(region), src_row_pitch, src_slice_pitch, dst_row_pitch, dst_slice_pitch, remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandCopyBufferToImageKHR ] ---

    /** {@code cl_int clCommandCopyBufferToImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_image, size_t src_offset, size_t const * dst_origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandCopyBufferToImageKHR(long command_buffer, long command_queue, long properties, long src_buffer, long dst_image, long src_offset, long dst_origin, long region, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandCopyBufferToImageKHR;
        return $.CommandCopyBufferToImageKHR(__functionAddress, command_buffer, command_queue, properties, src_buffer, dst_image, src_offset, dst_origin, region, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandCopyBufferToImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_buffer, cl_mem dst_image, size_t src_offset, size_t const * dst_origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandCopyBufferToImageKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long src_buffer, @NativeType("cl_mem") long dst_image, @NativeType("size_t") long src_offset, @NativeType("size_t const *") PointerBuffer dst_origin, @NativeType("size_t const *") PointerBuffer region, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(dst_origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandCopyBufferToImageKHR(command_buffer, command_queue, memAddressSafe(properties), src_buffer, dst_image, src_offset, memAddress(dst_origin), memAddress(region), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandCopyImageKHR ] ---

    /** {@code cl_int clCommandCopyImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_image, cl_mem dst_image, size_t const * src_origin, size_t const * dst_origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandCopyImageKHR(long command_buffer, long command_queue, long properties, long src_image, long dst_image, long src_origin, long dst_origin, long region, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandCopyImageKHR;
        return $.CommandCopyImageKHR(__functionAddress, command_buffer, command_queue, properties, src_image, dst_image, src_origin, dst_origin, region, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandCopyImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_image, cl_mem dst_image, size_t const * src_origin, size_t const * dst_origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandCopyImageKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long src_image, @NativeType("cl_mem") long dst_image, @NativeType("size_t const *") PointerBuffer src_origin, @NativeType("size_t const *") PointerBuffer dst_origin, @NativeType("size_t const *") PointerBuffer region, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(src_origin, 3);
            check(dst_origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandCopyImageKHR(command_buffer, command_queue, memAddressSafe(properties), src_image, dst_image, memAddress(src_origin), memAddress(dst_origin), memAddress(region), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandCopyImageToBufferKHR ] ---

    /** {@code cl_int clCommandCopyImageToBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_image, cl_mem dst_buffer, size_t const * src_origin, size_t const * region, size_t dst_offset, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandCopyImageToBufferKHR(long command_buffer, long command_queue, long properties, long src_image, long dst_buffer, long src_origin, long region, long dst_offset, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandCopyImageToBufferKHR;
        return $.CommandCopyImageToBufferKHR(__functionAddress, command_buffer, command_queue, properties, src_image, dst_buffer, src_origin, region, dst_offset, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandCopyImageToBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem src_image, cl_mem dst_buffer, size_t const * src_origin, size_t const * region, size_t dst_offset, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandCopyImageToBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long src_image, @NativeType("cl_mem") long dst_buffer, @NativeType("size_t const *") PointerBuffer src_origin, @NativeType("size_t const *") PointerBuffer region, @NativeType("size_t") long dst_offset, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(src_origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandCopyImageToBufferKHR(command_buffer, command_queue, memAddressSafe(properties), src_image, dst_buffer, memAddress(src_origin), memAddress(region), dst_offset, remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandFillBufferKHR ] ---

    /** {@code cl_int clCommandFillBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem buffer, void const * pattern, size_t pattern_size, size_t offset, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandFillBufferKHR(long command_buffer, long command_queue, long properties, long buffer, long pattern, long pattern_size, long offset, long size, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandFillBufferKHR;
        return $.CommandFillBufferKHR(__functionAddress, command_buffer, command_queue, properties, buffer, pattern, pattern_size, offset, size, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandFillBufferKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem buffer, void const * pattern, size_t pattern_size, size_t offset, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandFillBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long buffer, @NativeType("void const *") ByteBuffer pattern, @NativeType("size_t") long offset, @NativeType("size_t") long size, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandFillBufferKHR(command_buffer, command_queue, memAddressSafe(properties), buffer, memAddress(pattern), pattern.remaining(), offset, size, remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandFillImageKHR ] ---

    /** {@code cl_int clCommandFillImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem image, void const * fill_color, size_t const * origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandFillImageKHR(long command_buffer, long command_queue, long properties, long image, long fill_color, long origin, long region, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandFillImageKHR;
        return $.CommandFillImageKHR(__functionAddress, command_buffer, command_queue, properties, image, fill_color, origin, region, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandFillImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem image, void const * fill_color, size_t const * origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandFillImageKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long image, @NativeType("void const *") ByteBuffer fill_color, @NativeType("size_t const *") PointerBuffer origin, @NativeType("size_t const *") PointerBuffer region, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(fill_color, 16);
            check(origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandFillImageKHR(command_buffer, command_queue, memAddressSafe(properties), image, memAddress(fill_color), memAddress(origin), memAddress(region), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    /** {@code cl_int clCommandFillImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem image, void const * fill_color, size_t const * origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandFillImageKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long image, @NativeType("void const *") IntBuffer fill_color, @NativeType("size_t const *") PointerBuffer origin, @NativeType("size_t const *") PointerBuffer region, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(fill_color, 16 >> 2);
            check(origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandFillImageKHR(command_buffer, command_queue, memAddressSafe(properties), image, memAddress(fill_color), memAddress(origin), memAddress(region), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    /** {@code cl_int clCommandFillImageKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, cl_mem image, void const * fill_color, size_t const * origin, size_t const * region, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandFillImageKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("cl_mem") long image, @NativeType("void const *") FloatBuffer fill_color, @NativeType("size_t const *") PointerBuffer origin, @NativeType("size_t const *") PointerBuffer region, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(fill_color, 16 >> 2);
            check(origin, 3);
            check(region, 3);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandFillImageKHR(command_buffer, command_queue, memAddressSafe(properties), image, memAddress(fill_color), memAddress(origin), memAddress(region), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandNDRangeKernelKHR ] ---

    /** {@code cl_int clCommandNDRangeKernelKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_ndrange_kernel_command_properties_khr const * properties, cl_kernel kernel, cl_uint work_dim, size_t const * global_work_offset, size_t const * global_work_size, size_t const * local_work_size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandNDRangeKernelKHR(long command_buffer, long command_queue, long properties, long kernel, int work_dim, long global_work_offset, long global_work_size, long local_work_size, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandNDRangeKernelKHR;
        return $.CommandNDRangeKernelKHR(__functionAddress, command_buffer, command_queue, properties, kernel, work_dim, global_work_offset, global_work_size, local_work_size, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandNDRangeKernelKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_ndrange_kernel_command_properties_khr const * properties, cl_kernel kernel, cl_uint work_dim, size_t const * global_work_offset, size_t const * global_work_size, size_t const * local_work_size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandNDRangeKernelKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_ndrange_kernel_command_properties_khr const *") LongBuffer properties, @NativeType("cl_kernel") long kernel, @NativeType("cl_uint") int work_dim, @Nullable @NativeType("size_t const *") PointerBuffer global_work_offset, @Nullable @NativeType("size_t const *") PointerBuffer global_work_size, @Nullable @NativeType("size_t const *") PointerBuffer local_work_size, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(global_work_offset, work_dim);
            checkSafe(global_work_size, work_dim);
            checkSafe(local_work_size, work_dim);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandNDRangeKernelKHR(command_buffer, command_queue, memAddressSafe(properties), kernel, work_dim, memAddressSafe(global_work_offset), memAddressSafe(global_work_size), memAddressSafe(local_work_size), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clGetCommandBufferInfoKHR ] ---

    /** {@code cl_int clGetCommandBufferInfoKHR(cl_command_buffer_khr command_buffer, cl_command_buffer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetCommandBufferInfoKHR(long command_buffer, int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetCommandBufferInfoKHR;
        return $.GetCommandBufferInfoKHR(__functionAddress, command_buffer, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetCommandBufferInfoKHR(cl_command_buffer_khr command_buffer, cl_command_buffer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetCommandBufferInfoKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_buffer_info_khr") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetCommandBufferInfoKHR(command_buffer, param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetCommandBufferInfoKHR(cl_command_buffer_khr command_buffer, cl_command_buffer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetCommandBufferInfoKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_buffer_info_khr") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetCommandBufferInfoKHR(command_buffer, param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetCommandBufferInfoKHR(cl_command_buffer_khr command_buffer, cl_command_buffer_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetCommandBufferInfoKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_buffer_info_khr") int param_name, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetCommandBufferInfoKHR(command_buffer, param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    // --- [ clCommandSVMMemcpyKHR ] ---

    /** {@code cl_int clCommandSVMMemcpyKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, void * dst_ptr, void const * src_ptr, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandSVMMemcpyKHR(long command_buffer, long command_queue, long properties, long dst_ptr, long src_ptr, long size, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandSVMMemcpyKHR;
        return $.CommandSVMMemcpyKHR(__functionAddress, command_buffer, command_queue, properties, dst_ptr, src_ptr, size, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandSVMMemcpyKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, void * dst_ptr, void const * src_ptr, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandSVMMemcpyKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("void *") ByteBuffer dst_ptr, @NativeType("void const *") ByteBuffer src_ptr, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            check(src_ptr, dst_ptr.remaining());
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandSVMMemcpyKHR(command_buffer, command_queue, memAddressSafe(properties), memAddress(dst_ptr), memAddress(src_ptr), dst_ptr.remaining(), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

    // --- [ clCommandSVMMemFillKHR ] ---

    /** {@code cl_int clCommandSVMMemFillKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, void * svm_ptr, void const * pattern, size_t pattern_size, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static int nclCommandSVMMemFillKHR(long command_buffer, long command_queue, long properties, long svm_ptr, long pattern, long pattern_size, long size, int num_sync_points_in_wait_list, long sync_point_wait_list, long sync_point, long mutable_handle) {
        var __functionAddress = CL.getICD().clCommandSVMMemFillKHR;
        return $.CommandSVMMemFillKHR(__functionAddress, command_buffer, command_queue, properties, svm_ptr, pattern, pattern_size, size, num_sync_points_in_wait_list, sync_point_wait_list, sync_point, mutable_handle);
    }

    /** {@code cl_int clCommandSVMMemFillKHR(cl_command_buffer_khr command_buffer, cl_command_queue command_queue, cl_command_properties_khr const * properties, void * svm_ptr, void const * pattern, size_t pattern_size, size_t size, cl_uint num_sync_points_in_wait_list, cl_sync_point_khr const * sync_point_wait_list, cl_sync_point_khr * sync_point, cl_mutable_command_khr * mutable_handle)} */
    public static @NativeType("cl_int") int clCommandSVMMemFillKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_command_properties_khr const *") LongBuffer properties, @NativeType("void *") ByteBuffer svm_ptr, @NativeType("void const *") ByteBuffer pattern, @Nullable @NativeType("cl_sync_point_khr const *") IntBuffer sync_point_wait_list, @Nullable @NativeType("cl_sync_point_khr *") IntBuffer sync_point, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer mutable_handle) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(sync_point, 1);
            checkSafe(mutable_handle, 1);
        }
        return nclCommandSVMMemFillKHR(command_buffer, command_queue, memAddressSafe(properties), memAddress(svm_ptr), memAddress(pattern), pattern.remaining(), svm_ptr.remaining(), remainingSafe(sync_point_wait_list), memAddressSafe(sync_point_wait_list), memAddressSafe(sync_point), memAddressSafe(mutable_handle));
    }

}