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

public class BDCameraImage {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int EnumerateAvailableCamerasBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long enumerateInfo, @FFMUnsigned int cameraCapacityInput, @FFMPointer long cameraCountOutput, @FFMNullable @FFMPointer long cameras);
        int EnumerateCameraPropertyTypesBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long enumerateInfo, @FFMPointer long propertyTypes);
        int GetCameraPropertiesBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long getInfo, @FFMPointer long properties);
        int EnumerateCameraCapabilityTypesBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long enumerateInfo, @FFMPointer long capabilityTypes);
        int GetCameraSupportedCapabilitiesBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long getInfo, @FFMPointer long capabilities);
        int CreateCameraDeviceAsyncBD(MemorySegment __functionAddress, @FFMPointer long instance, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateCameraDeviceCompleteBD(MemorySegment __functionAddress, @FFMPointer long instance, long future, @FFMPointer long completion);
        int DestroyCameraDeviceBD(MemorySegment __functionAddress, @FFMPointer long device);
        int CreateCameraCaptureSessionAsyncBD(MemorySegment __functionAddress, @FFMPointer long session, @FFMPointer long createInfo, @FFMPointer long future);
        int CreateCameraCaptureSessionCompleteBD(MemorySegment __functionAddress, @FFMPointer long session, long future, @FFMPointer long completion);
        int DestroyCameraCaptureSessionBD(MemorySegment __functionAddress, @FFMPointer long captureSession);
        int BeginCameraCaptureBD(MemorySegment __functionAddress, @FFMPointer long captureSession, @FFMPointer long beginInfo);
        int EndCameraCaptureBD(MemorySegment __functionAddress, @FFMPointer long captureSession);
        int AcquireCameraImageBD(MemorySegment __functionAddress, @FFMPointer long captureSession, @FFMPointer long acquireInfo, @FFMPointer long image);
        int GetCameraImageDataBD(MemorySegment __functionAddress, @FFMPointer long captureSession, long imageId, @FFMPointer long imageData);
        int ReleaseCameraImageBD(MemorySegment __functionAddress, @FFMPointer long captureSession, long imageId);
    }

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
        var __functionAddress = instance.capabilities().xrEnumerateAvailableCamerasBD;
        if (CHECKS) {
            XrAvailableCamerasEnumerateInfoBD.validate(enumerateInfo);
        }
        return $.EnumerateAvailableCamerasBD(__functionAddress, instance.address(), enumerateInfo, cameraCapacityInput, cameraCountOutput, cameras);
    }

    /** {@code XrResult xrEnumerateAvailableCamerasBD(XrInstance instance, XrAvailableCamerasEnumerateInfoBD const * enumerateInfo, uint32_t cameraCapacityInput, uint32_t * cameraCountOutput, XrAvailableCameraBD * cameras)} */
    public static @NativeType("XrResult") int xrEnumerateAvailableCamerasBD(XrInstance instance, @NativeType("XrAvailableCamerasEnumerateInfoBD const *") XrAvailableCamerasEnumerateInfoBD enumerateInfo, @NativeType("uint32_t *") IntBuffer cameraCountOutput, @NativeType("XrAvailableCameraBD *") XrAvailableCameraBD.@Nullable Buffer cameras) {
        if (CHECKS) {
            check(cameraCountOutput, 1);
        }
        return nxrEnumerateAvailableCamerasBD(instance, enumerateInfo.address(), remainingSafe(cameras), memAddress(cameraCountOutput), memAddressSafe(cameras));
    }

    // --- [ xrEnumerateCameraPropertyTypesBD ] ---

    /** {@code XrResult xrEnumerateCameraPropertyTypesBD(XrInstance instance, XrCameraPropertyTypesEnumerateInfoBD const * enumerateInfo, XrCameraPropertyTypesBD * propertyTypes)} */
    public static int nxrEnumerateCameraPropertyTypesBD(XrInstance instance, long enumerateInfo, long propertyTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateCameraPropertyTypesBD;
        return $.EnumerateCameraPropertyTypesBD(__functionAddress, instance.address(), enumerateInfo, propertyTypes);
    }

    /** {@code XrResult xrEnumerateCameraPropertyTypesBD(XrInstance instance, XrCameraPropertyTypesEnumerateInfoBD const * enumerateInfo, XrCameraPropertyTypesBD * propertyTypes)} */
    public static @NativeType("XrResult") int xrEnumerateCameraPropertyTypesBD(XrInstance instance, @NativeType("XrCameraPropertyTypesEnumerateInfoBD const *") XrCameraPropertyTypesEnumerateInfoBD enumerateInfo, @NativeType("XrCameraPropertyTypesBD *") XrCameraPropertyTypesBD propertyTypes) {
        return nxrEnumerateCameraPropertyTypesBD(instance, enumerateInfo.address(), propertyTypes.address());
    }

    // --- [ xrGetCameraPropertiesBD ] ---

    /** {@code XrResult xrGetCameraPropertiesBD(XrInstance instance, XrCameraPropertiesGetInfoBD const * getInfo, XrCameraPropertiesBD * properties)} */
    public static int nxrGetCameraPropertiesBD(XrInstance instance, long getInfo, long properties) {
        var __functionAddress = instance.capabilities().xrGetCameraPropertiesBD;
        return $.GetCameraPropertiesBD(__functionAddress, instance.address(), getInfo, properties);
    }

    /** {@code XrResult xrGetCameraPropertiesBD(XrInstance instance, XrCameraPropertiesGetInfoBD const * getInfo, XrCameraPropertiesBD * properties)} */
    public static @NativeType("XrResult") int xrGetCameraPropertiesBD(XrInstance instance, @NativeType("XrCameraPropertiesGetInfoBD const *") XrCameraPropertiesGetInfoBD getInfo, @NativeType("XrCameraPropertiesBD *") XrCameraPropertiesBD properties) {
        return nxrGetCameraPropertiesBD(instance, getInfo.address(), properties.address());
    }

    // --- [ xrEnumerateCameraCapabilityTypesBD ] ---

    /** {@code XrResult xrEnumerateCameraCapabilityTypesBD(XrInstance instance, XrCameraCapabilityTypesEnumerateInfoBD const * enumerateInfo, XrCameraCapabilityTypesBD * capabilityTypes)} */
    public static int nxrEnumerateCameraCapabilityTypesBD(XrInstance instance, long enumerateInfo, long capabilityTypes) {
        var __functionAddress = instance.capabilities().xrEnumerateCameraCapabilityTypesBD;
        return $.EnumerateCameraCapabilityTypesBD(__functionAddress, instance.address(), enumerateInfo, capabilityTypes);
    }

    /** {@code XrResult xrEnumerateCameraCapabilityTypesBD(XrInstance instance, XrCameraCapabilityTypesEnumerateInfoBD const * enumerateInfo, XrCameraCapabilityTypesBD * capabilityTypes)} */
    public static @NativeType("XrResult") int xrEnumerateCameraCapabilityTypesBD(XrInstance instance, @NativeType("XrCameraCapabilityTypesEnumerateInfoBD const *") XrCameraCapabilityTypesEnumerateInfoBD enumerateInfo, @NativeType("XrCameraCapabilityTypesBD *") XrCameraCapabilityTypesBD capabilityTypes) {
        return nxrEnumerateCameraCapabilityTypesBD(instance, enumerateInfo.address(), capabilityTypes.address());
    }

    // --- [ xrGetCameraSupportedCapabilitiesBD ] ---

    /** {@code XrResult xrGetCameraSupportedCapabilitiesBD(XrInstance instance, XrCameraSupportedCapabilitiesGetInfoBD const * getInfo, XrCameraSupportedCapabilitiesBD * capabilities)} */
    public static int nxrGetCameraSupportedCapabilitiesBD(XrInstance instance, long getInfo, long capabilities) {
        var __functionAddress = instance.capabilities().xrGetCameraSupportedCapabilitiesBD;
        return $.GetCameraSupportedCapabilitiesBD(__functionAddress, instance.address(), getInfo, capabilities);
    }

    /** {@code XrResult xrGetCameraSupportedCapabilitiesBD(XrInstance instance, XrCameraSupportedCapabilitiesGetInfoBD const * getInfo, XrCameraSupportedCapabilitiesBD * capabilities)} */
    public static @NativeType("XrResult") int xrGetCameraSupportedCapabilitiesBD(XrInstance instance, @NativeType("XrCameraSupportedCapabilitiesGetInfoBD const *") XrCameraSupportedCapabilitiesGetInfoBD getInfo, @NativeType("XrCameraSupportedCapabilitiesBD *") XrCameraSupportedCapabilitiesBD capabilities) {
        return nxrGetCameraSupportedCapabilitiesBD(instance, getInfo.address(), capabilities.address());
    }

    // --- [ xrCreateCameraDeviceAsyncBD ] ---

    /** {@code XrResult xrCreateCameraDeviceAsyncBD(XrInstance instance, XrCameraDeviceCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateCameraDeviceAsyncBD(XrInstance instance, long createInfo, long future) {
        var __functionAddress = instance.capabilities().xrCreateCameraDeviceAsyncBD;
        return $.CreateCameraDeviceAsyncBD(__functionAddress, instance.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateCameraDeviceAsyncBD(XrInstance instance, XrCameraDeviceCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateCameraDeviceAsyncBD(XrInstance instance, @NativeType("XrCameraDeviceCreateInfoBD const *") XrCameraDeviceCreateInfoBD createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateCameraDeviceAsyncBD(instance, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateCameraDeviceCompleteBD ] ---

    /** {@code XrResult xrCreateCameraDeviceCompleteBD(XrInstance instance, XrFutureEXT future, XrCreateCameraDeviceCompletionBD * completion)} */
    public static int nxrCreateCameraDeviceCompleteBD(XrInstance instance, long future, long completion) {
        var __functionAddress = instance.capabilities().xrCreateCameraDeviceCompleteBD;
        return $.CreateCameraDeviceCompleteBD(__functionAddress, instance.address(), future, completion);
    }

    /** {@code XrResult xrCreateCameraDeviceCompleteBD(XrInstance instance, XrFutureEXT future, XrCreateCameraDeviceCompletionBD * completion)} */
    public static @NativeType("XrResult") int xrCreateCameraDeviceCompleteBD(XrInstance instance, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateCameraDeviceCompletionBD *") XrCreateCameraDeviceCompletionBD completion) {
        return nxrCreateCameraDeviceCompleteBD(instance, future, completion.address());
    }

    // --- [ xrDestroyCameraDeviceBD ] ---

    /** {@code XrResult xrDestroyCameraDeviceBD(XrCameraDeviceBD device)} */
    public static @NativeType("XrResult") int xrDestroyCameraDeviceBD(XrCameraDeviceBD device) {
        var __functionAddress = device.capabilities().xrDestroyCameraDeviceBD;
        return $.DestroyCameraDeviceBD(__functionAddress, device.address());
    }

    // --- [ xrCreateCameraCaptureSessionAsyncBD ] ---

    /** {@code XrResult xrCreateCameraCaptureSessionAsyncBD(XrSession session, XrCameraCaptureSessionCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static int nxrCreateCameraCaptureSessionAsyncBD(XrSession session, long createInfo, long future) {
        var __functionAddress = session.capabilities().xrCreateCameraCaptureSessionAsyncBD;
        if (CHECKS) {
            XrCameraCaptureSessionCreateInfoBD.validate(createInfo);
        }
        return $.CreateCameraCaptureSessionAsyncBD(__functionAddress, session.address(), createInfo, future);
    }

    /** {@code XrResult xrCreateCameraCaptureSessionAsyncBD(XrSession session, XrCameraCaptureSessionCreateInfoBD const * createInfo, XrFutureEXT * future)} */
    public static @NativeType("XrResult") int xrCreateCameraCaptureSessionAsyncBD(XrSession session, @NativeType("XrCameraCaptureSessionCreateInfoBD const *") XrCameraCaptureSessionCreateInfoBD createInfo, @NativeType("XrFutureEXT *") LongBuffer future) {
        if (CHECKS) {
            check(future, 1);
        }
        return nxrCreateCameraCaptureSessionAsyncBD(session, createInfo.address(), memAddress(future));
    }

    // --- [ xrCreateCameraCaptureSessionCompleteBD ] ---

    /** {@code XrResult xrCreateCameraCaptureSessionCompleteBD(XrSession session, XrFutureEXT future, XrCreateCameraCaptureSessionCompletionBD * completion)} */
    public static int nxrCreateCameraCaptureSessionCompleteBD(XrSession session, long future, long completion) {
        var __functionAddress = session.capabilities().xrCreateCameraCaptureSessionCompleteBD;
        return $.CreateCameraCaptureSessionCompleteBD(__functionAddress, session.address(), future, completion);
    }

    /** {@code XrResult xrCreateCameraCaptureSessionCompleteBD(XrSession session, XrFutureEXT future, XrCreateCameraCaptureSessionCompletionBD * completion)} */
    public static @NativeType("XrResult") int xrCreateCameraCaptureSessionCompleteBD(XrSession session, @NativeType("XrFutureEXT") long future, @NativeType("XrCreateCameraCaptureSessionCompletionBD *") XrCreateCameraCaptureSessionCompletionBD completion) {
        return nxrCreateCameraCaptureSessionCompleteBD(session, future, completion.address());
    }

    // --- [ xrDestroyCameraCaptureSessionBD ] ---

    /** {@code XrResult xrDestroyCameraCaptureSessionBD(XrCameraCaptureSessionBD captureSession)} */
    public static @NativeType("XrResult") int xrDestroyCameraCaptureSessionBD(XrCameraCaptureSessionBD captureSession) {
        var __functionAddress = captureSession.capabilities().xrDestroyCameraCaptureSessionBD;
        return $.DestroyCameraCaptureSessionBD(__functionAddress, captureSession.address());
    }

    // --- [ xrBeginCameraCaptureBD ] ---

    /** {@code XrResult xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, XrCameraCaptureBeginInfoBD const * beginInfo)} */
    public static int nxrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, long beginInfo) {
        var __functionAddress = captureSession.capabilities().xrBeginCameraCaptureBD;
        return $.BeginCameraCaptureBD(__functionAddress, captureSession.address(), beginInfo);
    }

    /** {@code XrResult xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, XrCameraCaptureBeginInfoBD const * beginInfo)} */
    public static @NativeType("XrResult") int xrBeginCameraCaptureBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraCaptureBeginInfoBD const *") XrCameraCaptureBeginInfoBD beginInfo) {
        return nxrBeginCameraCaptureBD(captureSession, beginInfo.address());
    }

    // --- [ xrEndCameraCaptureBD ] ---

    /** {@code XrResult xrEndCameraCaptureBD(XrCameraCaptureSessionBD captureSession)} */
    public static @NativeType("XrResult") int xrEndCameraCaptureBD(XrCameraCaptureSessionBD captureSession) {
        var __functionAddress = captureSession.capabilities().xrEndCameraCaptureBD;
        return $.EndCameraCaptureBD(__functionAddress, captureSession.address());
    }

    // --- [ xrAcquireCameraImageBD ] ---

    /** {@code XrResult xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageAcquireInfoBD const * acquireInfo, XrCameraImageBD * image)} */
    public static int nxrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, long acquireInfo, long image) {
        var __functionAddress = captureSession.capabilities().xrAcquireCameraImageBD;
        return $.AcquireCameraImageBD(__functionAddress, captureSession.address(), acquireInfo, image);
    }

    /** {@code XrResult xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageAcquireInfoBD const * acquireInfo, XrCameraImageBD * image)} */
    public static @NativeType("XrResult") int xrAcquireCameraImageBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageAcquireInfoBD const *") XrCameraImageAcquireInfoBD acquireInfo, @NativeType("XrCameraImageBD *") XrCameraImageBD image) {
        return nxrAcquireCameraImageBD(captureSession, acquireInfo.address(), image.address());
    }

    // --- [ xrGetCameraImageDataBD ] ---

    /** {@code XrResult xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId, XrCameraImageDataBaseHeaderBD * imageData)} */
    public static int nxrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, long imageId, long imageData) {
        var __functionAddress = captureSession.capabilities().xrGetCameraImageDataBD;
        return $.GetCameraImageDataBD(__functionAddress, captureSession.address(), imageId, imageData);
    }

    /** {@code XrResult xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId, XrCameraImageDataBaseHeaderBD * imageData)} */
    public static @NativeType("XrResult") int xrGetCameraImageDataBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageIdBD") long imageId, @NativeType("XrCameraImageDataBaseHeaderBD *") XrCameraImageDataBaseHeaderBD imageData) {
        return nxrGetCameraImageDataBD(captureSession, imageId, imageData.address());
    }

    // --- [ xrReleaseCameraImageBD ] ---

    /** {@code XrResult xrReleaseCameraImageBD(XrCameraCaptureSessionBD captureSession, XrCameraImageIdBD imageId)} */
    public static @NativeType("XrResult") int xrReleaseCameraImageBD(XrCameraCaptureSessionBD captureSession, @NativeType("XrCameraImageIdBD") long imageId) {
        var __functionAddress = captureSession.capabilities().xrReleaseCameraImageBD;
        return $.ReleaseCameraImageBD(__functionAddress, captureSession.address(), imageId);
    }

}