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

public class KHREGLEvent {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        @FFMPointer long CreateEventFromEGLSyncKHR(MemorySegment __functionAddress, @FFMPointer long context, @FFMPointer long sync, @FFMPointer long display, @FFMNullable @FFMPointer long errcode_ret);
    }

    public static final int CL_INVALID_EGL_OBJECT_KHR = -1093;

    public static final int CL_COMMAND_EGL_FENCE_SYNC_OBJECT_KHR = 0x202F;

    protected KHREGLEvent() {
        throw new UnsupportedOperationException();
    }

    // --- [ clCreateEventFromEGLSyncKHR ] ---

    /** {@code cl_event clCreateEventFromEGLSyncKHR(cl_context context, CLeglSyncKHR sync, CLeglDisplayKHR display, cl_int * errcode_ret)} */
    public static long nclCreateEventFromEGLSyncKHR(long context, long sync, long display, long errcode_ret) {
        var __functionAddress = CL.getICD().clCreateEventFromEGLSyncKHR;
        return $.CreateEventFromEGLSyncKHR(__functionAddress, context, sync, display, errcode_ret);
    }

    /** {@code cl_event clCreateEventFromEGLSyncKHR(cl_context context, CLeglSyncKHR sync, CLeglDisplayKHR display, cl_int * errcode_ret)} */
    public static @NativeType("cl_event") long clCreateEventFromEGLSyncKHR(@NativeType("cl_context") long context, @NativeType("CLeglSyncKHR") long sync, @NativeType("CLeglDisplayKHR") long display, @Nullable @NativeType("cl_int *") IntBuffer errcode_ret) {
        if (CHECKS) {
            checkSafe(errcode_ret, 1);
        }
        return nclCreateEventFromEGLSyncKHR(context, sync, display, memAddressSafe(errcode_ret));
    }

}