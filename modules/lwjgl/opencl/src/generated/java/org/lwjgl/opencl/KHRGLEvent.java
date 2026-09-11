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

public class KHRGLEvent {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateEventFromGLsyncKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long sync, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final int CL_COMMAND_GL_FENCE_SYNC_OBJECT_KHR = 0x200D;

    protected KHRGLEvent() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateEventFromGLsyncKHR ] ---

    /** {@code cl_event clCreateEventFromGLsyncKHR(cl_context context, GLsync sync, cl_int * errcode_ret)} */
    public static long nclCreateEventFromGLsyncKHR(long context, long sync, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateEventFromGLsyncKHR;
        return $.CreateEventFromGLsyncKHR(__functionAddress, context, sync, errcode_ret);
    }

    /** {@code cl_event clCreateEventFromGLsyncKHR(cl_context context, GLsync sync, cl_int * errcode_ret)} */
    public static @NativeType("cl_event") long clCreateEventFromGLsyncKHR(@NativeType("cl_context") long context, @NativeType("GLsync") long sync, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateEventFromGLsyncKHR(context, sync, memAddressSafe(errcode_ret));
    }

}