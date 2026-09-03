/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.JNI.*;
import static org.lwjgl.system.MemoryUtil.*;

public class BDCameraImage {

    public static final int XR_BD_camera_image_SPEC_VERSION = 1;

    public static final String XR_BD_CAMERA_IMAGE_EXTENSION_NAME = "XR_BD_camera_image";

    public static final int
        XR_ERROR_CAMERA_UNAVAILABLE_BD                   = -1000755000,
        XR_ERROR_CAMERA_OCCUPIED_BD                      = -1000755001,
        XR_ERROR_CAMERA_CAPTURE_SESSION_CAPTURING_BD     = -1000755002,
        XR_ERROR_CAMERA_CAPTURE_SESSION_NOT_CAPTURING_BD = -1000755003,
        XR_ERROR_CAMERA_ID_INVALID_BD                    = -1000755004,
        XR_ERROR_CAMERA_IMAGE_ID_INVALID_BD              = -1000755005,
        XR_ERROR_CAMERA_PROPERTY_TYPE_INVALID_BD         = -1000755006,
        XR_ERROR_CAMERA_CAPABILITY_TYPE_INVALID_BD       = -1000755007,
        XR_ERROR_IMAGE_BUFFER_EXHAUSTED_BD               = -1000755008;

    public static final int
        XR_TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD                            = 1000755000,
        XR_TYPE_CAMERA_PROPERTIES_GET_INFO_BD                                  = 1000755001,
        XR_TYPE_CAMERA_PROPERTIES_BD                                           = 1000755002,
        XR_TYPE_CAMERA_PROPERTY_FACING_BD                                      = 1000755003,
        XR_TYPE_CAMERA_PROPERTY_POSITION_BD                                    = 1000755004,
        XR_TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD                                 = 1000755005,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD                      = 1000755006,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD                               = 1000755007,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD = 1000755008,
        XR_TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD           = 1000755009,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD              = 1000755010,
        XR_TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD                        = 1000755011,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD                    = 1000755012,
        XR_TYPE_CAMERA_CAPABILITY_IMAGE_FORMAT_BD                              = 1000755013,
        XR_TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD                    = 1000755014,
        XR_TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD                              = 1000755015,
        XR_TYPE_CAMERA_DEVICE_CREATE_INFO_BD                                   = 1000755016,
        XR_TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD                             = 1000755017,
        XR_TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD                          = 1000755018,
        XR_TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD                    = 1000755019,
        XR_TYPE_CAMERA_INTRINSICS_BD                                           = 1000755020,
        XR_TYPE_CAMERA_EXTRINSICS_BD                                           = 1000755021,
        XR_TYPE_CAMERA_CAPTURE_BEGIN_INFO_BD                                   = 1000755022,
        XR_TYPE_CAMERA_IMAGE_ACQUIRE_INFO_BD                                   = 1000755023,
        XR_TYPE_CAMERA_IMAGE_BD                                                = 1000755024,
        XR_TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD                                = 1000755025,
        XR_TYPE_CAMERA_CAPABILITIES_BD                                         = 1000755026,
        XR_TYPE_CAMERA_CAPABILITY_TYPES_ENUMERATE_INFO_BD                      = 1000755027,
        XR_TYPE_CAMERA_CAPABILITY_TYPES_BD                                     = 1000755028,
        XR_TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD                        = 1000755029,
        XR_TYPE_CAMERA_PROPERTY_TYPES_BD                                       = 1000755030,
        XR_TYPE_AVAILABLE_CAMERA_BD                                            = 1000755031;

    public static final int
        XR_OBJECT_TYPE_CAMERA_DEVICE_BD          = 1000755000,
        XR_OBJECT_TYPE_CAMERA_CAPTURE_SESSION_BD = 1000755001;

    public static final int
        XR_CAMERA_PROPERTY_TYPE_FACING_BD      = 1,
        XR_CAMERA_PROPERTY_TYPE_POSITION_BD    = 2,
        XR_CAMERA_PROPERTY_TYPE_CAMERA_TYPE_BD = 3;

    public static final int XR_CAMERA_FACING_WORLD_BD = 1;

