/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDTrackables {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSupportedTrackableTypesANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int trackableTypeCapacityInput, @FFMPointer long trackableTypeCountOutput, @FFMNullable @FFMPointer long trackableTypes);
        int EnumerateSupportedAnchorTrackableTypesANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int trackableTypeCapacityInput, @FFMPointer long trackableTypeCountOutput, @FFMNullable @FFMPointer long trackableTypes);
        int CreateTrackableTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long trackableTracker);
        int DestroyTrackableTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long trackableTracker);
        int GetAllTrackablesANDROID(MemorySegment __functionAddress, @FFMPointer long trackableTracker, @FFMUnsigned int trackableCapacityInput, @FFMPointer long trackableCountOutput, @FFMNullable @FFMPointer long trackables);
        int GetTrackablePlaneANDROID(MemorySegment __functionAddress, @FFMPointer long trackableTracker, @FFMPointer long getInfo, @FFMPointer long planeOutput);
        int CreateAnchorSpaceANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long anchorOutput);
    }

    public static final int XR_ANDROID_trackables_SPEC_VERSION = 2;

    public static final String XR_ANDROID_TRACKABLES_EXTENSION_NAME = "XR_ANDROID_trackables";

    public static final int
        XR_TYPE_TRACKABLE_GET_INFO_ANDROID            = 1000455000,
        XR_TYPE_ANCHOR_SPACE_CREATE_INFO_ANDROID      = 1000455001,
        XR_TYPE_TRACKABLE_PLANE_ANDROID               = 1000455003,
        XR_TYPE_TRACKABLE_TRACKER_CREATE_INFO_ANDROID = 1000455004,
        XR_TYPE_SYSTEM_TRACKABLES_PROPERTIES_ANDROID  = 1000455005;

    public static final int XR_OBJECT_TYPE_TRACKABLE_TRACKER_ANDROID = 1000455001;

    public static final int
        XR_ERROR_MISMATCHING_TRACKABLE_TYPE_ANDROID   = -1000455000,
        XR_ERROR_TRACKABLE_TYPE_NOT_SUPPORTED_ANDROID = -1000455001;

    public static final int
        XR_TRACKING_STATE_PAUSED_ANDROID   = 0,
        XR_TRACKING_STATE_STOPPED_ANDROID  = 1,
        XR_TRACKING_STATE_TRACKING_ANDROID = 2;

    public static final int
        XR_TRACKABLE_TYPE_NOT_VALID_ANDROID = 0,
        XR_TRACKABLE_TYPE_PLANE_ANDROID     = 1;

    public static final int
        XR_PLANE_TYPE_HORIZONTAL_DOWNWARD_FACING_ANDROID = 0,
        XR_PLANE_TYPE_HORIZONTAL_UPWARD_FACING_ANDROID   = 1,
        XR_PLANE_TYPE_VERTICAL_ANDROID                   = 2,
        XR_PLANE_TYPE_ARBITRARY_ANDROID                  = 3;

    public static final int
        XR_PLANE_LABEL_UNKNOWN_ANDROID = 0,
        XR_PLANE_LABEL_WALL_ANDROID    = 1,
        XR_PLANE_LABEL_FLOOR_ANDROID   = 2,
        XR_PLANE_LABEL_CEILING_ANDROID = 3,
        XR_PLANE_LABEL_TABLE_ANDROID   = 4;

    protected ANDROIDTrackables() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSupportedTrackableTypesANDROID ] ---

    /** {@code XrResult xrEnumerateSupportedTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static int nxrEnumerateSupportedTrackableTypesANDROID(XrInstance instance, long systemId, int trackableTypeCapacityInput, long trackableTypeCountOutput, long trackableTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateSupportedTrackableTypesANDROID;
        return $.EnumerateSupportedTrackableTypesANDROID(__functionAddress, instance.address(), systemId, trackableTypeCapacityInput, trackableTypeCountOutput, trackableTypes);
    }

    /** {@code XrResult xrEnumerateSupportedTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static @NativeType("XrResult") int xrEnumerateSupportedTrackableTypesANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer trackableTypeCountOutput, @Nullable @NativeType("XrTrackableTypeANDROID *") IntBuffer trackableTypes) {
        if (CHECKS) {
            check(trackableTypeCountOutput, 1);
        }
        return nxrEnumerateSupportedTrackableTypesANDROID(instance, systemId, remainingSafe(trackableTypes), memAddress(trackableTypeCountOutput), memAddressSafe(trackableTypes));
    }

    // --- [ xrEnumerateSupportedAnchorTrackableTypesANDROID ] ---

    /** {@code XrResult xrEnumerateSupportedAnchorTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static int nxrEnumerateSupportedAnchorTrackableTypesANDROID(XrInstance instance, long systemId, int trackableTypeCapacityInput, long trackableTypeCountOutput, long trackableTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateSupportedAnchorTrackableTypesANDROID;
        return $.EnumerateSupportedAnchorTrackableTypesANDROID(__functionAddress, instance.address(), systemId, trackableTypeCapacityInput, trackableTypeCountOutput, trackableTypes);
    }

    /** {@code XrResult xrEnumerateSupportedAnchorTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static @NativeType("XrResult") int xrEnumerateSupportedAnchorTrackableTypesANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer trackableTypeCountOutput, @Nullable @NativeType("XrTrackableTypeANDROID *") IntBuffer trackableTypes) {
        if (CHECKS) {
            check(trackableTypeCountOutput, 1);
        }
        return nxrEnumerateSupportedAnchorTrackableTypesANDROID(instance, systemId, remainingSafe(trackableTypes), memAddress(trackableTypeCountOutput), memAddressSafe(trackableTypes));
    }

    // --- [ xrCreateTrackableTrackerANDROID ] ---

    /** {@code XrResult xrCreateTrackableTrackerANDROID(XrSession session, XrTrackableTrackerCreateInfoANDROID const * createInfo, XrTrackableTrackerANDROID * trackableTracker)} */
    public static int nxrCreateTrackableTrackerANDROID(XrSession session, long createInfo, long trackableTracker) {
        var __functionAddress = session.capabilities().xrCreateTrackableTrackerANDROID;
        return $.CreateTrackableTrackerANDROID(__functionAddress, session.address(), createInfo, trackableTracker);
    }

    /** {@code XrResult xrCreateTrackableTrackerANDROID(XrSession session, XrTrackableTrackerCreateInfoANDROID const * createInfo, XrTrackableTrackerANDROID * trackableTracker)} */
    public static @NativeType("XrResult") int xrCreateTrackableTrackerANDROID(XrSession session, @NativeType("XrTrackableTrackerCreateInfoANDROID const *") XrTrackableTrackerCreateInfoANDROID createInfo, @NativeType("XrTrackableTrackerANDROID *") PointerBuffer trackableTracker) {
        if (CHECKS) {
            check(trackableTracker, 1);
        }
        return nxrCreateTrackableTrackerANDROID(session, createInfo.address(), memAddress(trackableTracker));
    }

    // --- [ xrDestroyTrackableTrackerANDROID ] ---

    /** {@code XrResult xrDestroyTrackableTrackerANDROID(XrTrackableTrackerANDROID trackableTracker)} */
    public static @NativeType("XrResult") int xrDestroyTrackableTrackerANDROID(XrTrackableTrackerANDROID trackableTracker) {
        var __functionAddress = trackableTracker.capabilities().xrDestroyTrackableTrackerANDROID;
        return $.DestroyTrackableTrackerANDROID(__functionAddress, trackableTracker.address());
    }

    // --- [ xrGetAllTrackablesANDROID ] ---

    /** {@code XrResult xrGetAllTrackablesANDROID(XrTrackableTrackerANDROID trackableTracker, uint32_t trackableCapacityInput, uint32_t * trackableCountOutput, XrTrackableANDROID * trackables)} */
    public static int nxrGetAllTrackablesANDROID(XrTrackableTrackerANDROID trackableTracker, int trackableCapacityInput, long trackableCountOutput, long trackables) {
        var __functionAddress = trackableTracker.capabilities().xrGetAllTrackablesANDROID;
        return $.GetAllTrackablesANDROID(__functionAddress, trackableTracker.address(), trackableCapacityInput, trackableCountOutput, trackables);
    }

    /** {@code XrResult xrGetAllTrackablesANDROID(XrTrackableTrackerANDROID trackableTracker, uint32_t trackableCapacityInput, uint32_t * trackableCountOutput, XrTrackableANDROID * trackables)} */
    public static @NativeType("XrResult") int xrGetAllTrackablesANDROID(XrTrackableTrackerANDROID trackableTracker, @NativeType("uint32_t *") IntBuffer trackableCountOutput, @Nullable @NativeType("XrTrackableANDROID *") LongBuffer trackables) {
        if (CHECKS) {
            check(trackableCountOutput, 1);
        }
        return nxrGetAllTrackablesANDROID(trackableTracker, remainingSafe(trackables), memAddress(trackableCountOutput), memAddressSafe(trackables));
    }

    // --- [ xrGetTrackablePlaneANDROID ] ---

    /** {@code XrResult xrGetTrackablePlaneANDROID(XrTrackableTrackerANDROID trackableTracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackablePlaneANDROID * planeOutput)} */
    public static int nxrGetTrackablePlaneANDROID(XrTrackableTrackerANDROID trackableTracker, long getInfo, long planeOutput) {
        var __functionAddress = trackableTracker.capabilities().xrGetTrackablePlaneANDROID;
        if (CHECKS) {
            XrTrackableGetInfoANDROID.validate(getInfo);
        }
        return $.GetTrackablePlaneANDROID(__functionAddress, trackableTracker.address(), getInfo, planeOutput);
    }

    /** {@code XrResult xrGetTrackablePlaneANDROID(XrTrackableTrackerANDROID trackableTracker, XrTrackableGetInfoANDROID const * getInfo, XrTrackablePlaneANDROID * planeOutput)} */
    public static @NativeType("XrResult") int xrGetTrackablePlaneANDROID(XrTrackableTrackerANDROID trackableTracker, @NativeType("XrTrackableGetInfoANDROID const *") XrTrackableGetInfoANDROID getInfo, @NativeType("XrTrackablePlaneANDROID *") XrTrackablePlaneANDROID planeOutput) {
        return nxrGetTrackablePlaneANDROID(trackableTracker, getInfo.address(), planeOutput.address());
    }

    // --- [ xrCreateAnchorSpaceANDROID ] ---

    /** {@code XrResult xrCreateAnchorSpaceANDROID(XrSession session, XrAnchorSpaceCreateInfoANDROID const * createInfo, XrSpace * anchorOutput)} */
    public static int nxrCreateAnchorSpaceANDROID(XrSession session, long createInfo, long anchorOutput) {
        var __functionAddress = session.capabilities().xrCreateAnchorSpaceANDROID;
        if (CHECKS) {
            XrAnchorSpaceCreateInfoANDROID.validate(createInfo);
        }
        return $.CreateAnchorSpaceANDROID(__functionAddress, session.address(), createInfo, anchorOutput);
    }

    /** {@code XrResult xrCreateAnchorSpaceANDROID(XrSession session, XrAnchorSpaceCreateInfoANDROID const * createInfo, XrSpace * anchorOutput)} */
    public static @NativeType("XrResult") int xrCreateAnchorSpaceANDROID(XrSession session, @NativeType("XrAnchorSpaceCreateInfoANDROID const *") XrAnchorSpaceCreateInfoANDROID createInfo, @NativeType("XrSpace *") PointerBuffer anchorOutput) {
        if (CHECKS) {
            check(anchorOutput, 1);
        }
        return nxrCreateAnchorSpaceANDROID(session, createInfo.address(), memAddress(anchorOutput));
    }

}