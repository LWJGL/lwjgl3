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

public class MLSpatialAnchors {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorsAsyncML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateSpatialAnchorsCompleteML(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int GetSpatialAnchorStateML(MemorySegment __functionAddress, @FFMPointer long anchor, @FFMPointer long state);
    }

    public static final int XR_ML_spatial_anchors_SPEC_VERSION = 1;

    public static final String XR_ML_SPATIAL_ANCHORS_EXTENSION_NAME = "XR_ML_spatial_anchors";

    public static final int
        XR_TYPE_SPATIAL_ANCHORS_CREATE_INFO_FROM_POSE_ML = 1000140000,
        XR_TYPE_CREATE_SPATIAL_ANCHORS_COMPLETION_ML     = 1000140001,
        XR_TYPE_SPATIAL_ANCHOR_STATE_ML                  = 1000140002;

    public static final int
        XR_ERROR_SPATIAL_ANCHORS_PERMISSION_DENIED_ML   = -1000140000,
        XR_ERROR_SPATIAL_ANCHORS_NOT_LOCALIZED_ML       = -1000140001,
        XR_ERROR_SPATIAL_ANCHORS_OUT_OF_MAP_BOUNDS_ML   = -1000140002,
        XR_ERROR_SPATIAL_ANCHORS_SPACE_NOT_LOCATABLE_ML = -1000140003;

    public static final int
        XR_SPATIAL_ANCHOR_CONFIDENCE_LOW_ML    = 0,
        XR_SPATIAL_ANCHOR_CONFIDENCE_MEDIUM_ML = 1,
        XR_SPATIAL_ANCHOR_CONFIDENCE_HIGH_ML   = 2;

    protected MLSpatialAnchors() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorsAsyncML ] ---

    /** {@code XrResult xrCreateSpatialAnchorsAsyncML(XrSession session, XrSpatialAnchorsCreateInfoBaseHeaderML const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateSpatialAnchorsAsyncML(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorsAsyncML;
        return $.CreateSpatialAnchorsAsyncML(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateSpatialAnchorsAsyncML(XrSession session, XrSpatialAnchorsCreateInfoBaseHeaderML const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorsAsyncML(XrSession session, @NativeType("XrSpatialAnchorsCreateInfoBaseHeaderML const *") XrSpatialAnchorsCreateInfoBaseHeaderML createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialAnchorsAsyncML(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialAnchorsCompleteML ] ---

    /** {@code XrResult xrCreateSpatialAnchorsCompleteML(XrSession session, XrFutureEXT future, XrCreateSpatialAnchorsCompletionML * completion)} */
    public static int nxrCreateSpatialAnchorsCompleteML(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorsCompleteML;
        return $.CreateSpatialAnchorsCompleteML(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateSpatialAnchorsCompleteML(XrSession session, XrFutureEXT future, XrCreateSpatialAnchorsCompletionML * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorsCompleteML(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateSpatialAnchorsCompletionML *") XrCreateSpatialAnchorsCompletionML completion) {
        return nxrCreateSpatialAnchorsCompleteML(session, future, completion.address());
    }

    // --- [ xrGetSpatialAnchorStateML ] ---

    /** {@code XrResult xrGetSpatialAnchorStateML(XrSpace anchor, XrSpatialAnchorStateML * state)} */
    public static int nxrGetSpatialAnchorStateML(XrSpace anchor, long state) {
        var __functionAddress = anchor.capabilities().xrGetSpatialAnchorStateML;
        return $.GetSpatialAnchorStateML(__functionAddress, anchor.address(), state);
    }

    /** {@code XrResult xrGetSpatialAnchorStateML(XrSpace anchor, XrSpatialAnchorStateML * state)} */
    public static @NativeType("XrResult") int xrGetSpatialAnchorStateML(XrSpace anchor, @NativeType("XrSpatialAnchorStateML *") XrSpatialAnchorStateML state) {
        return nxrGetSpatialAnchorStateML(anchor, state.address());
    }

}