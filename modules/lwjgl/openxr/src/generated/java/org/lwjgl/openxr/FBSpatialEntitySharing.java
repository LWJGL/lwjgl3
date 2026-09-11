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

public class FBSpatialEntitySharing {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ShareSpacesFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_FB_spatial_entity_sharing_SPEC_VERSION = 1;

    public static final String XR_FB_SPATIAL_ENTITY_SHARING_EXTENSION_NAME = "XR_FB_spatial_entity_sharing";

    public static final int
        XR_TYPE_SPACE_SHARE_INFO_FB                = 1000169001,
        XR_TYPE_EVENT_DATA_SPACE_SHARE_COMPLETE_FB = 1000169002;

    public static final int
        XR_ERROR_SPACE_MAPPING_INSUFFICIENT_FB   = -1000169000,
        XR_ERROR_SPACE_LOCALIZATION_FAILED_FB    = -1000169001,
        XR_ERROR_SPACE_NETWORK_TIMEOUT_FB        = -1000169002,
        XR_ERROR_SPACE_NETWORK_REQUEST_FAILED_FB = -1000169003,
        XR_ERROR_SPACE_CLOUD_STORAGE_DISABLED_FB = -1000169004;

    protected FBSpatialEntitySharing() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrShareSpacesFB ] ---

    /** {@code XrResult xrShareSpacesFB(XrSession session, XrSpaceShareInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrShareSpacesFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrShareSpacesFB;
        if (CHECKS) {
            XrSpaceShareInfoFB.validate(info);
        }
        return $.ShareSpacesFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrShareSpacesFB(XrSession session, XrSpaceShareInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrShareSpacesFB(XrSession session, @NativeType("XrSpaceShareInfoFB const *") XrSpaceShareInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrShareSpacesFB(session, info.address(), memAddress(requestId));
    }

}