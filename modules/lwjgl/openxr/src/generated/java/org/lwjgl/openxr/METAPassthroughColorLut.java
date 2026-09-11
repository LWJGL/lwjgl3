/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class METAPassthroughColorLut {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreatePassthroughColorLutMETA(MemorySegment __functionAddress, @FFMPointer long passthrough, @FFMPointer long createInfo, @FFMPointer long colorLut);
        int DestroyPassthroughColorLutMETA(MemorySegment __functionAddress, @FFMPointer long colorLut);
        int UpdatePassthroughColorLutMETA(MemorySegment __functionAddress, @FFMPointer long colorLut, @FFMPointer long updateInfo);
    }

    public static final int XR_META_passthrough_color_lut_SPEC_VERSION = 1;

    public static final String XR_META_PASSTHROUGH_COLOR_LUT_EXTENSION_NAME = "XR_META_passthrough_color_lut";

    public static final int
        XR_TYPE_SYSTEM_PASSTHROUGH_COLOR_LUT_PROPERTIES_META = 1000266000,
        XR_TYPE_PASSTHROUGH_COLOR_LUT_CREATE_INFO_META       = 1000266001,
        XR_TYPE_PASSTHROUGH_COLOR_LUT_UPDATE_INFO_META       = 1000266002,
        XR_TYPE_PASSTHROUGH_COLOR_MAP_LUT_META               = 1000266100,
        XR_TYPE_PASSTHROUGH_COLOR_MAP_INTERPOLATED_LUT_META  = 1000266101;

    public static final int XR_OBJECT_TYPE_PASSTHROUGH_COLOR_LUT_META = 1000266000;

    public static final int XR_ERROR_PASSTHROUGH_COLOR_LUT_BUFFER_SIZE_MISMATCH_META = -1000266000;

    public static final int
        XR_PASSTHROUGH_COLOR_LUT_CHANNELS_RGB_META  = 1,
        XR_PASSTHROUGH_COLOR_LUT_CHANNELS_RGBA_META = 2;

    protected METAPassthroughColorLut() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreatePassthroughColorLutMETA ] ---

    /** {@code XrResult xrCreatePassthroughColorLutMETA(XrPassthroughFB passthrough, XrPassthroughColorLutCreateInfoMETA const * createInfo, XrPassthroughColorLutMETA * colorLut)} */
    public static int nxrCreatePassthroughColorLutMETA(XrPassthroughFB passthrough, long createInfo, long colorLut) {
        var __functionAddress = passthrough.capabilities().xrCreatePassthroughColorLutMETA;
        if (CHECKS) {
            XrPassthroughColorLutCreateInfoMETA.validate(createInfo);
        }
        return $.CreatePassthroughColorLutMETA(__functionAddress, passthrough.address(), createInfo, colorLut);
    }

    /** {@code XrResult xrCreatePassthroughColorLutMETA(XrPassthroughFB passthrough, XrPassthroughColorLutCreateInfoMETA const * createInfo, XrPassthroughColorLutMETA * colorLut)} */
    public static @NativeType("XrResult") int xrCreatePassthroughColorLutMETA(XrPassthroughFB passthrough, @NativeType("XrPassthroughColorLutCreateInfoMETA const *") XrPassthroughColorLutCreateInfoMETA createInfo, @NativeType("XrPassthroughColorLutMETA *") PointerBuffer colorLut) {
        if (CHECKS) {
            check(colorLut, 1);
        }
        return nxrCreatePassthroughColorLutMETA(passthrough, createInfo.address(), memAddress(colorLut));
    }

    // --- [ xrDestroyPassthroughColorLutMETA ] ---

    /** {@code XrResult xrDestroyPassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut)} */
    public static @NativeType("XrResult") int xrDestroyPassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut) {
        var __functionAddress = colorLut.capabilities().xrDestroyPassthroughColorLutMETA;
        return $.DestroyPassthroughColorLutMETA(__functionAddress, colorLut.address());
    }

    // --- [ xrUpdatePassthroughColorLutMETA ] ---

    /** {@code XrResult xrUpdatePassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut, XrPassthroughColorLutUpdateInfoMETA const * updateInfo)} */
    public static int nxrUpdatePassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut, long updateInfo) {
        var __functionAddress = colorLut.capabilities().xrUpdatePassthroughColorLutMETA;
        if (CHECKS) {
            XrPassthroughColorLutUpdateInfoMETA.validate(updateInfo);
        }
        return $.UpdatePassthroughColorLutMETA(__functionAddress, colorLut.address(), updateInfo);
    }

    /** {@code XrResult xrUpdatePassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut, XrPassthroughColorLutUpdateInfoMETA const * updateInfo)} */
    public static @NativeType("XrResult") int xrUpdatePassthroughColorLutMETA(XrPassthroughColorLutMETA colorLut, @NativeType("XrPassthroughColorLutUpdateInfoMETA const *") XrPassthroughColorLutUpdateInfoMETA updateInfo) {
        return nxrUpdatePassthroughColorLutMETA(colorLut, updateInfo.address());
    }

}