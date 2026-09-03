/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.JNI.*;

public class SONYHdrMetadata {

    public static final int XR_SONY_hdr_metadata_SPEC_VERSION = 1;

    public static final String XR_SONY_HDR_METADATA_EXTENSION_NAME = "XR_SONY_hdr_metadata";

    public static final int XR_TYPE_HDR_METADATA_SONY = 1000777000;

    protected SONYHdrMetadata() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetHdrMetadataSONY ] ---

    /** {@code XrResult xrSetHdrMetadataSONY(XrSwapchain swapchain, XrHdrMetadataSONY const * hdrMetadata)} */
    public static int nxrSetHdrMetadataSONY(XrSwapchain swapchain, long hdrMetadata) {
        long __functionAddress = swapchain.getCapabilities().xrSetHdrMetadataSONY;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPI(swapchain.address(), hdrMetadata, __functionAddress);
    }

    /** {@code XrResult xrSetHdrMetadataSONY(XrSwapchain swapchain, XrHdrMetadataSONY const * hdrMetadata)} */
    @NativeType("XrResult")
    public static int xrSetHdrMetadataSONY(XrSwapchain swapchain, @NativeType("XrHdrMetadataSONY const *") XrHdrMetadataSONY hdrMetadata) {
        return nxrSetHdrMetadataSONY(swapchain, hdrMetadata.address());
    }

}