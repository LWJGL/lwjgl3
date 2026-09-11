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

public class BDSpatialAnchor {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreateSpatialAnchorAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int CreateSpatialAnchorCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
        int PersistSpatialAnchorAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int PersistSpatialAnchorCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
        int UnpersistSpatialAnchorAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int UnpersistSpatialAnchorCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
    }

    public static final int XR_BD_spatial_anchor_SPEC_VERSION = 2;

    public static final String XR_BD_SPATIAL_ANCHOR_EXTENSION_NAME = "XR_BD_spatial_anchor";

    public static final int XR_ERROR_SPATIAL_ANCHOR_NOT_FOUND_BD = -1000390000;

    public static final int
        XR_TYPE_SYSTEM_SPATIAL_ANCHOR_PROPERTIES_BD = 1000390000,
        XR_TYPE_SPATIAL_ANCHOR_CREATE_INFO_BD       = 1000390001,
        XR_TYPE_SPATIAL_ANCHOR_CREATE_COMPLETION_BD = 1000390002,
        XR_TYPE_SPATIAL_ANCHOR_PERSIST_INFO_BD      = 1000390003,
        XR_TYPE_SPATIAL_ANCHOR_UNPERSIST_INFO_BD    = 1000390004;

    public static final int XR_SENSE_DATA_PROVIDER_TYPE_ANCHOR_BD = 1000390000;

    public static final int XR_PERSISTENCE_LOCATION_LOCAL_BD = 0;

    protected BDSpatialAnchor() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialAnchorAsyncBD ] ---

    /** {@code XrResult xrCreateSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorCreateInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrCreateSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrCreateSpatialAnchorAsyncBD;
        if (CHECKS) {
            XrSpatialAnchorCreateInfoBD.validate(info);
        }
        return $.CreateSpatialAnchorAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrCreateSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorCreateInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSpatialAnchorCreateInfoBD const *") XrSpatialAnchorCreateInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateSpatialAnchorAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrCreateSpatialAnchorCompleteBD ] ---

    /** {@code XrResult xrCreateSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrSpatialAnchorCreateCompletionBD * completion)} */
    public static int nxrCreateSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrCreateSpatialAnchorCompleteBD;
        return $.CreateSpatialAnchorCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrCreateSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrSpatialAnchorCreateCompletionBD * completion)} */
    public static @NativeType("XrResult") int xrCreateSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrSpatialAnchorCreateCompletionBD *") XrSpatialAnchorCreateCompletionBD completion) {
        return nxrCreateSpatialAnchorCompleteBD(provider, future, completion.address());
    }

    // --- [ xrPersistSpatialAnchorAsyncBD ] ---

    /** {@code XrResult xrPersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorPersistInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrPersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrPersistSpatialAnchorAsyncBD;
        if (CHECKS) {
            XrSpatialAnchorPersistInfoBD.validate(info);
        }
        return $.PersistSpatialAnchorAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrPersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorPersistInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrPersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSpatialAnchorPersistInfoBD const *") XrSpatialAnchorPersistInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrPersistSpatialAnchorAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrPersistSpatialAnchorCompleteBD ] ---

    /** {@code XrResult xrPersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static int nxrPersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrPersistSpatialAnchorCompleteBD;
        return $.PersistSpatialAnchorCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrPersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrPersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrFutureCompletionEXT *") XrFutureCompletionEXT completion) {
        return nxrPersistSpatialAnchorCompleteBD(provider, future, completion.address());
    }

    // --- [ xrUnpersistSpatialAnchorAsyncBD ] ---

    /** {@code XrResult xrUnpersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorUnpersistInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrUnpersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrUnpersistSpatialAnchorAsyncBD;
        if (CHECKS) {
            XrSpatialAnchorUnpersistInfoBD.validate(info);
        }
        return $.UnpersistSpatialAnchorAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrUnpersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorUnpersistInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrUnpersistSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSpatialAnchorUnpersistInfoBD const *") XrSpatialAnchorUnpersistInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrUnpersistSpatialAnchorAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrUnpersistSpatialAnchorCompleteBD ] ---

    /** {@code XrResult xrUnpersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static int nxrUnpersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrUnpersistSpatialAnchorCompleteBD;
        return $.UnpersistSpatialAnchorCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrUnpersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrUnpersistSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrFutureCompletionEXT *") XrFutureCompletionEXT completion) {
        return nxrUnpersistSpatialAnchorCompleteBD(provider, future, completion.address());
    }

}