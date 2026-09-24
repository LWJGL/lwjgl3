/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package openxr.templates

import org.lwjgl.generator.*
import openxr.*

val BD_camera_image = "BDCameraImage".nativeClassXR("BD_camera_image", type = "instance", postfix = "BD") {
    ints(
        "BD_camera_image_SPEC_VERSION".."1"
    )

    strings(
        "BD_CAMERA_IMAGE_EXTENSION_NAME".."XR_BD_camera_image"
    )

    XrResult.values(
        "ERROR_CAMERA_UNAVAILABLE_BD".."-1000755000",
        "ERROR_CAMERA_OCCUPIED_BD".."-1000755001",
        "ERROR_CAMERA_CAPTURE_SESSION_CAPTURING_BD".."-1000755002",
        "ERROR_CAMERA_CAPTURE_SESSION_NOT_CAPTURING_BD".."-1000755003",
        "ERROR_CAMERA_ID_INVALID_BD".."-1000755004",
        "ERROR_CAMERA_IMAGE_ID_INVALID_BD".."-1000755005",
        "ERROR_CAMERA_PROPERTY_TYPE_INVALID_BD".."-1000755006",
        "ERROR_CAMERA_CAPABILITY_TYPE_INVALID_BD".."-1000755007",
        "ERROR_IMAGE_BUFFER_EXHAUSTED_BD".."-1000755008"
    )

    XrStructureType.values(
        "TYPE_AVAILABLE_CAMERAS_ENUMERATE_INFO_BD".."1000755000",
        "TYPE_CAMERA_PROPERTIES_GET_INFO_BD".."1000755001",
        "TYPE_CAMERA_PROPERTIES_BD".."1000755002",
        "TYPE_CAMERA_PROPERTY_FACING_BD".."1000755003",
        "TYPE_CAMERA_PROPERTY_POSITION_BD".."1000755004",
        "TYPE_CAMERA_PROPERTY_CAMERA_TYPE_BD".."1000755005",
        "TYPE_CAMERA_SUPPORTED_CAPABILITIES_GET_INFO_BD".."1000755006",
        "TYPE_CAMERA_SUPPORTED_CAPABILITIES_BD".."1000755007",
        "TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD".."1000755008",
        "TYPE_CAMERA_CAPABILITY_IMAGE_RESOLUTION_AND_FRAME_RATE_BD".."1000755009",
        "TYPE_CAMERA_SUPPORTED_CAPABILITY_DATA_TRANSFER_TYPE_BD".."1000755010",
        "TYPE_CAMERA_CAPABILITY_DATA_TRANSFER_TYPE_BD".."1000755011",
        "TYPE_CAMERA_SUPPORTED_CAPABILITY_IMAGE_FORMAT_BD".."1000755012",
        "TYPE_CAMERA_CAPABILITY_IMAGE_FORMAT_BD".."1000755013",
        "TYPE_CAMERA_SUPPORTED_CAPABILITY_CAMERA_MODEL_BD".."1000755014",
        "TYPE_CAMERA_CAPABILITY_CAMERA_MODEL_BD".."1000755015",
        "TYPE_CAMERA_DEVICE_CREATE_INFO_BD".."1000755016",
        "TYPE_CREATE_CAMERA_DEVICE_COMPLETION_BD".."1000755017",
        "TYPE_CAMERA_CAPTURE_SESSION_CREATE_INFO_BD".."1000755018",
        "TYPE_CREATE_CAMERA_CAPTURE_SESSION_COMPLETION_BD".."1000755019",
        "TYPE_CAMERA_INTRINSICS_BD".."1000755020",
        "TYPE_CAMERA_EXTRINSICS_BD".."1000755021",
        "TYPE_CAMERA_CAPTURE_BEGIN_INFO_BD".."1000755022",
        "TYPE_CAMERA_IMAGE_ACQUIRE_INFO_BD".."1000755023",
        "TYPE_CAMERA_IMAGE_BD".."1000755024",
        "TYPE_CAMERA_IMAGE_DATA_RAW_BUFFER_BD".."1000755025",
        "TYPE_CAMERA_CAPABILITIES_BD".."1000755026",
        "TYPE_CAMERA_CAPABILITY_TYPES_ENUMERATE_INFO_BD".."1000755027",
        "TYPE_CAMERA_CAPABILITY_TYPES_BD".."1000755028",
        "TYPE_CAMERA_PROPERTY_TYPES_ENUMERATE_INFO_BD".."1000755029",
        "TYPE_CAMERA_PROPERTY_TYPES_BD".."1000755030",
        "TYPE_AVAILABLE_CAMERA_BD".."1000755031"
    )

    XrObjectType.values(
        "OBJECT_TYPE_CAMERA_DEVICE_BD".."1000755000",
        "OBJECT_TYPE_CAMERA_CAPTURE_SESSION_BD".."1000755001"
    )

    XrCameraPropertyTypeBD.values(
        "CAMERA_PROPERTY_TYPE_FACING_BD".."1",
        "CAMERA_PROPERTY_TYPE_POSITION_BD".."2",
        "CAMERA_PROPERTY_TYPE_CAMERA_TYPE_BD".."3"
    )

    XrCameraFacingBD.values(
        "CAMERA_FACING_WORLD_BD".."1"
    )

    XrCameraPositionBD.values(
        "CAMERA_POSITION_UNSPECIFIED_BD".."1",
        "CAMERA_POSITION_LEFT_BD".."2",
        "CAMERA_POSITION_RIGHT_BD".."3"
    )

    XrCameraTypeBD.values(
        "CAMERA_TYPE_PASSTHROUGH_COLOR_BD".."1"
    )

    XrCameraCapabilityTypeBD.values(
        "CAMERA_CAPABILITY_TYPE_IMAGE_RESOLUTION_AND_FRAME_RATE_BD".."1",
        "CAMERA_CAPABILITY_TYPE_IMAGE_FORMAT_BD".."2",
        "CAMERA_CAPABILITY_TYPE_DATA_TRANSFER_TYPE_BD".."3",
        "CAMERA_CAPABILITY_TYPE_CAMERA_MODEL_BD".."4"
    )

    XrCameraDataTransferTypeBD.values(
        "CAMERA_DATA_TRANSFER_TYPE_RAW_BUFFER_BD".."1"
    )

    XrCameraImageFormatBD.values(
        "CAMERA_IMAGE_FORMAT_RGBA_8888_BD".."1"
    )

    XrCameraModelBD.values(
        "CAMERA_MODEL_PINHOLE_BD".."1"
    )

    XrResult(
        "EnumerateAvailableCamerasBD",

        XrInstance("instance"),
        XrAvailableCamerasEnumerateInfoBD.const.p("enumerateInfo"),
        AutoSize("cameras")..uint32_t("cameraCapacityInput"),
        Check(1)..uint32_t.p("cameraCountOutput"),
        nullable..XrAvailableCameraBD.p("cameras")
    )

    XrResult(
        "EnumerateCameraPropertyTypesBD",

        XrInstance("instance"),
        XrCameraPropertyTypesEnumerateInfoBD.const.p("enumerateInfo"),
        XrCameraPropertyTypesBD.p("propertyTypes")
    )

    XrResult(
        "GetCameraPropertiesBD",

        XrInstance("instance"),
        XrCameraPropertiesGetInfoBD.const.p("getInfo"),
        XrCameraPropertiesBD.p("properties")
    )

    XrResult(
        "EnumerateCameraCapabilityTypesBD",

        XrInstance("instance"),
        XrCameraCapabilityTypesEnumerateInfoBD.const.p("enumerateInfo"),
        XrCameraCapabilityTypesBD.p("capabilityTypes")
    )

    XrResult(
        "GetCameraSupportedCapabilitiesBD",

        XrInstance("instance"),
        XrCameraSupportedCapabilitiesGetInfoBD.const.p("getInfo"),
        XrCameraSupportedCapabilitiesBD.p("capabilities")
    )

    XrResult(
        "CreateCameraDeviceAsyncBD",

        XrInstance("instance"),
        XrCameraDeviceCreateInfoBD.const.p("createInfo"),
        Check(1)..XrFutureEXT.p("future")
    )

    XrResult(
        "CreateCameraDeviceCompleteBD",

        XrInstance("instance"),
        XrFutureEXT("future"),
        XrCreateCameraDeviceCompletionBD.p("completion")
    )

    XrResult(
        "DestroyCameraDeviceBD",

        XrCameraDeviceBD("device")
    )

    XrResult(
        "CreateCameraCaptureSessionAsyncBD",

        XrSession("session"),
        XrCameraCaptureSessionCreateInfoBD.const.p("createInfo"),
        Check(1)..XrFutureEXT.p("future")
    )

    XrResult(
        "CreateCameraCaptureSessionCompleteBD",

        XrSession("session"),
        XrFutureEXT("future"),
        XrCreateCameraCaptureSessionCompletionBD.p("completion")
    )

    XrResult(
        "DestroyCameraCaptureSessionBD",

        XrCameraCaptureSessionBD("captureSession")
    )

    XrResult(
        "BeginCameraCaptureBD",

        XrCameraCaptureSessionBD("captureSession"),
        XrCameraCaptureBeginInfoBD.const.p("beginInfo")
    )

    XrResult(
        "EndCameraCaptureBD",

        XrCameraCaptureSessionBD("captureSession")
    )

    XrResult(
        "AcquireCameraImageBD",

        XrCameraCaptureSessionBD("captureSession"),
        XrCameraImageAcquireInfoBD.const.p("acquireInfo"),
        XrCameraImageBD.p("image")
    )

    XrResult(
        "GetCameraImageDataBD",

        XrCameraCaptureSessionBD("captureSession"),
        XrCameraImageIdBD("imageId"),
        XrCameraImageDataBaseHeaderBD.p("imageData")
    )

    XrResult(
        "ReleaseCameraImageBD",

        XrCameraCaptureSessionBD("captureSession"),
        XrCameraImageIdBD("imageId")
    )
}