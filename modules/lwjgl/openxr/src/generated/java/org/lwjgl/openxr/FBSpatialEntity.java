/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class FBSpatialEntity {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorFB(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long info, @FFMPointer long requestId);
        int GetSpaceUuidFB(MemorySegment __functionAddress, @FFMPointer long space, @FFMPointer long uuid);
        int EnumerateSpaceSupportedComponentsFB(MemorySegment __functionAddress, @FFMPointer long space, @FFMUnsigned int componentTypeCapacityInput, @FFMPointer long componentTypeCountOutput, @FFMNullable @FFMPointer long componentTypes);
        int SetSpaceComponentStatusFB(MemorySegment __functionAddress, @FFMPointer long space, @FFMPointer long info, @FFMPointer long requestId);
        int GetSpaceComponentStatusFB(MemorySegment __functionAddress, @FFMPointer long space, @FFMUnsigned int componentType, @FFMPointer long status);
    }

    public static final int XR_FB_spatial_entity_SPEC_VERSION = 3;

    public static final String XR_FB_SPATIAL_ENTITY_EXTENSION_NAME = "XR_FB_spatial_entity";

    public static final int
        XR_TYPE_SPACE_COMPONENT_STATUS_FB                    = 1000113001,
        XR_TYPE_SPATIAL_ANCHOR_CREATE_INFO_FB                = 1000113003,
        XR_TYPE_SYSTEM_SPATIAL_ENTITY_PROPERTIES_FB          = 1000113004,
        XR_TYPE_EVENT_DATA_SPATIAL_ANCHOR_CREATE_COMPLETE_FB = 1000113005,
        XR_TYPE_EVENT_DATA_SPACE_SET_STATUS_COMPLETE_FB      = 1000113006,
        XR_TYPE_SPACE_COMPONENT_STATUS_SET_INFO_FB           = 1000113007;

    public static final int
        XR_ERROR_SPACE_COMPONENT_NOT_SUPPORTED_FB      = -1000113000,
        XR_ERROR_SPACE_COMPONENT_NOT_ENABLED_FB        = -1000113001,
        XR_ERROR_SPACE_COMPONENT_STATUS_PENDING_FB     = -1000113002,
        XR_ERROR_SPACE_COMPONENT_STATUS_ALREADY_SET_FB = -1000113003;

    public static final int
        XR_SPACE_COMPONENT_TYPE_LOCATABLE_FB       = 0,
        XR_SPACE_COMPONENT_TYPE_STORABLE_FB        = 1,
        XR_SPACE_COMPONENT_TYPE_SHARABLE_FB        = 2,
        XR_SPACE_COMPONENT_TYPE_BOUNDED_2D_FB      = 3,
        XR_SPACE_COMPONENT_TYPE_BOUNDED_3D_FB      = 4,
        XR_SPACE_COMPONENT_TYPE_SEMANTIC_LABELS_FB = 5,
        XR_SPACE_COMPONENT_TYPE_ROOM_LAYOUT_FB     = 6,
        XR_SPACE_COMPONENT_TYPE_SPACE_CONTAINER_FB = 7;

    protected FBSpatialEntity() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorFB ] ---

    /** {@code XrResult xrCreateSpatialAnchorFB(XrSession session, XrSpatialAnchorCreateInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrCreateSpatialAnchorFB(XrSession session, long info, long requestId) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorFB;
        if (CHECKS) {
            XrSpatialAnchorCreateInfoFB.validate(info);
        }
        return $.CreateSpatialAnchorFB(__functionAddress, session.address(), info, requestId);
    }

    /** {@code XrResult xrCreateSpatialAnchorFB(XrSession session, XrSpatialAnchorCreateInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorFB(XrSession session, @NativeType("XrSpatialAnchorCreateInfoFB const *") XrSpatialAnchorCreateInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrCreateSpatialAnchorFB(session, info.address(), memAddress(requestId));
    }

    // --- [ xrGetSpaceUuidFB ] ---

    /** {@code XrResult xrGetSpaceUuidFB(XrSpace space, XrUuidEXT * uuid)} */
    public static int nxrGetSpaceUuidFB(XrSpace space, long uuid) {
        var __functionAddress = space.capabilities().xrGetSpaceUuidFB;
        return $.GetSpaceUuidFB(__functionAddress, space.address(), uuid);
    }

    /** {@code XrResult xrGetSpaceUuidFB(XrSpace space, XrUuidEXT * uuid)} */
    public static @NativeType("XrResult") int xrGetSpaceUuidFB(XrSpace space, @NativeType("XrUuidEXT *") XrUuidEXT uuid) {
        return nxrGetSpaceUuidFB(space, uuid.address());
    }

    // --- [ xrEnumerateSpaceSupportedComponentsFB ] ---

    /** {@code XrResult xrEnumerateSpaceSupportedComponentsFB(XrSpace space, uint32_t componentTypeCapacityInput, uint32_t * componentTypeCountOutput, XrSpaceComponentTypeFB * componentTypes)} */
    public static int nxrEnumerateSpaceSupportedComponentsFB(XrSpace space, int componentTypeCapacityInput, long componentTypeCountOutput, long componentTypes) {
        var __functionAddress = space.capabilities().xrEnumerateSpaceSupportedComponentsFB;
        return $.EnumerateSpaceSupportedComponentsFB(__functionAddress, space.address(), componentTypeCapacityInput, componentTypeCountOutput, componentTypes);
    }

    /** {@code XrResult xrEnumerateSpaceSupportedComponentsFB(XrSpace space, uint32_t componentTypeCapacityInput, uint32_t * componentTypeCountOutput, XrSpaceComponentTypeFB * componentTypes)} */
    public static @NativeType("XrResult") int xrEnumerateSpaceSupportedComponentsFB(XrSpace space, @NativeType("uint32_t *") IntBuffer componentTypeCountOutput, @Nullable @NativeType("XrSpaceComponentTypeFB *") IntBuffer componentTypes) {
        if (CHECKS) {
            check(componentTypeCountOutput, 1);
        }
        return nxrEnumerateSpaceSupportedComponentsFB(space, remainingSafe(componentTypes), memAddress(componentTypeCountOutput), memAddressSafe(componentTypes));
    }

    // --- [ xrSetSpaceComponentStatusFB ] ---

    /** {@code XrResult xrSetSpaceComponentStatusFB(XrSpace space, XrSpaceComponentStatusSetInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static int nxrSetSpaceComponentStatusFB(XrSpace space, long info, long requestId) {
        var __functionAddress = space.capabilities().xrSetSpaceComponentStatusFB;
        return $.SetSpaceComponentStatusFB(__functionAddress, space.address(), info, requestId);
    }

    /** {@code XrResult xrSetSpaceComponentStatusFB(XrSpace space, XrSpaceComponentStatusSetInfoFB const * info, XrAsyncRequestIdFB * requestId)} */
    public static @NativeType("XrResult") int xrSetSpaceComponentStatusFB(XrSpace space, @NativeType("XrSpaceComponentStatusSetInfoFB const *") XrSpaceComponentStatusSetInfoFB info, @NativeType("XrAsyncRequestIdFB *") LongBuffer requestId) {
        if (CHECKS) {
            check(requestId, 1);
        }
        return nxrSetSpaceComponentStatusFB(space, info.address(), memAddress(requestId));
    }

    // --- [ xrGetSpaceComponentStatusFB ] ---

    /** {@code XrResult xrGetSpaceComponentStatusFB(XrSpace space, XrSpaceComponentTypeFB componentType, XrSpaceComponentStatusFB * status)} */
    public static int nxrGetSpaceComponentStatusFB(XrSpace space, int componentType, long status) {
        var __functionAddress = space.capabilities().xrGetSpaceComponentStatusFB;
        return $.GetSpaceComponentStatusFB(__functionAddress, space.address(), componentType, status);
    }

    /** {@code XrResult xrGetSpaceComponentStatusFB(XrSpace space, XrSpaceComponentTypeFB componentType, XrSpaceComponentStatusFB * status)} */
    public static @NativeType("XrResult") int xrGetSpaceComponentStatusFB(XrSpace space, @NativeType("XrSpaceComponentTypeFB") int componentType, @NativeType("XrSpaceComponentStatusFB *") XrSpaceComponentStatusFB status) {
        return nxrGetSpaceComponentStatusFB(space, componentType, status.address());
    }

}