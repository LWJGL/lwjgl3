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

public class MLWorldMeshDetection {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateWorldMeshDetectorML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long detector);
        int DestroyWorldMeshDetectorML(MemorySegment __functionAddress, @FFMPointer long detector);
        int RequestWorldMeshStateAsyncML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long stateRequest, @FFMPointer long future);
        int RequestWorldMeshStateCompleteML(MemorySegment __functionAddress, @FFMPointer long detector, long future, @FFMPointer long completion);
        int GetWorldMeshBufferRecommendSizeML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long sizeInfo, @FFMPointer long size);
        int AllocateWorldMeshBufferML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long size, @FFMPointer long buffer);
        int FreeWorldMeshBufferML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long buffer);
        int RequestWorldMeshAsyncML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long getInfo, @FFMPointer long buffer, @FFMPointer long future);
        int RequestWorldMeshCompleteML(MemorySegment __functionAddress, @FFMPointer long detector, @FFMPointer long completionInfo, long future, @FFMPointer long completion);
    }

    public static final int XR_ML_world_mesh_detection_SPEC_VERSION = 1;

    public static final String XR_ML_WORLD_MESH_DETECTION_EXTENSION_NAME = "XR_ML_world_mesh_detection";

    public static final int XR_OBJECT_TYPE_WORLD_MESH_DETECTOR_ML = 1000474000;

    public static final int
        XR_ERROR_WORLD_MESH_DETECTOR_PERMISSION_DENIED_ML   = -1000474000,
        XR_ERROR_WORLD_MESH_DETECTOR_SPACE_NOT_LOCATABLE_ML = -1000474001;

    public static final int
        XR_TYPE_WORLD_MESH_DETECTOR_CREATE_INFO_ML         = 1000474001,
        XR_TYPE_WORLD_MESH_STATE_REQUEST_INFO_ML           = 1000474002,
        XR_TYPE_WORLD_MESH_BLOCK_STATE_ML                  = 1000474003,
        XR_TYPE_WORLD_MESH_STATE_REQUEST_COMPLETION_ML     = 1000474004,
        XR_TYPE_WORLD_MESH_BUFFER_RECOMMENDED_SIZE_INFO_ML = 1000474005,
        XR_TYPE_WORLD_MESH_BUFFER_SIZE_ML                  = 1000474006,
        XR_TYPE_WORLD_MESH_BUFFER_ML                       = 1000474007,
        XR_TYPE_WORLD_MESH_BLOCK_REQUEST_ML                = 1000474008,
        XR_TYPE_WORLD_MESH_GET_INFO_ML                     = 1000474009,
        XR_TYPE_WORLD_MESH_BLOCK_ML                        = 1000474010,
        XR_TYPE_WORLD_MESH_REQUEST_COMPLETION_ML           = 1000474011,
        XR_TYPE_WORLD_MESH_REQUEST_COMPLETION_INFO_ML      = 1000474012;

    public static final long
        XR_WORLD_MESH_DETECTOR_POINT_CLOUD_BIT_ML        = 0x1L,
        XR_WORLD_MESH_DETECTOR_COMPUTE_NORMALS_BIT_ML    = 0x2L,
        XR_WORLD_MESH_DETECTOR_COMPUTE_CONFIDENCE_BIT_ML = 0x4L,
        XR_WORLD_MESH_DETECTOR_PLANARIZE_BIT_ML          = 0x8L,
        XR_WORLD_MESH_DETECTOR_REMOVE_MESH_SKIRT_BIT_ML  = 0x10L,
        XR_WORLD_MESH_DETECTOR_INDEX_ORDER_CW_BIT_ML     = 0x20L;

    public static final int
        XR_WORLD_MESH_DETECTOR_LOD_MINIMUM_ML = 0,
        XR_WORLD_MESH_DETECTOR_LOD_MEDIUM_ML  = 1,
        XR_WORLD_MESH_DETECTOR_LOD_MAXIMUM_ML = 2;

    public static final int
        XR_WORLD_MESH_BLOCK_STATUS_NEW_ML       = 0,
        XR_WORLD_MESH_BLOCK_STATUS_UPDATED_ML   = 1,
        XR_WORLD_MESH_BLOCK_STATUS_DELETED_ML   = 2,
        XR_WORLD_MESH_BLOCK_STATUS_UNCHANGED_ML = 3;

    public static final int
        XR_WORLD_MESH_BLOCK_RESULT_SUCCESS_ML        = 0,
        XR_WORLD_MESH_BLOCK_RESULT_FAILED_ML         = 1,
        XR_WORLD_MESH_BLOCK_RESULT_PENDING_ML        = 2,
        XR_WORLD_MESH_BLOCK_RESULT_PARTIAL_UPDATE_ML = 3;

    protected MLWorldMeshDetection() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateWorldMeshDetectorML ] ---

    /** {@code XrResult xrCreateWorldMeshDetectorML(XrSession session, XrWorldMeshDetectorCreateInfoML const * createInfo, XrWorldMeshDetectorML * detector)} */
    public static int nxrCreateWorldMeshDetectorML(XrSession session, long createInfo, long detector) {
        var __functionAddress = session.capabilities().xrCreateWorldMeshDetectorML;
        return $.CreateWorldMeshDetectorML(__functionAddress, session.address(), createInfo, detector);
    }

    /** {@code XrResult xrCreateWorldMeshDetectorML(XrSession session, XrWorldMeshDetectorCreateInfoML const * createInfo, XrWorldMeshDetectorML * detector)} */
    public static @NativeType("XrResult") int xrCreateWorldMeshDetectorML(XrSession session, @NativeType("XrWorldMeshDetectorCreateInfoML const *") XrWorldMeshDetectorCreateInfoML createInfo, @NativeType("XrWorldMeshDetectorML *") PointerBuffer detector) {
        if (CHECKS) {
            check(detector, 1);
        }
        return nxrCreateWorldMeshDetectorML(session, createInfo.address(), memAddress(detector));
    }

    // --- [ xrDestroyWorldMeshDetectorML ] ---

    /** {@code XrResult xrDestroyWorldMeshDetectorML(XrWorldMeshDetectorML detector)} */
    public static @NativeType("XrResult") int xrDestroyWorldMeshDetectorML(XrWorldMeshDetectorML detector) {
        var __functionAddress = detector.capabilities().xrDestroyWorldMeshDetectorML;
        return $.DestroyWorldMeshDetectorML(__functionAddress, detector.address());
    }

    // --- [ xrRequestWorldMeshStateAsyncML ] ---

    /** {@code XrResult xrRequestWorldMeshStateAsyncML(XrWorldMeshDetectorML detector, XrWorldMeshStateRequestInfoML const * stateRequest, XrFutureEXT * future)} */
    public static int nxrRequestWorldMeshStateAsyncML(XrWorldMeshDetectorML detector, long stateRequest, long future) {
        var __functionAddress = detector.capabilities().xrRequestWorldMeshStateAsyncML;
        if (CHECKS) {
            XrWorldMeshStateRequestInfoML.validate(stateRequest);
        }
        return $.RequestWorldMeshStateAsyncML(__functionAddress, detector.address(), stateRequest, future);
    }

    /** {@code XrResult xrRequestWorldMeshStateAsyncML(XrWorldMeshDetectorML detector, XrWorldMeshStateRequestInfoML const * stateRequest, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrRequestWorldMeshStateAsyncML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshStateRequestInfoML const *") XrWorldMeshStateRequestInfoML stateRequest, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrRequestWorldMeshStateAsyncML(detector, stateRequest.address(), memAddress(future));
    }

    // --- [ xrRequestWorldMeshStateCompleteML ] ---

    /** {@code XrResult xrRequestWorldMeshStateCompleteML(XrWorldMeshDetectorML detector, XrFutureEXT future, XrWorldMeshStateRequestCompletionML * completion)} */
    public static int nxrRequestWorldMeshStateCompleteML(XrWorldMeshDetectorML detector, long future, long completion) {
        var __functionAddress = detector.capabilities().xrRequestWorldMeshStateCompleteML;
        return $.RequestWorldMeshStateCompleteML(__functionAddress, detector.address(), future, completion);
    }

    /** {@code XrResult xrRequestWorldMeshStateCompleteML(XrWorldMeshDetectorML detector, XrFutureEXT future, XrWorldMeshStateRequestCompletionML * completion)} */
    public static @NativeType("XrResult") int xrRequestWorldMeshStateCompleteML(XrWorldMeshDetectorML detector, @NativeType("XrFutureEXT") long future, @NativeType("XrWorldMeshStateRequestCompletionML *") XrWorldMeshStateRequestCompletionML completion) {
        return nxrRequestWorldMeshStateCompleteML(detector, future, completion.address());
    }

    // --- [ xrGetWorldMeshBufferRecommendSizeML ] ---

    /** {@code XrResult xrGetWorldMeshBufferRecommendSizeML(XrWorldMeshDetectorML detector, XrWorldMeshBufferRecommendedSizeInfoML const * sizeInfo, XrWorldMeshBufferSizeML * size)} */
    public static int nxrGetWorldMeshBufferRecommendSizeML(XrWorldMeshDetectorML detector, long sizeInfo, long size) {
        var __functionAddress = detector.capabilities().xrGetWorldMeshBufferRecommendSizeML;
        return $.GetWorldMeshBufferRecommendSizeML(__functionAddress, detector.address(), sizeInfo, size);
    }

    /** {@code XrResult xrGetWorldMeshBufferRecommendSizeML(XrWorldMeshDetectorML detector, XrWorldMeshBufferRecommendedSizeInfoML const * sizeInfo, XrWorldMeshBufferSizeML * size)} */
    public static @NativeType("XrResult") int xrGetWorldMeshBufferRecommendSizeML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshBufferRecommendedSizeInfoML const *") XrWorldMeshBufferRecommendedSizeInfoML sizeInfo, @NativeType("XrWorldMeshBufferSizeML *") XrWorldMeshBufferSizeML size) {
        return nxrGetWorldMeshBufferRecommendSizeML(detector, sizeInfo.address(), size.address());
    }

    // --- [ xrAllocateWorldMeshBufferML ] ---

    /** {@code XrResult xrAllocateWorldMeshBufferML(XrWorldMeshDetectorML detector, XrWorldMeshBufferSizeML const * size, XrWorldMeshBufferML * buffer)} */
    public static int nxrAllocateWorldMeshBufferML(XrWorldMeshDetectorML detector, long size, long buffer) {
        var __functionAddress = detector.capabilities().xrAllocateWorldMeshBufferML;
        return $.AllocateWorldMeshBufferML(__functionAddress, detector.address(), size, buffer);
    }

    /** {@code XrResult xrAllocateWorldMeshBufferML(XrWorldMeshDetectorML detector, XrWorldMeshBufferSizeML const * size, XrWorldMeshBufferML * buffer)} */
    public static @NativeType("XrResult") int xrAllocateWorldMeshBufferML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshBufferSizeML const *") XrWorldMeshBufferSizeML size, @NativeType("XrWorldMeshBufferML *") XrWorldMeshBufferML buffer) {
        return nxrAllocateWorldMeshBufferML(detector, size.address(), buffer.address());
    }

    // --- [ xrFreeWorldMeshBufferML ] ---

    /** {@code XrResult xrFreeWorldMeshBufferML(XrWorldMeshDetectorML detector, XrWorldMeshBufferML const * buffer)} */
    public static int nxrFreeWorldMeshBufferML(XrWorldMeshDetectorML detector, long buffer) {
        var __functionAddress = detector.capabilities().xrFreeWorldMeshBufferML;
        if (CHECKS) {
            XrWorldMeshBufferML.validate(buffer);
        }
        return $.FreeWorldMeshBufferML(__functionAddress, detector.address(), buffer);
    }

    /** {@code XrResult xrFreeWorldMeshBufferML(XrWorldMeshDetectorML detector, XrWorldMeshBufferML const * buffer)} */
    public static @NativeType("XrResult") int xrFreeWorldMeshBufferML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshBufferML const *") XrWorldMeshBufferML buffer) {
        return nxrFreeWorldMeshBufferML(detector, buffer.address());
    }

    // --- [ xrRequestWorldMeshAsyncML ] ---

    /** {@code XrResult xrRequestWorldMeshAsyncML(XrWorldMeshDetectorML detector, XrWorldMeshGetInfoML const * getInfo, XrWorldMeshBufferML * buffer, XrFutureEXT * future)} */
    public static int nxrRequestWorldMeshAsyncML(XrWorldMeshDetectorML detector, long getInfo, long buffer, long future) {
        var __functionAddress = detector.capabilities().xrRequestWorldMeshAsyncML;
        if (CHECKS) {
            XrWorldMeshGetInfoML.validate(getInfo);
        }
        return $.RequestWorldMeshAsyncML(__functionAddress, detector.address(), getInfo, buffer, future);
    }

    /** {@code XrResult xrRequestWorldMeshAsyncML(XrWorldMeshDetectorML detector, XrWorldMeshGetInfoML const * getInfo, XrWorldMeshBufferML * buffer, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrRequestWorldMeshAsyncML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshGetInfoML const *") XrWorldMeshGetInfoML getInfo, @NativeType("XrWorldMeshBufferML *") XrWorldMeshBufferML buffer, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrRequestWorldMeshAsyncML(detector, getInfo.address(), buffer.address(), memAddress(future));
    }

    // --- [ xrRequestWorldMeshCompleteML ] ---

    /** {@code XrResult xrRequestWorldMeshCompleteML(XrWorldMeshDetectorML detector, XrWorldMeshRequestCompletionInfoML const * completionInfo, XrFutureEXT future, XrWorldMeshRequestCompletionML * completion)} */
    public static int nxrRequestWorldMeshCompleteML(XrWorldMeshDetectorML detector, long completionInfo, long future, long completion) {
        var __functionAddress = detector.capabilities().xrRequestWorldMeshCompleteML;
        if (CHECKS) {
            XrWorldMeshRequestCompletionInfoML.validate(completionInfo);
        }
        return $.RequestWorldMeshCompleteML(__functionAddress, detector.address(), completionInfo, future, completion);
    }

    /** {@code XrResult xrRequestWorldMeshCompleteML(XrWorldMeshDetectorML detector, XrWorldMeshRequestCompletionInfoML const * completionInfo, XrFutureEXT future, XrWorldMeshRequestCompletionML * completion)} */
    public static @NativeType("XrResult") int xrRequestWorldMeshCompleteML(XrWorldMeshDetectorML detector, @NativeType("XrWorldMeshRequestCompletionInfoML const *") XrWorldMeshRequestCompletionInfoML completionInfo, @NativeType("XrFutureEXT") long future, @NativeType("XrWorldMeshRequestCompletionML *") XrWorldMeshRequestCompletionML completion) {
        return nxrRequestWorldMeshCompleteML(detector, completionInfo.address(), future, completion.address());
    }

}