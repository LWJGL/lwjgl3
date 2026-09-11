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

public class EXTPlaneDetection {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int CreatePlaneDetectorEXT(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long planeDetector);
        int DestroyPlaneDetectorEXT(MemorySegment __functionAddress, @FFMPointer long planeDetector);
        int BeginPlaneDetectionEXT(MemorySegment __functionAddress, @FFMPointer long planeDetector, @FFMPointer long beginInfo);
        int GetPlaneDetectionStateEXT(MemorySegment __functionAddress, @FFMPointer long planeDetector, @FFMPointer long state);
        int GetPlaneDetectionsEXT(MemorySegment __functionAddress, @FFMPointer long planeDetector, @FFMPointer long info, @FFMPointer long locations);
        int GetPlanePolygonBufferEXT(MemorySegment __functionAddress, @FFMPointer long planeDetector, long planeId, @FFMUnsigned int polygonBufferIndex, @FFMPointer long polygonBuffer);
    }

    public static final int XR_EXT_plane_detection_SPEC_VERSION = 2;

    public static final String XR_EXT_PLANE_DETECTION_EXTENSION_NAME = "XR_EXT_plane_detection";

    public static final int
        XR_ERROR_SPACE_NOT_LOCATABLE_EXT               = -1000429000,
        XR_ERROR_PLANE_DETECTION_PERMISSION_DENIED_EXT = -1000429001;

    public static final int XR_OBJECT_TYPE_PLANE_DETECTOR_EXT = 1000429000;

    public static final int
        XR_TYPE_PLANE_DETECTOR_CREATE_INFO_EXT        = 1000429001,
        XR_TYPE_PLANE_DETECTOR_BEGIN_INFO_EXT         = 1000429002,
        XR_TYPE_PLANE_DETECTOR_GET_INFO_EXT           = 1000429003,
        XR_TYPE_PLANE_DETECTOR_LOCATIONS_EXT          = 1000429004,
        XR_TYPE_PLANE_DETECTOR_LOCATION_EXT           = 1000429005,
        XR_TYPE_PLANE_DETECTOR_POLYGON_BUFFER_EXT     = 1000429006,
        XR_TYPE_SYSTEM_PLANE_DETECTION_PROPERTIES_EXT = 1000429007;

    public static final long
        XR_PLANE_DETECTION_CAPABILITY_PLANE_DETECTION_BIT_EXT   = 0x1L,
        XR_PLANE_DETECTION_CAPABILITY_PLANE_HOLES_BIT_EXT       = 0x2L,
        XR_PLANE_DETECTION_CAPABILITY_SEMANTIC_CEILING_BIT_EXT  = 0x4L,
        XR_PLANE_DETECTION_CAPABILITY_SEMANTIC_FLOOR_BIT_EXT    = 0x8L,
        XR_PLANE_DETECTION_CAPABILITY_SEMANTIC_WALL_BIT_EXT     = 0x10L,
        XR_PLANE_DETECTION_CAPABILITY_SEMANTIC_PLATFORM_BIT_EXT = 0x20L,
        XR_PLANE_DETECTION_CAPABILITY_ORIENTATION_BIT_EXT       = 0x40L;

    public static final long XR_PLANE_DETECTOR_ENABLE_CONTOUR_BIT_EXT = 0x1L;

    public static final int
        XR_PLANE_DETECTOR_ORIENTATION_HORIZONTAL_UPWARD_EXT   = 0,
        XR_PLANE_DETECTOR_ORIENTATION_HORIZONTAL_DOWNWARD_EXT = 1,
        XR_PLANE_DETECTOR_ORIENTATION_VERTICAL_EXT            = 2,
        XR_PLANE_DETECTOR_ORIENTATION_ARBITRARY_EXT           = 3;

    public static final int
        XR_PLANE_DETECTOR_SEMANTIC_TYPE_UNDEFINED_EXT = 0,
        XR_PLANE_DETECTOR_SEMANTIC_TYPE_CEILING_EXT   = 1,
        XR_PLANE_DETECTOR_SEMANTIC_TYPE_FLOOR_EXT     = 2,
        XR_PLANE_DETECTOR_SEMANTIC_TYPE_WALL_EXT      = 3,
        XR_PLANE_DETECTOR_SEMANTIC_TYPE_PLATFORM_EXT  = 4;

    public static final int
        XR_PLANE_DETECTION_STATE_NONE_EXT    = 0,
        XR_PLANE_DETECTION_STATE_PENDING_EXT = 1,
        XR_PLANE_DETECTION_STATE_DONE_EXT    = 2,
        XR_PLANE_DETECTION_STATE_ERROR_EXT   = 3,
        XR_PLANE_DETECTION_STATE_FATAL_EXT   = 4;

    protected EXTPlaneDetection() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrCreatePlaneDetectorEXT ] ---

    /** {@code XrResult xrCreatePlaneDetectorEXT(XrSession session, XrPlaneDetectorCreateInfoEXT const * createInfo, XrPlaneDetectorEXT * planeDetector)} */
    public static int nxrCreatePlaneDetectorEXT(XrSession session, long createInfo, long planeDetector) {
        var __functionAddress = session.capabilities().xrCreatePlaneDetectorEXT;
        return $.CreatePlaneDetectorEXT(__functionAddress, session.address(), createInfo, planeDetector);
    }

    /** {@code XrResult xrCreatePlaneDetectorEXT(XrSession session, XrPlaneDetectorCreateInfoEXT const * createInfo, XrPlaneDetectorEXT * planeDetector)} */
    public static @NativeType("XrResult") int xrCreatePlaneDetectorEXT(XrSession session, @NativeType("XrPlaneDetectorCreateInfoEXT const *") XrPlaneDetectorCreateInfoEXT createInfo, @NativeType("XrPlaneDetectorEXT *") PointerBuffer planeDetector) {
        if (CHECKS) {
            check(planeDetector, 1);
        }
        return nxrCreatePlaneDetectorEXT(session, createInfo.address(), memAddress(planeDetector));
    }

    // --- [ xrDestroyPlaneDetectorEXT ] ---

    /** {@code XrResult xrDestroyPlaneDetectorEXT(XrPlaneDetectorEXT planeDetector)} */
    public static @NativeType("XrResult") int xrDestroyPlaneDetectorEXT(XrPlaneDetectorEXT planeDetector) {
        var __functionAddress = planeDetector.capabilities().xrDestroyPlaneDetectorEXT;
        return $.DestroyPlaneDetectorEXT(__functionAddress, planeDetector.address());
    }

    // --- [ xrBeginPlaneDetectionEXT ] ---

    /** {@code XrResult xrBeginPlaneDetectionEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectorBeginInfoEXT const * beginInfo)} */
    public static int nxrBeginPlaneDetectionEXT(XrPlaneDetectorEXT planeDetector, long beginInfo) {
        var __functionAddress = planeDetector.capabilities().xrBeginPlaneDetectionEXT;
        if (CHECKS) {
            XrPlaneDetectorBeginInfoEXT.validate(beginInfo);
        }
        return $.BeginPlaneDetectionEXT(__functionAddress, planeDetector.address(), beginInfo);
    }

    /** {@code XrResult xrBeginPlaneDetectionEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectorBeginInfoEXT const * beginInfo)} */
    public static @NativeType("XrResult") int xrBeginPlaneDetectionEXT(XrPlaneDetectorEXT planeDetector, @NativeType("XrPlaneDetectorBeginInfoEXT const *") XrPlaneDetectorBeginInfoEXT beginInfo) {
        return nxrBeginPlaneDetectionEXT(planeDetector, beginInfo.address());
    }

    // --- [ xrGetPlaneDetectionStateEXT ] ---

    /** {@code XrResult xrGetPlaneDetectionStateEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectionStateEXT * state)} */
    public static int nxrGetPlaneDetectionStateEXT(XrPlaneDetectorEXT planeDetector, long state) {
        var __functionAddress = planeDetector.capabilities().xrGetPlaneDetectionStateEXT;
        return $.GetPlaneDetectionStateEXT(__functionAddress, planeDetector.address(), state);
    }

    /** {@code XrResult xrGetPlaneDetectionStateEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectionStateEXT * state)} */
    public static @NativeType("XrResult") int xrGetPlaneDetectionStateEXT(XrPlaneDetectorEXT planeDetector, @NativeType("XrPlaneDetectionStateEXT *") IntBuffer state) {
        if (CHECKS) {
            check(state, 1);
        }
        return nxrGetPlaneDetectionStateEXT(planeDetector, memAddress(state));
    }

    // --- [ xrGetPlaneDetectionsEXT ] ---

    /** {@code XrResult xrGetPlaneDetectionsEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectorGetInfoEXT const * info, XrPlaneDetectorLocationsEXT * locations)} */
    public static int nxrGetPlaneDetectionsEXT(XrPlaneDetectorEXT planeDetector, long info, long locations) {
        var __functionAddress = planeDetector.capabilities().xrGetPlaneDetectionsEXT;
        if (CHECKS) {
            XrPlaneDetectorGetInfoEXT.validate(info);
        }
        return $.GetPlaneDetectionsEXT(__functionAddress, planeDetector.address(), info, locations);
    }

    /** {@code XrResult xrGetPlaneDetectionsEXT(XrPlaneDetectorEXT planeDetector, XrPlaneDetectorGetInfoEXT const * info, XrPlaneDetectorLocationsEXT * locations)} */
    public static @NativeType("XrResult") int xrGetPlaneDetectionsEXT(XrPlaneDetectorEXT planeDetector, @NativeType("XrPlaneDetectorGetInfoEXT const *") XrPlaneDetectorGetInfoEXT info, @NativeType("XrPlaneDetectorLocationsEXT *") XrPlaneDetectorLocationsEXT locations) {
        return nxrGetPlaneDetectionsEXT(planeDetector, info.address(), locations.address());
    }

    // --- [ xrGetPlanePolygonBufferEXT ] ---

    /** {@code XrResult xrGetPlanePolygonBufferEXT(XrPlaneDetectorEXT planeDetector, uint64_t planeId, uint32_t polygonBufferIndex, XrPlaneDetectorPolygonBufferEXT * polygonBuffer)} */
    public static int nxrGetPlanePolygonBufferEXT(XrPlaneDetectorEXT planeDetector, long planeId, int polygonBufferIndex, long polygonBuffer) {
        var __functionAddress = planeDetector.capabilities().xrGetPlanePolygonBufferEXT;
        return $.GetPlanePolygonBufferEXT(__functionAddress, planeDetector.address(), planeId, polygonBufferIndex, polygonBuffer);
    }

    /** {@code XrResult xrGetPlanePolygonBufferEXT(XrPlaneDetectorEXT planeDetector, uint64_t planeId, uint32_t polygonBufferIndex, XrPlaneDetectorPolygonBufferEXT * polygonBuffer)} */
    public static @NativeType("XrResult") int xrGetPlanePolygonBufferEXT(XrPlaneDetectorEXT planeDetector, @NativeType("uint64_t") long planeId, @NativeType("uint32_t") int polygonBufferIndex, @NativeType("XrPlaneDetectorPolygonBufferEXT *") XrPlaneDetectorPolygonBufferEXT polygonBuffer) {
        return nxrGetPlanePolygonBufferEXT(planeDetector, planeId, polygonBufferIndex, polygonBuffer.address());
    }

}