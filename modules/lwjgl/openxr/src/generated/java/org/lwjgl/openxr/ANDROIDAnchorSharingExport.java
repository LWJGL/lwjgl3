/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class ANDROIDAnchorSharingExport {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int ShareAnchorANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long sharingInfo, @FFMPointer long anchorToken);
        int UnshareAnchorANDROID(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long anchor);
    }

    public static final int XR_ANDROID_anchor_sharing_export_SPEC_VERSION = 1;

    public static final String XR_ANDROID_ANCHOR_SHARING_EXPORT_EXTENSION_NAME = "XR_ANDROID_anchor_sharing_export";

    public static final int
        XR_TYPE_ANCHOR_SHARING_INFO_ANDROID                     = 1000701000,
        XR_TYPE_ANCHOR_SHARING_TOKEN_ANDROID                    = 1000701001,
        XR_TYPE_SYSTEM_ANCHOR_SHARING_EXPORT_PROPERTIES_ANDROID = 1000701002;

    public static final int XR_ERROR_ANCHOR_NOT_OWNED_BY_CALLER_ANDROID = -1000701000;

    protected ANDROIDAnchorSharingExport() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrShareAnchorANDROID ] ---

    /** {@code XrResult xrShareAnchorANDROID(XrSession session, XrAnchorSharingInfoANDROID const * sharingInfo, XrAnchorSharingTokenANDROID * anchorToken)} */
    public static int nxrShareAnchorANDROID(XrSession session, long sharingInfo, long anchorToken) {
        var __functionAddress = session.capabilities().xrShareAnchorANDROID;
        if (CHECKS) {
            XrAnchorSharingInfoANDROID.validate(sharingInfo);
        }
        return $.ShareAnchorANDROID(__functionAddress, session.address(), sharingInfo, anchorToken);
    }

    /** {@code XrResult xrShareAnchorANDROID(XrSession session, XrAnchorSharingInfoANDROID const * sharingInfo, XrAnchorSharingTokenANDROID * anchorToken)} */
    public static @NativeType("XrResult") int xrShareAnchorANDROID(XrSession session, @NativeType("XrAnchorSharingInfoANDROID const *") XrAnchorSharingInfoANDROID sharingInfo, @NativeType("XrAnchorSharingTokenANDROID *") XrAnchorSharingTokenANDROID anchorToken) {
        return nxrShareAnchorANDROID(session, sharingInfo.address(), anchorToken.address());
    }

    // --- [ xrUnshareAnchorANDROID ] ---

    /** {@code XrResult xrUnshareAnchorANDROID(XrSession session, XrSpace anchor)} */
    public static @NativeType("XrResult") int xrUnshareAnchorANDROID(XrSession session, XrSpace anchor) {
        var __functionAddress = session.capabilities().xrUnshareAnchorANDROID;
        return $.UnshareAnchorANDROID(__functionAddress, session.address(), anchor.address());
    }

}