/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDPerformanceMetrics {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumeratePerformanceMetricsCounterPathsANDROID(MemorySegment __functionAddress, @FFMPointer long instance, @FFMUnsigned int counterPathCapacityInput, @FFMPointer long counterPathCountOutput, @FFMNullable @FFMPointer long counterPaths);
        int SetPerformanceMetricsStateANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long state);
        int GetPerformanceMetricsStateANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long state);
        int QueryPerformanceMetricsCounterANDROID(MemorySegment __functionAddress, @FFMPointer long session, long counterPath, @FFMPointer long counter);
    }

    public static final int XR_ANDROID_performance_metrics_SPEC_VERSION = 1;

    public static final String XR_ANDROID_PERFORMANCE_METRICS_EXTENSION_NAME = "XR_ANDROID_performance_metrics";

    public static final int
        XR_TYPE_PERFORMANCE_METRICS_STATE_ANDROID   = 1000465000,
        XR_TYPE_PERFORMANCE_METRICS_COUNTER_ANDROID = 1000465001;

    public static final int
        XR_PERFORMANCE_METRICS_COUNTER_UNIT_GENERIC_ANDROID      = 0,
        XR_PERFORMANCE_METRICS_COUNTER_UNIT_PERCENTAGE_ANDROID   = 1,
        XR_PERFORMANCE_METRICS_COUNTER_UNIT_MILLISECONDS_ANDROID = 2,
        XR_PERFORMANCE_METRICS_COUNTER_UNIT_BYTES_ANDROID        = 3,
        XR_PERFORMANCE_METRICS_COUNTER_UNIT_HERTZ_ANDROID        = 4;

    public static final long
        XR_PERFORMANCE_METRICS_COUNTER_ANY_VALUE_VALID_BIT_ANDROID   = 0x1L,
        XR_PERFORMANCE_METRICS_COUNTER_UINT_VALUE_VALID_BIT_ANDROID  = 0x2L,
        XR_PERFORMANCE_METRICS_COUNTER_FLOAT_VALUE_VALID_BIT_ANDROID = 0x4L;

    protected ANDROIDPerformanceMetrics() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumeratePerformanceMetricsCounterPathsANDROID ] ---

    /** {@code XrResult xrEnumeratePerformanceMetricsCounterPathsANDROID(XrInstance instance, uint32_t counterPathCapacityInput, uint32_t * counterPathCountOutput, XrPath * counterPaths)} */
    public static int nxrEnumeratePerformanceMetricsCounterPathsANDROID(XrInstance instance, int counterPathCapacityInput, long counterPathCountOutput, long counterPaths) {
        var __functionAddress = instance.capabilities().xrEnumeratePerformanceMetricsCounterPathsANDROID;
        return $.EnumeratePerformanceMetricsCounterPathsANDROID(__functionAddress, instance.address(), counterPathCapacityInput, counterPathCountOutput, counterPaths);
    }

    /** {@code XrResult xrEnumeratePerformanceMetricsCounterPathsANDROID(XrInstance instance, uint32_t counterPathCapacityInput, uint32_t * counterPathCountOutput, XrPath * counterPaths)} */
    public static @NativeType("XrResult") int xrEnumeratePerformanceMetricsCounterPathsANDROID(XrInstance instance, @NativeType("uint32_t *") IntBuffer counterPathCountOutput, @Nullable @NativeType("XrPath *") LongBuffer counterPaths) {
        if (CHECKS) {
            check(counterPathCountOutput, 1);
        }
        return nxrEnumeratePerformanceMetricsCounterPathsANDROID(instance, remainingSafe(counterPaths), memAddress(counterPathCountOutput), memAddressSafe(counterPaths));
    }

    // --- [ xrSetPerformanceMetricsStateANDROID ] ---

    /** {@code XrResult xrSetPerformanceMetricsStateANDROID(XrSession session, XrPerformanceMetricsStateANDROID const * state)} */
    public static int nxrSetPerformanceMetricsStateANDROID(XrSession session, long state) {
        var __functionAddress = session.capabilities().xrSetPerformanceMetricsStateANDROID;
        return $.SetPerformanceMetricsStateANDROID(__functionAddress, session.address(), state);
    }

    /** {@code XrResult xrSetPerformanceMetricsStateANDROID(XrSession session, XrPerformanceMetricsStateANDROID const * state)} */
    public static @NativeType("XrResult") int xrSetPerformanceMetricsStateANDROID(XrSession session, @NativeType("XrPerformanceMetricsStateANDROID const *") XrPerformanceMetricsStateANDROID state) {
        return nxrSetPerformanceMetricsStateANDROID(session, state.address());
    }

    // --- [ xrGetPerformanceMetricsStateANDROID ] ---

    /** {@code XrResult xrGetPerformanceMetricsStateANDROID(XrSession session, XrPerformanceMetricsStateANDROID * state)} */
    public static int nxrGetPerformanceMetricsStateANDROID(XrSession session, long state) {
        var __functionAddress = session.capabilities().xrGetPerformanceMetricsStateANDROID;
        return $.GetPerformanceMetricsStateANDROID(__functionAddress, session.address(), state);
    }

    /** {@code XrResult xrGetPerformanceMetricsStateANDROID(XrSession session, XrPerformanceMetricsStateANDROID * state)} */
    public static @NativeType("XrResult") int xrGetPerformanceMetricsStateANDROID(XrSession session, @NativeType("XrPerformanceMetricsStateANDROID *") XrPerformanceMetricsStateANDROID state) {
        return nxrGetPerformanceMetricsStateANDROID(session, state.address());
    }

    // --- [ xrQueryPerformanceMetricsCounterANDROID ] ---

    /** {@code XrResult xrQueryPerformanceMetricsCounterANDROID(XrSession session, XrPath counterPath, XrPerformanceMetricsCounterANDROID * counter)} */
    public static int nxrQueryPerformanceMetricsCounterANDROID(XrSession session, long counterPath, long counter) {
        var __functionAddress = session.capabilities().xrQueryPerformanceMetricsCounterANDROID;
        return $.QueryPerformanceMetricsCounterANDROID(__functionAddress, session.address(), counterPath, counter);
    }

    /** {@code XrResult xrQueryPerformanceMetricsCounterANDROID(XrSession session, XrPath counterPath, XrPerformanceMetricsCounterANDROID * counter)} */
    public static @NativeType("XrResult") int xrQueryPerformanceMetricsCounterANDROID(XrSession session, @NativeType("XrPath") long counterPath, @NativeType("XrPerformanceMetricsCounterANDROID *") XrPerformanceMetricsCounterANDROID counter) {
        return nxrQueryPerformanceMetricsCounterANDROID(session, counterPath, counter.address());
    }

}