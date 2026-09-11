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

public class EXTSpatialContainerSelfRendering {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int BeginSpatialContainerRenderingEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long beginInfo);
        int EndSpatialContainerRenderingEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long endInfo);
        int LocateSpatialContainerViewsEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long locateInfo, @FFMUnsigned int viewStateCount, @FFMPointer long viewStates, @FFMUnsigned int viewCount, @FFMPointer long views);
    }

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
        var __functionAddress = session.capabilities().xrBeginSpatialContainerRenderingEXT;
        if (CHECKS) {
            XrSpatialContainerBeginInfoEXT.validate(beginInfo);
        }
        return $.BeginSpatialContainerRenderingEXT(__functionAddress, session.address(), beginInfo);
    }

    /** {@code XrResult xrBeginSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerBeginInfoEXT const * beginInfo)} */
    public static @NativeType("XrResult") int xrBeginSpatialContainerRenderingEXT(XrSession session, @NativeType("XrSpatialContainerBeginInfoEXT const *") XrSpatialContainerBeginInfoEXT beginInfo) {
        return nxrBeginSpatialContainerRenderingEXT(session, beginInfo.address());
    }

    // --- [ xrEndSpatialContainerRenderingEXT ] ---

    /** {@code XrResult xrEndSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerEndInfoEXT const * endInfo)} */
    public static int nxrEndSpatialContainerRenderingEXT(XrSession session, long endInfo) {
        var __functionAddress = session.capabilities().xrEndSpatialContainerRenderingEXT;
        if (CHECKS) {
            XrSpatialContainerEndInfoEXT.validate(endInfo);
        }
        return $.EndSpatialContainerRenderingEXT(__functionAddress, session.address(), endInfo);
    }

    /** {@code XrResult xrEndSpatialContainerRenderingEXT(XrSession session, XrSpatialContainerEndInfoEXT const * endInfo)} */
    public static @NativeType("XrResult") int xrEndSpatialContainerRenderingEXT(XrSession session, @NativeType("XrSpatialContainerEndInfoEXT const *") XrSpatialContainerEndInfoEXT endInfo) {
        return nxrEndSpatialContainerRenderingEXT(session, endInfo.address());
    }

    // --- [ xrLocateSpatialContainerViewsEXT ] ---

    /** {@code XrResult xrLocateSpatialContainerViewsEXT(XrSession session, XrSpatialContainerViewsLocateInfoEXT const * locateInfo, uint32_t viewStateCount, XrSpatialContainerViewStateEXT * viewStates, uint32_t viewCount, XrView * views)} */
    public static int nxrLocateSpatialContainerViewsEXT(XrSession session, long locateInfo, int viewStateCount, long viewStates, int viewCount, long views) {
        var __functionAddress = session.capabilities().xrLocateSpatialContainerViewsEXT;
        if (CHECKS) {
            XrSpatialContainerViewsLocateInfoEXT.validate(locateInfo);
        }
        return $.LocateSpatialContainerViewsEXT(__functionAddress, session.address(), locateInfo, viewStateCount, viewStates, viewCount, views);
    }

    /** {@code XrResult xrLocateSpatialContainerViewsEXT(XrSession session, XrSpatialContainerViewsLocateInfoEXT const * locateInfo, uint32_t viewStateCount, XrSpatialContainerViewStateEXT * viewStates, uint32_t viewCount, XrView * views)} */
    public static @NativeType("XrResult") int xrLocateSpatialContainerViewsEXT(XrSession session, @NativeType("XrSpatialContainerViewsLocateInfoEXT const *") XrSpatialContainerViewsLocateInfoEXT locateInfo, @NativeType("XrSpatialContainerViewStateEXT *") XrSpatialContainerViewStateEXT.Buffer viewStates, @NativeType("XrView *") XrView.Buffer views) {
        return nxrLocateSpatialContainerViewsEXT(session, locateInfo.address(), viewStates.remaining(), viewStates.address(), views.remaining(), views.address());
    }

}