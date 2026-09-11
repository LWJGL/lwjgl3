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

public class VARJOMarkerTracking {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetMarkerTrackingVARJO(MemorySegment __functionAddress, @FFMPointer long session, @FFMBooleanInt boolean enabled);
        int SetMarkerTrackingTimeoutVARJO(MemorySegment __functionAddress, @FFMPointer long session, long markerId, long timeout);
        int SetMarkerTrackingPredictionVARJO(MemorySegment __functionAddress, @FFMPointer long session, long markerId, @FFMBooleanInt boolean enable);
        int GetMarkerSizeVARJO(MemorySegment __functionAddress, @FFMPointer long session, long markerId, @FFMPointer long size);
        int CreateMarkerSpaceVARJO(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long space);
    }

    public static final int XR_VARJO_marker_tracking_SPEC_VERSION = 1;

    public static final String XR_VARJO_MARKER_TRACKING_EXTENSION_NAME = "XR_VARJO_marker_tracking";

    public static final int
        XR_TYPE_SYSTEM_MARKER_TRACKING_PROPERTIES_VARJO = 1000124000,
        XR_TYPE_EVENT_DATA_MARKER_TRACKING_UPDATE_VARJO = 1000124001,
        XR_TYPE_MARKER_SPACE_CREATE_INFO_VARJO          = 1000124002;

    public static final int
        XR_ERROR_MARKER_NOT_TRACKED_VARJO = -1000124000,
        XR_ERROR_MARKER_ID_INVALID_VARJO  = -1000124001;

    protected VARJOMarkerTracking() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetMarkerTrackingVARJO ] ---

    /** {@code XrResult xrSetMarkerTrackingVARJO(XrSession session, XrBool32 enabled)} */
    public static @NativeType("XrResult") int xrSetMarkerTrackingVARJO(XrSession session, @NativeType("XrBool32") boolean enabled) {
        var __functionAddress = session.capabilities().xrSetMarkerTrackingVARJO;
        return $.SetMarkerTrackingVARJO(__functionAddress, session.address(), enabled);
    }

    // --- [ xrSetMarkerTrackingTimeoutVARJO ] ---

    /** {@code XrResult xrSetMarkerTrackingTimeoutVARJO(XrSession session, uint64_t markerId, XrDuration timeout)} */
    public static @NativeType("XrResult") int xrSetMarkerTrackingTimeoutVARJO(XrSession session, @NativeType("uint64_t") long markerId, @NativeType("XrDuration") long timeout) {
        var __functionAddress = session.capabilities().xrSetMarkerTrackingTimeoutVARJO;
        return $.SetMarkerTrackingTimeoutVARJO(__functionAddress, session.address(), markerId, timeout);
    }

    // --- [ xrSetMarkerTrackingPredictionVARJO ] ---

    /** {@code XrResult xrSetMarkerTrackingPredictionVARJO(XrSession session, uint64_t markerId, XrBool32 enable)} */
    public static @NativeType("XrResult") int xrSetMarkerTrackingPredictionVARJO(XrSession session, @NativeType("uint64_t") long markerId, @NativeType("XrBool32") boolean enable) {
        var __functionAddress = session.capabilities().xrSetMarkerTrackingPredictionVARJO;
        return $.SetMarkerTrackingPredictionVARJO(__functionAddress, session.address(), markerId, enable);
    }

    // --- [ xrGetMarkerSizeVARJO ] ---

    /** {@code XrResult xrGetMarkerSizeVARJO(XrSession session, uint64_t markerId, XrExtent2Df * size)} */
    public static int nxrGetMarkerSizeVARJO(XrSession session, long markerId, long size) {
        var __functionAddress = session.capabilities().xrGetMarkerSizeVARJO;
        return $.GetMarkerSizeVARJO(__functionAddress, session.address(), markerId, size);
    }

    /** {@code XrResult xrGetMarkerSizeVARJO(XrSession session, uint64_t markerId, XrExtent2Df * size)} */
    public static @NativeType("XrResult") int xrGetMarkerSizeVARJO(XrSession session, @NativeType("uint64_t") long markerId, @NativeType("XrExtent2Df *") XrExtent2Df size) {
        return nxrGetMarkerSizeVARJO(session, markerId, size.address());
    }

    // --- [ xrCreateMarkerSpaceVARJO ] ---

    /** {@code XrResult xrCreateMarkerSpaceVARJO(XrSession session, XrMarkerSpaceCreateInfoVARJO const * createInfo, XrSpace * space)} */
    public static int nxrCreateMarkerSpaceVARJO(XrSession session, long createInfo, long space) {
        var __functionAddress = session.capabilities().xrCreateMarkerSpaceVARJO;
        return $.CreateMarkerSpaceVARJO(__functionAddress, session.address(), createInfo, space);
    }

    /** {@code XrResult xrCreateMarkerSpaceVARJO(XrSession session, XrMarkerSpaceCreateInfoVARJO const * createInfo, XrSpace * space)} */
    public static @NativeType("XrResult") int xrCreateMarkerSpaceVARJO(XrSession session, @NativeType("XrMarkerSpaceCreateInfoVARJO const *") XrMarkerSpaceCreateInfoVARJO createInfo, @NativeType("XrSpace *") PointerBuffer space) {
        if (CHECKS) {
            check(space, 1);
        }
        return nxrCreateMarkerSpaceVARJO(session, createInfo.address(), memAddress(space));
    }

}