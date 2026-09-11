/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDSpatialAnchorSpace {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorSpaceANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long spatialContext, @FFMPointer long createInfo, @FFMPointer long anchorEntityId, @FFMPointer long anchorSpace);
        int CreateSpatialAnchorSpaceFromIdANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long spatialContext, @FFMPointer long createInfo, @FFMPointer long anchorSpace);
    }

    public static final int XR_ANDROID_spatial_anchor_space_SPEC_VERSION = 1;

    public static final String XR_ANDROID_SPATIAL_ANCHOR_SPACE_EXTENSION_NAME = "XR_ANDROID_spatial_anchor_space";

    public static final int XR_ERROR_SPATIAL_ANCHOR_ENTITY_ID_INVALID_ANDROID = -1000795001;

    public static final int XR_TYPE_SPATIAL_ANCHOR_SPACE_FROM_ID_CREATE_INFO_ANDROID = 1000795000;

    protected ANDROIDSpatialAnchorSpace() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorSpaceANDROID ] ---

    /** {@code XrResult xrCreateSpatialAnchorSpaceANDROID(XrSession session, XrSpatialContextEXT spatialContext, XrSpatialAnchorCreateInfoEXT const * createInfo, XrSpatialEntityIdEXT * anchorEntityId, XrSpace * anchorSpace)} */
    public static int nxrCreateSpatialAnchorSpaceANDROID(XrSession session, XrSpatialContextEXT spatialContext, long createInfo, long anchorEntityId, long anchorSpace) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorSpaceANDROID;
        if (CHECKS) {
            XrSpatialAnchorCreateInfoEXT.validate(createInfo);
        }
        return $.CreateSpatialAnchorSpaceANDROID(__functionAddress, session.address(), spatialContext.address(), createInfo, anchorEntityId, anchorSpace);
    }

    /** {@code XrResult xrCreateSpatialAnchorSpaceANDROID(XrSession session, XrSpatialContextEXT spatialContext, XrSpatialAnchorCreateInfoEXT const * createInfo, XrSpatialEntityIdEXT * anchorEntityId, XrSpace * anchorSpace)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorSpaceANDROID(XrSession session, XrSpatialContextEXT spatialContext, @NativeType("XrSpatialAnchorCreateInfoEXT const *") XrSpatialAnchorCreateInfoEXT createInfo, @NativeType("XrSpatialEntityIdEXT *") LongBuffer anchorEntityId, @NativeType("XrSpace *") PointerBuffer anchorSpace) {
        if (CHECKS) {
            check(anchorEntityId, 1);
            check(anchorSpace, 1);
        }
        return nxrCreateSpatialAnchorSpaceANDROID(session, spatialContext, createInfo.address(), memAddress(anchorEntityId), memAddress(anchorSpace));
    }

    // --- [ xrCreateSpatialAnchorSpaceFromIdANDROID ] ---

    /** {@code XrResult xrCreateSpatialAnchorSpaceFromIdANDROID(XrSession session, XrSpatialContextEXT spatialContext, XrSpatialAnchorSpaceFromIdCreateInfoANDROID const * createInfo, XrSpace * anchorSpace)} */
    public static int nxrCreateSpatialAnchorSpaceFromIdANDROID(XrSession session, XrSpatialContextEXT spatialContext, long createInfo, long anchorSpace) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorSpaceFromIdANDROID;
        return $.CreateSpatialAnchorSpaceFromIdANDROID(__functionAddress, session.address(), spatialContext.address(), createInfo, anchorSpace);
    }

    /** {@code XrResult xrCreateSpatialAnchorSpaceFromIdANDROID(XrSession session, XrSpatialContextEXT spatialContext, XrSpatialAnchorSpaceFromIdCreateInfoANDROID const * createInfo, XrSpace * anchorSpace)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorSpaceFromIdANDROID(XrSession session, XrSpatialContextEXT spatialContext, @NativeType("XrSpatialAnchorSpaceFromIdCreateInfoANDROID const *") XrSpatialAnchorSpaceFromIdCreateInfoANDROID createInfo, @NativeType("XrSpace *") PointerBuffer anchorSpace) {
        if (CHECKS) {
            check(anchorSpace, 1);
        }
        return nxrCreateSpatialAnchorSpaceFromIdANDROID(session, spatialContext, createInfo.address(), memAddress(anchorSpace));
    }

}