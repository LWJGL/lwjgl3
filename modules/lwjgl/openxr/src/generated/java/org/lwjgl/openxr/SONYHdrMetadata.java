/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class SONYHdrMetadata {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int SetHdrMetadataSONY(MemorySegment __functionAddress, @FFMPointer long swapchain, @FFMPointer long hdrMetadata);
    }

    public static final int XR_SONY_hdr_metadata_SPEC_VERSION = 1;

    public static final String XR_SONY_HDR_METADATA_EXTENSION_NAME = "XR_SONY_hdr_metadata";

    public static final int XR_TYPE_HDR_METADATA_SONY = 1000777000;

    protected SONYHdrMetadata() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrSetHdrMetadataSONY ] ---

    /** {@code XrResult xrSetHdrMetadataSONY(XrSwapchain swapchain, XrHdrMetadataSONY const * hdrMetadata)} */
    public static int nxrSetHdrMetadataSONY(XrSwapchain swapchain, long hdrMetadata) {
        var __functionAddress = swapchain.capabilities().xrSetHdrMetadataSONY;
        return $.SetHdrMetadataSONY(__functionAddress, swapchain.address(), hdrMetadata);
    }

    /** {@code XrResult xrSetHdrMetadataSONY(XrSwapchain swapchain, XrHdrMetadataSONY const * hdrMetadata)} */
    public static @NativeType("XrResult") int xrSetHdrMetadataSONY(XrSwapchain swapchain, @NativeType("XrHdrMetadataSONY const *") XrHdrMetadataSONY hdrMetadata) {
        return nxrSetHdrMetadataSONY(swapchain, hdrMetadata.address());
    }

}