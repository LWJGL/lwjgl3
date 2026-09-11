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

public class METASpatialEntitySharing {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ShareSpacesMETA(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
    }

    public static final int XR_META_spatial_entity_sharing_SPEC_VERSION = 1;

    public static final String XR_META_SPATIAL_ENTITY_SHARING_EXTENSION_NAME = "XR_META_spatial_entity_sharing";

    public static final int XR_MAX_SPACES_PER_SHARE_REQUEST_META = 32;

    public static final int
        XR_TYPE_SYSTEM_SPATIAL_ENTITY_SHARING_PROPERTIES_META = 1000290000,
        XR_TYPE_SHARE_SPACES_INFO_META                        = 1000290001,
        XR_TYPE_EVENT_DATA_SHARE_SPACES_COMPLETE_META         = 1000290002;

    protected METASpatialEntitySharing() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrShareSpacesMETA ] ---

    /** {@code XrResult xrShareSpacesMETA(XrSession session, XrShareSpacesInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrShareSpacesMETA(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrShareSpacesMETA;
        if (CHECKS) {
            XrShareSpacesInfoMETA.validate(info);
        }
        return $.ShareSpacesMETA(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrShareSpacesMETA(XrSession session, XrShareSpacesInfoMETA const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrShareSpacesMETA(XrSession session, @NativeType("XrShareSpacesInfoMETA const *") XrShareSpacesInfoMETA info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrShareSpacesMETA(session, info.address(), memAddress(requestId));
    }

}