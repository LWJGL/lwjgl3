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

public class FBSpatialEntityQuery {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int QuerySpacesFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int RetrieveSpaceQueryResultsFB(MemorySegment __functionAddress, @FFMPointer long session, long requestId, @FFMPointer long results);
    }

    public static final int XR_FB_spatial_entity_query_SPEC_VERSION = 1;

    public static final String XR_FB_SPATIAL_ENTITY_QUERY_EXTENSION_NAME = "XR_FB_spatial_entity_query";

    public static final int
        XR_TYPE_SPACE_QUERY_INFO_FB                         = 1000156001,
        XR_TYPE_SPACE_QUERY_RESULTS_FB                      = 1000156002,
        XR_TYPE_SPACE_STORAGE_LOCATION_FILTER_INFO_FB       = 1000156003,
        XR_TYPE_SPACE_COMPONENT_FILTER_INFO_FB              = 1000156052,
        XR_TYPE_SPACE_UUID_FILTER_INFO_FB                   = 1000156054,
        XR_TYPE_EVENT_DATA_SPACE_QUERY_RESULTS_AVAILABLE_FB = 1000156103,
        XR_TYPE_EVENT_DATA_SPACE_QUERY_COMPLETE_FB          = 1000156104;

    public static final int XR_SPACE_QUERY_ACTION_LOAD_FB = 0;

    protected FBSpatialEntityQuery() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrQuerySpacesFB ] ---

    /** {@code XrResult xrQuerySpacesFB(XrSession session, XrSpaceQueryInfoBaseHeaderFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrQuerySpacesFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrQuerySpacesFB;
        return $.QuerySpacesFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrQuerySpacesFB(XrSession session, XrSpaceQueryInfoBaseHeaderFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrQuerySpacesFB(XrSession session, @NativeType("XrSpaceQueryInfoBaseHeaderFB const *") XrSpaceQueryInfoBaseHeaderFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrQuerySpacesFB(session, info.address(), memAddress(requestId));
    }

    // --- [ xrRetrieveSpaceQueryResultsFB ] ---

    /** {@code XrResult xrRetrieveSpaceQueryResultsFB(XrSession session, XrAsyncRequestIdFB requestId, XrSpaceQueryResultsFB * results)} */
    public static int nxrRetrieveSpaceQueryResultsFB(XrSession session, long requestId, long results) {
        var __functionAddress = session.capabilities().xrRetrieveSpaceQueryResultsFB;
        return $.RetrieveSpaceQueryResultsFB(__functionAddress, session.address(), requestId, results);
    }

    /** {@code XrResult xrRetrieveSpaceQueryResultsFB(XrSession session, XrAsyncRequestIdFB requestId, XrSpaceQueryResultsFB * results)} */
    public static @NativeType("XrResult") int xrRetrieveSpaceQueryResultsFB(XrSession session, @NativeType("XrAsyncRequestIdFB") long requestId, @NativeType("XrSpaceQueryResultsFB *") XrSpaceQueryResultsFB results) {
        return nxrRetrieveSpaceQueryResultsFB(session, requestId, results.address());
    }

}