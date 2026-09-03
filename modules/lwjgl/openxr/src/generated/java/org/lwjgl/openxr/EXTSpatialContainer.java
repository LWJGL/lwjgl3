/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.JNI.*;
import static org.lwjgl.system.MemoryUtil.*;

public class EXTSpatialContainer {

    public static final int XR_EXT_spatial_container_SPEC_VERSION = 1;

    public static final String XR_EXT_SPATIAL_CONTAINER_EXTENSION_NAME = "XR_EXT_spatial_container";

    public static final int XR_OBJECT_TYPE_SPATIAL_CONTAINER_EXT = 1000810000;

    public static final int
        XR_TYPE_SPATIAL_CONTAINER_CREATE_INFO_EXT                           = 1000810000,
        XR_TYPE_SPATIAL_CONTAINER_SPACE_CREATE_INFO_EXT                     = 1000810001,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_CLOSED_EXT                     = 1000810003,
        XR_TYPE_SYSTEM_SPATIAL_CONTAINER_PROPERTIES_EXT                     = 1000810004,
        XR_TYPE_SPATIAL_CONTAINER_BOUNDS_EXT                                = 1000810005,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_CHANGED_EXT             = 1000810006,
        XR_TYPE_SPATIAL_CONTAINER_BOUNDS_GET_INFO_EXT                       = 1000810007,
        XR_TYPE_SPATIAL_CONTAINER_STATE_GET_INFO_EXT                        = 1000810008,
        XR_TYPE_SPATIAL_CONTAINER_VISIBLE_REQUEST_INFO_EXT                  = 1000810009,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_CHANGED_EXT            = 1000810010,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_VISIBLE_REQUEST_DENIED_EXT     = 1000810011,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_INTERACTABLE_CHANGED_EXT       = 1000810012,
        XR_TYPE_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_INFO_EXT              = 1000810013,
        XR_TYPE_EVENT_DATA_SPATIAL_CONTAINER_BOUNDS_MODE_REQUEST_DENIED_EXT = 1000810014,
        XR_TYPE_SPATIAL_CONTAINER_STATE_EXT                                 = 1000810015,
        XR_TYPE_SESSION_CREATE_INFO_SPATIAL_CONTAINERS_EXT                  = 1000810016;

    public static final int
        XR_ERROR_SPATIAL_CONTAINER_CLOSED_EXT             = -1000810000,
        XR_ERROR_SPATIAL_CONTAINERS_ENABLED_EXT           = -1000810001,
        XR_ERROR_SPATIAL_CONTAINERS_NOT_ENABLED_EXT       = -1000810002,
        XR_ERROR_COMPATIBLE_SPATIAL_CONTAINER_MISSING_EXT = -1000810003;

    public static final int
        XR_SPATIAL_CONTAINER_BOUNDS_MODE_BOUNDED_EXT   = 1,
        XR_SPATIAL_CONTAINER_BOUNDS_MODE_IMMERSIVE_EXT = 2;

    public static final int
        XR_SPATIAL_CONTAINER_VOLUME_CLIPPING_NONE_EXT   = 0,
        XR_SPATIAL_CONTAINER_VOLUME_CLIPPING_STRICT_EXT = 1;

