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

public class KHRCommandBufferMultiDevice {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long RemapCommandBufferKHR(MemorySegment __functionAddress, @FFMPointer long command_buffer, @FFMBooleanInt boolean automatic, @FFMUnsigned int num_queues, @FFMPointer long queues, @FFMUnsigned int num_handles, @FFMNullable @FFMPointer long handles, @FFMNullable @FFMPointer long handles_ret, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final int CL_PLATFORM_COMMAND_BUFFER_CAPABILITIES_KHR = 0x908;

    public static final long
        CL_COMMAND_BUFFER_PLATFORM_UNIVERSAL_SYNC_KHR  = 1L << 0,
        CL_COMMAND_BUFFER_PLATFORM_REMAP_QUEUES_KHR    = 1L << 1,
        CL_COMMAND_BUFFER_PLATFORM_AUTOMATIC_REMAP_KHR = 1L << 2;

    public static final int
        CL_DEVICE_COMMAND_BUFFER_NUM_SYNC_DEVICES_KHR = 0x12AB,
        CL_DEVICE_COMMAND_BUFFER_SYNC_DEVICES_KHR     = 0x12AC;

    public static final long CL_COMMAND_BUFFER_CAPABILITY_MULTIPLE_QUEUE_KHR = 1L << 4;

    public static final long CL_COMMAND_BUFFER_DEVICE_SIDE_SYNC_KHR = 1L << 2;

    protected KHRCommandBufferMultiDevice() {
        throw new UnsupportedOperationException();
    }

    // --- [ clRemapCommandBufferKHR ] ---

    /** {@code cl_command_buffer_khr clRemapCommandBufferKHR(cl_command_buffer_khr command_buffer, cl_bool automatic, cl_uint num_queues, cl_command_queue const * queues, cl_uint num_handles, cl_mutable_command_khr const * handles, cl_mutable_command_khr * handles_ret, cl_int * errcode_ret)} */
    public static long nclRemapCommandBufferKHR(long command_buffer, int automatic, int num_queues, long queues, int num_handles, long handles, long handles_ret, long errcode_ret) {
        var __functionAddress = CL.getICD().clRemapCommandBufferKHR;
        return $.RemapCommandBufferKHR(__functionAddress, command_buffer, automatic != 0, num_queues, queues, num_handles, handles, handles_ret, errcode_ret);
    }

    /** {@code cl_command_buffer_khr clRemapCommandBufferKHR(cl_command_buffer_khr command_buffer, cl_bool automatic, cl_uint num_queues, cl_command_queue const * queues, cl_uint num_handles, cl_mutable_command_khr const * handles, cl_mutable_command_khr * handles_ret, cl_int * errcode_ret)} */
    public static @NativeType("cl_command_buffer_khr") long clRemapCommandBufferKHR(@NativeType("cl_command_buffer_khr") long command_buffer, @NativeType("cl_bool") boolean automatic, @NativeType("cl_command_queue const *") PointerBuffer queues, @Nullable @NativeType("cl_mutable_command_khr const *") PointerBuffer handles, @Nullable @NativeType("cl_mutable_command_khr *") PointerBuffer handles_ret, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(handles_ret, remainingSafe(handles));
            checkSafe(errcode_ret, 1);
        }
        return nclRemapCommandBufferKHR(command_buffer, automatic ? 1 : 0, queues.remaining(), memAddress(queues), remainingSafe(handles), memAddressSafe(handles), memAddressSafe(handles_ret), memAddressSafe(errcode_ret));
    }

}