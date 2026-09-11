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

public class METAColocationDiscovery {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int StartColocationDiscoveryMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long discoveryRequestId);
        int StopColocationDiscoveryMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int StartColocationAdvertisementMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long advertisementRequestId);
        int StopColocationAdvertisementMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_META_colocation_discovery_SPEC_VERSION = 1;

    public static final String XR_META_COLOCATION_DISCOVERY_EXTENSION_NAME = "XR_META_colocation_discovery";

    public static final int XR_MAX_COLOCATION_DISCOVERY_BUFFER_SIZE_META = 1024;

    public static final int
        XR_COLOCATION_DISCOVERY_ALREADY_ADVERTISING_META       = 1000571003,
        XR_COLOCATION_DISCOVERY_ALREADY_DISCOVERING_META       = 1000571004,
        XR_ERROR_COLOCATION_DISCOVERY_NETWORK_FAILED_META      = -1000571001,
        XR_ERROR_COLOCATION_DISCOVERY_NO_DISCOVERY_METHOD_META = -1000571002;

    public static final int
        XR_TYPE_COLOCATION_DISCOVERY_START_INFO_META                    = 1000571010,
        XR_TYPE_COLOCATION_DISCOVERY_STOP_INFO_META                     = 1000571011,
        XR_TYPE_COLOCATION_ADVERTISEMENT_START_INFO_META                = 1000571012,
        XR_TYPE_COLOCATION_ADVERTISEMENT_STOP_INFO_META                 = 1000571013,
        XR_TYPE_EVENT_DATA_START_COLOCATION_ADVERTISEMENT_COMPLETE_META = 1000571020,
        XR_TYPE_EVENT_DATA_STOP_COLOCATION_ADVERTISEMENT_COMPLETE_META  = 1000571021,
        XR_TYPE_EVENT_DATA_COLOCATION_ADVERTISEMENT_COMPLETE_META       = 1000571022,
        XR_TYPE_EVENT_DATA_START_COLOCATION_DISCOVERY_COMPLETE_META     = 1000571023,
        XR_TYPE_EVENT_DATA_COLOCATION_DISCOVERY_RESULT_META             = 1000571024,
        XR_TYPE_EVENT_DATA_COLOCATION_DISCOVERY_COMPLETE_META           = 1000571025,
        XR_TYPE_EVENT_DATA_STOP_COLOCATION_DISCOVERY_COMPLETE_META      = 1000571026,
        XR_TYPE_SYSTEM_COLOCATION_DISCOVERY_PROPERTIES_META             = 1000571030;

    protected METAColocationDiscovery() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrStartColocationDiscoveryMETA ] ---

    /** {@code XrResult xrStartColocationDiscoveryMETA(XrSession session, XrColocationDiscoveryStartInfoMETA const * info, XrAsyncRequestIdFB * discoveryRequestId)} */
    public static int nxrStartColocationDiscoveryMETA(XrSession session, long info, long discoveryRequestId) {
        var __functionAddress = session.capabilities().xrStartColocationDiscoveryMETA;
        return $.StartColocationDiscoveryMETA(__functionAddress, session.address(), info, discoveryRequestId);
    }

    /** {@code XrResult xrStartColocationDiscoveryMETA(XrSession session, XrColocationDiscoveryStartInfoMETA const * info, XrAsyncRequestIdFB * discoveryRequestId)} */
    public static @NativeType("XrResult") int xrStartColocationDiscoveryMETA(XrSession session, @NativeType("XrColocationDiscoveryStartInfoMETA const *") XrColocationDiscoveryStartInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer discoveryRequestId) {
        if (CHECKS) {
            check(discoveryRequestId, 1);
        }
        return nxrStartColocationDiscoveryMETA(session, info.address(), memAddress(discoveryRequestId));
    }

    // --- [ xrStopColocationDiscoveryMETA ] ---

    /** {@code XrResult xrStopColocationDiscoveryMETA(XrSession session, XrColocationDiscoveryStopInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrStopColocationDiscoveryMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrStopColocationDiscoveryMETA;
        return $.StopColocationDiscoveryMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrStopColocationDiscoveryMETA(XrSession session, XrColocationDiscoveryStopInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrStopColocationDiscoveryMETA(XrSession session, @NativeType("XrColocationDiscoveryStopInfoMETA const *") XrColocationDiscoveryStopInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrStopColocationDiscoveryMETA(session, info.address(), memAddress(requestId));
    }

    // --- [ xrStartColocationAdvertisementMETA ] ---

    /** {@code XrResult xrStartColocationAdvertisementMETA(XrSession session, XrColocationAdvertisementStartInfoMETA const * info, XrAsyncRequestIdFB * advertisementRequestId)} */
    public static int nxrStartColocationAdvertisementMETA(XrSession session, long info, long advertisementRequestId) {
        var __functionAddress = session.capabilities().xrStartColocationAdvertisementMETA;
        if (CHECKS) {
            XrColocationAdvertisementStartInfoMETA.validate(info);
        }
        return $.StartColocationAdvertisementMETA(__functionAddress, session.address(), info, advertisementRequestId);
    }

    /** {@code XrResult xrStartColocationAdvertisementMETA(XrSession session, XrColocationAdvertisementStartInfoMETA const * info, XrAsyncRequestIdFB * advertisementRequestId)} */
    public static @NativeType("XrResult") int xrStartColocationAdvertisementMETA(XrSession session, @NativeType("XrColocationAdvertisementStartInfoMETA const *") XrColocationAdvertisementStartInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer advertisementRequestId) {
        if (CHECKS) {
            check(advertisementRequestId, 1);
        }
        return nxrStartColocationAdvertisementMETA(session, info.address(), memAddress(advertisementRequestId));
    }

    // --- [ xrStopColocationAdvertisementMETA ] ---

    /** {@code XrResult xrStopColocationAdvertisementMETA(XrSession session, XrColocationAdvertisementStopInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrStopColocationAdvertisementMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrStopColocationAdvertisementMETA;
        return $.StopColocationAdvertisementMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrStopColocationAdvertisementMETA(XrSession session, XrColocationAdvertisementStopInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrStopColocationAdvertisementMETA(XrSession session, @NativeType("XrColocationAdvertisementStopInfoMETA const *") XrColocationAdvertisementStopInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrStopColocationAdvertisementMETA(session, info.address(), memAddress(requestId));
    }

}