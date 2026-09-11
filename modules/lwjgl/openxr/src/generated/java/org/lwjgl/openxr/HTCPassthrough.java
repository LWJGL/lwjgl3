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

public class HTCPassthrough {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreatePassthroughHTC(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long passthrough);
        int DestroyPassthroughHTC(MemorySegment __functionAddress, @FFMPointer long passthrough);
    }

    public static final int XR_HTC_passthrough_SPEC_VERSION = 1;

    public static final String XR_HTC_PASSTHROUGH_EXTENSION_NAME = "XR_HTC_passthrough";

    public static final int XR_OBJECT_TYPE_PASSTHROUGH_HTC = 1000317000;

    public static final int
        XR_TYPE_PASSTHROUGH_CREATE_INFO_HTC         = 1000317001,
        XR_TYPE_PASSTHROUGH_COLOR_HTC               = 1000317002,
        XR_TYPE_PASSTHROUGH_MESH_TRANSFORM_INFO_HTC = 1000317003,
        XR_TYPE_COMPOSITION_LAYER_PASSTHROUGH_HTC   = 1000317004;

    public static final int
        XR_PASSTHROUGH_FORM_PLANAR_HTC    = 0,
        XR_PASSTHROUGH_FORM_PROJECTED_HTC = 1;

    protected HTCPassthrough() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreatePassthroughHTC ] ---

    /** {@code XrResult xrCreatePassthroughHTC(XrSession session, XrPassthroughCreateInfoHTC const * createInfo, XrPassthroughHTC * passthrough)} */
    public static int nxrCreatePassthroughHTC(XrSession session, long createInfo, long passthrough) {
        var __functionAddress = session.capabilities().xrCreatePassthroughHTC;
        return $.CreatePassthroughHTC(__functionAddress, session.address(), createInfo, passthrough);
    }

    /** {@code XrResult xrCreatePassthroughHTC(XrSession session, XrPassthroughCreateInfoHTC const * createInfo, XrPassthroughHTC * passthrough)} */
    public static @NativeType("XrResult") int xrCreatePassthroughHTC(XrSession session, @NativeType("XrPassthroughCreateInfoHTC const *") XrPassthroughCreateInfoHTC createInfo, @NativeType("XrPassthroughHTC *") PointerBuffer passthrough) {
        if (CHECKS) {
            check(passthrough, 1);
        }
        return nxrCreatePassthroughHTC(session, createInfo.address(), memAddress(passthrough));
    }

    // --- [ xrDestroyPassthroughHTC ] ---

    /** {@code XrResult xrDestroyPassthroughHTC(XrPassthroughHTC passthrough)} */
    public static @NativeType("XrResult") int xrDestroyPassthroughHTC(XrPassthroughHTC passthrough) {
        var __functionAddress = passthrough.capabilities().xrDestroyPassthroughHTC;
        return $.DestroyPassthroughHTC(__functionAddress, passthrough.address());
    }

}