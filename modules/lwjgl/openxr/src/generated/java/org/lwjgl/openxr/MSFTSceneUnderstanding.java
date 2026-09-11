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

public class MSFTSceneUnderstanding {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateSceneComputeFeaturesMSFT(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int featureCapacityInput, @FFMPointer long featureCountOutput, @FFMNullable @FFMPointer long features);
        int CreateSceneObserverMSFT(MemorySegment __functionAddress, @FFMPointer long session, @FFMNullable @FFMPointer long createInfo, @FFMPointer long sceneObserver);
        int DestroySceneObserverMSFT(MemorySegment __functionAddress, @FFMPointer long sceneObserver);
        int CreateSceneMSFT(MemorySegment __functionAddress, @FFMPointer long sceneObserver, @FFMNullable @FFMPointer long createInfo, @FFMPointer long scene);
        int DestroySceneMSFT(MemorySegment __functionAddress, @FFMPointer long scene);
        int ComputeNewSceneMSFT(MemorySegment __functionAddress, @FFMPointer long sceneObserver, @FFMPointer long computeInfo);
        int GetSceneComputeStateMSFT(MemorySegment __functionAddress, @FFMPointer long sceneObserver, @FFMPointer long state);
        int GetSceneComponentsMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long getInfo, @FFMPointer long components);
        int LocateSceneComponentsMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long locateInfo, @FFMPointer long locations);
        int GetSceneMeshBuffersMSFT(MemorySegment __functionAddress, @FFMPointer long scene, @FFMPointer long getInfo, @FFMPointer long buffers);
    }

    public static final int XR_MSFT_scene_understanding_SPEC_VERSION = 2;

    public static final String XR_MSFT_SCENE_UNDERSTANDING_EXTENSION_NAME = "XR_MSFT_scene_understanding";

    public static final int
        XR_OBJECT_TYPE_SCENE_OBSERVER_MSFT = 1000097000,
        XR_OBJECT_TYPE_SCENE_MSFT          = 1000097001;

    public static final int
        XR_TYPE_SCENE_OBSERVER_CREATE_INFO_MSFT         = 1000097000,
        XR_TYPE_SCENE_CREATE_INFO_MSFT                  = 1000097001,
        XR_TYPE_NEW_SCENE_COMPUTE_INFO_MSFT             = 1000097002,
        XR_TYPE_VISUAL_MESH_COMPUTE_LOD_INFO_MSFT       = 1000097003,
        XR_TYPE_SCENE_COMPONENTS_MSFT                   = 1000097004,
        XR_TYPE_SCENE_COMPONENTS_GET_INFO_MSFT          = 1000097005,
        XR_TYPE_SCENE_COMPONENT_LOCATIONS_MSFT          = 1000097006,
        XR_TYPE_SCENE_COMPONENTS_LOCATE_INFO_MSFT       = 1000097007,
        XR_TYPE_SCENE_OBJECTS_MSFT                      = 1000097008,
        XR_TYPE_SCENE_COMPONENT_PARENT_FILTER_INFO_MSFT = 1000097009,
        XR_TYPE_SCENE_OBJECT_TYPES_FILTER_INFO_MSFT     = 1000097010,
        XR_TYPE_SCENE_PLANES_MSFT                       = 1000097011,
        XR_TYPE_SCENE_PLANE_ALIGNMENT_FILTER_INFO_MSFT  = 1000097012,
        XR_TYPE_SCENE_MESHES_MSFT                       = 1000097013,
        XR_TYPE_SCENE_MESH_BUFFERS_GET_INFO_MSFT        = 1000097014,
        XR_TYPE_SCENE_MESH_BUFFERS_MSFT                 = 1000097015,
        XR_TYPE_SCENE_MESH_VERTEX_BUFFER_MSFT           = 1000097016,
        XR_TYPE_SCENE_MESH_INDICES_UINT32_MSFT          = 1000097017,
        XR_TYPE_SCENE_MESH_INDICES_UINT16_MSFT          = 1000097018;

    public static final int
        XR_ERROR_COMPUTE_NEW_SCENE_NOT_COMPLETED_MSFT    = -1000097000,
        XR_ERROR_SCENE_COMPONENT_ID_INVALID_MSFT         = -1000097001,
        XR_ERROR_SCENE_COMPONENT_TYPE_MISMATCH_MSFT      = -1000097002,
        XR_ERROR_SCENE_MESH_BUFFER_ID_INVALID_MSFT       = -1000097003,
        XR_ERROR_SCENE_COMPUTE_FEATURE_INCOMPATIBLE_MSFT = -1000097004,
        XR_ERROR_SCENE_COMPUTE_CONSISTENCY_MISMATCH_MSFT = -1000097005;

    public static final int
        XR_SCENE_COMPUTE_FEATURE_PLANE_MSFT         = 1,
        XR_SCENE_COMPUTE_FEATURE_PLANE_MESH_MSFT    = 2,
        XR_SCENE_COMPUTE_FEATURE_VISUAL_MESH_MSFT   = 3,
        XR_SCENE_COMPUTE_FEATURE_COLLIDER_MESH_MSFT = 4;

    public static final int
        XR_SCENE_COMPUTE_CONSISTENCY_SNAPSHOT_COMPLETE_MSFT        = 1,
        XR_SCENE_COMPUTE_CONSISTENCY_SNAPSHOT_INCOMPLETE_FAST_MSFT = 2,
        XR_SCENE_COMPUTE_CONSISTENCY_OCCLUSION_OPTIMIZED_MSFT      = 3;

    public static final int
        XR_MESH_COMPUTE_LOD_COARSE_MSFT    = 1,
        XR_MESH_COMPUTE_LOD_MEDIUM_MSFT    = 2,
        XR_MESH_COMPUTE_LOD_FINE_MSFT      = 3,
        XR_MESH_COMPUTE_LOD_UNLIMITED_MSFT = 4;

    public static final int
        XR_SCENE_COMPONENT_TYPE_OBJECT_MSFT        = 1,
        XR_SCENE_COMPONENT_TYPE_PLANE_MSFT         = 2,
        XR_SCENE_COMPONENT_TYPE_VISUAL_MESH_MSFT   = 3,
        XR_SCENE_COMPONENT_TYPE_COLLIDER_MESH_MSFT = 4,
        XR_SCENE_COMPONENT_TYPE_INVALID_MSFT       = -1;

    public static final int
        XR_SCENE_OBJECT_TYPE_BACKGROUND_MSFT    = 1,
        XR_SCENE_OBJECT_TYPE_WALL_MSFT          = 2,
        XR_SCENE_OBJECT_TYPE_FLOOR_MSFT         = 3,
        XR_SCENE_OBJECT_TYPE_CEILING_MSFT       = 4,
        XR_SCENE_OBJECT_TYPE_PLATFORM_MSFT      = 5,
        XR_SCENE_OBJECT_TYPE_INFERRED_MSFT      = 6,
        XR_SCENE_OBJECT_TYPE_UNCATEGORIZED_MSFT = -1;

    public static final int
        XR_SCENE_PLANE_ALIGNMENT_TYPE_NON_ORTHOGONAL_MSFT = 0,
        XR_SCENE_PLANE_ALIGNMENT_TYPE_HORIZONTAL_MSFT     = 1,
        XR_SCENE_PLANE_ALIGNMENT_TYPE_VERTICAL_MSFT       = 2;

    public static final int
        XR_SCENE_COMPUTE_STATE_NONE_MSFT                 = 0,
        XR_SCENE_COMPUTE_STATE_UPDATING_MSFT             = 1,
        XR_SCENE_COMPUTE_STATE_COMPLETED_MSFT            = 2,
        XR_SCENE_COMPUTE_STATE_COMPLETED_WITH_ERROR_MSFT = 3;

    protected MSFTSceneUnderstanding() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateSceneComputeFeaturesMSFT ] ---

    /** {@code XrResult xrEnumerateSceneComputeFeaturesMSFT(XrInstance instance, XrSystemId systemId, uint32_t featureCapacityInput, uint32_t * featureCountOutput, XrSceneComputeFeatureMSFT * features)} */
    public static int nxrEnumerateSceneComputeFeaturesMSFT(XrInstance instance, long systemId, int featureCapacityInput, long featureCountOutput, long features) {
        var __functionAddress = instance.capabilities().xrEnumerateSceneComputeFeaturesMSFT;
        return $.EnumerateSceneComputeFeaturesMSFT(__functionAddress, instance.address(), systemId, featureCapacityInput, featureCountOutput, features);
    }

    /** {@code XrResult xrEnumerateSceneComputeFeaturesMSFT(XrInstance instance, XrSystemId systemId, uint32_t featureCapacityInput, uint32_t * featureCountOutput, XrSceneComputeFeatureMSFT * features)} */
    public static @NativeType("XrResult") int xrEnumerateSceneComputeFeaturesMSFT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer featureCountOutput, @Nullable @NativeType("XrSceneComputeFeatureMSFT *") IntBuffer features) {
        if (CHECKS) {
            check(featureCountOutput, 1);
        }
        return nxrEnumerateSceneComputeFeaturesMSFT(instance, systemId, remainingSafe(features), memAddress(featureCountOutput), memAddressSafe(features));
    }

    // --- [ xrCreateSceneObserverMSFT ] ---

    /** {@code XrResult xrCreateSceneObserverMSFT(XrSession session, XrSceneObserverCreateInfoMSFT const * createInfo, XrSceneObserverMSFT * sceneObserver)} */
    public static int nxrCreateSceneObserverMSFT(XrSession session, long createInfo, long sceneObserver) {
        var __functionAddress = session.capabilities().xrCreateSceneObserverMSFT;
        return $.CreateSceneObserverMSFT(__functionAddress, session.address(), createInfo, sceneObserver);
    }

    /** {@code XrResult xrCreateSceneObserverMSFT(XrSession session, XrSceneObserverCreateInfoMSFT const * createInfo, XrSceneObserverMSFT * sceneObserver)} */
    public static @NativeType("XrResult") int xrCreateSceneObserverMSFT(XrSession session, @Nullable @NativeType("XrSceneObserverCreateInfoMSFT const *") XrSceneObserverCreateInfoMSFT createInfo, @NativeType("XrSceneObserverMSFT *") PointerBuffer sceneObserver) {
        if (CHECKS) {
            check(sceneObserver, 1);
        }
        return nxrCreateSceneObserverMSFT(session, memAddressSafe(createInfo), memAddress(sceneObserver));
    }

    // --- [ xrDestroySceneObserverMSFT ] ---

    /** {@code XrResult xrDestroySceneObserverMSFT(XrSceneObserverMSFT sceneObserver)} */
    public static @NativeType("XrResult") int xrDestroySceneObserverMSFT(XrSceneObserverMSFT sceneObserver) {
        var __functionAddress = sceneObserver.capabilities().xrDestroySceneObserverMSFT;
        return $.DestroySceneObserverMSFT(__functionAddress, sceneObserver.address());
    }

    // --- [ xrCreateSceneMSFT ] ---

    /** {@code XrResult xrCreateSceneMSFT(XrSceneObserverMSFT sceneObserver, XrSceneCreateInfoMSFT const * createInfo, XrSceneMSFT * scene)} */
    public static int nxrCreateSceneMSFT(XrSceneObserverMSFT sceneObserver, long createInfo, long scene) {
        var __functionAddress = sceneObserver.capabilities().xrCreateSceneMSFT;
        return $.CreateSceneMSFT(__functionAddress, sceneObserver.address(), createInfo, scene);
    }

    /** {@code XrResult xrCreateSceneMSFT(XrSceneObserverMSFT sceneObserver, XrSceneCreateInfoMSFT const * createInfo, XrSceneMSFT * scene)} */
    public static @NativeType("XrResult") int xrCreateSceneMSFT(XrSceneObserverMSFT sceneObserver, @Nullable @NativeType("XrSceneCreateInfoMSFT const *") XrSceneCreateInfoMSFT createInfo, @NativeType("XrSceneMSFT *") PointerBuffer scene) {
        if (CHECKS) {
            check(scene, 1);
        }
        return nxrCreateSceneMSFT(sceneObserver, memAddressSafe(createInfo), memAddress(scene));
    }

    // --- [ xrDestroySceneMSFT ] ---

    /** {@code XrResult xrDestroySceneMSFT(XrSceneMSFT scene)} */
    public static @NativeType("XrResult") int xrDestroySceneMSFT(XrSceneMSFT scene) {
        var __functionAddress = scene.capabilities().xrDestroySceneMSFT;
        return $.DestroySceneMSFT(__functionAddress, scene.address());
    }

    // --- [ xrComputeNewSceneMSFT ] ---

    /** {@code XrResult xrComputeNewSceneMSFT(XrSceneObserverMSFT sceneObserver, XrNewSceneComputeInfoMSFT const * computeInfo)} */
    public static int nxrComputeNewSceneMSFT(XrSceneObserverMSFT sceneObserver, long computeInfo) {
        var __functionAddress = sceneObserver.capabilities().xrComputeNewSceneMSFT;
        if (CHECKS) {
            XrNewSceneComputeInfoMSFT.validate(computeInfo);
        }
        return $.ComputeNewSceneMSFT(__functionAddress, sceneObserver.address(), computeInfo);
    }

    /** {@code XrResult xrComputeNewSceneMSFT(XrSceneObserverMSFT sceneObserver, XrNewSceneComputeInfoMSFT const * computeInfo)} */
    public static @NativeType("XrResult") int xrComputeNewSceneMSFT(XrSceneObserverMSFT sceneObserver, @NativeType("XrNewSceneComputeInfoMSFT const *") XrNewSceneComputeInfoMSFT computeInfo) {
        return nxrComputeNewSceneMSFT(sceneObserver, computeInfo.address());
    }

    // --- [ xrGetSceneComputeStateMSFT ] ---

    /** {@code XrResult xrGetSceneComputeStateMSFT(XrSceneObserverMSFT sceneObserver, XrSceneComputeStateMSFT * state)} */
    public static int nxrGetSceneComputeStateMSFT(XrSceneObserverMSFT sceneObserver, long state) {
        var __functionAddress = sceneObserver.capabilities().xrGetSceneComputeStateMSFT;
        return $.GetSceneComputeStateMSFT(__functionAddress, sceneObserver.address(), state);
    }

    /** {@code XrResult xrGetSceneComputeStateMSFT(XrSceneObserverMSFT sceneObserver, XrSceneComputeStateMSFT * state)} */
    public static @NativeType("XrResult") int xrGetSceneComputeStateMSFT(XrSceneObserverMSFT sceneObserver, @NativeType("XrSceneComputeStateMSFT *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return nxrGetSceneComputeStateMSFT(sceneObserver, memAddress(state));
    }

    // --- [ xrGetSceneComponentsMSFT ] ---

    /** {@code XrResult xrGetSceneComponentsMSFT(XrSceneMSFT scene, XrSceneComponentsGetInfoMSFT const * getInfo, XrSceneComponentsMSFT * components)} */
    public static int nxrGetSceneComponentsMSFT(XrSceneMSFT scene, long getInfo, long components) {
        var __functionAddress = scene.capabilities().xrGetSceneComponentsMSFT;
        return $.GetSceneComponentsMSFT(__functionAddress, scene.address(), getInfo, components);
    }

    /** {@code XrResult xrGetSceneComponentsMSFT(XrSceneMSFT scene, XrSceneComponentsGetInfoMSFT const * getInfo, XrSceneComponentsMSFT * components)} */
    public static @NativeType("XrResult") int xrGetSceneComponentsMSFT(XrSceneMSFT scene, @NativeType("XrSceneComponentsGetInfoMSFT const *") XrSceneComponentsGetInfoMSFT getInfo, @NativeType("XrSceneComponentsMSFT *") XrSceneComponentsMSFT components) {
        return nxrGetSceneComponentsMSFT(scene, getInfo.address(), components.address());
    }

    // --- [ xrLocateSceneComponentsMSFT ] ---

    /** {@code XrResult xrLocateSceneComponentsMSFT(XrSceneMSFT scene, XrSceneComponentsLocateInfoMSFT const * locateInfo, XrSceneComponentLocationsMSFT * locations)} */
    public static int nxrLocateSceneComponentsMSFT(XrSceneMSFT scene, long locateInfo, long locations) {
        var __functionAddress = scene.capabilities().xrLocateSceneComponentsMSFT;
        if (CHECKS) {
            XrSceneComponentsLocateInfoMSFT.validate(locateInfo);
        }
        return $.LocateSceneComponentsMSFT(__functionAddress, scene.address(), locateInfo, locations);
    }

    /** {@code XrResult xrLocateSceneComponentsMSFT(XrSceneMSFT scene, XrSceneComponentsLocateInfoMSFT const * locateInfo, XrSceneComponentLocationsMSFT * locations)} */
    public static @NativeType("XrResult") int xrLocateSceneComponentsMSFT(XrSceneMSFT scene, @NativeType("XrSceneComponentsLocateInfoMSFT const *") XrSceneComponentsLocateInfoMSFT locateInfo, @NativeType("XrSceneComponentLocationsMSFT *") XrSceneComponentLocationsMSFT locations) {
        return nxrLocateSceneComponentsMSFT(scene, locateInfo.address(), locations.address());
    }

    // --- [ xrGetSceneMeshBuffersMSFT ] ---

    /** {@code XrResult xrGetSceneMeshBuffersMSFT(XrSceneMSFT scene, XrSceneMeshBuffersGetInfoMSFT const * getInfo, XrSceneMeshBuffersMSFT * buffers)} */
    public static int nxrGetSceneMeshBuffersMSFT(XrSceneMSFT scene, long getInfo, long buffers) {
        var __functionAddress = scene.capabilities().xrGetSceneMeshBuffersMSFT;
        return $.GetSceneMeshBuffersMSFT(__functionAddress, scene.address(), getInfo, buffers);
    }

    /** {@code XrResult xrGetSceneMeshBuffersMSFT(XrSceneMSFT scene, XrSceneMeshBuffersGetInfoMSFT const * getInfo, XrSceneMeshBuffersMSFT * buffers)} */
    public static @NativeType("XrResult") int xrGetSceneMeshBuffersMSFT(XrSceneMSFT scene, @NativeType("XrSceneMeshBuffersGetInfoMSFT const *") XrSceneMeshBuffersGetInfoMSFT getInfo, @NativeType("XrSceneMeshBuffersMSFT *") XrSceneMeshBuffersMSFT buffers) {
        return nxrGetSceneMeshBuffersMSFT(scene, getInfo.address(), buffers.address());
    }

}