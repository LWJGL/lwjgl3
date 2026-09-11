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

public class SONYSwapchainColorSpace {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateColorSpacesSONY(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long enumerateInfo, @FFMUnsigned int colorSpaceCapacityInput, @FFMPointer long colorSpaceCountOutput, @FFMNullable @FFMPointer long colorSpaces);
    }

    public static final int XR_SONY_swapchain_color_space_SPEC_VERSION = 1;

    public static final String XR_SONY_SWAPCHAIN_COLOR_SPACE_EXTENSION_NAME = "XR_SONY_swapchain_color_space";

    public static final int
        XR_TYPE_COLOR_SPACES_ENUMERATE_INFO_SONY       = 1000776000,
        XR_TYPE_SWAPCHAIN_CREATE_INFO_COLOR_SPACE_SONY = 1000776001;

    public static final int
        XR_COLOR_SPACE_SRGB_NONLINEAR_SONY       = 0,
        XR_COLOR_SPACE_DISPLAY_P3_LINEAR_SONY    = 1,
        XR_COLOR_SPACE_DISPLAY_P3_NONLINEAR_SONY = 2,
        XR_COLOR_SPACE_DCI_P3_LINEAR_SONY        = 3,
        XR_COLOR_SPACE_DCI_P3_NONLINEAR_SONY     = 4,
        XR_COLOR_SPACE_EXTENDED_SRGB_LINEAR_SONY = 5,
        XR_COLOR_SPACE_BT709_LINEAR_SONY         = 6,
        XR_COLOR_SPACE_BT709_NONLINEAR_SONY      = 7,
        XR_COLOR_SPACE_BT2020_LINEAR_SONY        = 8,
        XR_COLOR_SPACE_BT2020_PQ_SONY            = 9,
        XR_COLOR_SPACE_BT2020_HLG_SONY           = 10;

    protected SONYSwapchainColorSpace() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateColorSpacesSONY ] ---

    /** {@code XrResult xrEnumerateColorSpacesSONY(XrSession session, XrColorSpacesEnumerateInfoSONY const * enumerateInfo, uint32_t colorSpaceCapacityInput, uint32_t * colorSpaceCountOutput, XrColorSpaceSONY * colorSpaces)} */
    public static int nxrEnumerateColorSpacesSONY(XrSession session, long enumerateInfo, int colorSpaceCapacityInput, long colorSpaceCountOutput, long colorSpaces) {
        var __functionAddress = session.capabilities().xrEnumerateColorSpacesSONY;
        return $.EnumerateColorSpacesSONY(__functionAddress, session.address(), enumerateInfo, colorSpaceCapacityInput, colorSpaceCountOutput, colorSpaces);
    }

    /** {@code XrResult xrEnumerateColorSpacesSONY(XrSession session, XrColorSpacesEnumerateInfoSONY const * enumerateInfo, uint32_t colorSpaceCapacityInput, uint32_t * colorSpaceCountOutput, XrColorSpaceSONY * colorSpaces)} */
    public static @NativeType("XrResult") int xrEnumerateColorSpacesSONY(XrSession session, @NativeType("XrColorSpacesEnumerateInfoSONY const *") XrColorSpacesEnumerateInfoSONY enumerateInfo, @NativeType("uint32_t *") IntBuffer colorSpaceCountOutput, @Nullable @NativeType("XrColorSpaceSONY *") IntBuffer colorSpaces) {
        if (CHECKS) {
            check(colorSpaceCountOutput, 1);
        }
        return nxrEnumerateColorSpacesSONY(session, enumerateInfo.address(), remainingSafe(colorSpaces), memAddress(colorSpaceCountOutput), memAddressSafe(colorSpaces));
    }

}