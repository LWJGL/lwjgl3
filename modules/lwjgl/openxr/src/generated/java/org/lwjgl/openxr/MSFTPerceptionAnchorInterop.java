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

public class MSFTPerceptionAnchorInterop {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorFromPerceptionAnchorMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long perceptionAnchor, @FFMPointer long anchor);
        int TryGetPerceptionAnchorFromSpatialAnchorMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long anchor, @FFMPointer long perceptionAnchor);
    }

    public static final int XR_MSFT_perception_anchor_interop_SPEC_VERSION = 1;

    public static final String XR_MSFT_PERCEPTION_ANCHOR_INTEROP_EXTENSION_NAME = "XR_MSFT_perception_anchor_interop";

    protected MSFTPerceptionAnchorInterop() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorFromPerceptionAnchorMSFT ] ---

    /** {@code XrResult xrCreateSpatialAnchorFromPerceptionAnchorMSFT(XrSession session, IUnknown * perceptionAnchor, XrSpatialAnchorMSFT * anchor)} */
    public static int nxrCreateSpatialAnchorFromPerceptionAnchorMSFT(XrSession session, long perceptionAnchor, long anchor) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorFromPerceptionAnchorMSFT;
        return $.CreateSpatialAnchorFromPerceptionAnchorMSFT(__functionAddress, session.address(), perceptionAnchor, anchor);
    }

    /** {@code XrResult xrCreateSpatialAnchorFromPerceptionAnchorMSFT(XrSession session, IUnknown * perceptionAnchor, XrSpatialAnchorMSFT * anchor)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorFromPerceptionAnchorMSFT(XrSession session, @NativeType("IUnknown *") long perceptionAnchor, @NativeType("XrSpatialAnchorMSFT *") PointerBuffer anchor) {
        if (CHECKS) {
            check(anchor, 1);
        }
        return nxrCreateSpatialAnchorFromPerceptionAnchorMSFT(session, perceptionAnchor, memAddress(anchor));
    }

    // --- [ xrTryGetPerceptionAnchorFromSpatialAnchorMSFT ] ---

    /** {@code XrResult xrTryGetPerceptionAnchorFromSpatialAnchorMSFT(XrSession session, XrSpatialAnchorMSFT anchor, IUnknown ** perceptionAnchor)} */
    public static int nxrTryGetPerceptionAnchorFromSpatialAnchorMSFT(XrSession session, XrSpatialAnchorMSFT anchor, long perceptionAnchor) {
        var __functionAddress = session.capabilities().xrTryGetPerceptionAnchorFromSpatialAnchorMSFT;
        return $.TryGetPerceptionAnchorFromSpatialAnchorMSFT(__functionAddress, session.address(), anchor.address(), perceptionAnchor);
    }

    /** {@code XrResult xrTryGetPerceptionAnchorFromSpatialAnchorMSFT(XrSession session, XrSpatialAnchorMSFT anchor, IUnknown ** perceptionAnchor)} */
    public static @NativeType("XrResult") int xrTryGetPerceptionAnchorFromSpatialAnchorMSFT(XrSession session, XrSpatialAnchorMSFT anchor, @NativeType("IUnknown **") PointerBuffer perceptionAnchor) {
        if (CHECKS) {
            check(perceptionAnchor, 1);
        }
        return nxrTryGetPerceptionAnchorFromSpatialAnchorMSFT(session, anchor, memAddress(perceptionAnchor));
    }

}