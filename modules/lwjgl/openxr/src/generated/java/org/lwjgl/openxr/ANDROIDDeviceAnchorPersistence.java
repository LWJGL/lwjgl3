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

public class ANDROIDDeviceAnchorPersistence {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSupportedPersistenceAnchorTypesANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int trackableTypeCapacityInput, @FFMPointer long trackableTypeCountOutput, @FFMNullable @FFMPointer long trackableTypes);
        int CreateDeviceAnchorPersistenceANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long outHandle);
        int DestroyDeviceAnchorPersistenceANDROID(MemorySegment __functionAddress, @FFMPointer long handle);
        int PersistAnchorANDROID(MemorySegment __functionAddress, @FFMPointer long handle, @FFMPointer long persistedInfo, @FFMPointer long anchorIdOutput);
        int GetAnchorPersistStateANDROID(MemorySegment __functionAddress, @FFMPointer long handle, @FFMPointer long anchorId, @FFMPointer long persistState);
        int CreatePersistedAnchorSpaceANDROID(MemorySegment __functionAddress, @FFMPointer long handle, @FFMPointer long createInfo, @FFMPointer long anchorOutput);
        int EnumeratePersistedAnchorsANDROID(MemorySegment __functionAddress, @FFMPointer long handle, @FFMUnsigned int anchorIdCapacityInput, @FFMPointer long anchorIdCountOutput, @FFMNullable @FFMPointer long anchorIds);
        int UnpersistAnchorANDROID(MemorySegment __functionAddress, @FFMPointer long handle, @FFMPointer long anchorId);
    }

    public static final int XR_ANDROID_device_anchor_persistence_SPEC_VERSION = 1;

    public static final String XR_ANDROID_DEVICE_ANCHOR_PERSISTENCE_EXTENSION_NAME = "XR_ANDROID_device_anchor_persistence";

    public static final int
        XR_TYPE_PERSISTED_ANCHOR_SPACE_CREATE_INFO_ANDROID          = 1000457001,
        XR_TYPE_PERSISTED_ANCHOR_SPACE_INFO_ANDROID                 = 1000457002,
        XR_TYPE_DEVICE_ANCHOR_PERSISTENCE_CREATE_INFO_ANDROID       = 1000457003,
        XR_TYPE_SYSTEM_DEVICE_ANCHOR_PERSISTENCE_PROPERTIES_ANDROID = 1000457004;

    public static final int
        XR_ERROR_ANCHOR_ID_NOT_FOUND_ANDROID      = -1000457000,
        XR_ERROR_ANCHOR_ALREADY_PERSISTED_ANDROID = -1000457001,
        XR_ERROR_ANCHOR_NOT_TRACKING_ANDROID      = -1000457002,
        XR_ERROR_PERSISTED_DATA_NOT_READY_ANDROID = -1000457003;

    public static final int XR_OBJECT_TYPE_DEVICE_ANCHOR_PERSISTENCE_ANDROID = 1000457000;

    public static final int
        XR_ANCHOR_PERSIST_STATE_PERSIST_NOT_REQUESTED_ANDROID = 0,
        XR_ANCHOR_PERSIST_STATE_PERSIST_PENDING_ANDROID       = 1,
        XR_ANCHOR_PERSIST_STATE_PERSISTED_ANDROID             = 2;

    protected ANDROIDDeviceAnchorPersistence() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSupportedPersistenceAnchorTypesANDROID ] ---

    /** {@code XrResult xrEnumerateSupportedPersistenceAnchorTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static int nxrEnumerateSupportedPersistenceAnchorTypesANDROID(XrInstance instance, long systemId, int trackableTypeCapacityInput, long trackableTypeCountOutput, long trackableTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateSupportedPersistenceAnchorTypesANDROID;
        return $.EnumerateSupportedPersistenceAnchorTypesANDROID(__functionAddress, instance.address(), systemId, trackableTypeCapacityInput, trackableTypeCountOutput, trackableTypes);
    }

    /** {@code XrResult xrEnumerateSupportedPersistenceAnchorTypesANDROID(XrInstance instance, XrSystemId systemId, uint32_t trackableTypeCapacityInput, uint32_t * trackableTypeCountOutput, XrTrackableTypeANDROID * trackableTypes)} */
    public static @NativeType("XrResult") int xrEnumerateSupportedPersistenceAnchorTypesANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer trackableTypeCountOutput, @Nullable @NativeType("XrTrackableTypeANDROID *") IntBuffer trackableTypes) {
        if (CHECKS) {
            check(trackableTypeCountOutput, 1);
        }
        return nxrEnumerateSupportedPersistenceAnchorTypesANDROID(instance, systemId, remainingSafe(trackableTypes), memAddress(trackableTypeCountOutput), memAddressSafe(trackableTypes));
    }

    // --- [ xrCreateDeviceAnchorPersistenceANDROID ] ---

    /** {@code XrResult xrCreateDeviceAnchorPersistenceANDROID(XrSession session, XrDeviceAnchorPersistenceCreateInfoANDROID const * createInfo, XrDeviceAnchorPersistenceANDROID * outHandle)} */
    public static int nxrCreateDeviceAnchorPersistenceANDROID(XrSession session, long createInfo, long outHandle) {
        var __functionAddress = session.capabilities().xrCreateDeviceAnchorPersistenceANDROID;
        return $.CreateDeviceAnchorPersistenceANDROID(__functionAddress, session.address(), createInfo, outHandle);
    }

    /** {@code XrResult xrCreateDeviceAnchorPersistenceANDROID(XrSession session, XrDeviceAnchorPersistenceCreateInfoANDROID const * createInfo, XrDeviceAnchorPersistenceANDROID * outHandle)} */
    public static @NativeType("XrResult") int xrCreateDeviceAnchorPersistenceANDROID(XrSession session, @NativeType("XrDeviceAnchorPersistenceCreateInfoANDROID const *") XrDeviceAnchorPersistenceCreateInfoANDROID createInfo, @NativeType("XrDeviceAnchorPersistenceANDROID *") PointerBuffer outHandle) {
        if (CHECKS) {
            check(outHandle, 1);
        }
        return nxrCreateDeviceAnchorPersistenceANDROID(session, createInfo.address(), memAddress(outHandle));
    }

    // --- [ xrDestroyDeviceAnchorPersistenceANDROID ] ---

    /** {@code XrResult xrDestroyDeviceAnchorPersistenceANDROID(XrDeviceAnchorPersistenceANDROID handle)} */
    public static @NativeType("XrResult") int xrDestroyDeviceAnchorPersistenceANDROID(XrDeviceAnchorPersistenceANDROID handle) {
        var __functionAddress = handle.capabilities().xrDestroyDeviceAnchorPersistenceANDROID;
        return $.DestroyDeviceAnchorPersistenceANDROID(__functionAddress, handle.address());
    }

    // --- [ xrPersistAnchorANDROID ] ---

    /** {@code XrResult xrPersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, XrPersistedAnchorSpaceInfoANDROID const * persistedInfo, XrUuidEXT * anchorIdOutput)} */
    public static int nxrPersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, long persistedInfo, long anchorIdOutput) {
        var __functionAddress = handle.capabilities().xrPersistAnchorANDROID;
        if (CHECKS) {
            XrPersistedAnchorSpaceInfoANDROID.validate(persistedInfo);
        }
        return $.PersistAnchorANDROID(__functionAddress, handle.address(), persistedInfo, anchorIdOutput);
    }

    /** {@code XrResult xrPersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, XrPersistedAnchorSpaceInfoANDROID const * persistedInfo, XrUuidEXT * anchorIdOutput)} */
    public static @NativeType("XrResult") int xrPersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, @NativeType("XrPersistedAnchorSpaceInfoANDROID const *") XrPersistedAnchorSpaceInfoANDROID persistedInfo, @NativeType("XrUuidEXT *") XrUuidEXT anchorIdOutput) {
        return nxrPersistAnchorANDROID(handle, persistedInfo.address(), anchorIdOutput.address());
    }

    // --- [ xrGetAnchorPersistStateANDROID ] ---

    /** {@code XrResult xrGetAnchorPersistStateANDROID(XrDeviceAnchorPersistenceANDROID handle, XrUuidEXT const * anchorId, XrAnchorPersistStateANDROID * persistState)} */
    public static int nxrGetAnchorPersistStateANDROID(XrDeviceAnchorPersistenceANDROID handle, long anchorId, long persistState) {
        var __functionAddress = handle.capabilities().xrGetAnchorPersistStateANDROID;
        return $.GetAnchorPersistStateANDROID(__functionAddress, handle.address(), anchorId, persistState);
    }

    /** {@code XrResult xrGetAnchorPersistStateANDROID(XrDeviceAnchorPersistenceANDROID handle, XrUuidEXT const * anchorId, XrAnchorPersistStateANDROID * persistState)} */
    public static @NativeType("XrResult") int xrGetAnchorPersistStateANDROID(XrDeviceAnchorPersistenceANDROID handle, @NativeType("XrUuidEXT const *") XrUuidEXT anchorId, @NativeType("XrAnchorPersistStateANDROID *") IntBuffer persistState) {
        if (CHECKS) {
            check(persistState, 1);
        }
        return nxrGetAnchorPersistStateANDROID(handle, anchorId.address(), memAddress(persistState));
    }

    // --- [ xrCreatePersistedAnchorSpaceANDROID ] ---

    /** {@code XrResult xrCreatePersistedAnchorSpaceANDROID(XrDeviceAnchorPersistenceANDROID handle, XrPersistedAnchorSpaceCreateInfoANDROID const * createInfo, XrSpace * anchorOutput)} */
    public static int nxrCreatePersistedAnchorSpaceANDROID(XrDeviceAnchorPersistenceANDROID handle, long createInfo, long anchorOutput) {
        var __functionAddress = handle.capabilities().xrCreatePersistedAnchorSpaceANDROID;
        return $.CreatePersistedAnchorSpaceANDROID(__functionAddress, handle.address(), createInfo, anchorOutput);
    }

    /** {@code XrResult xrCreatePersistedAnchorSpaceANDROID(XrDeviceAnchorPersistenceANDROID handle, XrPersistedAnchorSpaceCreateInfoANDROID const * createInfo, XrSpace * anchorOutput)} */
    public static @NativeType("XrResult") int xrCreatePersistedAnchorSpaceANDROID(XrDeviceAnchorPersistenceANDROID handle, @NativeType("XrPersistedAnchorSpaceCreateInfoANDROID const *") XrPersistedAnchorSpaceCreateInfoANDROID createInfo, @NativeType("XrSpace *") PointerBuffer anchorOutput) {
        if (CHECKS) {
            check(anchorOutput, 1);
        }
        return nxrCreatePersistedAnchorSpaceANDROID(handle, createInfo.address(), memAddress(anchorOutput));
    }

    // --- [ xrEnumeratePersistedAnchorsANDROID ] ---

    /** {@code XrResult xrEnumeratePersistedAnchorsANDROID(XrDeviceAnchorPersistenceANDROID handle, uint32_t anchorIdCapacityInput, uint32_t * anchorIdCountOutput, XrUuidEXT * anchorIds)} */
    public static int nxrEnumeratePersistedAnchorsANDROID(XrDeviceAnchorPersistenceANDROID handle, int anchorIdCapacityInput, long anchorIdCountOutput, long anchorIds) {
        var __functionAddress = handle.capabilities().xrEnumeratePersistedAnchorsANDROID;
        return $.EnumeratePersistedAnchorsANDROID(__functionAddress, handle.address(), anchorIdCapacityInput, anchorIdCountOutput, anchorIds);
    }

    /** {@code XrResult xrEnumeratePersistedAnchorsANDROID(XrDeviceAnchorPersistenceANDROID handle, uint32_t anchorIdCapacityInput, uint32_t * anchorIdCountOutput, XrUuidEXT * anchorIds)} */
    public static @NativeType("XrResult") int xrEnumeratePersistedAnchorsANDROID(XrDeviceAnchorPersistenceANDROID handle, @NativeType("uint32_t *") IntBuffer anchorIdCountOutput, @NativeType("XrUuidEXT *") XrUuidEXT.@Nullable Buffer anchorIds) {
        if (CHECKS) {
            check(anchorIdCountOutput, 1);
        }
        return nxrEnumeratePersistedAnchorsANDROID(handle, remainingSafe(anchorIds), memAddress(anchorIdCountOutput), memAddressSafe(anchorIds));
    }

    // --- [ xrUnpersistAnchorANDROID ] ---

    /** {@code XrResult xrUnpersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, XrUuidEXT const * anchorId)} */
    public static int nxrUnpersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, long anchorId) {
        var __functionAddress = handle.capabilities().xrUnpersistAnchorANDROID;
        return $.UnpersistAnchorANDROID(__functionAddress, handle.address(), anchorId);
    }

    /** {@code XrResult xrUnpersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, XrUuidEXT const * anchorId)} */
    public static @NativeType("XrResult") int xrUnpersistAnchorANDROID(XrDeviceAnchorPersistenceANDROID handle, @NativeType("XrUuidEXT const *") XrUuidEXT anchorId) {
        return nxrUnpersistAnchorANDROID(handle, anchorId.address());
    }

}