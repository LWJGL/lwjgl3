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

public class METASpatialEntityDiscovery {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int DiscoverSpacesMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int RetrieveSpaceDiscoveryResultsMETA(MemorySegment __functionAddress, @FFMPointer long session, long requestId, @FFMPointer long results);
    }

    public static final int XR_META_spatial_entity_discovery_SPEC_VERSION = 1;

    public static final String XR_META_SPATIAL_ENTITY_DISCOVERY_EXTENSION_NAME = "XR_META_spatial_entity_discovery";

    public static final int
        XR_TYPE_SYSTEM_SPACE_DISCOVERY_PROPERTIES_META            = 1000247000,
        XR_TYPE_SPACE_DISCOVERY_INFO_META                         = 1000247001,
        XR_TYPE_SPACE_FILTER_UUID_META                            = 1000247003,
        XR_TYPE_SPACE_FILTER_COMPONENT_META                       = 1000247004,
        XR_TYPE_SPACE_DISCOVERY_RESULT_META                       = 1000247005,
        XR_TYPE_SPACE_DISCOVERY_RESULTS_META                      = 1000247006,
        XR_TYPE_EVENT_DATA_SPACE_DISCOVERY_RESULTS_AVAILABLE_META = 1000247007,
        XR_TYPE_EVENT_DATA_SPACE_DISCOVERY_COMPLETE_META          = 1000247008;

    protected METASpatialEntityDiscovery() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrDiscoverSpacesMETA ] ---

    /** {@code XrResult xrDiscoverSpacesMETA(XrSession session, XrSpaceDiscoveryInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrDiscoverSpacesMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrDiscoverSpacesMETA;
        return $.DiscoverSpacesMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrDiscoverSpacesMETA(XrSession session, XrSpaceDiscoveryInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrDiscoverSpacesMETA(XrSession session, @NativeType("XrSpaceDiscoveryInfoMETA const *") XrSpaceDiscoveryInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrDiscoverSpacesMETA(session, info.address(), memAddress(requestId));
    }

    // --- [ xrRetrieveSpaceDiscoveryResultsMETA ] ---

    /** {@code XrResult xrRetrieveSpaceDiscoveryResultsMETA(XrSession session, XrAsyncRequestIdFB requestId, XrSpaceDiscoveryResultsMETA * results)} */
    public static int nxrRetrieveSpaceDiscoveryResultsMETA(XrSession session, long requestId, long results) {
        var __functionAddress = session.capabilities().xrRetrieveSpaceDiscoveryResultsMETA;
        return $.RetrieveSpaceDiscoveryResultsMETA(__functionAddress, session.address(), requestId, results);
    }

    /** {@code XrResult xrRetrieveSpaceDiscoveryResultsMETA(XrSession session, XrAsyncRequestIdFB requestId, XrSpaceDiscoveryResultsMETA * results)} */
    public static @NativeType("XrResult") int xrRetrieveSpaceDiscoveryResultsMETA(XrSession session, @NativeType("XrAsyncRequestIdFB") long requestId, @NativeType("XrSpaceDiscoveryResultsMETA *") XrSpaceDiscoveryResultsMETA results) {
        return nxrRetrieveSpaceDiscoveryResultsMETA(session, requestId, results.address());
    }

}