    protected EXTSpatialContainer() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreateSpatialContainerEXT ] ---

    /** {@code XrResult xrCreateSpatialContainerEXT(XrSession session, XrSpatialContainerCreateInfoEXT const * createInfo, XrSpatialContainerEXT * spatialContainer)} */
    public static int nxrCreateSpatialContainerEXT(XrSession session, long createInfo, long spatialContainer) {
        long __functionAddress = session.getCapabilities().xrCreateSpatialContainerEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(session.address(), createInfo, spatialContainer, __functionAddress);
    }

    /** {@code XrResult xrCreateSpatialContainerEXT(XrSession session, XrSpatialContainerCreateInfoEXT const * createInfo, XrSpatialContainerEXT * spatialContainer)} */
    @NativeType("XrResult")
    public static int xrCreateSpatialContainerEXT(XrSession session, @NativeType("XrSpatialContainerCreateInfoEXT const *") XrSpatialContainerCreateInfoEXT createInfo, @NativeType("XrSpatialContainerEXT *") PointerBuffer spatialContainer) {
        if (CHECKS) {
            check(spatialContainer, 1);
        }
        return nxrCreateSpatialContainerEXT(session, createInfo.address(), memAddress(spatialContainer));
    }

    // --- [ xrDestroySpatialContainerEXT ] ---

    /** {@code XrResult xrDestroySpatialContainerEXT(XrSpatialContainerEXT spatialContainer)} */
    @NativeType("XrResult")
    public static int xrDestroySpatialContainerEXT(XrSpatialContainerEXT spatialContainer) {
        long __functionAddress = spatialContainer.getCapabilities().xrDestroySpatialContainerEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPI(spatialContainer.address(), __functionAddress);
    }

    // --- [ xrCreateSpatialContainerSpaceEXT ] ---

    /** {@code XrResult xrCreateSpatialContainerSpaceEXT(XrSession session, XrSpatialContainerSpaceCreateInfoEXT const * createInfo, XrSpace * space)} */
    public static int nxrCreateSpatialContainerSpaceEXT(XrSession session, long createInfo, long space) {
        long __functionAddress = session.getCapabilities().xrCreateSpatialContainerSpaceEXT;
        if (CHECKS) {
            check(__functionAddress);
            XrSpatialContainerSpaceCreateInfoEXT.validate(createInfo);
        }
        return callPPPI(session.address(), createInfo, space, __functionAddress);
    }

    /** {@code XrResult xrCreateSpatialContainerSpaceEXT(XrSession session, XrSpatialContainerSpaceCreateInfoEXT const * createInfo, XrSpace * space)} */
    @NativeType("XrResult")
    public static int xrCreateSpatialContainerSpaceEXT(XrSession session, @NativeType("XrSpatialContainerSpaceCreateInfoEXT const *") XrSpatialContainerSpaceCreateInfoEXT createInfo, @NativeType("XrSpace *") PointerBuffer space) {
        if (CHECKS) {
            check(space, 1);
        }
        return nxrCreateSpatialContainerSpaceEXT(session, createInfo.address(), memAddress(space));
    }

    // --- [ xrRequestSpatialContainerVisibleEXT ] ---

    /** {@code XrResult xrRequestSpatialContainerVisibleEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerVisibleRequestInfoEXT const * info)} */
    public static int nxrRequestSpatialContainerVisibleEXT(XrSpatialContainerEXT spatialContainer, long info) {
        long __functionAddress = spatialContainer.getCapabilities().xrRequestSpatialContainerVisibleEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPI(spatialContainer.address(), info, __functionAddress);
    }

    /** {@code XrResult xrRequestSpatialContainerVisibleEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerVisibleRequestInfoEXT const * info)} */
    @NativeType("XrResult")
    public static int xrRequestSpatialContainerVisibleEXT(XrSpatialContainerEXT spatialContainer, @NativeType("XrSpatialContainerVisibleRequestInfoEXT const *") XrSpatialContainerVisibleRequestInfoEXT info) {
        return nxrRequestSpatialContainerVisibleEXT(spatialContainer, info.address());
    }

    // --- [ xrRequestSpatialContainerBoundsModeEXT ] ---

    /** {@code XrResult xrRequestSpatialContainerBoundsModeEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerBoundsModeRequestInfoEXT const * info)} */
    public static int nxrRequestSpatialContainerBoundsModeEXT(XrSpatialContainerEXT spatialContainer, long info) {
        long __functionAddress = spatialContainer.getCapabilities().xrRequestSpatialContainerBoundsModeEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPI(spatialContainer.address(), info, __functionAddress);
    }

    /** {@code XrResult xrRequestSpatialContainerBoundsModeEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerBoundsModeRequestInfoEXT const * info)} */
    @NativeType("XrResult")
    public static int xrRequestSpatialContainerBoundsModeEXT(XrSpatialContainerEXT spatialContainer, @NativeType("XrSpatialContainerBoundsModeRequestInfoEXT const *") XrSpatialContainerBoundsModeRequestInfoEXT info) {
        return nxrRequestSpatialContainerBoundsModeEXT(spatialContainer, info.address());
    }

    // --- [ xrGetSpatialContainerBoundsEXT ] ---

    /** {@code XrResult xrGetSpatialContainerBoundsEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerBoundsGetInfoEXT const * getInfo, XrSpatialContainerBoundsEXT * bounds)} */
    public static int nxrGetSpatialContainerBoundsEXT(XrSpatialContainerEXT spatialContainer, long getInfo, long bounds) {
        long __functionAddress = spatialContainer.getCapabilities().xrGetSpatialContainerBoundsEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(spatialContainer.address(), getInfo, bounds, __functionAddress);
    }

    /** {@code XrResult xrGetSpatialContainerBoundsEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerBoundsGetInfoEXT const * getInfo, XrSpatialContainerBoundsEXT * bounds)} */
    @NativeType("XrResult")
    public static int xrGetSpatialContainerBoundsEXT(XrSpatialContainerEXT spatialContainer, @NativeType("XrSpatialContainerBoundsGetInfoEXT const *") @Nullable XrSpatialContainerBoundsGetInfoEXT getInfo, @NativeType("XrSpatialContainerBoundsEXT *") XrSpatialContainerBoundsEXT bounds) {
        return nxrGetSpatialContainerBoundsEXT(spatialContainer, memAddressSafe(getInfo), bounds.address());
    }

    // --- [ xrGetSpatialContainerStateEXT ] ---

    /** {@code XrResult xrGetSpatialContainerStateEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerStateGetInfoEXT const * getInfo, XrSpatialContainerStateEXT * state)} */
    public static int nxrGetSpatialContainerStateEXT(XrSpatialContainerEXT spatialContainer, long getInfo, long state) {
        long __functionAddress = spatialContainer.getCapabilities().xrGetSpatialContainerStateEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(spatialContainer.address(), getInfo, state, __functionAddress);
    }

    /** {@code XrResult xrGetSpatialContainerStateEXT(XrSpatialContainerEXT spatialContainer, XrSpatialContainerStateGetInfoEXT const * getInfo, XrSpatialContainerStateEXT * state)} */
    @NativeType("XrResult")
    public static int xrGetSpatialContainerStateEXT(XrSpatialContainerEXT spatialContainer, @NativeType("XrSpatialContainerStateGetInfoEXT const *") @Nullable XrSpatialContainerStateGetInfoEXT getInfo, @NativeType("XrSpatialContainerStateEXT *") XrSpatialContainerStateEXT state) {
        return nxrGetSpatialContainerStateEXT(spatialContainer, memAddressSafe(getInfo), state.address());
    }

    // --- [ xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT ] ---

    /** {@code XrResult xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT(XrInstance instance, XrSystemId systemId, uint32_t graphicsPresentationCapacityInput, uint32_t * graphicsPresentationCountOutput, XrSpatialContainerGraphicsPresentationEXT * graphicsPresentations)} */
    public static int nxrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT(XrInstance instance, long systemId, int graphicsPresentationCapacityInput, long graphicsPresentationCountOutput, long graphicsPresentations) {
        long __functionAddress = instance.getCapabilities().xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPJPPI(instance.address(), systemId, graphicsPresentationCapacityInput, graphicsPresentationCountOutput, graphicsPresentations, __functionAddress);
    }

    /** {@code XrResult xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT(XrInstance instance, XrSystemId systemId, uint32_t graphicsPresentationCapacityInput, uint32_t * graphicsPresentationCountOutput, XrSpatialContainerGraphicsPresentationEXT * graphicsPresentations)} */
    @NativeType("XrResult")
    public static int xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer graphicsPresentationCountOutput, @NativeType("XrSpatialContainerGraphicsPresentationEXT *") @Nullable IntBuffer graphicsPresentations) {
        if (CHECKS) {
            check(graphicsPresentationCountOutput, 1);
        }
        return nxrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT(instance, systemId, remainingSafe(graphicsPresentations), memAddress(graphicsPresentationCountOutput), memAddressSafe(graphicsPresentations));
    }

}