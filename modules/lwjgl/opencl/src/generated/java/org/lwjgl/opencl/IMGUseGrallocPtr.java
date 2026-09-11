/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class IMGUseGrallocPtr {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int EnqueueAcquireGrallocObjectsIMG(MemorySegment __functionAddress, @FFMPointer long command_queue, @FFMUnsigned int num_objects, @FFMNullable @FFMPointer long mem_objects, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
        int EnqueueReleaseGrallocObjectsIMG(MemorySegment __functionAddress, @FFMPointer long command_queue, @FFMUnsigned int num_objects, @FFMNullable @FFMPointer long mem_objects, @FFMUnsigned int num_events_in_wait_list, @FFMNullable @FFMPointer long event_wait_list, @FFMNullable @FFMPointer long event);
    }

    public static final int
        CL_COMMAND_ACQUIRE_GRALLOC_OBJECTS_IMG = 0x40D2,
        CL_COMMAND_RELEASE_GRALLOC_OBJECTS_IMG = 0x40D3;

    public static final int
        CL_GRALLOC_RESOURCE_NOT_ACQUIRED_IMG = 0x40D4,
        CL_INVALID_GRALLOC_OBJECT_IMG        = 0x40D5;

    public static final long CL_MEM_USE_GRALLOC_PTR_IMG = 1L << 28;

    protected IMGUseGrallocPtr() {
        throw new UnsupportedOperationException();
    }

    // --- [ clEnqueueAcquireGrallocObjectsIMG ] ---

    /** {@code cl_int clEnqueueAcquireGrallocObjectsIMG(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueAcquireGrallocObjectsIMG(long command_queue, int num_objects, long mem_objects, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueAcquireGrallocObjectsIMG;
        return $.EnqueueAcquireGrallocObjectsIMG(__functionAddress, command_queue, num_objects, mem_objects, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueAcquireGrallocObjectsIMG(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueAcquireGrallocObjectsIMG(@NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_mem const *") PointerBuffer mem_objects, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        return nclEnqueueAcquireGrallocObjectsIMG(command_queue, remainingSafe(mem_objects), memAddressSafe(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

    // --- [ clEnqueueReleaseGrallocObjectsIMG ] ---

    /** {@code cl_int clEnqueueReleaseGrallocObjectsIMG(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static int nclEnqueueReleaseGrallocObjectsIMG(long command_queue, int num_objects, long mem_objects, int num_events_in_wait_list, long event_wait_list, long event) {
        var __functionAddress = CL.getICD().clEnqueueReleaseGrallocObjectsIMG;
        return $.EnqueueReleaseGrallocObjectsIMG(__functionAddress, command_queue, num_objects, mem_objects, num_events_in_wait_list, event_wait_list, event);
    }

    /** {@code cl_int clEnqueueReleaseGrallocObjectsIMG(cl_command_queue command_queue, cl_uint num_objects, cl_mem const * mem_objects, cl_uint num_events_in_wait_list, cl_event const * event_wait_list, cl_event * event)} */
    public static @NativeType("cl_int") int clEnqueueReleaseGrallocObjectsIMG(@NativeType("cl_command_queue") long command_queue, @Nullable @NativeType("cl_mem const *") PointerBuffer mem_objects, @Nullable @NativeType("cl_event const *") PointerBuffer event_wait_list, @Nullable @NativeType("cl_event *") PointerBuffer event) {
        if (CHECKS) {
            checkSafe(event, 1);
        }
        return nclEnqueueReleaseGrallocObjectsIMG(command_queue, remainingSafe(mem_objects), memAddressSafe(mem_objects), remainingSafe(event_wait_list), memAddressSafe(event_wait_list), memAddressSafe(event));
    }

}