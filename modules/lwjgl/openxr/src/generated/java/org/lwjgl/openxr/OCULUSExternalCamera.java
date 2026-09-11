/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class OCULUSExternalCamera {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateExternalCamerasOCULUS(MemorySegment __functionAddress, @FFMPointer long session, @FFMUnsigned int cameraCapacityInput, @FFMPointer long cameraCountOutput, @FFMNullable @FFMPointer long cameras);
    }

    public static final int XR_OCULUS_external_camera_SPEC_VERSION = 1;

    public static final String XR_OCULUS_EXTERNAL_CAMERA_EXTENSION_NAME = "XR_OCULUS_external_camera";

    public static final int XR_TYPE_EXTERNAL_CAMERA_OCULUS = 1000226000;

    public static final int XR_MAX_EXTERNAL_CAMERA_NAME_SIZE_OCULUS = 32;

    public static final int
        XR_EXTERNAL_CAMERA_ATTACHED_TO_DEVICE_NONE_OCULUS   = 0,
        XR_EXTERNAL_CAMERA_ATTACHED_TO_DEVICE_HMD_OCULUS    = 1,
        XR_EXTERNAL_CAMERA_ATTACHED_TO_DEVICE_LTOUCH_OCULUS = 2,
        XR_EXTERNAL_CAMERA_ATTACHED_TO_DEVICE_RTOUCH_OCULUS = 3;

    public static final long
        XR_EXTERNAL_CAMERA_STATUS_CONNECTED_BIT_OCULUS          = 0x1L,
        XR_EXTERNAL_CAMERA_STATUS_CALIBRATING_BIT_OCULUS        = 0x2L,
        XR_EXTERNAL_CAMERA_STATUS_CALIBRATION_FAILED_BIT_OCULUS = 0x4L,
        XR_EXTERNAL_CAMERA_STATUS_CALIBRATED_BIT_OCULUS         = 0x8L,
        XR_EXTERNAL_CAMERA_STATUS_CAPTURING_BIT_OCULUS          = 0x10L;

    protected OCULUSExternalCamera() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateExternalCamerasOCULUS ] ---

    /** {@code XrResult xrEnumerateExternalCamerasOCULUS(XrSession session, uint32_t cameraCapacityInput, uint32_t * cameraCountOutput, XrExternalCameraOCULUS * cameras)} */
    public static int nxrEnumerateExternalCamerasOCULUS(XrSession session, int cameraCapacityInput, long cameraCountOutput, long cameras) {
        var __functionAddress = session.capabilities().xrEnumerateExternalCamerasOCULUS;
        return $.EnumerateExternalCamerasOCULUS(__functionAddress, session.address(), cameraCapacityInput, cameraCountOutput, cameras);
    }

    /** {@code XrResult xrEnumerateExternalCamerasOCULUS(XrSession session, uint32_t cameraCapacityInput, uint32_t * cameraCountOutput, XrExternalCameraOCULUS * cameras)} */
    public static @NativeType("XrResult") int xrEnumerateExternalCamerasOCULUS(XrSession session, @NativeType("uint32_t *") IntBuffer cameraCountOutput, @NativeType("XrExternalCameraOCULUS *") XrExternalCameraOCULUS.@Nullable Buffer cameras) {
        if (CHECKS) {
            check(cameraCountOutput, 1);
        }
        return nxrEnumerateExternalCamerasOCULUS(session, remainingSafe(cameras), memAddress(cameraCountOutput), memAddressSafe(cameras));
    }

}