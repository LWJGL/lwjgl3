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

public class BDSpatialAnchorSharing {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ShareSpatialAnchorAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int ShareSpatialAnchorCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
        int DownloadSharedSpatialAnchorAsyncBD(MemorySegment __functionAddress, @FFMPointer long provider, @FFMPointer long info, @FFMPointer long future);
        int DownloadSharedSpatialAnchorCompleteBD(MemorySegment __functionAddress, @FFMPointer long provider, long future, @FFMPointer long completion);
    }

    public static final int XR_BD_spatial_anchor_sharing_SPEC_VERSION = 2;

    public static final String XR_BD_SPATIAL_ANCHOR_SHARING_EXTENSION_NAME = "XR_BD_spatial_anchor_sharing";

    public static final int
        XR_ERROR_SPATIAL_ANCHOR_SHARING_NETWORK_TIMEOUT_BD        = -1000391000,
        XR_ERROR_SPATIAL_ANCHOR_SHARING_AUTHENTICATION_FAILURE_BD = -1000391001,
        XR_ERROR_SPATIAL_ANCHOR_SHARING_NETWORK_FAILURE_BD        = -1000391002,
        XR_ERROR_SPATIAL_ANCHOR_SHARING_LOCALIZATION_FAIL_BD      = -1000391003,
        XR_ERROR_SPATIAL_ANCHOR_SHARING_MAP_INSUFFICIENT_BD       = -1000391004;

    public static final int
        XR_TYPE_SYSTEM_SPATIAL_ANCHOR_SHARING_PROPERTIES_BD = 1000391000,
        XR_TYPE_SPATIAL_ANCHOR_SHARE_INFO_BD                = 1000391001,
        XR_TYPE_SHARED_SPATIAL_ANCHOR_DOWNLOAD_INFO_BD      = 1000391002;

    protected BDSpatialAnchorSharing() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrShareSpatialAnchorAsyncBD ] ---

    /** {@code XrResult xrShareSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorShareInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrShareSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrShareSpatialAnchorAsyncBD;
        if (CHECKS) {
            XrSpatialAnchorShareInfoBD.validate(info);
        }
        return $.ShareSpatialAnchorAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrShareSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSpatialAnchorShareInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrShareSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSpatialAnchorShareInfoBD const *") XrSpatialAnchorShareInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrShareSpatialAnchorAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrShareSpatialAnchorCompleteBD ] ---

    /** {@code XrResult xrShareSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static int nxrShareSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrShareSpatialAnchorCompleteBD;
        return $.ShareSpatialAnchorCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrShareSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrShareSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrFutureCompletionEXT *") XrFutureCompletionEXT completion) {
        return nxrShareSpatialAnchorCompleteBD(provider, future, completion.address());
    }

    // --- [ xrDownloadSharedSpatialAnchorAsyncBD ] ---

    /** {@code XrResult xrDownloadSharedSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSharedSpatialAnchorDownloadInfoBD const * info, XrFutureEXT * future)} */
    public static int nxrDownloadSharedSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, long info, long future) {
        var __functionAddress = provider.capabilities().xrDownloadSharedSpatialAnchorAsyncBD;
        return $.DownloadSharedSpatialAnchorAsyncBD(__functionAddress, provider.address(), info, future);
    }

    /** {@code XrResult xrDownloadSharedSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, XrSharedSpatialAnchorDownloadInfoBD const * info, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrDownloadSharedSpatialAnchorAsyncBD(XrSenseDataProviderBD provider, @NativeType("XrSharedSpatialAnchorDownloadInfoBD const *") XrSharedSpatialAnchorDownloadInfoBD info, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrDownloadSharedSpatialAnchorAsyncBD(provider, info.address(), memAddress(future));
    }

    // --- [ xrDownloadSharedSpatialAnchorCompleteBD ] ---

    /** {@code XrResult xrDownloadSharedSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static int nxrDownloadSharedSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, long future, long completion) {
        var __functionAddress = provider.capabilities().xrDownloadSharedSpatialAnchorCompleteBD;
        return $.DownloadSharedSpatialAnchorCompleteBD(__functionAddress, provider.address(), future, completion);
    }

    /** {@code XrResult xrDownloadSharedSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, XrFutureEXT future, XrFutureCompletionEXT * completion)} */
    public static @NativeType("XrResult") int xrDownloadSharedSpatialAnchorCompleteBD(XrSenseDataProviderBD provider, @NativeType("XrFutureEXT") long future, @NativeType("XrFutureCompletionEXT *") XrFutureCompletionEXT completion) {
        return nxrDownloadSharedSpatialAnchorCompleteBD(provider, future, completion.address());
    }

}