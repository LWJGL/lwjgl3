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

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRConvertTimespecTime {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ConvertTimespecTimeToTimeKHR(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long timespecTime, @FFMPointer long time);
        int ConvertTimeToTimespecTimeKHR(MemorySegment __functionAddress, @FFMPointer long instance, long time, @FFMPointer long timespecTime);
    }

    public static final int XR_KHR_convert_timespec_time_SPEC_VERSION = 1;

    public static final String XR_KHR_CONVERT_TIMESPEC_TIME_EXTENSION_NAME = "XR_KHR_convert_timespec_time";

    protected KHRConvertTimespecTime() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrConvertTimespecTimeToTimeKHR ] ---

    /** {@code XrResult xrConvertTimespecTimeToTimeKHR(XrInstance instance, struct timespec const * timespecTime, XrTime * time)} */
    public static int nxrConvertTimespecTimeToTimeKHR(XrInstance instance, long timespecTime, long time) {
        var __functionAddress = instance.capabilities().xrConvertTimespecTimeToTimeKHR;
        return $.ConvertTimespecTimeToTimeKHR(__functionAddress, instance.address(), timespecTime, time);
    }

    /** {@code XrResult xrConvertTimespecTimeToTimeKHR(XrInstance instance, struct timespec const * timespecTime, XrTime * time)} */
    public static @NativeType("XrResult") int xrConvertTimespecTimeToTimeKHR(XrInstance instance, @NativeType("struct timespec const *") long timespecTime, @NativeType("XrTime *") LongBuffer time) {
        if (CHECKS) {
            check(time, 1);
        }
        return nxrConvertTimespecTimeToTimeKHR(instance, timespecTime, memAddress(time));
    }

    // --- [ xrConvertTimeToTimespecTimeKHR ] ---

    /** {@code XrResult xrConvertTimeToTimespecTimeKHR(XrInstance instance, XrTime time, struct timespec * timespecTime)} */
    public static @NativeType("XrResult") int xrConvertTimeToTimespecTimeKHR(XrInstance instance, @NativeType("XrTime") long time, @NativeType("struct timespec *") long timespecTime) {
        var __functionAddress = instance.capabilities().xrConvertTimeToTimespecTimeKHR;
        return $.ConvertTimeToTimespecTimeKHR(__functionAddress, instance.address(), time, timespecTime);
    }

}