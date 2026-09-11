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

public class QCOMPerfHint {

    public static final Binding $ = ffmGenerate(Binding.class, CL.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("cl")
    public interface Binding {
        int SetPerfHintQCOM(MemorySegment __functionAddress, @FFMPointer long context, @FFMUnsigned int perf_hint);
    }

    public static final int
        CL_PERF_HINT_HIGH_QCOM   = 0x40C3,
        CL_PERF_HINT_NORMAL_QCOM = 0x40C4,
        CL_PERF_HINT_LOW_QCOM    = 0x40C5;

    public static final int CL_CONTEXT_PERF_HINT_QCOM = 0x40C2;

    protected QCOMPerfHint() {
        throw new UnsupportedOperationException();
    }

    // --- [ clSetPerfHintQCOM ] ---

    /** {@code cl_int clSetPerfHintQCOM(cl_context context, cl_perf_hint_qcom perf_hint)} */
    public static @NativeType("cl_int") int clSetPerfHintQCOM(@NativeType("cl_context") long context, @NativeType("cl_perf_hint_qcom") int perf_hint) {
        var __functionAddress = CL.getICD().clSetPerfHintQCOM;
        return $.SetPerfHintQCOM(__functionAddress, context, perf_hint);
    }

}