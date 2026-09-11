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

public class FBSpatialEntityStorage {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SaveSpaceFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int EraseSpaceFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_FB_spatial_entity_storage_SPEC_VERSION = 1;

    public static final String XR_FB_SPATIAL_ENTITY_STORAGE_EXTENSION_NAME = "XR_FB_spatial_entity_storage";

    public static final int
        XR_TYPE_SPACE_SAVE_INFO_FB                 = 1000158000,
        XR_TYPE_SPACE_ERASE_INFO_FB                = 1000158001,
        XR_TYPE_EVENT_DATA_SPACE_SAVE_COMPLETE_FB  = 1000158106,
        XR_TYPE_EVENT_DATA_SPACE_ERASE_COMPLETE_FB = 1000158107;

    public static final int
        XR_SPACE_STORAGE_LOCATION_INVALID_FB = 0,
        XR_SPACE_STORAGE_LOCATION_LOCAL_FB   = 1,
        XR_SPACE_STORAGE_LOCATION_CLOUD_FB   = 2;

    public static final int
        XR_SPACE_PERSISTENCE_MODE_INVALID_FB    = 0,
        XR_SPACE_PERSISTENCE_MODE_INDEFINITE_FB = 1;

    protected FBSpatialEntityStorage() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSaveSpaceFB ] ---

    /** {@code XrResult xrSaveSpaceFB(XrSession session, XrSpaceSaveInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrSaveSpaceFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrSaveSpaceFB;
        if (CHECKS) {
            XrSpaceSaveInfoFB.validate(info);
        }
        return $.SaveSpaceFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrSaveSpaceFB(XrSession session, XrSpaceSaveInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrSaveSpaceFB(XrSession session, @NativeType("XrSpaceSaveInfoFB const *") XrSpaceSaveInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrSaveSpaceFB(session, info.address(), memAddress(requestId));
    }

    // --- [ xrEraseSpaceFB ] ---

    /** {@code XrResult xrEraseSpaceFB(XrSession session, XrSpaceEraseInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrEraseSpaceFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrEraseSpaceFB;
        if (CHECKS) {
            XrSpaceEraseInfoFB.validate(info);
        }
        return $.EraseSpaceFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrEraseSpaceFB(XrSession session, XrSpaceEraseInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrEraseSpaceFB(XrSession session, @NativeType("XrSpaceEraseInfoFB const *") XrSpaceEraseInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrEraseSpaceFB(session, info.address(), memAddress(requestId));
    }

}