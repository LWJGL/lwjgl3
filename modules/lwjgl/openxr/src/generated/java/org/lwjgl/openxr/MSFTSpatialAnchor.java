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

public class MSFTSpatialAnchor {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long anchor);
        int CreateSpatialAnchorSpaceMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long space);
        int DestroySpatialAnchorMSFT(MemorySegment __functionAddress, @FFMPointer long anchor);
    }

    public static final int XR_MSFT_spatial_anchor_SPEC_VERSION = 2;

    public static final String XR_MSFT_SPATIAL_ANCHOR_EXTENSION_NAME = "XR_MSFT_spatial_anchor";

    public static final int
        XR_TYPE_SPATIAL_ANCHOR_CREATE_INFO_MSFT       = 1000039000,
        XR_TYPE_SPATIAL_ANCHOR_SPACE_CREATE_INFO_MSFT = 1000039001;

    public static final int XR_OBJECT_TYPE_SPATIAL_ANCHOR_MSFT = 1000039000;

    public static final int XR_ERROR_CREATE_SPATIAL_ANCHOR_FAILED_MSFT = -1000039001;

    protected MSFTSpatialAnchor() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorMSFT ] ---

    /** {@code XrResult xrCreateSpatialAnchorMSFT(XrSession session, XrSpatialAnchorCreateInfoMSFT const * createInfo, XrSpatialAnchorMSFT * anchor)} */
    public static int nxrCreateSpatialAnchorMSFT(XrSession session, long createInfo, long anchor) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorMSFT;
        if (CHECKS) {
            XrSpatialAnchorCreateInfoMSFT.validate(createInfo);
        }
        return $.CreateSpatialAnchorMSFT(__functionAddress, session.address(), createInfo, anchor);
    }

    /** {@code XrResult xrCreateSpatialAnchorMSFT(XrSession session, XrSpatialAnchorCreateInfoMSFT const * createInfo, XrSpatialAnchorMSFT * anchor)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorMSFT(XrSession session, @NativeType("XrSpatialAnchorCreateInfoMSFT const *") XrSpatialAnchorCreateInfoMSFT createInfo, @NativeType("XrSpatialAnchorMSFT *") PointerBuffer anchor) {
        if (CHECKS) {
            check(anchor, 1);
        }
        return nxrCreateSpatialAnchorMSFT(session, createInfo.address(), memAddress(anchor));
    }

    // --- [ xrCreateSpatialAnchorSpaceMSFT ] ---

    /** {@code XrResult xrCreateSpatialAnchorSpaceMSFT(XrSession session, XrSpatialAnchorSpaceCreateInfoMSFT const * createInfo, XrSpace * space)} */
    public static int nxrCreateSpatialAnchorSpaceMSFT(XrSession session, long createInfo, long space) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorSpaceMSFT;
        if (CHECKS) {
            XrSpatialAnchorSpaceCreateInfoMSFT.validate(createInfo);
        }
        return $.CreateSpatialAnchorSpaceMSFT(__functionAddress, session.address(), createInfo, space);
    }

    /** {@code XrResult xrCreateSpatialAnchorSpaceMSFT(XrSession session, XrSpatialAnchorSpaceCreateInfoMSFT const * createInfo, XrSpace * space)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorSpaceMSFT(XrSession session, @NativeType("XrSpatialAnchorSpaceCreateInfoMSFT const *") XrSpatialAnchorSpaceCreateInfoMSFT createInfo, @NativeType("XrSpace *") PointerBuffer space) {
        if (CHECKS) {
            check(space, 1);
        }
        return nxrCreateSpatialAnchorSpaceMSFT(session, createInfo.address(), memAddress(space));
    }

    // --- [ xrDestroySpatialAnchorMSFT ] ---

    /** {@code XrResult xrDestroySpatialAnchorMSFT(XrSpatialAnchorMSFT anchor)} */
    public static @NativeType("XrResult") int xrDestroySpatialAnchorMSFT(XrSpatialAnchorMSFT anchor) {
        var __functionAddress = anchor.capabilities().xrDestroySpatialAnchorMSFT;
        return $.DestroySpatialAnchorMSFT(__functionAddress, anchor.address());
    }

}