    public static final int
        XR_CAMERA_POSITION_UNSPECIFIED_BD = 1,
        XR_CAMERA_POSITION_LEFT_BD        = 2,
        XR_CAMERA_POSITION_RIGHT_BD       = 3;

    public static final int XR_CAMERA_TYPE_PASSTHROUGH_COLOR_BD = 1;

    public static final int
        XR_CAMERA_CAPABILITY_TYPE_IMAGE_RESOLUTION_AND_FRAME_RATE_BD = 1,
        XR_CAMERA_CAPABILITY_TYPE_IMAGE_FORMAT_BD                    = 2,
        XR_CAMERA_CAPABILITY_TYPE_DATA_TRANSFER_TYPE_BD              = 3,
        XR_CAMERA_CAPABILITY_TYPE_CAMERA_MODEL_BD                    = 4;

    public static final int XR_CAMERA_DATA_TRANSFER_TYPE_RAW_BUFFER_BD = 1;

    public static final int XR_CAMERA_IMAGE_FORMAT_RGBA_8888_BD = 1;

    public static final int XR_CAMERA_MODEL_PINHOLE_BD = 1;

    protected BDCameraImage() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrEnumerateAvailableCamerasBD ] ---

    /** {@code XrResult xrEnumerateAvailableCamerasBD(XrInstance instance, XrAvailableCamerasEnumerateInfoBD const * enumerateInfo, uint32_t cameraCapacityInput, uint32_t * cameraCountOutput, XrAvailableCameraBD * cameras)} */
    public static int nxrEnumerateAvailableCamerasBD(XrInstance instance, long enumerateInfo, int cameraCapacityInput, long cameraCountOutput, long cameras) {
        long __functionAddress = instance.getCapabilities().xrEnumerateAvailableCamerasBD;
        if (CHECKS) {
            check(__functionAddress);
            XrAvailableCamerasEnumerateInfoBD.validate(enumerateInfo);
        }
        return callPPPPI(instance.address(), enumerateInfo, cameraCapacityInput, cameraCountOutput, cameras, __functionAddress);
    }

    /** {@code XrResult xrEnumerateAvailableCamerasBD(XrInstance instance, XrAvailableCamerasEnumerateInfoBD const * enumerateInfo, uint32_t cameraCapacityInput, uint32_t * cameraCountOutput, XrAvailableCameraBD * cameras)} */
    @NativeType("XrResult")
    public static int xrEnumerateAvailableCamerasBD(XrInstance instance, @NativeType("XrAvailableCamerasEnumerateInfoBD const *") XrAvailableCamerasEnumerateInfoBD enumerateInfo, @NativeType("uint32_t *") IntBuffer cameraCountOutput, @NativeType("XrAvailableCameraBD *") XrAvailableCameraBD.@Nullable Buffer cameras) {
        if (CHECKS) {
            check(cameraCountOutput, 1);
        }
        return nxrEnumerateAvailableCamerasBD(instance, enumerateInfo.address(), remainingSafe(cameras), memAddress(cameraCountOutput), memAddressSafe(cameras));
    }

    // --- [ xrEnumerateCameraPropertyTypesBD ] ---

    /** {@code XrResult xrEnumerateCameraPropertyTypesBD(XrInstance instance, XrCameraPropertyTypesEnumerateInfoBD const * enumerateInfo, XrCameraPropertyTypesBD * propertyTypes)} */
    public static int nxrEnumerateCameraPropertyTypesBD(XrInstance instance, long enumerateInfo, long propertyTypes) {
        long __functionAddress = instance.getCapabilities().xrEnumerateCameraPropertyTypesBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(instance.address(), enumerateInfo, propertyTypes, __functionAddress);
    }

    /** {@code XrResult xrEnumerateCameraPropertyTypesBD(XrInstance instance, XrCameraPropertyTypesEnumerateInfoBD const * enumerateInfo, XrCameraPropertyTypesBD * propertyTypes)} */
    @NativeType("XrResult")
    public static int xrEnumerateCameraPropertyTypesBD(XrInstance instance, @NativeType("XrCameraPropertyTypesEnumerateInfoBD const *") XrCameraPropertyTypesEnumerateInfoBD enumerateInfo, @NativeType("XrCameraPropertyTypesBD *") XrCameraPropertyTypesBD propertyTypes) {
        return nxrEnumerateCameraPropertyTypesBD(instance, enumerateInfo.address(), propertyTypes.address());
    }

    // --- [ xrGetCameraPropertiesBD ] ---

    /** {@code XrResult xrGetCameraPropertiesBD(XrInstance instance, XrCameraPropertiesGetInfoBD const * getInfo, XrCameraPropertiesBD * properties)} */
    public static int nxrGetCameraPropertiesBD(XrInstance instance, long getInfo, long properties) {
        long __functionAddress = instance.getCapabilities().xrGetCameraPropertiesBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(instance.address(), getInfo, properties, __functionAddress);
    }

    /** {@code XrResult xrGetCameraPropertiesBD(XrInstance instance, XrCameraPropertiesGetInfoBD const * getInfo, XrCameraPropertiesBD * properties)} */
    @NativeType("XrResult")
    public static int xrGetCameraPropertiesBD(XrInstance instance, @NativeType("XrCameraPropertiesGetInfoBD const *") XrCameraPropertiesGetInfoBD getInfo, @NativeType("XrCameraPropertiesBD *") XrCameraPropertiesBD properties) {
        return nxrGetCameraPropertiesBD(instance, getInfo.address(), properties.address());
    }

    // --- [ xrEnumerateCameraCapabilityTypesBD ] ---

    /** {@code XrResult xrEnumerateCameraCapabilityTypesBD(XrInstance instance, XrCameraCapabilityTypesEnumerateInfoBD const * enumerateInfo, XrCameraCapabilityTypesBD * capabilityTypes)} */
    public static int nxrEnumerateCameraCapabilityTypesBD(XrInstance instance, long enumerateInfo, long capabilityTypes) {
        long __functionAddress = instance.getCapabilities().xrEnumerateCameraCapabilityTypesBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(instance.address(), enumerateInfo, capabilityTypes, __functionAddress);
    }

    /** {@code XrResult xrEnumerateCameraCapabilityTypesBD(XrInstance instance, XrCameraCapabilityTypesEnumerateInfoBD const * enumerateInfo, XrCameraCapabilityTypesBD * capabilityTypes)} */
    @NativeType("XrResult")
    public static int xrEnumerateCameraCapabilityTypesBD(XrInstance instance, @NativeType("XrCameraCapabilityTypesEnumerateInfoBD const *") XrCameraCapabilityTypesEnumerateInfoBD enumerateInfo, @NativeType("XrCameraCapabilityTypesBD *") XrCameraCapabilityTypesBD capabilityTypes) {
        return nxrEnumerateCameraCapabilityTypesBD(instance, enumerateInfo.address(), capabilityTypes.address());
    }

    // --- [ xrGetCameraSupportedCapabilitiesBD ] ---

    /** {@code XrResult xrGetCameraSupportedCapabilitiesBD(XrInstance instance, XrCameraSupportedCapabilitiesGetInfoBD const * getInfo, XrCameraSupportedCapabilitiesBD * capabilities)} */
    public static int nxrGetCameraSupportedCapabilitiesBD(XrInstance instance, long getInfo, long capabilities) {
        long __functionAddress = instance.getCapabilities().xrGetCameraSupportedCapabilitiesBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(instance.address(), getInfo, capabilities, __functionAddress);
    }

    /** {@code XrResult xrGetCameraSupportedCapabilitiesBD(XrInstance instance, XrCameraSupportedCapabilitiesGetInfoBD const * getInfo, XrCameraSupportedCapabilitiesBD * capabilities)} */
    @NativeType("XrResult")
    public static int xrGetCameraSupportedCapabilitiesBD(XrInstance instance, @NativeType("XrCameraSupportedCapabilitiesGetInfoBD const *") XrCameraSupportedCapabilitiesGetInfoBD getInfo, @NativeType("XrCameraSupportedCapabilitiesBD *") XrCameraSupportedCapabilitiesBD capabilities) {
        return nxrGetCameraSupportedCapabilitiesBD(instance, getInfo.address(), capabilities.address());
    }

    // --- [ xrCreateCameraDeviceAsyncBD ] ---

    /** {@code XrResult xrCreateCameraDeviceAsyncBD(XrInstance instance, XrCameraDeviceCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateCameraDeviceAsyncBD(XrInstance instance, long createInfo, long future) {
        long __functionAddress = instance.getCapabilities().xrCreateCameraDeviceAsyncBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(instance.address(), createInfo, future, __functionAddress);
    }

    /** {@code XrResult xrCreateCameraDeviceAsyncBD(XrInstance instance, XrCameraDeviceCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    @NativeType("XrResult")
    public static int xrCreateCameraDeviceAsyncBD(XrInstance instance, @NativeType("XrCameraDeviceCreateInfoBD const *") XrCameraDeviceCreateInfoBD createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateCameraDeviceAsyncBD(instance, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateCameraDeviceCompleteBD ] ---

    /** {@code XrResult xrCreateCameraDeviceCompleteBD(XrInstance instance, XrFutureEXT future, XrCreateCameraDeviceCompletionBD * completion)} */
    public static int nxrCreateCameraDeviceCompleteBD(XrInstance instance, long future, long completion) {
        long __functionAddress = instance.getCapabilities().xrCreateCameraDeviceCompleteBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPJPI(instance.address(), future, completion, __functionAddress);
    }

    /** {@code XrResult xrCreateCameraDeviceCompleteBD(XrInstance instance, XrFutureEXT future, XrCreateCameraDeviceCompletionBD * completion)} */
    @NativeType("XrResult")
    public static int xrCreateCameraDeviceCompleteBD(XrInstance instance, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateCameraDeviceCompletionBD *") XrCreateCameraDeviceCompletionBD completion) {
        return nxrCreateCameraDeviceCompleteBD(instance, future, completion.address());
    }

    // --- [ xrDestroyCameraDeviceBD ] ---

    /** {@code XrResult xrDestroyCameraDeviceBD(XrCameraDeviceBD device)} */
    @NativeType("XrResult")
    public static int xrDestroyCameraDeviceBD(XrCameraDeviceBD device) {
        long __functionAddress = device.getCapabilities().xrDestroyCameraDeviceBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPI(device.address(), __functionAddress);
    }

    // --- [ xrCreateCameraCaptureSessionAsyncBD ] ---

    /** {@code XrResult xrCreateCameraCaptureSessionAsyncBD(XrSession session, XrCameraCaptureSessionCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateCameraCaptureSessionAsyncBD(XrSession session, long createInfo, long future) {
        long __functionAddress = session.getCapabilities().xrCreateCameraCaptureSessionAsyncBD;
        if (CHECKS) {
            check(__functionAddress);
            XrCameraCaptureSessionCreateInfoBD.validate(createInfo);
        }
        return callPPPI(session.address(), createInfo, future, __functionAddress);
    }

    /** {@code XrResult xrCreateCameraCaptureSessionAsyncBD(XrSession session, XrCameraCaptureSessionCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    @NativeType("XrResult")
    public static int xrCreateCameraCaptureSessionAsyncBD(XrSession session, @NativeType("XrCameraCaptureSessionCreateInfoBD const *") XrCameraCaptureSessionCreateInfoBD createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateCameraCaptureSessionAsyncBD(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateCameraCaptureSessionCompleteBD ] ---

    /** {@code XrResult xrCreateCameraCaptureSessionCompleteBD(XrSession session, XrFutureEXT future, XrCreateCameraCaptureSessionCompletionBD * completion)} */
    public static int nxrCreateCameraCaptureSessionCompleteBD(XrSession session, long future, long completion) {
        long __functionAddress = session.getCapabilities().xrCreateCameraCaptureSessionCompleteBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPJPI(session.address(), future, completion, __functionAddress);
    }

    /** {@code XrResult xrCreateCameraCaptureSessionCompleteBD(XrSession session, XrFutureEXT future, XrCreateCameraCaptureSessionCompletionBD * completion)} */
    @NativeType("XrResult")
    public static int xrCreateCameraCaptureSessionCompleteBD(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateCameraCaptureSessionCompletionBD *") XrCreateCameraCaptureSessionCompletionBD completion) {
        return nxrCreateCameraCaptureSessionCompleteBD(session, future, completion.address());
    }

    // --- [ xrDestroyCameraCaptureSessionBD ] ---

    /** {@code XrResult xrDestroyCameraCaptureSessionBD(XrCameraCaptureSessionBD captureSession)} */
    @NativeType("XrResult")
    public static int xrDestroyCameraCaptureSessionBD(XrCameraCaptureSessionBD captureSession) {
        long __functionAddress = captureSession.getCapabilities().xrDestroyCameraCaptureSessionBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPI(captureSession.address(), __functionAddress);
    }

    // --- [ xrBeginCameraCaptureBD ] ---

    /** {@code XrResult xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, XrCameraCaptureBeginInfoBD const * beginInfo)} */
    public static int nxrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, long beginInfo) {
        long __functionAddress = captureSession.getCapabilities().xrBeginCameraCaptureBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPI(captureSession.address(), beginInfo, __functionAddress);
    }

    /** {@code XrResult xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, XrCameraCaptureBeginInfoBD const * beginInfo)} */
    @NativeType("XrResult")
    public static int xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraCaptureBeginInfoBD const *") XrCameraCaptureBeginInfoBD beginInfo) {
        return nxrBeginCameraCaptureBD(captureSession, beginInfo.address());
    }

    // --- [ xrEndCameraCaptureBD ] ---

    /** {@code XrResult xrEndCameraCaptureBD(XrCameraCaptureSessionBD captureSession)} */
    @NativeType("XrResult")
    public static int xrEndCameraCaptureBD(XrCameraCaptureSessionBD captureSession) {
        long __functionAddress = captureSession.getCapabilities().xrEndCameraCaptureBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPI(captureSession.address(), __functionAddress);
    }

    // --- [ xrAcquireCameraImageBD ] ---

    /** {@code XrResult xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageAcquireInfoBD const * acquireInfo, XrCameraImageBD * image)} */
    public static int nxrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, long acquireInfo, long image) {
        long __functionAddress = captureSession.getCapabilities().xrAcquireCameraImageBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPPPI(captureSession.address(), acquireInfo, image, __functionAddress);
    }

    /** {@code XrResult xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageAcquireInfoBD const * acquireInfo, XrCameraImageBD * image)} */
    @NativeType("XrResult")
    public static int xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageAcquireInfoBD const *") XrCameraImageAcquireInfoBD acquireInfo, @NativeType("XrCameraImageBD *") XrCameraImageBD image) {
        return nxrAcquireCameraImageBD(captureSession, acquireInfo.address(), image.address());
    }

    // --- [ xrGetCameraImageDataBD ] ---

    /** {@code XrResult xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId, XrCameraImageDataBaseHeaderBD * imageData)} */
    public static int nxrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, long imageId, long imageData) {
        long __functionAddress = captureSession.getCapabilities().xrGetCameraImageDataBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPJPI(captureSession.address(), imageId, imageData, __functionAddress);
    }

    /** {@code XrResult xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId, XrCameraImageDataBaseHeaderBD * imageData)} */
    @NativeType("XrResult")
    public static int xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageIdBD") long imageId, @NativeType("XrCameraImageDataBaseHeaderBD *") XrCameraImageDataBaseHeaderBD imageData) {
        return nxrGetCameraImageDataBD(captureSession, imageId, imageData.address());
    }

    // --- [ xrReleaseCameraImageBD ] ---

    /** {@code XrResult xrReleaseCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId)} */
    @NativeType("XrResult")
    public static int xrReleaseCameraImageBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageIdBD") long imageId) {
        long __functionAddress = captureSession.getCapabilities().xrReleaseCameraImageBD;
        if (CHECKS) {
            check(__functionAddress);
        }
        return callPJI(captureSession.address(), imageId, __functionAddress);
    }

}