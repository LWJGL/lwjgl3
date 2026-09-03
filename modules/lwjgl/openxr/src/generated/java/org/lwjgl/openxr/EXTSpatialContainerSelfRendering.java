/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.JNI.*;

public class EXTSpatialContainerSelfRendering {

    public static final int XR_EXT_spatial_container_self_rendering_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_CONTAINER_SELF_RENDERING_EXTENSION_NAME = "XR_EXT_spatial_container_self_rendering";

    public static final int
        XR_TYPE_SPATIAL_CONTAINER_VIEW_LOCATE_INFO_EXT                     = 1000813000,
        XR_TYPE_SPATIAL_CONTAINER_VIEWS_LOCATE_INFO_EXT                    = 1000813001,
        XR_TYPE_SPATIAL_CONTAINER_VIEW_STATE_EXT                           = 1000813002,
        XR_TYPE_SPATIAL_CONTAINER_LAYER_EXT                                = 1000813003,
        XR_TYPE_SPATIAL_CONTAINER_LAYER_FRAME_END_INFO_EXT                 = 1000813004,
        XR_TYPE_SPATIAL_CONTAINER_BEGIN_INFO_EXT                           = 1000813005,
        XR_TYPE_SPATIAL_CONTAINER_COMPOSITION_LAYER_VIEW_CONFIGURATION_EXT = 1000813006,
        XR_TYPE_SPATIAL_CONTAINER_END_INFO_EXT                             = 1000813007,
        XR_TYPE_SPATIAL_CONTAINER_LAYER_VOLUME_CLIPPING_EXT                = 1000813008;

    public static final int XR_SPATIAL_CONTAINER_GRAPHICS_PRESENTATION_SELF_RENDERING_EXT = 1000813000;

    public static final int
        XR_ERROR_SPATIAL_CONTAINER_IS_RENDERING_EXT                  = -1000813001,
        XR_ERROR_SPATIAL_CONTAINER_NOT_RENDERING_EXT                 = -1000813002,
        XR_ERROR_SPATIAL_CONTAINER_MISSING_EXT                       = -1000813003,
        XR_ERROR_SPATIAL_CONTAINER_DUPLICATE_EXT                     = -1000813004,
        XR_ERROR_SPATIAL_CONTAINER_GRAPHICS_PRESENTATION_MISSING_EXT = -1000813005;

    protected EXTSpatialContainerSelfRendering() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrBeginSpatialContainerRenderingEXT ] ---

    /** {@code XrResult xrBeginSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerBeginInfoEXT const * beginInfo)} */
    public static int nxrBeginSpatialContainerRenderingEXT(XrSession session, long beginInfo) {
        long __functionAddress = session.getCapabilities().xrBeginSpatialContainerRenderingEXT;
        if (CHECKS) {
            check(__functionAddress);
            XrSpatialContainerBeginInfoEXT.validate(beginInfo);
        }
        return callPPI(session.address(), beginInfo, __functionAddress);
    }

    /** {@code XrResult xrBeginSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerBeginInfoEXT const * beginInfo)} */
    @NativeType("XrResult")
    public static int xrBeginSpatialContainerRenderingEXT(XrSession session, @NativeType("XrSpatialContainerBeginInfoEXT const *") XrSpatialContainerBeginInfoEXT beginInfo) {
        return nxrBeginSpatialContainerRenderingEXT(session, beginInfo.address());
    }

    // --- [ xrEndSpatialContainerRenderingEXT ] ---

    /** {@code XrResult xrEndSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerEndInfoEXT const * endInfo)} */
    public static int nxrEndSpatialContainerRenderingEXT(XrSession session, long endInfo) {
        long __functionAddress = session.getCapabilities().xrEndSpatialContainerRenderingEXT;
        if (CHECKS) {
            check(__functionAddress);
            XrSpatialContainerEndInfoEXT.validate(endInfo);
        }
        return callPPI(session.address(), endInfo, __functionAddress);
    }

    /** {@code XrResult xrEndSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerEndInfoEXT const * endInfo)} */
    @NativeType("XrResult")
    public static int xrEndSpatialContainerRenderingEXT(XrSession session, @NativeType("XrSpatialContainerEndInfoEXT const *") XrSpatialContainerEndInfoEXT endInfo) {
        return nxrEndSpatialContainerRenderingEXT(session, endInfo.address());
    }

    // --- [ xrLocateSpatialContainerViewsEXT ] ---

    /** {@code XrResult xrLocateSpatialContainerViewsEXT(XrSession session, XrSpatialContainerViewsLocateInfoEXT const * locateInfo, uint32_t viewStateCount, XrSpatialContainerViewStateEXT * viewStates, uint32_t viewCount, XrView * views)} */
    public static int nxrLocateSpatialContainerViewsEXT(XrSession session, long locateInfo, int viewStateCount, long viewStates, int viewCount, long views) {
        long __functionAddress = session.getCapabilities().xrLocateSpatialContainerViewsEXT;
        if (CHECKS) {
            check(__functionAddress);
            XrSpatialContainerViewsLocateInfoEXT.validate(locateInfo);
        }
        return callPPPPI(session.address(), locateInfo, viewStateCount, viewStates, viewCount, views, __functionAddress);
    }

    /** {@code XrResult xrLocateSpatialContainerViewsEXT(XrSession session, XrSpatialContainerViewsLocateInfoEXT const * locateInfo, uint32_t viewStateCount, XrSpatialContainerViewStateEXT * viewStates, uint32_t viewCount, XrView * views)} */
    @NativeType("XrResult")
    public static int xrLocateSpatialContainerViewsEXT(XrSession session, @NativeType("XrSpatialContainerViewsLocateInfoEXT const *") XrSpatialContainerViewsLocateInfoEXT locateInfo, @NativeType("XrSpatialContainerViewStateEXT *") XrSpatialContainerViewStateEXT.Buffer viewStates, @NativeType("XrView *") XrView.Buffer views) {
        return nxrLocateSpatialContainerViewsEXT(session, locateInfo.address(), viewStates.remaining(), viewStates.address(), views.remaining(), views.address());
    }

}