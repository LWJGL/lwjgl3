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

public class KHRExtendedResultNameLengths {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ResultToString2KHR(MemorySegment __functionAddress, @FFMPointer long instance, int value, @FFMPointer long buffer);
    }

    public static final int XR_KHR_extended_result_name_lengths_SPEC_VERSION = 1;

    public static final String XR_KHR_EXTENDED_RESULT_NAME_LENGTHS_EXTENSION_NAME = "XR_KHR_extended_result_name_lengths";

    public static final int XR_MAX_RESULT_STRING_SIZE_EXTENDED_KHR = 256;

    protected KHRExtendedResultNameLengths() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrResultToString2KHR ] ---

    /** {@code XrResult xrResultToString2KHR(XrInstance instance, XrResult value, char * buffer)} */
    public static int nxrResultToString2KHR(XrInstance instance, int value, long buffer) {
        var __functionAddress = instance.capabilities().xrResultToString2KHR;
        return $.ResultToString2KHR(__functionAddress, instance.address(), value, buffer);
    }

    /** {@code XrResult xrResultToString2KHR(XrInstance instance, XrResult value, char * buffer)} */
    public static @NativeType("XrResult") int xrResultToString2KHR(XrInstance instance, @NativeType("XrResult") int value, @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(buffer, XR_MAX_RESULT_STRING_SIZE_EXTENDED_KHR);
        }
        return nxrResultToString2KHR(instance, value, memAddress(buffer));
    }

}