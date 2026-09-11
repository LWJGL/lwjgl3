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

public class KHRCommandBufferMutableDispatch {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int UpdateMutableCommandsKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMUnsigned int num_configs, @FFMNullable @FFMPointer long config_types, @FFMNullable @FFMPointer long configs);
        int GetMutableCommandInfoKHR(MemorySegment __functionAddress, @FFMPointer long command, @FFMUnsigned int param_name, long param_value_size, @FFMNullable @FFMPointer long param_value, @FFMNullable @FFMPointer long param_value_size_ret);
    }

    public static final long
        CL_COMMAND_BUFFER_SIMULTANEOUS_USE_KHR = 1L << 0,
        CL_COMMAND_BUFFER_MUTABLE_KHR          = 1L << 1;

    public static final long CL_COMMAND_BUFFER_CAPABILITY_SIMULTANEOUS_USE_KHR = 1L << 2;

    public static final int CL_INVALID_MUTABLE_COMMAND_KHR = -1141;

    public static final int CL_DEVICE_MUTABLE_DISPATCH_CAPABILITIES_KHR = 0x12B0;

    public static final long CL_MUTABLE_DISPATCH_UPDATABLE_FIELDS_KHR = 0x12B1L;

    public static final long
        CL_MUTABLE_DISPATCH_GLOBAL_OFFSET_KHR = 1L << 0,
        CL_MUTABLE_DISPATCH_GLOBAL_SIZE_KHR   = 1L << 1,
        CL_MUTABLE_DISPATCH_LOCAL_SIZE_KHR    = 1L << 2,
        CL_MUTABLE_DISPATCH_ARGUMENTS_KHR     = 1L << 3,
        CL_MUTABLE_DISPATCH_EXEC_INFO_KHR     = 1L << 4;

    public static final int
        CL_MUTABLE_COMMAND_COMMAND_QUEUE_KHR       = 0x12A0,
        CL_MUTABLE_COMMAND_COMMAND_BUFFER_KHR      = 0x12A1,
        CL_MUTABLE_COMMAND_COMMAND_TYPE_KHR        = 0x12AD,
        CL_MUTABLE_COMMAND_PROPERTIES_ARRAY_KHR    = 0x12A2,
        CL_MUTABLE_DISPATCH_KERNEL_KHR             = 0x12A3,
        CL_MUTABLE_DISPATCH_DIMENSIONS_KHR         = 0x12A4,
        CL_MUTABLE_DISPATCH_GLOBAL_WORK_OFFSET_KHR = 0x12A5,
        CL_MUTABLE_DISPATCH_GLOBAL_WORK_SIZE_KHR   = 0x12A6,
        CL_MUTABLE_DISPATCH_LOCAL_WORK_SIZE_KHR    = 0x12A7;

    public static final int CL_STRUCTURE_TYPE_MUTABLE_DISPATCH_CONFIG_KHR = 0x0;

    public static final long CL_COMMAND_BUFFER_MUTABLE_DISPATCH_ASSERTS_KHR = 0x12B7L;

    public static final int CL_MUTABLE_DISPATCH_ASSERTS_KHR = 0x12B8;

    public static final long CL_MUTABLE_DISPATCH_ASSERT_NO_ADDITIONAL_WORK_GROUPS_KHR = 1L << 0;

    public static final int CL_COMMAND_BUFFER_STATE_FINALIZED_KHR = 2;

    protected KHRCommandBufferMutableDispatch() {
        throw new UnsupportedOperationException();
    }

    // --- [ clUpdateMutableCommandsKHR ] ---

    /** {@code cl_int clUpdateMutableCommandsKHR(cl_command_buffer_khr command_buffer, cl_uint num_configs, cl_command_buffer_update_type_khr const * config_types, void const ** configs)} */
    public static int nclUpdateMutableCommandsKHR(long command_buffer, int num_configs, long config_types, long configs) {
        var __functionAddress = CL.getICD().clUpdateMutableCommandsKHR;
        return $.UpdateMutableCommandsKHR(__functionAddress, command_buffer, num_configs, config_types, configs);
    }

    /** {@code cl_int clUpdateMutableCommandsKHR(cl_command_buffer_khr command_buffer, cl_uint num_configs, cl_command_buffer_update_type_khr const * config_types, void const ** configs)} */
    public static @NativeType("cl_int") int clUpdateMutableCommandsKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @Nullable @NativeType("cl_command_buffer_update_type_khr const *") IntBuffer config_types, @Nullable @NativeType("void const **") PointerBuffer configs) {
        if (CHECKS) {
            checkSafe(configs, remainingSafe(config_types));
        }
        return nclUpdateMutableCommandsKHR(command_buffer, remainingSafe(config_types), memAddressSafe(config_types), memAddressSafe(configs));
    }

    // --- [ clGetMutableCommandInfoKHR ] ---

    /** {@code cl_int clGetMutableCommandInfoKHR(cl_mutable_command_khr command, cl_mutable_command_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static int nclGetMutableCommandInfoKHR(long command, int param_name, long param_value_size, long param_value, long param_value_size_ret) {
        var __functionAddress = CL.getICD().clGetMutableCommandInfoKHR;
        return $.GetMutableCommandInfoKHR(__functionAddress, command, param_name, param_value_size, param_value, param_value_size_ret);
    }

    /** {@code cl_int clGetMutableCommandInfoKHR(cl_mutable_command_khr command, cl_mutable_command_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetMutableCommandInfoKHR(@NativeType("cl_mutable_command_khr") long command, @NativeType("cl_mutable_command_info_khr") int param_name, @Nullable @NativeType("void *") ByteBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetMutableCommandInfoKHR(command, param_name, remainingSafe(param_value), memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetMutableCommandInfoKHR(cl_mutable_command_khr command, cl_mutable_command_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetMutableCommandInfoKHR(@NativeType("cl_mutable_command_khr") long command, @NativeType("cl_mutable_command_info_khr") int param_name, @Nullable @NativeType("void *") IntBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetMutableCommandInfoKHR(command, param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << 2, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

    /** {@code cl_int clGetMutableCommandInfoKHR(cl_mutable_command_khr command, cl_mutable_command_info_khr param_name, size_t param_value_size, void * param_value, size_t * param_value_size_ret)} */
    public static @NativeType("cl_int") int clGetMutableCommandInfoKHR(@NativeType("cl_mutable_command_khr") long command, @NativeType("cl_mutable_command_info_khr") int param_name, @Nullable @NativeType("void *") PointerBuffer param_value, @Nullable @NativeType("size_t *") PointerBuffer param_value_size_ret) {
        if (CHECKS) {
            checkSafe(param_value_size_ret, 1);
        }
        return nclGetMutableCommandInfoKHR(command, param_name, Integer.toUnsignedLong(remainingSafe(param_value)) << POINTER_SHIFT, memAddressSafe(param_value), memAddressSafe(param_value_size_ret));
    }

}