/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.system.windows.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRWin32ConvertPerformanceCounterTime {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ConvertWin32PerformanceCounterToTimeKHR(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long performanceCounter, @FFMPointer long time);
        int ConvertTimeToWin32PerformanceCounterKHR(MemorySegment __functionAddress, @FFMPointer long instance, long time, @FFMPointer long performanceCounter);
    }

    public static final int XR_KHR_win32_convert_performance_counter_time_SPEC_VERSION = 1;

    public static final String XR_KHR_WIN32_CONVERT_PERFORMANCE_COUNTER_TIME_EXTENSION_NAME = "XR_KHR_win32_convert_performance_counter_time";

    protected KHRWin32ConvertPerformanceCounterTime() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrConvertWin32PerformanceCounterToTimeKHR ] ---

    /** {@code XrResult xrConvertWin32PerformanceCounterToTimeKHR(XrInstance instance, LARGE_INTEGER const * performanceCounter, XrTime * time)} */
    public static int nxrConvertWin32PerformanceCounterToTimeKHR(XrInstance instance, long performanceCounter, long time) {
        var __functionAddress = instance.capabilities().xrConvertWin32PerformanceCounterToTimeKHR;
        return $.ConvertWin32PerformanceCounterToTimeKHR(__functionAddress, instance.address(), performanceCounter, time);
    }

    /** {@code XrResult xrConvertWin32PerformanceCounterToTimeKHR(XrInstance instance, LARGE_INTEGER const * performanceCounter, XrTime * time)} */
    public static @NativeType("XrResult") int xrConvertWin32PerformanceCounterToTimeKHR(XrInstance instance, @NativeType("LARGE_INTEGER const *") LARGE_INTEGER performanceCounter, @NativeType("XrTime *") LongBuffer time) {
        if (CHECKS) {
            check(time, 1);
        }
        return nxrConvertWin32PerformanceCounterToTimeKHR(instance, performanceCounter.address(), memAddress(time));
    }

    // --- [ xrConvertTimeToWin32PerformanceCounterKHR ] ---

    /** {@code XrResult xrConvertTimeToWin32PerformanceCounterKHR(XrInstance instance, XrTime time, LARGE_INTEGER * performanceCounter)} */
    public static int nxrConvertTimeToWin32PerformanceCounterKHR(XrInstance instance, long time, long performanceCounter) {
        var __functionAddress = instance.capabilities().xrConvertTimeToWin32PerformanceCounterKHR;
        return $.ConvertTimeToWin32PerformanceCounterKHR(__functionAddress, instance.address(), time, performanceCounter);
    }

    /** {@code XrResult xrConvertTimeToWin32PerformanceCounterKHR(XrInstance instance, XrTime time, LARGE_INTEGER * performanceCounter)} */
    public static @NativeType("XrResult") int xrConvertTimeToWin32PerformanceCounterKHR(XrInstance instance, @NativeType("XrTime") long time, @NativeType("LARGE_INTEGER *") LARGE_INTEGER performanceCounter) {
        return nxrConvertTimeToWin32PerformanceCounterKHR(instance, time, performanceCounter.address());
    }

}