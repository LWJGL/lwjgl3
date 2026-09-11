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

public class ANDROIDRaycast {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateRaycastSupportedTrackableTypesANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int trackableTypeCapacityInput, @FFMPointer long trackableTypeCountOutput, @FFMNullable @FFMPointer long trackableTypes);
        int RaycastANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long rayInfo, @FFMPointer long results);
    }

    public static final int XR_ANDROID_raycast_SPEC_VERSION = 1;

    public static final String XR_ANDROID_RAYCAST_EXTENSION_NAME = "XR_ANDROID_raycast";

    public static final int
        XR_TYPE_RAYCAST_INFO_ANDROID        = 1000463000,
        XR_TYPE_RAYCAST_HIT_RESULTS_ANDROID = 1000463001;

    public static final int XR_TRACKABLE_TYPE_DEPTH_ANDROID = 1000463000;

    protected ANDROIDRaycast() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateRaycastSupportedTrackableTypesANDROID ] ---

    /** {@code XrResult xrEnumerateRaycastSupportedTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static int nxrEnumerateRaycastSupportedTrackableTypesANDROID(XrInstance instance, long systemId, int trackableTypeCapacityInput, long trackableTypeCountOutput, long trackableTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateRaycastSupportedTrackableTypesANDROID;
        return $.EnumerateRaycastSupportedTrackableTypesANDROID(__functionAddress, instance.address(), systemId, trackableTypeCapacityInput, trackableTypeCountOutput, trackableTypes);
    }

    /** {@code XrResult xrEnumerateRaycastSupportedTrackableTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static @NativeType("XrResult") int xrEnumerateRaycastSupportedTrackableTypesANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer trackableTypeCountOutput, @Nullable @NativeType("XrTrackableTypeANDROID *") IntBuffer trackableTypes) {
        if (CHECKS) {
            check(trackableTypeCountOutput, 1);
        }
        return nxrEnumerateRaycastSupportedTrackableTypesANDROID(instance, systemId, remainingSafe(trackableTypes), memAddress(trackableTypeCountOutput), memAddressSafe(trackableTypes));
    }

    // --- [ xrRaycastANDROID ] ---

    /** {@code XrResult xrRaycastANDROID(XrSession session, XrRaycastInfoANDROID const * rayInfo, XrRaycastHitResultsANDROID * results)} */
    public static int nxrRaycastANDROID(XrSession session, long rayInfo, long results) {
        var __functionAddress = session.capabilities().xrRaycastANDROID;
        if (CHECKS) {
            XrRaycastInfoANDROID.validate(rayInfo);
        }
        return $.RaycastANDROID(__functionAddress, session.address(), rayInfo, results);
    }

    /** {@code XrResult xrRaycastANDROID(XrSession session, XrRaycastInfoANDROID const * rayInfo, XrRaycastHitResultsANDROID * results)} */
    public static @NativeType("XrResult") int xrRaycastANDROID(XrSession session, @NativeType("XrRaycastInfoANDROID const *") XrRaycastInfoANDROID rayInfo, @NativeType("XrRaycastHitResultsANDROID *") XrRaycastHitResultsANDROID results) {
        return nxrRaycastANDROID(session, rayInfo.address(), results.address());
    }

}