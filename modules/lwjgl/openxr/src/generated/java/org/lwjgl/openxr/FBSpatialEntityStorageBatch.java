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

public class FBSpatialEntityStorageBatch {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SaveSpaceListFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_FB_spatial_entity_storage_batch_SPEC_VERSION = 1;

    public static final String XR_FB_SPATIAL_ENTITY_STORAGE_BATCH_EXTENSION_NAME = "XR_FB_spatial_entity_storage_batch";

    public static final int
        XR_TYPE_SPACE_LIST_SAVE_INFO_FB                = 1000238000,
        XR_TYPE_EVENT_DATA_SPACE_LIST_SAVE_COMPLETE_FB = 1000238001;

    protected FBSpatialEntityStorageBatch() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSaveSpaceListFB ] ---

    /** {@code XrResult xrSaveSpaceListFB(XrSession session, XrSpaceListSaveInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrSaveSpaceListFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrSaveSpaceListFB;
        if (CHECKS) {
            XrSpaceListSaveInfoFB.validate(info);
        }
        return $.SaveSpaceListFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrSaveSpaceListFB(XrSession session, XrSpaceListSaveInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrSaveSpaceListFB(XrSession session, @NativeType("XrSpaceListSaveInfoFB const *") XrSpaceListSaveInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrSaveSpaceListFB(session, info.address(), memAddress(requestId));
    }

}