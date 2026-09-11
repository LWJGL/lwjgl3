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

public class HTCAnchor {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorHTC(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long anchor);
        int GetSpatialAnchorNameHTC(MemorySegment __functionAddress, @FFMPointer long anchor, @FFMPointer long name);
    }

    public static final int XR_HTC_anchor_SPEC_VERSION = 1;

    public static final String XR_HTC_ANCHOR_EXTENSION_NAME = "XR_HTC_anchor";

    public static final int XR_MAX_SPATIAL_ANCHOR_NAME_SIZE_HTC = 256;

    public static final int
        XR_TYPE_SYSTEM_ANCHOR_PROPERTIES_HTC   = 1000319000,
        XR_TYPE_SPATIAL_ANCHOR_CREATE_INFO_HTC = 1000319001;

    public static final int XR_ERROR_NOT_AN_ANCHOR_HTC = -1000319000;

    protected HTCAnchor() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorHTC ] ---

    /** {@code XrResult xrCreateSpatialAnchorHTC(XrSession session, XrSpatialAnchorCreateInfoHTC const * createInfo, XrSpace * anchor)} */
    public static int nxrCreateSpatialAnchorHTC(XrSession session, long createInfo, long anchor) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorHTC;
        if (CHECKS) {
            XrSpatialAnchorCreateInfoHTC.validate(createInfo);
        }
        return $.CreateSpatialAnchorHTC(__functionAddress, session.address(), createInfo, anchor);
    }

    /** {@code XrResult xrCreateSpatialAnchorHTC(XrSession session, XrSpatialAnchorCreateInfoHTC const * createInfo, XrSpace * anchor)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorHTC(XrSession session, @NativeType("XrSpatialAnchorCreateInfoHTC const *") XrSpatialAnchorCreateInfoHTC createInfo, @NativeType("XrSpace *") PointerBuffer anchor) {
        if (CHECKS) {
            check(anchor, 1);
        }
        return nxrCreateSpatialAnchorHTC(session, createInfo.address(), memAddress(anchor));
    }

    // --- [ xrGetSpatialAnchorNameHTC ] ---

    /** {@code XrResult xrGetSpatialAnchorNameHTC(XrSpace anchor, XrSpatialAnchorNameHTC * name)} */
    public static int nxrGetSpatialAnchorNameHTC(XrSpace anchor, long name) {
        var __functionAddress = anchor.capabilities().xrGetSpatialAnchorNameHTC;
        return $.GetSpatialAnchorNameHTC(__functionAddress, anchor.address(), name);
    }

    /** {@code XrResult xrGetSpatialAnchorNameHTC(XrSpace anchor, XrSpatialAnchorNameHTC * name)} */
    public static @NativeType("XrResult") int xrGetSpatialAnchorNameHTC(XrSpace anchor, @NativeType("XrSpatialAnchorNameHTC *") XrSpatialAnchorNameHTC name) {
        return nxrGetSpatialAnchorNameHTC(anchor, name.address());
    }

}