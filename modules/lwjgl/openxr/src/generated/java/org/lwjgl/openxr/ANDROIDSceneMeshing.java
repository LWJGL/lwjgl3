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

public class ANDROIDSceneMeshing {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSupportedSemanticLabelSetsANDROID(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int supportedSemanticLabelSetsInputCapacity, @FFMPointer long supportedSemanticLabelSetsOutputCount, @FFMNullable @FFMPointer long supportedSemanticLabelSets);
        int CreateSceneMeshingTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long tracker);
        int DestroySceneMeshingTrackerANDROID(MemorySegment __functionAddress, @FFMPointer long tracker);
        int CreateSceneMeshSnapshotANDROID(MemorySegment __functionAddress, @FFMPointer long tracker, @FFMPointer long createInfo, @FFMPointer long outSnapshotCreationResult);
        int DestroySceneMeshSnapshotANDROID(MemorySegment __functionAddress, @FFMPointer long snapshot);
        int GetAllSubmeshStatesANDROID(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMUnsigned int submeshStateCapacityInput, @FFMPointer long submeshStateCountOutput, @FFMNullable @FFMPointer long submeshStates);
        int GetSubmeshDataANDROID(MemorySegment __functionAddress, @FFMPointer long snapshot, @FFMUnsigned int submeshDataCount, @FFMPointer long inoutSubmeshData);
    }

    public static final int XR_ANDROID_scene_meshing_SPEC_VERSION = 3;

    public static final String XR_ANDROID_SCENE_MESHING_EXTENSION_NAME = "XR_ANDROID_scene_meshing";

    public static final int
        XR_TYPE_SYSTEM_SCENE_MESHING_PROPERTIES_ANDROID     = 1000718000,
        XR_TYPE_SCENE_MESHING_TRACKER_CREATE_INFO_ANDROID   = 1000718001,
        XR_TYPE_SCENE_MESH_SNAPSHOT_CREATE_INFO_ANDROID     = 1000718002,
        XR_TYPE_SCENE_MESH_SNAPSHOT_CREATION_RESULT_ANDROID = 1000718003,
        XR_TYPE_SCENE_SUBMESH_STATE_ANDROID                 = 1000718004,
        XR_TYPE_SCENE_SUBMESH_DATA_ANDROID                  = 1000718005;

    public static final int
        XR_OBJECT_TYPE_SCENE_MESHING_TRACKER_ANDROID = 1000718000,
        XR_OBJECT_TYPE_SCENE_MESH_SNAPSHOT_ANDROID   = 1000718001;

    public static final int
        XR_SCENE_MESH_SEMANTIC_LABEL_SET_NONE_ANDROID    = 0,
        XR_SCENE_MESH_SEMANTIC_LABEL_SET_DEFAULT_ANDROID = 1;

    public static final int
        XR_SCENE_MESH_TRACKING_STATE_INITIALIZING_ANDROID = 0,
        XR_SCENE_MESH_TRACKING_STATE_TRACKING_ANDROID     = 1,
        XR_SCENE_MESH_TRACKING_STATE_WAITING_ANDROID      = 2,
        XR_SCENE_MESH_TRACKING_STATE_ERROR_ANDROID        = 3;

    public static final int
        XR_SCENE_MESH_SEMANTIC_LABEL_OTHER_ANDROID   = 0,
        XR_SCENE_MESH_SEMANTIC_LABEL_FLOOR_ANDROID   = 1,
        XR_SCENE_MESH_SEMANTIC_LABEL_CEILING_ANDROID = 2,
        XR_SCENE_MESH_SEMANTIC_LABEL_WALL_ANDROID    = 3,
        XR_SCENE_MESH_SEMANTIC_LABEL_TABLE_ANDROID   = 4;

    protected ANDROIDSceneMeshing() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSupportedSemanticLabelSetsANDROID ] ---

    /** {@code XrResult xrEnumerateSupportedSemanticLabelSetsANDROID(XrInstance instance, XrSystemId systemId, uint32_t supportedSemanticLabelSetsInputCapacity, uint32_t * supportedSemanticLabelSetsOutputCount, XrSceneMeshSemanticLabelSetANDROID * supportedSemanticLabelSets)} */
    public static int nxrEnumerateSupportedSemanticLabelSetsANDROID(XrInstance instance, long systemId, int supportedSemanticLabelSetsInputCapacity, long supportedSemanticLabelSetsOutputCount, long supportedSemanticLabelSets) {
        var __functionAddress = instance.capabilities().xrEnumerateSupportedSemanticLabelSetsANDROID;
        return $.EnumerateSupportedSemanticLabelSetsANDROID(__functionAddress, instance.address(), systemId, supportedSemanticLabelSetsInputCapacity, supportedSemanticLabelSetsOutputCount, supportedSemanticLabelSets);
    }

    /** {@code XrResult xrEnumerateSupportedSemanticLabelSetsANDROID(XrInstance instance, XrSystemId systemId, uint32_t supportedSemanticLabelSetsInputCapacity, uint32_t * supportedSemanticLabelSetsOutputCount, XrSceneMeshSemanticLabelSetANDROID * supportedSemanticLabelSets)} */
    public static @NativeType("XrResult") int xrEnumerateSupportedSemanticLabelSetsANDROID(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer supportedSemanticLabelSetsOutputCount, @Nullable @NativeType("XrSceneMeshSemanticLabelSetANDROID *") IntBuffer supportedSemanticLabelSets) {
        if (CHECKS) {
            check(supportedSemanticLabelSetsOutputCount, 1);
        }
        return nxrEnumerateSupportedSemanticLabelSetsANDROID(instance, systemId, remainingSafe(supportedSemanticLabelSets), memAddress(supportedSemanticLabelSetsOutputCount), memAddressSafe(supportedSemanticLabelSets));
    }

    // --- [ xrCreateSceneMeshingTrackerANDROID ] ---

    /** {@code XrResult xrCreateSceneMeshingTrackerANDROID(XrSession session, XrSceneMeshingTrackerCreateInfoANDROID const * createInfo, XrSceneMeshingTrackerANDROID * tracker)} */
    public static int nxrCreateSceneMeshingTrackerANDROID(XrSession session, long createInfo, long tracker) {
        var __functionAddress = session.capabilities().xrCreateSceneMeshingTrackerANDROID;
        return $.CreateSceneMeshingTrackerANDROID(__functionAddress, session.address(), createInfo, tracker);
    }

    /** {@code XrResult xrCreateSceneMeshingTrackerANDROID(XrSession session, XrSceneMeshingTrackerCreateInfoANDROID const * createInfo, XrSceneMeshingTrackerANDROID * tracker)} */
    public static @NativeType("XrResult") int xrCreateSceneMeshingTrackerANDROID(XrSession session, @NativeType("XrSceneMeshingTrackerCreateInfoANDROID const *") XrSceneMeshingTrackerCreateInfoANDROID createInfo, @NativeType("XrSceneMeshingTrackerANDROID *") PointerBuffer tracker) {
        if (CHECKS) {
            check(tracker, 1);
        }
        return nxrCreateSceneMeshingTrackerANDROID(session, createInfo.address(), memAddress(tracker));
    }

    // --- [ xrDestroySceneMeshingTrackerANDROID ] ---

    /** {@code XrResult xrDestroySceneMeshingTrackerANDROID(XrSceneMeshingTrackerANDROID tracker)} */
    public static @NativeType("XrResult") int xrDestroySceneMeshingTrackerANDROID(XrSceneMeshingTrackerANDROID tracker) {
        var __functionAddress = tracker.capabilities().xrDestroySceneMeshingTrackerANDROID;
        return $.DestroySceneMeshingTrackerANDROID(__functionAddress, tracker.address());
    }

    // --- [ xrCreateSceneMeshSnapshotANDROID ] ---

    /** {@code XrResult xrCreateSceneMeshSnapshotANDROID(XrSceneMeshingTrackerANDROID tracker, XrSceneMeshSnapshotCreateInfoANDROID const * createInfo, XrSceneMeshSnapshotCreationResultANDROID * outSnapshotCreationResult)} */
    public static int nxrCreateSceneMeshSnapshotANDROID(XrSceneMeshingTrackerANDROID tracker, long createInfo, long outSnapshotCreationResult) {
        var __functionAddress = tracker.capabilities().xrCreateSceneMeshSnapshotANDROID;
        if (CHECKS) {
            XrSceneMeshSnapshotCreateInfoANDROID.validate(createInfo);
        }
        return $.CreateSceneMeshSnapshotANDROID(__functionAddress, tracker.address(), createInfo, outSnapshotCreationResult);
    }

    /** {@code XrResult xrCreateSceneMeshSnapshotANDROID(XrSceneMeshingTrackerANDROID tracker, XrSceneMeshSnapshotCreateInfoANDROID const * createInfo, XrSceneMeshSnapshotCreationResultANDROID * outSnapshotCreationResult)} */
    public static @NativeType("XrResult") int xrCreateSceneMeshSnapshotANDROID(XrSceneMeshingTrackerANDROID tracker, @NativeType("XrSceneMeshSnapshotCreateInfoANDROID const *") XrSceneMeshSnapshotCreateInfoANDROID createInfo, @NativeType("XrSceneMeshSnapshotCreationResultANDROID *") XrSceneMeshSnapshotCreationResultANDROID outSnapshotCreationResult) {
        return nxrCreateSceneMeshSnapshotANDROID(tracker, createInfo.address(), outSnapshotCreationResult.address());
    }

    // --- [ xrDestroySceneMeshSnapshotANDROID ] ---

    /** {@code XrResult xrDestroySceneMeshSnapshotANDROID(XrSceneMeshSnapshotANDROID snapshot)} */
    public static @NativeType("XrResult") int xrDestroySceneMeshSnapshotANDROID(XrSceneMeshSnapshotANDROID snapshot) {
        var __functionAddress = snapshot.capabilities().xrDestroySceneMeshSnapshotANDROID;
        return $.DestroySceneMeshSnapshotANDROID(__functionAddress, snapshot.address());
    }

    // --- [ xrGetAllSubmeshStatesANDROID ] ---

    /** {@code XrResult xrGetAllSubmeshStatesANDROID(XrSceneMeshSnapshotANDROID snapshot, uint32_t submeshStateCapacityInput, uint32_t * submeshStateCountOutput, XrSceneSubmeshStateANDROID * submeshStates)} */
    public static int nxrGetAllSubmeshStatesANDROID(XrSceneMeshSnapshotANDROID snapshot, int submeshStateCapacityInput, long submeshStateCountOutput, long submeshStates) {
        var __functionAddress = snapshot.capabilities().xrGetAllSubmeshStatesANDROID;
        return $.GetAllSubmeshStatesANDROID(__functionAddress, snapshot.address(), submeshStateCapacityInput, submeshStateCountOutput, submeshStates);
    }

    /** {@code XrResult xrGetAllSubmeshStatesANDROID(XrSceneMeshSnapshotANDROID snapshot, uint32_t submeshStateCapacityInput, uint32_t * submeshStateCountOutput, XrSceneSubmeshStateANDROID * submeshStates)} */
    public static @NativeType("XrResult") int xrGetAllSubmeshStatesANDROID(XrSceneMeshSnapshotANDROID snapshot, @NativeType("uint32_t *") IntBuffer submeshStateCountOutput, @NativeType("XrSceneSubmeshStateANDROID *") XrSceneSubmeshStateANDROID.@Nullable Buffer submeshStates) {
        if (CHECKS) {
            check(submeshStateCountOutput, 1);
        }
        return nxrGetAllSubmeshStatesANDROID(snapshot, remainingSafe(submeshStates), memAddress(submeshStateCountOutput), memAddressSafe(submeshStates));
    }

    // --- [ xrGetSubmeshDataANDROID ] ---

    /** {@code XrResult xrGetSubmeshDataANDROID(XrSceneMeshSnapshotANDROID snapshot, uint32_t submeshDataCount, XrSceneSubmeshDataANDROID * inoutSubmeshData)} */
    public static int nxrGetSubmeshDataANDROID(XrSceneMeshSnapshotANDROID snapshot, int submeshDataCount, long inoutSubmeshData) {
        var __functionAddress = snapshot.capabilities().xrGetSubmeshDataANDROID;
        return $.GetSubmeshDataANDROID(__functionAddress, snapshot.address(), submeshDataCount, inoutSubmeshData);
    }

    /** {@code XrResult xrGetSubmeshDataANDROID(XrSceneMeshSnapshotANDROID snapshot, uint32_t submeshDataCount, XrSceneSubmeshDataANDROID * inoutSubmeshData)} */
    public static @NativeType("XrResult") int xrGetSubmeshDataANDROID(XrSceneMeshSnapshotANDROID snapshot, @NativeType("XrSceneSubmeshDataANDROID *") XrSceneSubmeshDataANDROID.Buffer inoutSubmeshData) {
        return nxrGetSubmeshDataANDROID(snapshot, inoutSubmeshData.remaining(), inoutSubmeshData.address());
    }

}