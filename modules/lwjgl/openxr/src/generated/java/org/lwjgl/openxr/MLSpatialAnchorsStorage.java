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

public class MLSpatialAnchorsStorage {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorsStorageML(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long storage);
        int DestroySpatialAnchorsStorageML(MemorySegment __functionAddress, @FFMPointer long storage);
        int QuerySpatialAnchorsAsyncML(MemorySegment __functionAddress, @FFMPointer long storage, @FFMPointer long queryInfo, @FFMPointer long future);
        int QuerySpatialAnchorsCompleteML(MemorySegment __functionAddress, @FFMPointer long storage, long future, @FFMPointer long completion);
        int PublishSpatialAnchorsAsyncML(MemorySegment __functionAddress, @FFMPointer long storage, @FFMPointer long publishInfo, @FFMPointer long future);
        int PublishSpatialAnchorsCompleteML(MemorySegment __functionAddress, @FFMPointer long storage, long future, @FFMPointer long completion);
        int DeleteSpatialAnchorsAsyncML(MemorySegment __functionAddress, @FFMPointer long storage, @FFMPointer long deleteInfo, @FFMPointer long future);
        int DeleteSpatialAnchorsCompleteML(MemorySegment __functionAddress, @FFMPointer long storage, long future, @FFMPointer long completion);
        int UpdateSpatialAnchorsExpirationAsyncML(MemorySegment __functionAddress, @FFMPointer long storage, @FFMPointer long updateInfo, @FFMPointer long future);
        int UpdateSpatialAnchorsExpirationCompleteML(MemorySegment __functionAddress, @FFMPointer long storage, long future, @FFMPointer long completion);
    }

    public static final int XR_ML_spatial_anchors_storage_SPEC_VERSION = 1;

    public static final String XR_ML_SPATIAL_ANCHORS_STORAGE_EXTENSION_NAME = "XR_ML_spatial_anchors_storage";

    public static final int XR_OBJECT_TYPE_SPATIAL_ANCHORS_STORAGE_ML = 1000141000;

    public static final int XR_ERROR_SPATIAL_ANCHORS_ANCHOR_NOT_FOUND_ML = -1000141000;

    public static final int
        XR_TYPE_SPATIAL_ANCHORS_CREATE_STORAGE_INFO_ML                  = 1000141000,
        XR_TYPE_SPATIAL_ANCHORS_QUERY_INFO_RADIUS_ML                    = 1000141001,
        XR_TYPE_SPATIAL_ANCHORS_QUERY_COMPLETION_ML                     = 1000141002,
        XR_TYPE_SPATIAL_ANCHORS_CREATE_INFO_FROM_UUIDS_ML               = 1000141003,
        XR_TYPE_SPATIAL_ANCHORS_PUBLISH_INFO_ML                         = 1000141004,
        XR_TYPE_SPATIAL_ANCHORS_PUBLISH_COMPLETION_ML                   = 1000141005,
        XR_TYPE_SPATIAL_ANCHORS_DELETE_INFO_ML                          = 1000141006,
        XR_TYPE_SPATIAL_ANCHORS_DELETE_COMPLETION_ML                    = 1000141007,
        XR_TYPE_SPATIAL_ANCHORS_UPDATE_EXPIRATION_INFO_ML               = 1000141008,
        XR_TYPE_SPATIAL_ANCHORS_UPDATE_EXPIRATION_COMPLETION_ML         = 1000141009,
        XR_TYPE_SPATIAL_ANCHORS_PUBLISH_COMPLETION_DETAILS_ML           = 1000141010,
        XR_TYPE_SPATIAL_ANCHORS_DELETE_COMPLETION_DETAILS_ML            = 1000141011,
        XR_TYPE_SPATIAL_ANCHORS_UPDATE_EXPIRATION_COMPLETION_DETAILS_ML = 1000141012;

    protected MLSpatialAnchorsStorage() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorsStorageML ] ---

    /** {@code XrResult xrCreateSpatialAnchorsStorageML(XrSession session, XrSpatialAnchorsCreateStorageInfoML const * createInfo, XrSpatialAnchorsStorageML * storage)} */
    public static int nxrCreateSpatialAnchorsStorageML(XrSession session, long createInfo, long storage) {
        var __functionAddress = session.capabilities().xrCreateSpatialAnchorsStorageML;
        return $.CreateSpatialAnchorsStorageML(__functionAddress, session.address(), createInfo, storage);
    }

    /** {@code XrResult xrCreateSpatialAnchorsStorageML(XrSession session, XrSpatialAnchorsCreateStorageInfoML const * createInfo, XrSpatialAnchorsStorageML * storage)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorsStorageML(XrSession session, @NativeType("XrSpatialAnchorsCreateStorageInfoML const *") XrSpatialAnchorsCreateStorageInfoML createInfo, @NativeType("XrSpatialAnchorsStorageML *") PointerBuffer storage) {
        if (CHECKS) {
            check(storage, 1);
        }
        return nxrCreateSpatialAnchorsStorageML(session, createInfo.address(), memAddress(storage));
    }

    // --- [ xrDestroySpatialAnchorsStorageML ] ---

    /** {@code XrResult xrDestroySpatialAnchorsStorageML(XrSpatialAnchorsStorageML storage)} */
    public static @NativeType("XrResult") int xrDestroySpatialAnchorsStorageML(XrSpatialAnchorsStorageML storage) {
        var __functionAddress = storage.capabilities().xrDestroySpatialAnchorsStorageML;
        return $.DestroySpatialAnchorsStorageML(__functionAddress, storage.address());
    }

    // --- [ xrQuerySpatialAnchorsAsyncML ] ---

    /** {@code XrResult xrQuerySpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsQueryInfoBaseHeaderML const * queryInfo, XrFutureEXT * future)} */
    public static int nxrQuerySpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, long queryInfo, long future) {
        var __functionAddress = storage.capabilities().xrQuerySpatialAnchorsAsyncML;
        return $.QuerySpatialAnchorsAsyncML(__functionAddress, storage.address(), queryInfo, future);
    }

    /** {@code XrResult xrQuerySpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsQueryInfoBaseHeaderML const * queryInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrQuerySpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, @NativeType("XrSpatialAnchorsQueryInfoBaseHeaderML const *") XrSpatialAnchorsQueryInfoBaseHeaderML queryInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrQuerySpatialAnchorsAsyncML(storage, queryInfo.address(), memAddress(future));
    }

    // --- [ xrQuerySpatialAnchorsCompleteML ] ---

    /** {@code XrResult xrQuerySpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsQueryCompletionML * completion)} */
    public static int nxrQuerySpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, long future, long completion) {
        var __functionAddress = storage.capabilities().xrQuerySpatialAnchorsCompleteML;
        return $.QuerySpatialAnchorsCompleteML(__functionAddress, storage.address(), future, completion);
    }

    /** {@code XrResult xrQuerySpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsQueryCompletionML * completion)} */
    public static @NativeType("XrResult") int xrQuerySpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, @NativeType("XrFutureEXT") long future, @NativeType("XrSpatialAnchorsQueryCompletionML *") XrSpatialAnchorsQueryCompletionML completion) {
        return nxrQuerySpatialAnchorsCompleteML(storage, future, completion.address());
    }

    // --- [ xrPublishSpatialAnchorsAsyncML ] ---

    /** {@code XrResult xrPublishSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsPublishInfoML const * publishInfo, XrFutureEXT * future)} */
    public static int nxrPublishSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, long publishInfo, long future) {
        var __functionAddress = storage.capabilities().xrPublishSpatialAnchorsAsyncML;
        if (CHECKS) {
            XrSpatialAnchorsPublishInfoML.validate(publishInfo);
        }
        return $.PublishSpatialAnchorsAsyncML(__functionAddress, storage.address(), publishInfo, future);
    }

    /** {@code XrResult xrPublishSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsPublishInfoML const * publishInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrPublishSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, @NativeType("XrSpatialAnchorsPublishInfoML const *") XrSpatialAnchorsPublishInfoML publishInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrPublishSpatialAnchorsAsyncML(storage, publishInfo.address(), memAddress(future));
    }

    // --- [ xrPublishSpatialAnchorsCompleteML ] ---

    /** {@code XrResult xrPublishSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsPublishCompletionML * completion)} */
    public static int nxrPublishSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, long future, long completion) {
        var __functionAddress = storage.capabilities().xrPublishSpatialAnchorsCompleteML;
        return $.PublishSpatialAnchorsCompleteML(__functionAddress, storage.address(), future, completion);
    }

    /** {@code XrResult xrPublishSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsPublishCompletionML * completion)} */
    public static @NativeType("XrResult") int xrPublishSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, @NativeType("XrFutureEXT") long future, @NativeType("XrSpatialAnchorsPublishCompletionML *") XrSpatialAnchorsPublishCompletionML completion) {
        return nxrPublishSpatialAnchorsCompleteML(storage, future, completion.address());
    }

    // --- [ xrDeleteSpatialAnchorsAsyncML ] ---

    /** {@code XrResult xrDeleteSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsDeleteInfoML const * deleteInfo, XrFutureEXT * future)} */
    public static int nxrDeleteSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, long deleteInfo, long future) {
        var __functionAddress = storage.capabilities().xrDeleteSpatialAnchorsAsyncML;
        if (CHECKS) {
            XrSpatialAnchorsDeleteInfoML.validate(deleteInfo);
        }
        return $.DeleteSpatialAnchorsAsyncML(__functionAddress, storage.address(), deleteInfo, future);
    }

    /** {@code XrResult xrDeleteSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsDeleteInfoML const * deleteInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrDeleteSpatialAnchorsAsyncML(XrSpatialAnchorsStorageML storage, @NativeType("XrSpatialAnchorsDeleteInfoML const *") XrSpatialAnchorsDeleteInfoML deleteInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrDeleteSpatialAnchorsAsyncML(storage, deleteInfo.address(), memAddress(future));
    }

    // --- [ xrDeleteSpatialAnchorsCompleteML ] ---

    /** {@code XrResult xrDeleteSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsDeleteCompletionML * completion)} */
    public static int nxrDeleteSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, long future, long completion) {
        var __functionAddress = storage.capabilities().xrDeleteSpatialAnchorsCompleteML;
        return $.DeleteSpatialAnchorsCompleteML(__functionAddress, storage.address(), future, completion);
    }

    /** {@code XrResult xrDeleteSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsDeleteCompletionML * completion)} */
    public static @NativeType("XrResult") int xrDeleteSpatialAnchorsCompleteML(XrSpatialAnchorsStorageML storage, @NativeType("XrFutureEXT") long future, @NativeType("XrSpatialAnchorsDeleteCompletionML *") XrSpatialAnchorsDeleteCompletionML completion) {
        return nxrDeleteSpatialAnchorsCompleteML(storage, future, completion.address());
    }

    // --- [ xrUpdateSpatialAnchorsExpirationAsyncML ] ---

    /** {@code XrResult xrUpdateSpatialAnchorsExpirationAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsUpdateExpirationInfoML const * updateInfo, XrFutureEXT * future)} */
    public static int nxrUpdateSpatialAnchorsExpirationAsyncML(XrSpatialAnchorsStorageML storage, long updateInfo, long future) {
        var __functionAddress = storage.capabilities().xrUpdateSpatialAnchorsExpirationAsyncML;
        if (CHECKS) {
            XrSpatialAnchorsUpdateExpirationInfoML.validate(updateInfo);
        }
        return $.UpdateSpatialAnchorsExpirationAsyncML(__functionAddress, storage.address(), updateInfo, future);
    }

    /** {@code XrResult xrUpdateSpatialAnchorsExpirationAsyncML(XrSpatialAnchorsStorageML storage, XrSpatialAnchorsUpdateExpirationInfoML const * updateInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrUpdateSpatialAnchorsExpirationAsyncML(XrSpatialAnchorsStorageML storage, @NativeType("XrSpatialAnchorsUpdateExpirationInfoML const *") XrSpatialAnchorsUpdateExpirationInfoML updateInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrUpdateSpatialAnchorsExpirationAsyncML(storage, updateInfo.address(), memAddress(future));
    }

    // --- [ xrUpdateSpatialAnchorsExpirationCompleteML ] ---

    /** {@code XrResult xrUpdateSpatialAnchorsExpirationCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsUpdateExpirationCompletionML * completion)} */
    public static int nxrUpdateSpatialAnchorsExpirationCompleteML(XrSpatialAnchorsStorageML storage, long future, long completion) {
        var __functionAddress = storage.capabilities().xrUpdateSpatialAnchorsExpirationCompleteML;
        return $.UpdateSpatialAnchorsExpirationCompleteML(__functionAddress, storage.address(), future, completion);
    }

    /** {@code XrResult xrUpdateSpatialAnchorsExpirationCompleteML(XrSpatialAnchorsStorageML storage, XrFutureEXT future, XrSpatialAnchorsUpdateExpirationCompletionML * completion)} */
    public static @NativeType("XrResult") int xrUpdateSpatialAnchorsExpirationCompleteML(XrSpatialAnchorsStorageML storage, @NativeType("XrFutureEXT") long future, @NativeType("XrSpatialAnchorsUpdateExpirationCompletionML *") XrSpatialAnchorsUpdateExpirationCompletionML completion) {
        return nxrUpdateSpatialAnchorsExpirationCompleteML(storage, future, completion.address());
    }

}