/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class KHRTerminateContext {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int TerminateContextKHR(MemorySegment __functionAddress, @FFMPointer long context);
    }

    public static final int CL_DEVICE_TERMINATE_CAPABILITY_KHR = 0x2031;

    public static final long CL_CONTEXT_TERMINATE_KHR = 0x2032L;

    public static final long CL_DEVICE_TERMINATE_CAPABILITY_CONTEXT_KHR = 1L << 0;

    public static final int CL_CONTEXT_TERMINATED_KHR = -1121;

    protected KHRTerminateContext() {
        throw new UnsupportedOperationException();
    }

    // --- [ clTerminateContextKHR ] ---

    /** {@code cl_int clTerminateContextKHR(cl_context context)} */
    public static @NativeType("cl_int") int clTerminateContextKHR(@NativeType("cl_context") long context) {
        var __functionAddress = CL.getICD().clTerminateContextKHR;
        return $.TerminateContextKHR(__functionAddress, context);
    }

}