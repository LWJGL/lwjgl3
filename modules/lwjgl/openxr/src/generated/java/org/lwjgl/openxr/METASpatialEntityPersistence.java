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

public class METASpatialEntityPersistence {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SaveSpacesMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int EraseSpacesMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_META_spatial_entity_persistence_SPEC_VERSION = 1;

    public static final String XR_META_SPATIAL_ENTITY_PERSISTENCE_EXTENSION_NAME = "XR_META_spatial_entity_persistence";

    public static final int
        XR_ERROR_SPACE_INSUFFICIENT_RESOURCES_META  = -1000259000,
        XR_ERROR_SPACE_STORAGE_AT_CAPACITY_META     = -1000259001,
        XR_ERROR_SPACE_INSUFFICIENT_VIEW_META       = -1000259002,
        XR_ERROR_SPACE_PERMISSION_INSUFFICIENT_META = -1000259003,
        XR_ERROR_SPACE_RATE_LIMITED_META            = -1000259004,
        XR_ERROR_SPACE_TOO_DARK_META                = -1000259005,
        XR_ERROR_SPACE_TOO_BRIGHT_META              = -1000259006;

    public static final int
        XR_TYPE_SYSTEM_SPACE_PERSISTENCE_PROPERTIES_META = 1000259000,
        XR_TYPE_SPACES_SAVE_INFO_META                    = 1000259001,
        XR_TYPE_EVENT_DATA_SPACES_SAVE_RESULT_META       = 1000259002,
        XR_TYPE_SPACES_ERASE_INFO_META                   = 1000259003,
        XR_TYPE_EVENT_DATA_SPACES_ERASE_RESULT_META      = 1000259004;

    protected METASpatialEntityPersistence() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSaveSpacesMETA ] ---

    /** {@code XrResult xrSaveSpacesMETA(XrSession session, XrSpacesSaveInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrSaveSpacesMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrSaveSpacesMETA;
        if (CHECKS) {
            XrSpacesSaveInfoMETA.validate(info);
        }
        return $.SaveSpacesMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrSaveSpacesMETA(XrSession session, XrSpacesSaveInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrSaveSpacesMETA(XrSession session, @NativeType("XrSpacesSaveInfoMETA const *") XrSpacesSaveInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrSaveSpacesMETA(session, info.address(), memAddress(requestId));
    }

    // --- [ xrEraseSpacesMETA ] ---

    /** {@code XrResult xrEraseSpacesMETA(XrSession session, XrSpacesEraseInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrEraseSpacesMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrEraseSpacesMETA;
        return $.EraseSpacesMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrEraseSpacesMETA(XrSession session, XrSpacesEraseInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrEraseSpacesMETA(XrSession session, @NativeType("XrSpacesEraseInfoMETA const *") XrSpacesEraseInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrEraseSpacesMETA(session, info.address(), memAddress(requestId));
    }

}