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

public class EXTEnumerateSwapchainFormats2 {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSwapchainFormats2EXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long enumerateInfo, @FFMUnsigned int formatCapacityInput, @FFMPointer long formatCountOutput, @FFMNullable @FFMPointer long formats);
    }

    public static final int XR_EXT_enumerate_swapchain_formats2_SPEC_VERSION = 1;

    public static final String XR_EXT_ENUMERATE_SWAPCHAIN_FORMATS2_EXTENSION_NAME = "XR_EXT_enumerate_swapchain_formats2";

    public static final int XR_TYPE_SWAPCHAIN_FORMATS_ENUMERATE_INFO_EXT = 1000876000;

    protected EXTEnumerateSwapchainFormats2() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSwapchainFormats2EXT ] ---

    /** {@code XrResult xrEnumerateSwapchainFormats2EXT(XrSession session, XrSwapchainFormatsEnumerateInfoEXT * enumerateInfo, uint32_t formatCapacityInput, uint32_t * formatCountOutput, int64_t * formats)} */
    public static int nxrEnumerateSwapchainFormats2EXT(XrSession session, long enumerateInfo, int formatCapacityInput, long formatCountOutput, long formats) {
        var __functionAddress = session.capabilities().xrEnumerateSwapchainFormats2EXT;
        return $.EnumerateSwapchainFormats2EXT(__functionAddress, session.address(), enumerateInfo, formatCapacityInput, formatCountOutput, formats);
    }

    /** {@code XrResult xrEnumerateSwapchainFormats2EXT(XrSession session, XrSwapchainFormatsEnumerateInfoEXT * enumerateInfo, uint32_t formatCapacityInput, uint32_t * formatCountOutput, int64_t * formats)} */
    public static @NativeType("XrResult") int xrEnumerateSwapchainFormats2EXT(XrSession session, @NativeType("XrSwapchainFormatsEnumerateInfoEXT *") XrSwapchainFormatsEnumerateInfoEXT enumerateInfo, @NativeType("uint32_t *") IntBuffer formatCountOutput, @Nullable @NativeType("int64_t *") LongBuffer formats) {
        if (CHECKS) {
            check(formatCountOutput, 1);
        }
        return nxrEnumerateSwapchainFormats2EXT(session, enumerateInfo.address(), remainingSafe(formats), memAddress(formatCountOutput), memAddressSafe(formats));
    }

}