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

public class KHRCreateCommandQueue {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateCommandQueueWithPropertiesKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long device, @FFMNullable @FFMPointer long properties, @FFMNullable @FFMPointer long errcode_ret);
    }

    protected KHRCreateCommandQueue() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateCommandQueueWithPropertiesKHR ] ---

    /** {@code cl_command_queue clCreateCommandQueueWithPropertiesKHR(cl_context context, cl_device_id device, cl_queue_properties_khr const * properties, cl_int * errcode_ret)} */
    public static long nclCreateCommandQueueWithPropertiesKHR(long context, long device, long properties, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateCommandQueueWithPropertiesKHR;
        return $.CreateCommandQueueWithPropertiesKHR(__functionAddress, context, device, properties, errcode_ret);
    }

    /** {@code cl_command_queue clCreateCommandQueueWithPropertiesKHR(cl_context context, cl_device_id device, cl_queue_properties_khr const * properties, cl_int * errcode_ret)} */
    public static @NativeType("cl_command_queue") long clCreateCommandQueueWithPropertiesKHR(@NativeType("cl_context") long context, @NativeType("cl_device_id") long device, @Nullable @NativeType("cl_queue_properties_khr const *") LongBuffer properties, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkNTSafe(properties);
            checkSafe(errcode_ret, 1);
        }
        return nclCreateCommandQueueWithPropertiesKHR(context, device, memAddressSafe(properties), memAddressSafe(errcode_ret));
    }

}