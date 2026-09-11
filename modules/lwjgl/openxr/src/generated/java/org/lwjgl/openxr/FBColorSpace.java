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

public class FBColorSpace {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateColorSpacesFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int colorSpaceCapacityInput, @FFMPointer long colorSpaceCountOutput, @FFMNullable @FFMPointer long colorSpaces);
        int SetColorSpaceFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int colorSpace);
    }

    public static final int XR_FB_color_space_SPEC_VERSION = 3;

    public static final String XR_FB_COLOR_SPACE_EXTENSION_NAME = "XR_FB_color_space";

    public static final int XR_TYPE_SYSTEM_COLOR_SPACE_PROPERTIES_FB = 1000108000;

    public static final int XR_ERROR_COLOR_SPACE_UNSUPPORTED_FB = -1000108000;

    public static final int
        XR_COLOR_SPACE_UNMANAGED_FB = 0,
        XR_COLOR_SPACE_REC2020_FB   = 1,
        XR_COLOR_SPACE_REC709_FB    = 2,
        XR_COLOR_SPACE_RIFT_CV1_FB  = 3,
        XR_COLOR_SPACE_RIFT_S_FB    = 4,
        XR_COLOR_SPACE_QUEST_FB     = 5,
        XR_COLOR_SPACE_P3_FB        = 6,
        XR_COLOR_SPACE_ADOBE_RGB_FB = 7;

    protected FBColorSpace() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateColorSpacesFB ] ---

    /** {@code XrResult xrEnumerateColorSpacesFB(XrSession session, uint32_t colorSpaceCapacityInput, uint32_t * colorSpaceCountOutput, XrColorSpaceFB * colorSpaces)} */
    public static int nxrEnumerateColorSpacesFB(XrSession session, int colorSpaceCapacityInput, long colorSpaceCountOutput, long colorSpaces) {
        var __functionAddress = session.capabilities().xrEnumerateColorSpacesFB;
        return $.EnumerateColorSpacesFB(__functionAddress, session.address(), colorSpaceCapacityInput, colorSpaceCountOutput, colorSpaces);
    }

    /** {@code XrResult xrEnumerateColorSpacesFB(XrSession session, uint32_t colorSpaceCapacityInput, uint32_t * colorSpaceCountOutput, XrColorSpaceFB * colorSpaces)} */
    public static @NativeType("XrResult") int xrEnumerateColorSpacesFB(XrSession session, @NativeType("uint32_t *") IntBuffer colorSpaceCountOutput, @Nullable @NativeType("XrColorSpaceFB *") IntBuffer colorSpaces) {
        if (CHECKS) {
            check(colorSpaceCountOutput, 1);
        }
        return nxrEnumerateColorSpacesFB(session, remainingSafe(colorSpaces), memAddress(colorSpaceCountOutput), memAddressSafe(colorSpaces));
    }

    // --- [ xrSetColorSpaceFB ] ---

    /** {@code XrResult xrSetColorSpaceFB(XrSession session, XrColorSpaceFB colorSpace)} */
    public static @NativeType("XrResult") int xrSetColorSpaceFB(XrSession session, @NativeType("XrColorSpaceFB") int colorSpace) {
        var __functionAddress = session.capabilities().xrSetColorSpaceFB;
        return $.SetColorSpaceFB(__functionAddress, session.address(), colorSpace);
    }

}