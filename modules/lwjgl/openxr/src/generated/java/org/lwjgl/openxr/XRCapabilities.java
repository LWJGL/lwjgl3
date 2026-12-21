/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import java.lang.foreign.*;
import java.util.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;

@SuppressWarnings("SimplifiableIfStatement")
public class XRCapabilities {

    // XR10
    public final MemorySegment
        xrDestroyInstance,
        xrGetInstanceProperties,
        xrPollEvent,
        xrResultToString,
        xrStructureTypeToString,
        xrGetSystem,
        xrGetSystemProperties,
        xrEnumerateEnvironmentBlendModes,
        xrCreateSession,
        xrDestroySession,
        xrEnumerateReferenceSpaces,
        xrCreateReferenceSpace,
        xrGetReferenceSpaceBoundsRect,
        xrCreateActionSpace,
        xrLocateSpace,
        xrDestroySpace,
        xrEnumerateViewConfigurations,
        xrGetViewConfigurationProperties,
        xrEnumerateViewConfigurationViews,
        xrEnumerateSwapchainFormats,
        xrCreateSwapchain,
        xrDestroySwapchain,
        xrEnumerateSwapchainImages,
        xrAcquireSwapchainImage,
        xrWaitSwapchainImage,
        xrReleaseSwapchainImage,
        xrBeginSession,
        xrEndSession,
        xrRequestExitSession,
        xrWaitFrame,
        xrBeginFrame,
        xrEndFrame,
        xrLocateViews,
        xrStringToPath,
        xrPathToString,
        xrCreateActionSet,
        xrDestroyActionSet,
        xrCreateAction,
        xrDestroyAction,
        xrSuggestInteractionProfileBindings,
        xrAttachSessionActionSets,
        xrGetCurrentInteractionProfile,
        xrGetActionStateBoolean,
        xrGetActionStateFloat,
        xrGetActionStateVector2f,
        xrGetActionStatePose,
        xrSyncActions,
        xrEnumerateBoundSourcesForAction,
        xrGetInputSourceLocalizedName,
        xrApplyHapticFeedback,
        xrStopHapticFeedback;

    // XR11
    public final MemorySegment
        xrLocateSpaces;

    // ALMALENCE_digital_lens_control
    public final MemorySegment
        xrSetDigitalLensControlALMALENCE;

    // ANDROID_anchor_sharing_export
    public final MemorySegment
        xrShareAnchorANDROID,
        xrUnshareAnchorANDROID;

    // ANDROID_composition_layer_passthrough_mesh
    public final MemorySegment
        xrCreatePassthroughLayerANDROID,
        xrDestroyPassthroughLayerANDROID,
        xrSetPassthroughLayerMeshANDROID;

    // ANDROID_device_anchor_persistence
    public final MemorySegment
        xrEnumerateSupportedPersistenceAnchorTypesANDROID,
        xrCreateDeviceAnchorPersistenceANDROID,
        xrDestroyDeviceAnchorPersistenceANDROID,
        xrPersistAnchorANDROID,
        xrGetAnchorPersistStateANDROID,
        xrCreatePersistedAnchorSpaceANDROID,
        xrEnumeratePersistedAnchorsANDROID,
        xrUnpersistAnchorANDROID;

    // ANDROID_eye_tracking
    public final MemorySegment
        xrCreateEyeTrackerANDROID,
        xrDestroyEyeTrackerANDROID,
        xrGetFineTrackingEyesInfoANDROID,
        xrGetCoarseTrackingEyesInfoANDROID;

    // ANDROID_face_tracking
    public final MemorySegment
        xrCreateFaceTrackerANDROID,
        xrDestroyFaceTrackerANDROID,
        xrGetFaceStateANDROID,
        xrGetFaceCalibrationStateANDROID;

    // ANDROID_geospatial
    public final MemorySegment
        xrCreateGeospatialTrackerANDROID,
        xrDestroyGeospatialTrackerANDROID,
        xrLocateGeospatialPoseFromPoseANDROID,
        xrLocateGeospatialPoseANDROID,
        xrCheckVpsAvailabilityAsyncANDROID,
        xrCheckVpsAvailabilityCompleteANDROID;

    // ANDROID_geospatial_anchor
    public final MemorySegment
        xrCreateGeospatialAnchorANDROID,
        xrCreateSurfaceAnchorAsyncANDROID,
        xrCreateSurfaceAnchorCompleteANDROID;

    // ANDROID_google_cloud_auth
    public final MemorySegment
        xrSetGoogleCloudAuthAsyncANDROID,
        xrSetGoogleCloudAuthCompleteANDROID;

    // ANDROID_light_estimation
    public final MemorySegment
        xrCreateLightEstimatorANDROID,
        xrDestroyLightEstimatorANDROID,
        xrGetLightEstimateANDROID;

    // ANDROID_passthrough_camera_state
    public final MemorySegment
        xrGetPassthroughCameraStateANDROID;

    // ANDROID_performance_metrics
    public final MemorySegment
        xrEnumeratePerformanceMetricsCounterPathsANDROID,
        xrSetPerformanceMetricsStateANDROID,
        xrGetPerformanceMetricsStateANDROID,
        xrQueryPerformanceMetricsCounterANDROID;

    // ANDROID_raycast
    public final MemorySegment
        xrEnumerateRaycastSupportedTrackableTypesANDROID,
        xrRaycastANDROID;

    // ANDROID_scene_meshing
    public final MemorySegment
        xrEnumerateSupportedSemanticLabelSetsANDROID,
        xrCreateSceneMeshingTrackerANDROID,
        xrDestroySceneMeshingTrackerANDROID,
        xrCreateSceneMeshSnapshotANDROID,
        xrDestroySceneMeshSnapshotANDROID,
        xrGetAllSubmeshStatesANDROID,
        xrGetSubmeshDataANDROID;

    // ANDROID_spatial_anchor_space
    public final MemorySegment
        xrCreateSpatialAnchorSpaceANDROID,
        xrCreateSpatialAnchorSpaceFromIdANDROID;

    // ANDROID_spatial_discovery_raycast
    public final MemorySegment
        xrCreateSpatialRaycastSnapshotANDROID;

    // ANDROID_spatial_entity_bound_anchor
    public final MemorySegment
        xrEnumerateSpatialAnchorAttachableComponentsANDROID;

    // ANDROID_trackables
    public final MemorySegment
        xrEnumerateSupportedTrackableTypesANDROID,
        xrEnumerateSupportedAnchorTrackableTypesANDROID,
        xrCreateTrackableTrackerANDROID,
        xrDestroyTrackableTrackerANDROID,
        xrGetAllTrackablesANDROID,
        xrGetTrackablePlaneANDROID,
        xrCreateAnchorSpaceANDROID;

    // ANDROID_trackables_image
    public final MemorySegment
        xrCreateTrackableImageDatabaseAsyncANDROID,
        xrCreateTrackableImageDatabaseCompleteANDROID,
        xrDestroyTrackableImageDatabaseANDROID,
        xrAddTrackableImageDatabaseANDROID,
        xrRemoveTrackableImageDatabaseANDROID,
        xrGetTrackableImageANDROID;

    // ANDROID_trackables_marker
    public final MemorySegment
        xrGetTrackableMarkerANDROID;

    // ANDROID_trackables_object
    public final MemorySegment
        xrGetTrackableObjectANDROID;

    // ANDROID_trackables_qr_code
    public final MemorySegment
        xrGetTrackableQrCodeANDROID;

    // BD_body_tracking
    public final MemorySegment
        xrCreateBodyTrackerBD,
        xrDestroyBodyTrackerBD,
        xrLocateBodyJointsBD;

    // BD_body_tracking_auxiliary_metrics
    public final MemorySegment
        xrStartBodyTrackingCalibrationAppBD,
        xrGetBodyTrackingStateBD;

    // BD_camera_image
    public final MemorySegment
        xrEnumerateAvailableCamerasBD,
        xrEnumerateCameraPropertyTypesBD,
        xrGetCameraPropertiesBD,
        xrEnumerateCameraCapabilityTypesBD,
        xrGetCameraSupportedCapabilitiesBD,
        xrCreateCameraDeviceAsyncBD,
        xrCreateCameraDeviceCompleteBD,
        xrDestroyCameraDeviceBD,
        xrCreateCameraCaptureSessionAsyncBD,
        xrCreateCameraCaptureSessionCompleteBD,
        xrDestroyCameraCaptureSessionBD,
        xrBeginCameraCaptureBD,
        xrEndCameraCaptureBD,
        xrAcquireCameraImageBD,
        xrGetCameraImageDataBD,
        xrReleaseCameraImageBD;

    // BD_facial_simulation
    public final MemorySegment
        xrEnumerateFacialSimulationModesBD,
        xrCreateFaceTrackerBD,
        xrDestroyFaceTrackerBD,
        xrGetFacialSimulationDataBD,
        xrSetFacialSimulationModeBD,
        xrGetFacialSimulationModeBD;

    // BD_spatial_anchor
    public final MemorySegment
        xrCreateSpatialAnchorAsyncBD,
        xrCreateSpatialAnchorCompleteBD,
        xrPersistSpatialAnchorAsyncBD,
        xrPersistSpatialAnchorCompleteBD,
        xrUnpersistSpatialAnchorAsyncBD,
        xrUnpersistSpatialAnchorCompleteBD;

    // BD_spatial_anchor_sharing
    public final MemorySegment
        xrShareSpatialAnchorAsyncBD,
        xrShareSpatialAnchorCompleteBD,
        xrDownloadSharedSpatialAnchorAsyncBD,
        xrDownloadSharedSpatialAnchorCompleteBD;

    // BD_spatial_audio_rendering
    public final MemorySegment
        xrEnumerateSupportedAudioSampleRateBD,
        xrQueryFramesPerBufferRangeBD,
        xrCreateSpatialAudioRendererBD,
        xrDestroySpatialAudioRendererBD,
        xrCreateSoundObstacleMaterialBD,
        xrUpdateSoundObstacleMaterialConfigBD,
        xrDestroySoundObstacleMaterialBD,
        xrCreateSoundObstacleBD,
        xrUpdateSoundObstacleConfigBD,
        xrDestroySoundObstacleBD,
        xrCreateSoundObjectBD,
        xrUpdateSoundObjectConfigBD,
        xrSubmitSoundObjectBufferBD,
        xrDestroySoundObjectBD,
        xrCreateSoundFieldBD,
        xrUpdateSoundFieldConfigBD,
        xrSubmitSoundFieldBufferBD,
        xrDestroySoundFieldBD,
        xrWaitAudioPeriodBD,
        xrEndAudioPeriodBD;

    // BD_spatial_light_estimation
    public final MemorySegment
        xrEnumerateEnvironmentTextureResolutionsBD,
        xrEnumerateEnvironmentTexturePixelFormatsBD,
        xrEnumerateEnvironmentTextureTransferTypesBD;

    // BD_spatial_scene
    public final MemorySegment
        xrCaptureSceneAsyncBD,
        xrCaptureSceneCompleteBD;

    // BD_spatial_sensing
    public final MemorySegment
        xrEnumerateSpatialEntityComponentTypesBD,
        xrGetSpatialEntityUuidBD,
        xrGetSpatialEntityComponentDataBD,
        xrCreateSenseDataProviderBD,
        xrStartSenseDataProviderAsyncBD,
        xrStartSenseDataProviderCompleteBD,
        xrGetSenseDataProviderStateBD,
        xrQuerySenseDataAsyncBD,
        xrQuerySenseDataCompleteBD,
        xrDestroySenseDataSnapshotBD,
        xrGetQueriedSenseDataBD,
        xrStopSenseDataProviderBD,
        xrDestroySenseDataProviderBD,
        xrCreateSpatialEntityAnchorBD,
        xrDestroyAnchorBD,
        xrGetAnchorUuidBD,
        xrCreateAnchorSpaceBD;

    // EXT_app_consumed_swapchain
    public final MemorySegment
        xrCreateAppConsumedSwapchainEXT,
        xrDestroyAppConsumedSwapchainEXT,
        xrGetAppConsumedSwapchainPropertiesEXT,
        xrEnumerateAppConsumedSwapchainImagesEXT,
        xrAcquireAppConsumedSwapchainImageEXT,
        xrReleaseAppConsumedSwapchainImageEXT;

    // EXT_conformance_automation
    public final MemorySegment
        xrSetInputDeviceActiveEXT,
        xrSetInputDeviceStateBoolEXT,
        xrSetInputDeviceStateFloatEXT,
        xrSetInputDeviceStateVector2fEXT,
        xrSetInputDeviceLocationEXT;

    // EXT_debug_utils
    public final MemorySegment
        xrSetDebugUtilsObjectNameEXT,
        xrCreateDebugUtilsMessengerEXT,
        xrDestroyDebugUtilsMessengerEXT,
        xrSubmitDebugUtilsMessageEXT,
        xrSessionBeginDebugUtilsLabelRegionEXT,
        xrSessionEndDebugUtilsLabelRegionEXT,
        xrSessionInsertDebugUtilsLabelEXT;

    // EXT_enumerate_swapchain_formats2
    public final MemorySegment
        xrEnumerateSwapchainFormats2EXT;

    // EXT_future
    public final MemorySegment
        xrPollFutureEXT,
        xrCancelFutureEXT;

    // EXT_hand_tracking
    public final MemorySegment
        xrCreateHandTrackerEXT,
        xrDestroyHandTrackerEXT,
        xrLocateHandJointsEXT;

    // EXT_haptic_parametric
    public final MemorySegment
        xrHapticParametricGetPropertiesEXT;

    // EXT_interaction_render_model
    public final MemorySegment
        xrEnumerateInteractionRenderModelIdsEXT,
        xrEnumerateRenderModelSubactionPathsEXT,
        xrGetRenderModelPoseTopLevelUserPathEXT;

    // EXT_performance_settings
    public final MemorySegment
        xrPerfSettingsSetPerformanceLevelEXT;

    // EXT_plane_detection
    public final MemorySegment
        xrCreatePlaneDetectorEXT,
        xrDestroyPlaneDetectorEXT,
        xrBeginPlaneDetectionEXT,
        xrGetPlaneDetectionStateEXT,
        xrGetPlaneDetectionsEXT,
        xrGetPlanePolygonBufferEXT;

    // EXT_render_model
    public final MemorySegment
        xrCreateRenderModelEXT,
        xrDestroyRenderModelEXT,
        xrGetRenderModelPropertiesEXT,
        xrCreateRenderModelSpaceEXT,
        xrCreateRenderModelAssetEXT,
        xrDestroyRenderModelAssetEXT,
        xrGetRenderModelAssetDataEXT,
        xrGetRenderModelAssetPropertiesEXT,
        xrGetRenderModelStateEXT;

    // EXT_spatial_anchor
    public final MemorySegment
        xrCreateSpatialAnchorEXT;

    // EXT_spatial_container
    public final MemorySegment
        xrCreateSpatialContainerEXT,
        xrDestroySpatialContainerEXT,
        xrCreateSpatialContainerSpaceEXT,
        xrRequestSpatialContainerVisibleEXT,
        xrRequestSpatialContainerBoundsModeEXT,
        xrGetSpatialContainerBoundsEXT,
        xrGetSpatialContainerStateEXT,
        xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT;

    // EXT_spatial_container_self_rendering
    public final MemorySegment
        xrBeginSpatialContainerRenderingEXT,
        xrEndSpatialContainerRenderingEXT,
        xrLocateSpatialContainerViewsEXT;

    // EXT_spatial_entity
    public final MemorySegment
        xrEnumerateSpatialCapabilitiesEXT,
        xrEnumerateSpatialCapabilityComponentTypesEXT,
        xrEnumerateSpatialCapabilityFeaturesEXT,
        xrCreateSpatialContextAsyncEXT,
        xrCreateSpatialContextCompleteEXT,
        xrDestroySpatialContextEXT,
        xrCreateSpatialDiscoverySnapshotAsyncEXT,
        xrCreateSpatialDiscoverySnapshotCompleteEXT,
        xrQuerySpatialComponentDataEXT,
        xrDestroySpatialSnapshotEXT,
        xrCreateSpatialEntityFromIdEXT,
        xrDestroySpatialEntityEXT,
        xrCreateSpatialUpdateSnapshotEXT,
        xrGetSpatialBufferStringEXT,
        xrGetSpatialBufferUint8EXT,
        xrGetSpatialBufferUint16EXT,
        xrGetSpatialBufferUint32EXT,
        xrGetSpatialBufferFloatEXT,
        xrGetSpatialBufferVector2fEXT,
        xrGetSpatialBufferVector3fEXT;

    // EXT_spatial_entity_archetypes
    public final MemorySegment
        xrEnumerateSpatialArchetypesEXT,
        xrEnumerateSpatialArchetypeComponentTypesEXT;

    // EXT_spatial_image_tracking
    public final MemorySegment
        xrEnumerateSpatialReferenceImageFormatsEXT,
        xrCreateSpatialImageTrackingDatabaseAsyncEXT,
        xrCreateSpatialImageTrackingDatabaseCompleteEXT,
        xrDestroySpatialImageTrackingDatabaseEXT;

    // EXT_spatial_persistence
    public final MemorySegment
        xrEnumerateSpatialPersistenceScopesEXT,
        xrCreateSpatialPersistenceContextAsyncEXT,
        xrCreateSpatialPersistenceContextCompleteEXT,
        xrDestroySpatialPersistenceContextEXT;

    // EXT_spatial_persistence_operations
    public final MemorySegment
        xrPersistSpatialEntityAsyncEXT,
        xrPersistSpatialEntityCompleteEXT,
        xrUnpersistSpatialEntityAsyncEXT,
        xrUnpersistSpatialEntityCompleteEXT;

    // EXT_stationary_reference_space
    public final MemorySegment
        xrGetStationaryReferenceSpaceGenerationIdEXT;

    // EXT_thermal_query
    public final MemorySegment
        xrThermalGetTemperatureTrendEXT;

    // FB_body_tracking
    public final MemorySegment
        xrCreateBodyTrackerFB,
        xrDestroyBodyTrackerFB,
        xrLocateBodyJointsFB,
        xrGetBodySkeletonFB;

    // FB_color_space
    public final MemorySegment
        xrEnumerateColorSpacesFB,
        xrSetColorSpaceFB;

    // FB_display_refresh_rate
    public final MemorySegment
        xrEnumerateDisplayRefreshRatesFB,
        xrGetDisplayRefreshRateFB,
        xrRequestDisplayRefreshRateFB;

    // FB_eye_tracking_social
    public final MemorySegment
        xrCreateEyeTrackerFB,
        xrDestroyEyeTrackerFB,
        xrGetEyeGazesFB;

    // FB_face_tracking
    public final MemorySegment
        xrCreateFaceTrackerFB,
        xrDestroyFaceTrackerFB,
        xrGetFaceExpressionWeightsFB;

    // FB_face_tracking2
    public final MemorySegment
        xrCreateFaceTracker2FB,
        xrDestroyFaceTracker2FB,
        xrGetFaceExpressionWeights2FB;

    // FB_foveation
    public final MemorySegment
        xrCreateFoveationProfileFB,
        xrDestroyFoveationProfileFB;

    // FB_hand_tracking_mesh
    public final MemorySegment
        xrGetHandMeshFB;

    // FB_haptic_pcm
    public final MemorySegment
        xrGetDeviceSampleRateFB;

    // FB_keyboard_tracking
    public final MemorySegment
        xrQuerySystemTrackedKeyboardFB,
        xrCreateKeyboardSpaceFB;

    // FB_passthrough
    public final MemorySegment
        xrCreatePassthroughFB,
        xrDestroyPassthroughFB,
        xrPassthroughStartFB,
        xrPassthroughPauseFB,
        xrCreatePassthroughLayerFB,
        xrDestroyPassthroughLayerFB,
        xrPassthroughLayerPauseFB,
        xrPassthroughLayerResumeFB,
        xrPassthroughLayerSetStyleFB,
        xrCreateGeometryInstanceFB,
        xrDestroyGeometryInstanceFB,
        xrGeometryInstanceSetTransformFB;

    // FB_passthrough_keyboard_hands
    public final MemorySegment
        xrPassthroughLayerSetKeyboardHandsIntensityFB;

    // FB_render_model
    public final MemorySegment
        xrEnumerateRenderModelPathsFB,
        xrGetRenderModelPropertiesFB,
        xrLoadRenderModelFB;

    // FB_scene
    public final MemorySegment
        xrGetSpaceBoundingBox2DFB,
        xrGetSpaceBoundingBox3DFB,
        xrGetSpaceSemanticLabelsFB,
        xrGetSpaceBoundary2DFB,
        xrGetSpaceRoomLayoutFB;

    // FB_scene_capture
    public final MemorySegment
        xrRequestSceneCaptureFB;

    // FB_spatial_entity
    public final MemorySegment
        xrCreateSpatialAnchorFB,
        xrGetSpaceUuidFB,
        xrEnumerateSpaceSupportedComponentsFB,
        xrSetSpaceComponentStatusFB,
        xrGetSpaceComponentStatusFB;

    // FB_spatial_entity_container
    public final MemorySegment
        xrGetSpaceContainerFB;

    // FB_spatial_entity_query
    public final MemorySegment
        xrQuerySpacesFB,
        xrRetrieveSpaceQueryResultsFB;

    // FB_spatial_entity_sharing
    public final MemorySegment
        xrShareSpacesFB;

    // FB_spatial_entity_storage
    public final MemorySegment
        xrSaveSpaceFB,
        xrEraseSpaceFB;

    // FB_spatial_entity_storage_batch
    public final MemorySegment
        xrSaveSpaceListFB;

    // FB_spatial_entity_user
    public final MemorySegment
        xrCreateSpaceUserFB,
        xrGetSpaceUserIdFB,
        xrDestroySpaceUserFB;

    // FB_swapchain_update_state
    public final MemorySegment
        xrUpdateSwapchainFB,
        xrGetSwapchainStateFB;

    // FB_triangle_mesh
    public final MemorySegment
        xrCreateTriangleMeshFB,
        xrDestroyTriangleMeshFB,
        xrTriangleMeshGetVertexBufferFB,
        xrTriangleMeshGetIndexBufferFB,
        xrTriangleMeshBeginUpdateFB,
        xrTriangleMeshEndUpdateFB,
        xrTriangleMeshBeginVertexBufferUpdateFB,
        xrTriangleMeshEndVertexBufferUpdateFB;

    // HTC_anchor
    public final MemorySegment
        xrCreateSpatialAnchorHTC,
        xrGetSpatialAnchorNameHTC;

    // HTC_body_tracking
    public final MemorySegment
        xrCreateBodyTrackerHTC,
        xrDestroyBodyTrackerHTC,
        xrLocateBodyJointsHTC,
        xrGetBodySkeletonHTC;

    // HTC_facial_tracking
    public final MemorySegment
        xrCreateFacialTrackerHTC,
        xrDestroyFacialTrackerHTC,
        xrGetFacialExpressionsHTC;

    // HTC_foveation
    public final MemorySegment
        xrApplyFoveationHTC;

    // HTC_passthrough
    public final MemorySegment
        xrCreatePassthroughHTC,
        xrDestroyPassthroughHTC;

    // HTCX_vive_tracker_interaction
    public final MemorySegment
        xrEnumerateViveTrackerPathsHTCX;

    // KHR_convert_timespec_time
    public final MemorySegment
        xrConvertTimespecTimeToTimeKHR,
        xrConvertTimeToTimespecTimeKHR;

    // KHR_extended_result_name_lengths
    public final MemorySegment
        xrResultToString2KHR;

    // KHR_extended_struct_name_lengths
    public final MemorySegment
        xrStructureTypeToString2KHR;

    // KHR_locate_spaces
    public final MemorySegment
        xrLocateSpacesKHR;

    // KHR_opengl_enable
    public final MemorySegment
        xrGetOpenGLGraphicsRequirementsKHR;

    // KHR_visibility_mask
    public final MemorySegment
        xrGetVisibilityMaskKHR;

    // KHR_vulkan_enable
    public final MemorySegment
        xrGetVulkanInstanceExtensionsKHR,
        xrGetVulkanDeviceExtensionsKHR,
        xrGetVulkanGraphicsDeviceKHR,
        xrGetVulkanGraphicsRequirementsKHR;

    // KHR_vulkan_enable2
    public final MemorySegment
        xrCreateVulkanInstanceKHR,
        xrCreateVulkanDeviceKHR,
        xrGetVulkanGraphicsDevice2KHR,
        xrGetVulkanGraphicsRequirements2KHR;

    // KHR_win32_convert_performance_counter_time
    public final MemorySegment
        xrConvertWin32PerformanceCounterToTimeKHR,
        xrConvertTimeToWin32PerformanceCounterKHR;

    // META_body_tracking_calibration
    public final MemorySegment
        xrSuggestBodyTrackingCalibrationOverrideMETA,
        xrResetBodyTrackingCalibrationMETA;

    // META_body_tracking_fidelity
    public final MemorySegment
        xrRequestBodyTrackingFidelityMETA;

    // META_boundary_visibility
    public final MemorySegment
        xrRequestBoundaryVisibilityMETA;

    // META_colocation_discovery
    public final MemorySegment
        xrStartColocationDiscoveryMETA,
        xrStopColocationDiscoveryMETA,
        xrStartColocationAdvertisementMETA,
        xrStopColocationAdvertisementMETA;

    // META_environment_depth
    public final MemorySegment
        xrCreateEnvironmentDepthProviderMETA,
        xrDestroyEnvironmentDepthProviderMETA,
        xrStartEnvironmentDepthProviderMETA,
        xrStopEnvironmentDepthProviderMETA,
        xrCreateEnvironmentDepthSwapchainMETA,
        xrDestroyEnvironmentDepthSwapchainMETA,
        xrEnumerateEnvironmentDepthSwapchainImagesMETA,
        xrGetEnvironmentDepthSwapchainStateMETA,
        xrAcquireEnvironmentDepthImageMETA,
        xrSetEnvironmentDepthHandRemovalMETA;

    // META_environment_raycast
    public final MemorySegment
        xrCreateEnvironmentRaycasterAsyncMETA,
        xrCreateEnvironmentRaycasterCompleteMETA,
        xrDestroyEnvironmentRaycasterMETA,
        xrPerformEnvironmentRaycastMETA;

    // META_foveation_eye_tracked
    public final MemorySegment
        xrGetFoveationEyeTrackedStateMETA;

    // META_hand_tracking_frequency_hint
    public final MemorySegment
        xrSetHandTrackingFrequencyHintMETA;

    // META_passthrough_color_lut
    public final MemorySegment
        xrCreatePassthroughColorLutMETA,
        xrDestroyPassthroughColorLutMETA,
        xrUpdatePassthroughColorLutMETA;

    // META_passthrough_preferences
    public final MemorySegment
        xrGetPassthroughPreferencesMETA;

    // META_performance_metrics
    public final MemorySegment
        xrEnumeratePerformanceMetricsCounterPathsMETA,
        xrSetPerformanceMetricsStateMETA,
        xrGetPerformanceMetricsStateMETA,
        xrQueryPerformanceMetricsCounterMETA;

    // META_recommended_layer_resolution
    public final MemorySegment
        xrGetRecommendedLayerResolutionMETA;

    // META_simultaneous_hands_and_controllers
    public final MemorySegment
        xrResumeSimultaneousHandsAndControllersTrackingMETA,
        xrPauseSimultaneousHandsAndControllersTrackingMETA;

    // META_spatial_entity_discovery
    public final MemorySegment
        xrDiscoverSpacesMETA,
        xrRetrieveSpaceDiscoveryResultsMETA;

    // META_spatial_entity_mesh
    public final MemorySegment
        xrGetSpaceTriangleMeshMETA;

    // META_spatial_entity_persistence
    public final MemorySegment
        xrSaveSpacesMETA,
        xrEraseSpacesMETA;

    // META_spatial_entity_room_mesh
    public final MemorySegment
        xrGetSpaceRoomMeshMETA,
        xrGetSpaceRoomMeshFaceIndicesMETA;

    // META_spatial_entity_sharing
    public final MemorySegment
        xrShareSpacesMETA;

    // META_tile_properties_hint
    public final MemorySegment
        xrSetTilePropertiesHintMETA;

    // META_virtual_keyboard
    public final MemorySegment
        xrCreateVirtualKeyboardMETA,
        xrDestroyVirtualKeyboardMETA,
        xrCreateVirtualKeyboardSpaceMETA,
        xrSuggestVirtualKeyboardLocationMETA,
        xrGetVirtualKeyboardScaleMETA,
        xrSetVirtualKeyboardModelVisibilityMETA,
        xrGetVirtualKeyboardModelAnimationStatesMETA,
        xrGetVirtualKeyboardDirtyTexturesMETA,
        xrGetVirtualKeyboardTextureDataMETA,
        xrSendVirtualKeyboardInputMETA,
        xrChangeVirtualKeyboardTextContextMETA;

    // ML_compat
    public final MemorySegment
        xrCreateSpaceFromCoordinateFrameUIDML;

    // ML_facial_expression
    public final MemorySegment
        xrCreateFacialExpressionClientML,
        xrDestroyFacialExpressionClientML,
        xrGetFacialExpressionBlendShapePropertiesML;

    // ML_localization_map
    public final MemorySegment
        xrEnableLocalizationEventsML,
        xrQueryLocalizationMapsML,
        xrRequestMapLocalizationML,
        xrImportLocalizationMapML,
        xrCreateExportedLocalizationMapML,
        xrDestroyExportedLocalizationMapML,
        xrGetExportedLocalizationMapDataML;

    // ML_marker_understanding
    public final MemorySegment
        xrCreateMarkerDetectorML,
        xrDestroyMarkerDetectorML,
        xrSnapshotMarkerDetectorML,
        xrGetMarkerDetectorStateML,
        xrGetMarkersML,
        xrGetMarkerReprojectionErrorML,
        xrGetMarkerLengthML,
        xrGetMarkerNumberML,
        xrGetMarkerStringML,
        xrCreateMarkerSpaceML;

    // ML_spatial_anchors
    public final MemorySegment
        xrCreateSpatialAnchorsAsyncML,
        xrCreateSpatialAnchorsCompleteML,
        xrGetSpatialAnchorStateML;

    // ML_spatial_anchors_storage
    public final MemorySegment
        xrCreateSpatialAnchorsStorageML,
        xrDestroySpatialAnchorsStorageML,
        xrQuerySpatialAnchorsAsyncML,
        xrQuerySpatialAnchorsCompleteML,
        xrPublishSpatialAnchorsAsyncML,
        xrPublishSpatialAnchorsCompleteML,
        xrDeleteSpatialAnchorsAsyncML,
        xrDeleteSpatialAnchorsCompleteML,
        xrUpdateSpatialAnchorsExpirationAsyncML,
        xrUpdateSpatialAnchorsExpirationCompleteML;

    // ML_system_notifications
    public final MemorySegment
        xrSetSystemNotificationsML;

    // ML_user_calibration
    public final MemorySegment
        xrEnableUserCalibrationEventsML;

    // ML_world_mesh_detection
    public final MemorySegment
        xrCreateWorldMeshDetectorML,
        xrDestroyWorldMeshDetectorML,
        xrRequestWorldMeshStateAsyncML,
        xrRequestWorldMeshStateCompleteML,
        xrGetWorldMeshBufferRecommendSizeML,
        xrAllocateWorldMeshBufferML,
        xrFreeWorldMeshBufferML,
        xrRequestWorldMeshAsyncML,
        xrRequestWorldMeshCompleteML;

    // MNDX_force_feedback_curl
    public final MemorySegment
        xrApplyForceFeedbackCurlMNDX;

    // MSFT_composition_layer_reprojection
    public final MemorySegment
        xrEnumerateReprojectionModesMSFT;

    // MSFT_controller_model
    public final MemorySegment
        xrGetControllerModelKeyMSFT,
        xrLoadControllerModelMSFT,
        xrGetControllerModelPropertiesMSFT,
        xrGetControllerModelStateMSFT;

    // MSFT_hand_tracking_mesh
    public final MemorySegment
        xrCreateHandMeshSpaceMSFT,
        xrUpdateHandMeshMSFT;

    // MSFT_perception_anchor_interop
    public final MemorySegment
        xrCreateSpatialAnchorFromPerceptionAnchorMSFT,
        xrTryGetPerceptionAnchorFromSpatialAnchorMSFT;

    // MSFT_scene_marker
    public final MemorySegment
        xrGetSceneMarkerRawDataMSFT,
        xrGetSceneMarkerDecodedStringMSFT;

    // MSFT_scene_understanding
    public final MemorySegment
        xrEnumerateSceneComputeFeaturesMSFT,
        xrCreateSceneObserverMSFT,
        xrDestroySceneObserverMSFT,
        xrCreateSceneMSFT,
        xrDestroySceneMSFT,
        xrComputeNewSceneMSFT,
        xrGetSceneComputeStateMSFT,
        xrGetSceneComponentsMSFT,
        xrLocateSceneComponentsMSFT,
        xrGetSceneMeshBuffersMSFT;

    // MSFT_scene_understanding_serialization
    public final MemorySegment
        xrDeserializeSceneMSFT,
        xrGetSerializedSceneFragmentDataMSFT;

    // MSFT_spatial_anchor
    public final MemorySegment
        xrCreateSpatialAnchorMSFT,
        xrCreateSpatialAnchorSpaceMSFT,
        xrDestroySpatialAnchorMSFT;

    // MSFT_spatial_anchor_persistence
    public final MemorySegment
        xrCreateSpatialAnchorStoreConnectionMSFT,
        xrDestroySpatialAnchorStoreConnectionMSFT,
        xrPersistSpatialAnchorMSFT,
        xrEnumeratePersistedSpatialAnchorNamesMSFT,
        xrCreateSpatialAnchorFromPersistedNameMSFT,
        xrUnpersistSpatialAnchorMSFT,
        xrClearSpatialAnchorStoreMSFT;

    // MSFT_spatial_graph_bridge
    public final MemorySegment
        xrCreateSpatialGraphNodeSpaceMSFT,
        xrTryCreateSpatialGraphStaticNodeBindingMSFT,
        xrDestroySpatialGraphNodeBindingMSFT,
        xrGetSpatialGraphNodeBindingPropertiesMSFT;

    // OCULUS_audio_device_guid
    public final MemorySegment
        xrGetAudioOutputDeviceGuidOculus,
        xrGetAudioInputDeviceGuidOculus;

    // OCULUS_external_camera
    public final MemorySegment
        xrEnumerateExternalCamerasOCULUS;

    // QCOM_hand_tracking_gesture
    public final MemorySegment
        xrGetHandGestureQCOM;

    // QCOM_tracking_optimization_settings
    public final MemorySegment
        xrSetTrackingOptimizationSettingsHintQCOM;

    // SONY_hdr_metadata
    public final MemorySegment
        xrSetHdrMetadataSONY;

    // SONY_swapchain_color_space
    public final MemorySegment
        xrEnumerateColorSpacesSONY;

    // VARJO_environment_depth_estimation
    public final MemorySegment
        xrSetEnvironmentDepthEstimationVARJO;

    // VARJO_marker_tracking
    public final MemorySegment
        xrSetMarkerTrackingVARJO,
        xrSetMarkerTrackingTimeoutVARJO,
        xrSetMarkerTrackingPredictionVARJO,
        xrGetMarkerSizeVARJO,
        xrCreateMarkerSpaceVARJO;

    // VARJO_view_offset
    public final MemorySegment
        xrSetViewOffsetVARJO;

    /** The OpenXR API version number. */
    public final long apiVersion;

    /** When true, {@code XR10} is supported. */
    public final boolean OpenXR10;
    /** When true, {@code XR11} is supported. */
    public final boolean OpenXR11;
    /** When true, {@code ALMALENCE_digital_lens_control} is supported. */
    public final boolean XR_ALMALENCE_digital_lens_control;
    /** When true, {@code ANDROID_anchor_sharing_export} is supported. */
    public final boolean XR_ANDROID_anchor_sharing_export;
    /** When true, {@code ANDROID_composition_layer_passthrough_mesh} is supported. */
    public final boolean XR_ANDROID_composition_layer_passthrough_mesh;
    /** When true, {@code ANDROID_device_anchor_persistence} is supported. */
    public final boolean XR_ANDROID_device_anchor_persistence;
    /** When true, {@code ANDROID_eye_tracking} is supported. */
    public final boolean XR_ANDROID_eye_tracking;
    /** When true, {@code ANDROID_face_tracking} is supported. */
    public final boolean XR_ANDROID_face_tracking;
    /** When true, {@code ANDROID_geospatial} is supported. */
    public final boolean XR_ANDROID_geospatial;
    /** When true, {@code ANDROID_geospatial_anchor} is supported. */
    public final boolean XR_ANDROID_geospatial_anchor;
    /** When true, {@code ANDROID_google_cloud_auth} is supported. */
    public final boolean XR_ANDROID_google_cloud_auth;
    /** When true, {@code ANDROID_light_estimation} is supported. */
    public final boolean XR_ANDROID_light_estimation;
    /** When true, {@code ANDROID_mouse_interaction} is supported. */
    public final boolean XR_ANDROID_mouse_interaction;
    /** When true, {@code ANDROID_passthrough_camera_state} is supported. */
    public final boolean XR_ANDROID_passthrough_camera_state;
    /** When true, {@code ANDROID_performance_metrics} is supported. */
    public final boolean XR_ANDROID_performance_metrics;
    /** When true, {@code ANDROID_raycast} is supported. */
    public final boolean XR_ANDROID_raycast;
    /** When true, {@code ANDROID_recommended_resolution} is supported. */
    public final boolean XR_ANDROID_recommended_resolution;
    /** When true, {@code ANDROID_scene_meshing} is supported. */
    public final boolean XR_ANDROID_scene_meshing;
    /** When true, {@code ANDROID_spatial_anchor_space} is supported. */
    public final boolean XR_ANDROID_spatial_anchor_space;
    /** When true, {@code ANDROID_spatial_component_subsumed_by} is supported. */
    public final boolean XR_ANDROID_spatial_component_subsumed_by;
    /** When true, {@code ANDROID_spatial_discovery_bounds} is supported. */
    public final boolean XR_ANDROID_spatial_discovery_bounds;
    /** When true, {@code ANDROID_spatial_discovery_raycast} is supported. */
    public final boolean XR_ANDROID_spatial_discovery_raycast;
    /** When true, {@code ANDROID_spatial_entity_bound_anchor} is supported. */
    public final boolean XR_ANDROID_spatial_entity_bound_anchor;
    /** When true, {@code ANDROID_spatial_object_tracking} is supported. */
    public final boolean XR_ANDROID_spatial_object_tracking;
    /** When true, {@code ANDROID_trackables} is supported. */
    public final boolean XR_ANDROID_trackables;
    /** When true, {@code ANDROID_trackables_image} is supported. */
    public final boolean XR_ANDROID_trackables_image;
    /** When true, {@code ANDROID_trackables_marker} is supported. */
    public final boolean XR_ANDROID_trackables_marker;
    /** When true, {@code ANDROID_trackables_object} is supported. */
    public final boolean XR_ANDROID_trackables_object;
    /** When true, {@code ANDROID_trackables_qr_code} is supported. */
    public final boolean XR_ANDROID_trackables_qr_code;
    /** When true, {@code ANDROID_unbounded_reference_space} is supported. */
    public final boolean XR_ANDROID_unbounded_reference_space;
    /** When true, {@code BD_body_tracking} is supported. */
    public final boolean XR_BD_body_tracking;
    /** When true, {@code BD_body_tracking_auxiliary_metrics} is supported. */
    public final boolean XR_BD_body_tracking_auxiliary_metrics;
    /** When true, {@code BD_camera_image} is supported. */
    public final boolean XR_BD_camera_image;
    /** When true, {@code BD_controller_interaction} is supported. */
    public final boolean XR_BD_controller_interaction;
    /** When true, {@code BD_dynamic_object_keyboard} is supported. */
    public final boolean XR_BD_dynamic_object_keyboard;
    /** When true, {@code BD_dynamic_object_mouse} is supported. */
    public final boolean XR_BD_dynamic_object_mouse;
    /** When true, {@code BD_dynamic_object_tracking} is supported. */
    public final boolean XR_BD_dynamic_object_tracking;
    /** When true, {@code BD_facial_simulation} is supported. */
    public final boolean XR_BD_facial_simulation;
    /** When true, {@code BD_future_progress} is supported. */
    public final boolean XR_BD_future_progress;
    /** When true, {@code BD_motion_tracker} is supported. */
    public final boolean XR_BD_motion_tracker;
    /** When true, {@code BD_spatial_anchor} is supported. */
    public final boolean XR_BD_spatial_anchor;
    /** When true, {@code BD_spatial_anchor_sharing} is supported. */
    public final boolean XR_BD_spatial_anchor_sharing;
    /** When true, {@code BD_spatial_audio_rendering} is supported. */
    public final boolean XR_BD_spatial_audio_rendering;
    /** When true, {@code BD_spatial_light_estimation} is supported. */
    public final boolean XR_BD_spatial_light_estimation;
    /** When true, {@code BD_spatial_mesh} is supported. */
    public final boolean XR_BD_spatial_mesh;
    /** When true, {@code BD_spatial_plane} is supported. */
    public final boolean XR_BD_spatial_plane;
    /** When true, {@code BD_spatial_scene} is supported. */
    public final boolean XR_BD_spatial_scene;
    /** When true, {@code BD_spatial_sensing} is supported. */
    public final boolean XR_BD_spatial_sensing;
    /** When true, {@code BD_ultra_controller_interaction} is supported. */
    public final boolean XR_BD_ultra_controller_interaction;
    /** When true, {@code EPIC_view_configuration_fov} is supported. */
    public final boolean XR_EPIC_view_configuration_fov;
    /** When true, {@code EXT_active_action_set_priority} is supported. */
    public final boolean XR_EXT_active_action_set_priority;
    /** When true, {@code EXT_aosp_hand_tracking_permission} is supported. */
    public final boolean XR_EXT_aosp_hand_tracking_permission;
    /** When true, {@code EXT_app_consumed_swapchain} is supported. */
    public final boolean XR_EXT_app_consumed_swapchain;
    /** When true, {@code EXT_composition_layer_inverted_alpha} is supported. */
    public final boolean XR_EXT_composition_layer_inverted_alpha;
    /** When true, {@code EXT_conformance_automation} is supported. */
    public final boolean XR_EXT_conformance_automation;
    /** When true, {@code EXT_debug_utils} is supported. */
    public final boolean XR_EXT_debug_utils;
    /** When true, {@code EXT_dpad_binding} is supported. */
    public final boolean XR_EXT_dpad_binding;
    /** When true, {@code EXT_enumerate_swapchain_formats2} is supported. */
    public final boolean XR_EXT_enumerate_swapchain_formats2;
    /** When true, {@code EXT_eye_gaze_interaction} is supported. */
    public final boolean XR_EXT_eye_gaze_interaction;
    /** When true, {@code EXT_frame_synthesis} is supported. */
    public final boolean XR_EXT_frame_synthesis;
    /** When true, {@code EXT_future} is supported. */
    public final boolean XR_EXT_future;
    /** When true, {@code EXT_hand_interaction} is supported. */
    public final boolean XR_EXT_hand_interaction;
    /** When true, {@code EXT_hand_joints_motion_range} is supported. */
    public final boolean XR_EXT_hand_joints_motion_range;
    /** When true, {@code EXT_hand_tracking} is supported. */
    public final boolean XR_EXT_hand_tracking;
    /** When true, {@code EXT_hand_tracking_data_source} is supported. */
    public final boolean XR_EXT_hand_tracking_data_source;
    /** When true, {@code EXT_haptic_parametric} is supported. */
    public final boolean XR_EXT_haptic_parametric;
    /** When true, {@code EXT_hp_mixed_reality_controller} is supported. */
    public final boolean XR_EXT_hp_mixed_reality_controller;
    /** When true, {@code EXT_interaction_profile_battery_state_display} is supported. */
    public final boolean XR_EXT_interaction_profile_battery_state_display;
    /** When true, {@code EXT_interaction_render_model} is supported. */
    public final boolean XR_EXT_interaction_render_model;
    /** When true, {@code EXT_loader_init_properties} is supported. */
    public final boolean XR_EXT_loader_init_properties;
    /** When true, {@code EXT_local_floor} is supported. */
    public final boolean XR_EXT_local_floor;
    /** When true, {@code EXT_palm_pose} is supported. */
    public final boolean XR_EXT_palm_pose;
    /** When true, {@code EXT_performance_settings} is supported. */
    public final boolean XR_EXT_performance_settings;
    /** When true, {@code EXT_plane_detection} is supported. */
    public final boolean XR_EXT_plane_detection;
    /** When true, {@code EXT_render_model} is supported. */
    public final boolean XR_EXT_render_model;
    /** When true, {@code EXT_samsung_odyssey_controller} is supported. */
    public final boolean XR_EXT_samsung_odyssey_controller;
    /** When true, {@code EXT_spatial_anchor} is supported. */
    public final boolean XR_EXT_spatial_anchor;
    /** When true, {@code EXT_spatial_container} is supported. */
    public final boolean XR_EXT_spatial_container;
    /** When true, {@code EXT_spatial_container_self_rendering} is supported. */
    public final boolean XR_EXT_spatial_container_self_rendering;
    /** When true, {@code EXT_spatial_entity} is supported. */
    public final boolean XR_EXT_spatial_entity;
    /** When true, {@code EXT_spatial_entity_archetypes} is supported. */
    public final boolean XR_EXT_spatial_entity_archetypes;
    /** When true, {@code EXT_spatial_image_tracking} is supported. */
    public final boolean XR_EXT_spatial_image_tracking;
    /** When true, {@code EXT_spatial_marker_tracking} is supported. */
    public final boolean XR_EXT_spatial_marker_tracking;
    /** When true, {@code EXT_spatial_mesh_tracking} is supported. */
    public final boolean XR_EXT_spatial_mesh_tracking;
    /** When true, {@code EXT_spatial_object_tracking} is supported. */
    public final boolean XR_EXT_spatial_object_tracking;
    /** When true, {@code EXT_spatial_persistence} is supported. */
    public final boolean XR_EXT_spatial_persistence;
    /** When true, {@code EXT_spatial_persistence_operations} is supported. */
    public final boolean XR_EXT_spatial_persistence_operations;
    /** When true, {@code EXT_spatial_plane_semantic_label2} is supported. */
    public final boolean XR_EXT_spatial_plane_semantic_label2;
    /** When true, {@code EXT_spatial_plane_tracking} is supported. */
    public final boolean XR_EXT_spatial_plane_tracking;
    /** When true, {@code EXT_stationary_reference_space} is supported. */
    public final boolean XR_EXT_stationary_reference_space;
    /** When true, {@code EXT_thermal_query} is supported. */
    public final boolean XR_EXT_thermal_query;
    /** When true, {@code EXT_user_presence} is supported. */
    public final boolean XR_EXT_user_presence;
    /** When true, {@code EXT_uuid} is supported. */
    public final boolean XR_EXT_uuid;
    /** When true, {@code EXT_view_configuration_depth_range} is supported. */
    public final boolean XR_EXT_view_configuration_depth_range;
    /** When true, {@code EXT_view_configuration_views_change} is supported. */
    public final boolean XR_EXT_view_configuration_views_change;
    /** When true, {@code EXT_win32_appcontainer_compatible} is supported. */
    public final boolean XR_EXT_win32_appcontainer_compatible;
    /** When true, {@code EXTX_overlay} is supported. */
    public final boolean XR_EXTX_overlay;
    /** When true, {@code FB_body_tracking} is supported. */
    public final boolean XR_FB_body_tracking;
    /** When true, {@code FB_color_space} is supported. */
    public final boolean XR_FB_color_space;
    /** When true, {@code FB_composition_layer_alpha_blend} is supported. */
    public final boolean XR_FB_composition_layer_alpha_blend;
    /** When true, {@code FB_composition_layer_depth_test} is supported. */
    public final boolean XR_FB_composition_layer_depth_test;
    /** When true, {@code FB_composition_layer_image_layout} is supported. */
    public final boolean XR_FB_composition_layer_image_layout;
    /** When true, {@code FB_composition_layer_secure_content} is supported. */
    public final boolean XR_FB_composition_layer_secure_content;
    /** When true, {@code FB_composition_layer_settings} is supported. */
    public final boolean XR_FB_composition_layer_settings;
    /** When true, {@code FB_display_refresh_rate} is supported. */
    public final boolean XR_FB_display_refresh_rate;
    /** When true, {@code FB_eye_tracking_social} is supported. */
    public final boolean XR_FB_eye_tracking_social;
    /** When true, {@code FB_face_tracking} is supported. */
    public final boolean XR_FB_face_tracking;
    /** When true, {@code FB_face_tracking2} is supported. */
    public final boolean XR_FB_face_tracking2;
    /** When true, {@code FB_foveation} is supported. */
    public final boolean XR_FB_foveation;
    /** When true, {@code FB_foveation_configuration} is supported. */
    public final boolean XR_FB_foveation_configuration;
    /** When true, {@code FB_foveation_vulkan} is supported. */
    public final boolean XR_FB_foveation_vulkan;
    /** When true, {@code FB_hand_tracking_aim} is supported. */
    public final boolean XR_FB_hand_tracking_aim;
    /** When true, {@code FB_hand_tracking_capsules} is supported. */
    public final boolean XR_FB_hand_tracking_capsules;
    /** When true, {@code FB_hand_tracking_mesh} is supported. */
    public final boolean XR_FB_hand_tracking_mesh;
    /** When true, {@code FB_haptic_amplitude_envelope} is supported. */
    public final boolean XR_FB_haptic_amplitude_envelope;
    /** When true, {@code FB_haptic_pcm} is supported. */
    public final boolean XR_FB_haptic_pcm;
    /** When true, {@code FB_keyboard_tracking} is supported. */
    public final boolean XR_FB_keyboard_tracking;
    /** When true, {@code FB_passthrough} is supported. */
    public final boolean XR_FB_passthrough;
    /** When true, {@code FB_passthrough_keyboard_hands} is supported. */
    public final boolean XR_FB_passthrough_keyboard_hands;
    /** When true, {@code FB_render_model} is supported. */
    public final boolean XR_FB_render_model;
    /** When true, {@code FB_scene} is supported. */
    public final boolean XR_FB_scene;
    /** When true, {@code FB_scene_capture} is supported. */
    public final boolean XR_FB_scene_capture;
    /** When true, {@code FB_space_warp} is supported. */
    public final boolean XR_FB_space_warp;
    /** When true, {@code FB_spatial_entity} is supported. */
    public final boolean XR_FB_spatial_entity;
    /** When true, {@code FB_spatial_entity_container} is supported. */
    public final boolean XR_FB_spatial_entity_container;
    /** When true, {@code FB_spatial_entity_query} is supported. */
    public final boolean XR_FB_spatial_entity_query;
    /** When true, {@code FB_spatial_entity_sharing} is supported. */
    public final boolean XR_FB_spatial_entity_sharing;
    /** When true, {@code FB_spatial_entity_storage} is supported. */
    public final boolean XR_FB_spatial_entity_storage;
    /** When true, {@code FB_spatial_entity_storage_batch} is supported. */
    public final boolean XR_FB_spatial_entity_storage_batch;
    /** When true, {@code FB_spatial_entity_user} is supported. */
    public final boolean XR_FB_spatial_entity_user;
    /** When true, {@code FB_swapchain_update_state} is supported. */
    public final boolean XR_FB_swapchain_update_state;
    /** When true, {@code FB_swapchain_update_state_opengl_es} is supported. */
    public final boolean XR_FB_swapchain_update_state_opengl_es;
    /** When true, {@code FB_swapchain_update_state_vulkan} is supported. */
    public final boolean XR_FB_swapchain_update_state_vulkan;
    /** When true, {@code FB_touch_controller_pro} is supported. */
    public final boolean XR_FB_touch_controller_pro;
    /** When true, {@code FB_touch_controller_proximity} is supported. */
    public final boolean XR_FB_touch_controller_proximity;
    /** When true, {@code FB_triangle_mesh} is supported. */
    public final boolean XR_FB_triangle_mesh;
    /** When true, {@code HTC_anchor} is supported. */
    public final boolean XR_HTC_anchor;
    /** When true, {@code HTC_body_tracking} is supported. */
    public final boolean XR_HTC_body_tracking;
    /** When true, {@code HTC_facial_tracking} is supported. */
    public final boolean XR_HTC_facial_tracking;
    /** When true, {@code HTC_foveation} is supported. */
    public final boolean XR_HTC_foveation;
    /** When true, {@code HTC_hand_interaction} is supported. */
    public final boolean XR_HTC_hand_interaction;
    /** When true, {@code HTC_passthrough} is supported. */
    public final boolean XR_HTC_passthrough;
    /** When true, {@code HTC_vive_cosmos_controller_interaction} is supported. */
    public final boolean XR_HTC_vive_cosmos_controller_interaction;
    /** When true, {@code HTC_vive_focus3_controller_interaction} is supported. */
    public final boolean XR_HTC_vive_focus3_controller_interaction;
    /** When true, {@code HTC_vive_wrist_tracker_interaction} is supported. */
    public final boolean XR_HTC_vive_wrist_tracker_interaction;
    /** When true, {@code HTCX_vive_tracker_interaction} is supported. */
    public final boolean XR_HTCX_vive_tracker_interaction;
    /** When true, {@code HUAWEI_controller_interaction} is supported. */
    public final boolean XR_HUAWEI_controller_interaction;
    /** When true, {@code KHR_binding_modification} is supported. */
    public final boolean XR_KHR_binding_modification;
    /** When true, {@code KHR_composition_layer_color_scale_bias} is supported. */
    public final boolean XR_KHR_composition_layer_color_scale_bias;
    /** When true, {@code KHR_composition_layer_cube} is supported. */
    public final boolean XR_KHR_composition_layer_cube;
    /** When true, {@code KHR_composition_layer_cylinder} is supported. */
    public final boolean XR_KHR_composition_layer_cylinder;
    /** When true, {@code KHR_composition_layer_depth} is supported. */
    public final boolean XR_KHR_composition_layer_depth;
    /** When true, {@code KHR_composition_layer_equirect} is supported. */
    public final boolean XR_KHR_composition_layer_equirect;
    /** When true, {@code KHR_composition_layer_equirect2} is supported. */
    public final boolean XR_KHR_composition_layer_equirect2;
    /** When true, {@code KHR_convert_timespec_time} is supported. */
    public final boolean XR_KHR_convert_timespec_time;
    /** When true, {@code KHR_extended_result_name_lengths} is supported. */
    public final boolean XR_KHR_extended_result_name_lengths;
    /** When true, {@code KHR_extended_struct_name_lengths} is supported. */
    public final boolean XR_KHR_extended_struct_name_lengths;
    /** When true, {@code KHR_generic_controller} is supported. */
    public final boolean XR_KHR_generic_controller;
    /** When true, {@code KHR_loader_init} is supported. */
    public final boolean XR_KHR_loader_init;
    /** When true, {@code KHR_locate_spaces} is supported. */
    public final boolean XR_KHR_locate_spaces;
    /** When true, {@code KHR_maintenance1} is supported. */
    public final boolean XR_KHR_maintenance1;
    /** When true, {@code KHR_opengl_enable} is supported. */
    public final boolean XR_KHR_opengl_enable;
    /** When true, {@code KHR_swapchain_usage_input_attachment_bit} is supported. */
    public final boolean XR_KHR_swapchain_usage_input_attachment_bit;
    /** When true, {@code KHR_visibility_mask} is supported. */
    public final boolean XR_KHR_visibility_mask;
    /** When true, {@code KHR_vulkan_enable} is supported. */
    public final boolean XR_KHR_vulkan_enable;
    /** When true, {@code KHR_vulkan_enable2} is supported. */
    public final boolean XR_KHR_vulkan_enable2;
    /** When true, {@code KHR_vulkan_swapchain_format_list} is supported. */
    public final boolean XR_KHR_vulkan_swapchain_format_list;
    /** When true, {@code KHR_win32_convert_performance_counter_time} is supported. */
    public final boolean XR_KHR_win32_convert_performance_counter_time;
    /** When true, {@code LOGITECH_mx_ink_stylus_interaction} is supported. */
    public final boolean XR_LOGITECH_mx_ink_stylus_interaction;
    /** When true, {@code META_automatic_layer_filter} is supported. */
    public final boolean XR_META_automatic_layer_filter;
    /** When true, {@code META_body_tracking_calibration} is supported. */
    public final boolean XR_META_body_tracking_calibration;
    /** When true, {@code META_body_tracking_fidelity} is supported. */
    public final boolean XR_META_body_tracking_fidelity;
    /** When true, {@code META_body_tracking_full_body} is supported. */
    public final boolean XR_META_body_tracking_full_body;
    /** When true, {@code META_boundary_visibility} is supported. */
    public final boolean XR_META_boundary_visibility;
    /** When true, {@code META_colocation_discovery} is supported. */
    public final boolean XR_META_colocation_discovery;
    /** When true, {@code META_detached_controllers} is supported. */
    public final boolean XR_META_detached_controllers;
    /** When true, {@code META_environment_depth} is supported. */
    public final boolean XR_META_environment_depth;
    /** When true, {@code META_environment_raycast} is supported. */
    public final boolean XR_META_environment_raycast;
    /** When true, {@code META_face_tracking_visemes} is supported. */
    public final boolean XR_META_face_tracking_visemes;
    /** When true, {@code META_foveation_eye_tracked} is supported. */
    public final boolean XR_META_foveation_eye_tracked;
    /** When true, {@code META_hand_tracking_frequency_hint} is supported. */
    public final boolean XR_META_hand_tracking_frequency_hint;
    /** When true, {@code META_hand_tracking_microgestures} is supported. */
    public final boolean XR_META_hand_tracking_microgestures;
    /** When true, {@code META_hand_tracking_unextrapolated_poses} is supported. */
    public final boolean XR_META_hand_tracking_unextrapolated_poses;
    /** When true, {@code META_hand_tracking_wide_motion_mode2} is supported. */
    public final boolean XR_META_hand_tracking_wide_motion_mode2;
    /** When true, {@code META_headset_id} is supported. */
    public final boolean XR_META_headset_id;
    /** When true, {@code META_local_dimming} is supported. */
    public final boolean XR_META_local_dimming;
    /** When true, {@code META_passthrough_color_lut} is supported. */
    public final boolean XR_META_passthrough_color_lut;
    /** When true, {@code META_passthrough_layer_resumed_event} is supported. */
    public final boolean XR_META_passthrough_layer_resumed_event;
    /** When true, {@code META_passthrough_preferences} is supported. */
    public final boolean XR_META_passthrough_preferences;
    /** When true, {@code META_performance_metrics} is supported. */
    public final boolean XR_META_performance_metrics;
    /** When true, {@code META_recommended_layer_resolution} is supported. */
    public final boolean XR_META_recommended_layer_resolution;
    /** When true, {@code META_simultaneous_hands_and_controllers} is supported. */
    public final boolean XR_META_simultaneous_hands_and_controllers;
    /** When true, {@code META_spatial_entity_discovery} is supported. */
    public final boolean XR_META_spatial_entity_discovery;
    /** When true, {@code META_spatial_entity_group_sharing} is supported. */
    public final boolean XR_META_spatial_entity_group_sharing;
    /** When true, {@code META_spatial_entity_mesh} is supported. */
    public final boolean XR_META_spatial_entity_mesh;
    /** When true, {@code META_spatial_entity_persistence} is supported. */
    public final boolean XR_META_spatial_entity_persistence;
    /** When true, {@code META_spatial_entity_room_mesh} is supported. */
    public final boolean XR_META_spatial_entity_room_mesh;
    /** When true, {@code META_spatial_entity_semantic_label} is supported. */
    public final boolean XR_META_spatial_entity_semantic_label;
    /** When true, {@code META_spatial_entity_sharing} is supported. */
    public final boolean XR_META_spatial_entity_sharing;
    /** When true, {@code META_tile_properties_hint} is supported. */
    public final boolean XR_META_tile_properties_hint;
    /** When true, {@code META_touch_controller_plus} is supported. */
    public final boolean XR_META_touch_controller_plus;
    /** When true, {@code META_virtual_keyboard} is supported. */
    public final boolean XR_META_virtual_keyboard;
    /** When true, {@code META_vulkan_swapchain_create_info} is supported. */
    public final boolean XR_META_vulkan_swapchain_create_info;
    /** When true, {@code ML_compat} is supported. */
    public final boolean XR_ML_compat;
    /** When true, {@code ML_facial_expression} is supported. */
    public final boolean XR_ML_facial_expression;
    /** When true, {@code ML_frame_end_info} is supported. */
    public final boolean XR_ML_frame_end_info;
    /** When true, {@code ML_global_dimmer} is supported. */
    public final boolean XR_ML_global_dimmer;
    /** When true, {@code ML_localization_map} is supported. */
    public final boolean XR_ML_localization_map;
    /** When true, {@code ML_marker_understanding} is supported. */
    public final boolean XR_ML_marker_understanding;
    /** When true, {@code ML_ml2_controller_interaction} is supported. */
    public final boolean XR_ML_ml2_controller_interaction;
    /** When true, {@code ML_spatial_anchors} is supported. */
    public final boolean XR_ML_spatial_anchors;
    /** When true, {@code ML_spatial_anchors_storage} is supported. */
    public final boolean XR_ML_spatial_anchors_storage;
    /** When true, {@code ML_system_notifications} is supported. */
    public final boolean XR_ML_system_notifications;
    /** When true, {@code ML_user_calibration} is supported. */
    public final boolean XR_ML_user_calibration;
    /** When true, {@code ML_view_configuration_depth_range_change} is supported. */
    public final boolean XR_ML_view_configuration_depth_range_change;
    /** When true, {@code ML_world_mesh_detection} is supported. */
    public final boolean XR_ML_world_mesh_detection;
    /** When true, {@code MND_headless} is supported. */
    public final boolean XR_MND_headless;
    /** When true, {@code MND_swapchain_usage_input_attachment_bit} is supported. */
    public final boolean XR_MND_swapchain_usage_input_attachment_bit;
    /** When true, {@code MNDX_egl_enable} is supported. */
    public final boolean XR_MNDX_egl_enable;
    /** When true, {@code MNDX_force_feedback_curl} is supported. */
    public final boolean XR_MNDX_force_feedback_curl;
    /** When true, {@code MSFT_composition_layer_reprojection} is supported. */
    public final boolean XR_MSFT_composition_layer_reprojection;
    /** When true, {@code MSFT_controller_model} is supported. */
    public final boolean XR_MSFT_controller_model;
    /** When true, {@code MSFT_first_person_observer} is supported. */
    public final boolean XR_MSFT_first_person_observer;
    /** When true, {@code MSFT_hand_interaction} is supported. */
    public final boolean XR_MSFT_hand_interaction;
    /** When true, {@code MSFT_hand_tracking_mesh} is supported. */
    public final boolean XR_MSFT_hand_tracking_mesh;
    /** When true, {@code MSFT_holographic_window_attachment} is supported. */
    public final boolean XR_MSFT_holographic_window_attachment;
    /** When true, {@code MSFT_perception_anchor_interop} is supported. */
    public final boolean XR_MSFT_perception_anchor_interop;
    /** When true, {@code MSFT_scene_marker} is supported. */
    public final boolean XR_MSFT_scene_marker;
    /** When true, {@code MSFT_scene_understanding} is supported. */
    public final boolean XR_MSFT_scene_understanding;
    /** When true, {@code MSFT_scene_understanding_serialization} is supported. */
    public final boolean XR_MSFT_scene_understanding_serialization;
    /** When true, {@code MSFT_secondary_view_configuration} is supported. */
    public final boolean XR_MSFT_secondary_view_configuration;
    /** When true, {@code MSFT_spatial_anchor} is supported. */
    public final boolean XR_MSFT_spatial_anchor;
    /** When true, {@code MSFT_spatial_anchor_persistence} is supported. */
    public final boolean XR_MSFT_spatial_anchor_persistence;
    /** When true, {@code MSFT_spatial_graph_bridge} is supported. */
    public final boolean XR_MSFT_spatial_graph_bridge;
    /** When true, {@code MSFT_unbounded_reference_space} is supported. */
    public final boolean XR_MSFT_unbounded_reference_space;
    /** When true, {@code OCULUS_audio_device_guid} is supported. */
    public final boolean XR_OCULUS_audio_device_guid;
    /** When true, {@code OCULUS_external_camera} is supported. */
    public final boolean XR_OCULUS_external_camera;
    /** When true, {@code OPPO_controller_interaction} is supported. */
    public final boolean XR_OPPO_controller_interaction;
    /** When true, {@code QCOM_hand_tracking_gesture} is supported. */
    public final boolean XR_QCOM_hand_tracking_gesture;
    /** When true, {@code QCOM_tracking_optimization_settings} is supported. */
    public final boolean XR_QCOM_tracking_optimization_settings;
    /** When true, {@code SONY_hdr_metadata} is supported. */
    public final boolean XR_SONY_hdr_metadata;
    /** When true, {@code SONY_swapchain_color_space} is supported. */
    public final boolean XR_SONY_swapchain_color_space;
    /** When true, {@code ULTRALEAP_hand_tracking_forearm} is supported. */
    public final boolean XR_ULTRALEAP_hand_tracking_forearm;
    /** When true, {@code VALVE_analog_threshold} is supported. */
    public final boolean XR_VALVE_analog_threshold;
    /** When true, {@code VARJO_composition_layer_depth_test} is supported. */
    public final boolean XR_VARJO_composition_layer_depth_test;
    /** When true, {@code VARJO_environment_depth_estimation} is supported. */
    public final boolean XR_VARJO_environment_depth_estimation;
    /** When true, {@code VARJO_foveated_rendering} is supported. */
    public final boolean XR_VARJO_foveated_rendering;
    /** When true, {@code VARJO_marker_tracking} is supported. */
    public final boolean XR_VARJO_marker_tracking;
    /** When true, {@code VARJO_quad_views} is supported. */
    public final boolean XR_VARJO_quad_views;
    /** When true, {@code VARJO_view_offset} is supported. */
    public final boolean XR_VARJO_view_offset;
    /** When true, {@code VARJO_xr4_controller_interaction} is supported. */
    public final boolean XR_VARJO_xr4_controller_interaction;
    /** When true, {@code YVR_controller_interaction} is supported. */
    public final boolean XR_YVR_controller_interaction;

    XRCapabilities(FunctionProvider provider, long apiVersion, Set<String> ext) {
        this.apiVersion = apiVersion;

        var caps = new MemorySegment[546];
        Arrays.fill(caps, MemorySegment.NULL);

        OpenXR10 = check_XR10(provider, caps, ext);
        OpenXR11 = check_XR11(provider, caps, ext);
        XR_ALMALENCE_digital_lens_control = check_ALMALENCE_digital_lens_control(provider, caps, ext);
        XR_ANDROID_anchor_sharing_export = check_ANDROID_anchor_sharing_export(provider, caps, ext);
        XR_ANDROID_composition_layer_passthrough_mesh = check_ANDROID_composition_layer_passthrough_mesh(provider, caps, ext);
        XR_ANDROID_device_anchor_persistence = check_ANDROID_device_anchor_persistence(provider, caps, ext);
        XR_ANDROID_eye_tracking = check_ANDROID_eye_tracking(provider, caps, ext);
        XR_ANDROID_face_tracking = check_ANDROID_face_tracking(provider, caps, ext);
        XR_ANDROID_geospatial = check_ANDROID_geospatial(provider, caps, ext);
        XR_ANDROID_geospatial_anchor = check_ANDROID_geospatial_anchor(provider, caps, ext);
        XR_ANDROID_google_cloud_auth = check_ANDROID_google_cloud_auth(provider, caps, ext);
        XR_ANDROID_light_estimation = check_ANDROID_light_estimation(provider, caps, ext);
        XR_ANDROID_mouse_interaction = ext.contains("XR_ANDROID_mouse_interaction");
        XR_ANDROID_passthrough_camera_state = check_ANDROID_passthrough_camera_state(provider, caps, ext);
        XR_ANDROID_performance_metrics = check_ANDROID_performance_metrics(provider, caps, ext);
        XR_ANDROID_raycast = check_ANDROID_raycast(provider, caps, ext);
        XR_ANDROID_recommended_resolution = ext.contains("XR_ANDROID_recommended_resolution");
        XR_ANDROID_scene_meshing = check_ANDROID_scene_meshing(provider, caps, ext);
        XR_ANDROID_spatial_anchor_space = check_ANDROID_spatial_anchor_space(provider, caps, ext);
        XR_ANDROID_spatial_component_subsumed_by = ext.contains("XR_ANDROID_spatial_component_subsumed_by");
        XR_ANDROID_spatial_discovery_bounds = ext.contains("XR_ANDROID_spatial_discovery_bounds");
        XR_ANDROID_spatial_discovery_raycast = check_ANDROID_spatial_discovery_raycast(provider, caps, ext);
        XR_ANDROID_spatial_entity_bound_anchor = check_ANDROID_spatial_entity_bound_anchor(provider, caps, ext);
        XR_ANDROID_spatial_object_tracking = ext.contains("XR_ANDROID_spatial_object_tracking");
        XR_ANDROID_trackables = check_ANDROID_trackables(provider, caps, ext);
        XR_ANDROID_trackables_image = check_ANDROID_trackables_image(provider, caps, ext);
        XR_ANDROID_trackables_marker = check_ANDROID_trackables_marker(provider, caps, ext);
        XR_ANDROID_trackables_object = check_ANDROID_trackables_object(provider, caps, ext);
        XR_ANDROID_trackables_qr_code = check_ANDROID_trackables_qr_code(provider, caps, ext);
        XR_ANDROID_unbounded_reference_space = ext.contains("XR_ANDROID_unbounded_reference_space");
        XR_BD_body_tracking = check_BD_body_tracking(provider, caps, ext);
        XR_BD_body_tracking_auxiliary_metrics = check_BD_body_tracking_auxiliary_metrics(provider, caps, ext);
        XR_BD_camera_image = check_BD_camera_image(provider, caps, ext);
        XR_BD_controller_interaction = ext.contains("XR_BD_controller_interaction");
        XR_BD_dynamic_object_keyboard = ext.contains("XR_BD_dynamic_object_keyboard");
        XR_BD_dynamic_object_mouse = ext.contains("XR_BD_dynamic_object_mouse");
        XR_BD_dynamic_object_tracking = ext.contains("XR_BD_dynamic_object_tracking");
        XR_BD_facial_simulation = check_BD_facial_simulation(provider, caps, ext);
        XR_BD_future_progress = ext.contains("XR_BD_future_progress");
        XR_BD_motion_tracker = ext.contains("XR_BD_motion_tracker");
        XR_BD_spatial_anchor = check_BD_spatial_anchor(provider, caps, ext);
        XR_BD_spatial_anchor_sharing = check_BD_spatial_anchor_sharing(provider, caps, ext);
        XR_BD_spatial_audio_rendering = check_BD_spatial_audio_rendering(provider, caps, ext);
        XR_BD_spatial_light_estimation = check_BD_spatial_light_estimation(provider, caps, ext);
        XR_BD_spatial_mesh = ext.contains("XR_BD_spatial_mesh");
        XR_BD_spatial_plane = ext.contains("XR_BD_spatial_plane");
        XR_BD_spatial_scene = check_BD_spatial_scene(provider, caps, ext);
        XR_BD_spatial_sensing = check_BD_spatial_sensing(provider, caps, ext);
        XR_BD_ultra_controller_interaction = ext.contains("XR_BD_ultra_controller_interaction");
        XR_EPIC_view_configuration_fov = ext.contains("XR_EPIC_view_configuration_fov");
        XR_EXT_active_action_set_priority = ext.contains("XR_EXT_active_action_set_priority");
        XR_EXT_aosp_hand_tracking_permission = ext.contains("XR_EXT_aosp_hand_tracking_permission");
        XR_EXT_app_consumed_swapchain = check_EXT_app_consumed_swapchain(provider, caps, ext);
        XR_EXT_composition_layer_inverted_alpha = ext.contains("XR_EXT_composition_layer_inverted_alpha");
        XR_EXT_conformance_automation = check_EXT_conformance_automation(provider, caps, ext);
        XR_EXT_debug_utils = check_EXT_debug_utils(provider, caps, ext);
        XR_EXT_dpad_binding = ext.contains("XR_EXT_dpad_binding");
        XR_EXT_enumerate_swapchain_formats2 = check_EXT_enumerate_swapchain_formats2(provider, caps, ext);
        XR_EXT_eye_gaze_interaction = ext.contains("XR_EXT_eye_gaze_interaction");
        XR_EXT_frame_synthesis = ext.contains("XR_EXT_frame_synthesis");
        XR_EXT_future = check_EXT_future(provider, caps, ext);
        XR_EXT_hand_interaction = ext.contains("XR_EXT_hand_interaction");
        XR_EXT_hand_joints_motion_range = ext.contains("XR_EXT_hand_joints_motion_range");
        XR_EXT_hand_tracking = check_EXT_hand_tracking(provider, caps, ext);
        XR_EXT_hand_tracking_data_source = ext.contains("XR_EXT_hand_tracking_data_source");
        XR_EXT_haptic_parametric = check_EXT_haptic_parametric(provider, caps, ext);
        XR_EXT_hp_mixed_reality_controller = ext.contains("XR_EXT_hp_mixed_reality_controller");
        XR_EXT_interaction_profile_battery_state_display = ext.contains("XR_EXT_interaction_profile_battery_state_display");
        XR_EXT_interaction_render_model = check_EXT_interaction_render_model(provider, caps, ext);
        XR_EXT_loader_init_properties = ext.contains("XR_EXT_loader_init_properties");
        XR_EXT_local_floor = ext.contains("XR_EXT_local_floor");
        XR_EXT_palm_pose = ext.contains("XR_EXT_palm_pose");
        XR_EXT_performance_settings = check_EXT_performance_settings(provider, caps, ext);
        XR_EXT_plane_detection = check_EXT_plane_detection(provider, caps, ext);
        XR_EXT_render_model = check_EXT_render_model(provider, caps, ext);
        XR_EXT_samsung_odyssey_controller = ext.contains("XR_EXT_samsung_odyssey_controller");
        XR_EXT_spatial_anchor = check_EXT_spatial_anchor(provider, caps, ext);
        XR_EXT_spatial_container = check_EXT_spatial_container(provider, caps, ext);
        XR_EXT_spatial_container_self_rendering = check_EXT_spatial_container_self_rendering(provider, caps, ext);
        XR_EXT_spatial_entity = check_EXT_spatial_entity(provider, caps, ext);
        XR_EXT_spatial_entity_archetypes = check_EXT_spatial_entity_archetypes(provider, caps, ext);
        XR_EXT_spatial_image_tracking = check_EXT_spatial_image_tracking(provider, caps, ext);
        XR_EXT_spatial_marker_tracking = ext.contains("XR_EXT_spatial_marker_tracking");
        XR_EXT_spatial_mesh_tracking = ext.contains("XR_EXT_spatial_mesh_tracking");
        XR_EXT_spatial_object_tracking = ext.contains("XR_EXT_spatial_object_tracking");
        XR_EXT_spatial_persistence = check_EXT_spatial_persistence(provider, caps, ext);
        XR_EXT_spatial_persistence_operations = check_EXT_spatial_persistence_operations(provider, caps, ext);
        XR_EXT_spatial_plane_semantic_label2 = ext.contains("XR_EXT_spatial_plane_semantic_label2");
        XR_EXT_spatial_plane_tracking = ext.contains("XR_EXT_spatial_plane_tracking");
        XR_EXT_stationary_reference_space = check_EXT_stationary_reference_space(provider, caps, ext);
        XR_EXT_thermal_query = check_EXT_thermal_query(provider, caps, ext);
        XR_EXT_user_presence = ext.contains("XR_EXT_user_presence");
        XR_EXT_uuid = ext.contains("XR_EXT_uuid");
        XR_EXT_view_configuration_depth_range = ext.contains("XR_EXT_view_configuration_depth_range");
        XR_EXT_view_configuration_views_change = ext.contains("XR_EXT_view_configuration_views_change");
        XR_EXT_win32_appcontainer_compatible = ext.contains("XR_EXT_win32_appcontainer_compatible");
        XR_EXTX_overlay = ext.contains("XR_EXTX_overlay");
        XR_FB_body_tracking = check_FB_body_tracking(provider, caps, ext);
        XR_FB_color_space = check_FB_color_space(provider, caps, ext);
        XR_FB_composition_layer_alpha_blend = ext.contains("XR_FB_composition_layer_alpha_blend");
        XR_FB_composition_layer_depth_test = ext.contains("XR_FB_composition_layer_depth_test");
        XR_FB_composition_layer_image_layout = ext.contains("XR_FB_composition_layer_image_layout");
        XR_FB_composition_layer_secure_content = ext.contains("XR_FB_composition_layer_secure_content");
        XR_FB_composition_layer_settings = ext.contains("XR_FB_composition_layer_settings");
        XR_FB_display_refresh_rate = check_FB_display_refresh_rate(provider, caps, ext);
        XR_FB_eye_tracking_social = check_FB_eye_tracking_social(provider, caps, ext);
        XR_FB_face_tracking = check_FB_face_tracking(provider, caps, ext);
        XR_FB_face_tracking2 = check_FB_face_tracking2(provider, caps, ext);
        XR_FB_foveation = check_FB_foveation(provider, caps, ext);
        XR_FB_foveation_configuration = ext.contains("XR_FB_foveation_configuration");
        XR_FB_foveation_vulkan = ext.contains("XR_FB_foveation_vulkan");
        XR_FB_hand_tracking_aim = ext.contains("XR_FB_hand_tracking_aim");
        XR_FB_hand_tracking_capsules = ext.contains("XR_FB_hand_tracking_capsules");
        XR_FB_hand_tracking_mesh = check_FB_hand_tracking_mesh(provider, caps, ext);
        XR_FB_haptic_amplitude_envelope = ext.contains("XR_FB_haptic_amplitude_envelope");
        XR_FB_haptic_pcm = check_FB_haptic_pcm(provider, caps, ext);
        XR_FB_keyboard_tracking = check_FB_keyboard_tracking(provider, caps, ext);
        XR_FB_passthrough = check_FB_passthrough(provider, caps, ext);
        XR_FB_passthrough_keyboard_hands = check_FB_passthrough_keyboard_hands(provider, caps, ext);
        XR_FB_render_model = check_FB_render_model(provider, caps, ext);
        XR_FB_scene = check_FB_scene(provider, caps, ext);
        XR_FB_scene_capture = check_FB_scene_capture(provider, caps, ext);
        XR_FB_space_warp = ext.contains("XR_FB_space_warp");
        XR_FB_spatial_entity = check_FB_spatial_entity(provider, caps, ext);
        XR_FB_spatial_entity_container = check_FB_spatial_entity_container(provider, caps, ext);
        XR_FB_spatial_entity_query = check_FB_spatial_entity_query(provider, caps, ext);
        XR_FB_spatial_entity_sharing = check_FB_spatial_entity_sharing(provider, caps, ext);
        XR_FB_spatial_entity_storage = check_FB_spatial_entity_storage(provider, caps, ext);
        XR_FB_spatial_entity_storage_batch = check_FB_spatial_entity_storage_batch(provider, caps, ext);
        XR_FB_spatial_entity_user = check_FB_spatial_entity_user(provider, caps, ext);
        XR_FB_swapchain_update_state = check_FB_swapchain_update_state(provider, caps, ext);
        XR_FB_swapchain_update_state_opengl_es = ext.contains("XR_FB_swapchain_update_state_opengl_es");
        XR_FB_swapchain_update_state_vulkan = ext.contains("XR_FB_swapchain_update_state_vulkan");
        XR_FB_touch_controller_pro = ext.contains("XR_FB_touch_controller_pro");
        XR_FB_touch_controller_proximity = ext.contains("XR_FB_touch_controller_proximity");
        XR_FB_triangle_mesh = check_FB_triangle_mesh(provider, caps, ext);
        XR_HTC_anchor = check_HTC_anchor(provider, caps, ext);
        XR_HTC_body_tracking = check_HTC_body_tracking(provider, caps, ext);
        XR_HTC_facial_tracking = check_HTC_facial_tracking(provider, caps, ext);
        XR_HTC_foveation = check_HTC_foveation(provider, caps, ext);
        XR_HTC_hand_interaction = ext.contains("XR_HTC_hand_interaction");
        XR_HTC_passthrough = check_HTC_passthrough(provider, caps, ext);
        XR_HTC_vive_cosmos_controller_interaction = ext.contains("XR_HTC_vive_cosmos_controller_interaction");
        XR_HTC_vive_focus3_controller_interaction = ext.contains("XR_HTC_vive_focus3_controller_interaction");
        XR_HTC_vive_wrist_tracker_interaction = ext.contains("XR_HTC_vive_wrist_tracker_interaction");
        XR_HTCX_vive_tracker_interaction = check_HTCX_vive_tracker_interaction(provider, caps, ext);
        XR_HUAWEI_controller_interaction = ext.contains("XR_HUAWEI_controller_interaction");
        XR_KHR_binding_modification = ext.contains("XR_KHR_binding_modification");
        XR_KHR_composition_layer_color_scale_bias = ext.contains("XR_KHR_composition_layer_color_scale_bias");
        XR_KHR_composition_layer_cube = ext.contains("XR_KHR_composition_layer_cube");
        XR_KHR_composition_layer_cylinder = ext.contains("XR_KHR_composition_layer_cylinder");
        XR_KHR_composition_layer_depth = ext.contains("XR_KHR_composition_layer_depth");
        XR_KHR_composition_layer_equirect = ext.contains("XR_KHR_composition_layer_equirect");
        XR_KHR_composition_layer_equirect2 = ext.contains("XR_KHR_composition_layer_equirect2");
        XR_KHR_convert_timespec_time = check_KHR_convert_timespec_time(provider, caps, ext);
        XR_KHR_extended_result_name_lengths = check_KHR_extended_result_name_lengths(provider, caps, ext);
        XR_KHR_extended_struct_name_lengths = check_KHR_extended_struct_name_lengths(provider, caps, ext);
        XR_KHR_generic_controller = ext.contains("XR_KHR_generic_controller");
        XR_KHR_loader_init = ext.contains("XR_KHR_loader_init");
        XR_KHR_locate_spaces = check_KHR_locate_spaces(provider, caps, ext);
        XR_KHR_maintenance1 = ext.contains("XR_KHR_maintenance1");
        XR_KHR_opengl_enable = check_KHR_opengl_enable(provider, caps, ext);
        XR_KHR_swapchain_usage_input_attachment_bit = ext.contains("XR_KHR_swapchain_usage_input_attachment_bit");
        XR_KHR_visibility_mask = check_KHR_visibility_mask(provider, caps, ext);
        XR_KHR_vulkan_enable = check_KHR_vulkan_enable(provider, caps, ext);
        XR_KHR_vulkan_enable2 = check_KHR_vulkan_enable2(provider, caps, ext);
        XR_KHR_vulkan_swapchain_format_list = ext.contains("XR_KHR_vulkan_swapchain_format_list");
        XR_KHR_win32_convert_performance_counter_time = check_KHR_win32_convert_performance_counter_time(provider, caps, ext);
        XR_LOGITECH_mx_ink_stylus_interaction = ext.contains("XR_LOGITECH_mx_ink_stylus_interaction");
        XR_META_automatic_layer_filter = ext.contains("XR_META_automatic_layer_filter");
        XR_META_body_tracking_calibration = check_META_body_tracking_calibration(provider, caps, ext);
        XR_META_body_tracking_fidelity = check_META_body_tracking_fidelity(provider, caps, ext);
        XR_META_body_tracking_full_body = ext.contains("XR_META_body_tracking_full_body");
        XR_META_boundary_visibility = check_META_boundary_visibility(provider, caps, ext);
        XR_META_colocation_discovery = check_META_colocation_discovery(provider, caps, ext);
        XR_META_detached_controllers = ext.contains("XR_META_detached_controllers");
        XR_META_environment_depth = check_META_environment_depth(provider, caps, ext);
        XR_META_environment_raycast = check_META_environment_raycast(provider, caps, ext);
        XR_META_face_tracking_visemes = ext.contains("XR_META_face_tracking_visemes");
        XR_META_foveation_eye_tracked = check_META_foveation_eye_tracked(provider, caps, ext);
        XR_META_hand_tracking_frequency_hint = check_META_hand_tracking_frequency_hint(provider, caps, ext);
        XR_META_hand_tracking_microgestures = ext.contains("XR_META_hand_tracking_microgestures");
        XR_META_hand_tracking_unextrapolated_poses = ext.contains("XR_META_hand_tracking_unextrapolated_poses");
        XR_META_hand_tracking_wide_motion_mode2 = ext.contains("XR_META_hand_tracking_wide_motion_mode2");
        XR_META_headset_id = ext.contains("XR_META_headset_id");
        XR_META_local_dimming = ext.contains("XR_META_local_dimming");
        XR_META_passthrough_color_lut = check_META_passthrough_color_lut(provider, caps, ext);
        XR_META_passthrough_layer_resumed_event = ext.contains("XR_META_passthrough_layer_resumed_event");
        XR_META_passthrough_preferences = check_META_passthrough_preferences(provider, caps, ext);
        XR_META_performance_metrics = check_META_performance_metrics(provider, caps, ext);
        XR_META_recommended_layer_resolution = check_META_recommended_layer_resolution(provider, caps, ext);
        XR_META_simultaneous_hands_and_controllers = check_META_simultaneous_hands_and_controllers(provider, caps, ext);
        XR_META_spatial_entity_discovery = check_META_spatial_entity_discovery(provider, caps, ext);
        XR_META_spatial_entity_group_sharing = ext.contains("XR_META_spatial_entity_group_sharing");
        XR_META_spatial_entity_mesh = check_META_spatial_entity_mesh(provider, caps, ext);
        XR_META_spatial_entity_persistence = check_META_spatial_entity_persistence(provider, caps, ext);
        XR_META_spatial_entity_room_mesh = check_META_spatial_entity_room_mesh(provider, caps, ext);
        XR_META_spatial_entity_semantic_label = ext.contains("XR_META_spatial_entity_semantic_label");
        XR_META_spatial_entity_sharing = check_META_spatial_entity_sharing(provider, caps, ext);
        XR_META_tile_properties_hint = check_META_tile_properties_hint(provider, caps, ext);
        XR_META_touch_controller_plus = ext.contains("XR_META_touch_controller_plus");
        XR_META_virtual_keyboard = check_META_virtual_keyboard(provider, caps, ext);
        XR_META_vulkan_swapchain_create_info = ext.contains("XR_META_vulkan_swapchain_create_info");
        XR_ML_compat = check_ML_compat(provider, caps, ext);
        XR_ML_facial_expression = check_ML_facial_expression(provider, caps, ext);
        XR_ML_frame_end_info = ext.contains("XR_ML_frame_end_info");
        XR_ML_global_dimmer = ext.contains("XR_ML_global_dimmer");
        XR_ML_localization_map = check_ML_localization_map(provider, caps, ext);
        XR_ML_marker_understanding = check_ML_marker_understanding(provider, caps, ext);
        XR_ML_ml2_controller_interaction = ext.contains("XR_ML_ml2_controller_interaction");
        XR_ML_spatial_anchors = check_ML_spatial_anchors(provider, caps, ext);
        XR_ML_spatial_anchors_storage = check_ML_spatial_anchors_storage(provider, caps, ext);
        XR_ML_system_notifications = check_ML_system_notifications(provider, caps, ext);
        XR_ML_user_calibration = check_ML_user_calibration(provider, caps, ext);
        XR_ML_view_configuration_depth_range_change = ext.contains("XR_ML_view_configuration_depth_range_change");
        XR_ML_world_mesh_detection = check_ML_world_mesh_detection(provider, caps, ext);
        XR_MND_headless = ext.contains("XR_MND_headless");
        XR_MND_swapchain_usage_input_attachment_bit = ext.contains("XR_MND_swapchain_usage_input_attachment_bit");
        XR_MNDX_egl_enable = ext.contains("XR_MNDX_egl_enable");
        XR_MNDX_force_feedback_curl = check_MNDX_force_feedback_curl(provider, caps, ext);
        XR_MSFT_composition_layer_reprojection = check_MSFT_composition_layer_reprojection(provider, caps, ext);
        XR_MSFT_controller_model = check_MSFT_controller_model(provider, caps, ext);
        XR_MSFT_first_person_observer = ext.contains("XR_MSFT_first_person_observer");
        XR_MSFT_hand_interaction = ext.contains("XR_MSFT_hand_interaction");
        XR_MSFT_hand_tracking_mesh = check_MSFT_hand_tracking_mesh(provider, caps, ext);
        XR_MSFT_holographic_window_attachment = ext.contains("XR_MSFT_holographic_window_attachment");
        XR_MSFT_perception_anchor_interop = check_MSFT_perception_anchor_interop(provider, caps, ext);
        XR_MSFT_scene_marker = check_MSFT_scene_marker(provider, caps, ext);
        XR_MSFT_scene_understanding = check_MSFT_scene_understanding(provider, caps, ext);
        XR_MSFT_scene_understanding_serialization = check_MSFT_scene_understanding_serialization(provider, caps, ext);
        XR_MSFT_secondary_view_configuration = ext.contains("XR_MSFT_secondary_view_configuration");
        XR_MSFT_spatial_anchor = check_MSFT_spatial_anchor(provider, caps, ext);
        XR_MSFT_spatial_anchor_persistence = check_MSFT_spatial_anchor_persistence(provider, caps, ext);
        XR_MSFT_spatial_graph_bridge = check_MSFT_spatial_graph_bridge(provider, caps, ext);
        XR_MSFT_unbounded_reference_space = ext.contains("XR_MSFT_unbounded_reference_space");
        XR_OCULUS_audio_device_guid = check_OCULUS_audio_device_guid(provider, caps, ext);
        XR_OCULUS_external_camera = check_OCULUS_external_camera(provider, caps, ext);
        XR_OPPO_controller_interaction = ext.contains("XR_OPPO_controller_interaction");
        XR_QCOM_hand_tracking_gesture = check_QCOM_hand_tracking_gesture(provider, caps, ext);
        XR_QCOM_tracking_optimization_settings = check_QCOM_tracking_optimization_settings(provider, caps, ext);
        XR_SONY_hdr_metadata = check_SONY_hdr_metadata(provider, caps, ext);
        XR_SONY_swapchain_color_space = check_SONY_swapchain_color_space(provider, caps, ext);
        XR_ULTRALEAP_hand_tracking_forearm = ext.contains("XR_ULTRALEAP_hand_tracking_forearm");
        XR_VALVE_analog_threshold = ext.contains("XR_VALVE_analog_threshold");
        XR_VARJO_composition_layer_depth_test = ext.contains("XR_VARJO_composition_layer_depth_test");
        XR_VARJO_environment_depth_estimation = check_VARJO_environment_depth_estimation(provider, caps, ext);
        XR_VARJO_foveated_rendering = ext.contains("XR_VARJO_foveated_rendering");
        XR_VARJO_marker_tracking = check_VARJO_marker_tracking(provider, caps, ext);
        XR_VARJO_quad_views = ext.contains("XR_VARJO_quad_views");
        XR_VARJO_view_offset = check_VARJO_view_offset(provider, caps, ext);
        XR_VARJO_xr4_controller_interaction = ext.contains("XR_VARJO_xr4_controller_interaction");
        XR_YVR_controller_interaction = ext.contains("XR_YVR_controller_interaction");

        xrDestroyInstance = caps[0];
        xrGetInstanceProperties = caps[1];
        xrPollEvent = caps[2];
        xrResultToString = caps[3];
        xrStructureTypeToString = caps[4];
        xrGetSystem = caps[5];
        xrGetSystemProperties = caps[6];
        xrEnumerateEnvironmentBlendModes = caps[7];
        xrCreateSession = caps[8];
        xrDestroySession = caps[9];
        xrEnumerateReferenceSpaces = caps[10];
        xrCreateReferenceSpace = caps[11];
        xrGetReferenceSpaceBoundsRect = caps[12];
        xrCreateActionSpace = caps[13];
        xrLocateSpace = caps[14];
        xrDestroySpace = caps[15];
        xrEnumerateViewConfigurations = caps[16];
        xrGetViewConfigurationProperties = caps[17];
        xrEnumerateViewConfigurationViews = caps[18];
        xrEnumerateSwapchainFormats = caps[19];
        xrCreateSwapchain = caps[20];
        xrDestroySwapchain = caps[21];
        xrEnumerateSwapchainImages = caps[22];
        xrAcquireSwapchainImage = caps[23];
        xrWaitSwapchainImage = caps[24];
        xrReleaseSwapchainImage = caps[25];
        xrBeginSession = caps[26];
        xrEndSession = caps[27];
        xrRequestExitSession = caps[28];
        xrWaitFrame = caps[29];
        xrBeginFrame = caps[30];
        xrEndFrame = caps[31];
        xrLocateViews = caps[32];
        xrStringToPath = caps[33];
        xrPathToString = caps[34];
        xrCreateActionSet = caps[35];
        xrDestroyActionSet = caps[36];
        xrCreateAction = caps[37];
        xrDestroyAction = caps[38];
        xrSuggestInteractionProfileBindings = caps[39];
        xrAttachSessionActionSets = caps[40];
        xrGetCurrentInteractionProfile = caps[41];
        xrGetActionStateBoolean = caps[42];
        xrGetActionStateFloat = caps[43];
        xrGetActionStateVector2f = caps[44];
        xrGetActionStatePose = caps[45];
        xrSyncActions = caps[46];
        xrEnumerateBoundSourcesForAction = caps[47];
        xrGetInputSourceLocalizedName = caps[48];
        xrApplyHapticFeedback = caps[49];
        xrStopHapticFeedback = caps[50];
        xrLocateSpaces = caps[51];
        xrSetDigitalLensControlALMALENCE = caps[52];
        xrShareAnchorANDROID = caps[53];
        xrUnshareAnchorANDROID = caps[54];
        xrCreatePassthroughLayerANDROID = caps[55];
        xrDestroyPassthroughLayerANDROID = caps[56];
        xrSetPassthroughLayerMeshANDROID = caps[57];
        xrEnumerateSupportedPersistenceAnchorTypesANDROID = caps[58];
        xrCreateDeviceAnchorPersistenceANDROID = caps[59];
        xrDestroyDeviceAnchorPersistenceANDROID = caps[60];
        xrPersistAnchorANDROID = caps[61];
        xrGetAnchorPersistStateANDROID = caps[62];
        xrCreatePersistedAnchorSpaceANDROID = caps[63];
        xrEnumeratePersistedAnchorsANDROID = caps[64];
        xrUnpersistAnchorANDROID = caps[65];
        xrCreateEyeTrackerANDROID = caps[66];
        xrDestroyEyeTrackerANDROID = caps[67];
        xrGetFineTrackingEyesInfoANDROID = caps[68];
        xrGetCoarseTrackingEyesInfoANDROID = caps[69];
        xrCreateFaceTrackerANDROID = caps[70];
        xrDestroyFaceTrackerANDROID = caps[71];
        xrGetFaceStateANDROID = caps[72];
        xrGetFaceCalibrationStateANDROID = caps[73];
        xrCreateGeospatialTrackerANDROID = caps[74];
        xrDestroyGeospatialTrackerANDROID = caps[75];
        xrLocateGeospatialPoseFromPoseANDROID = caps[76];
        xrLocateGeospatialPoseANDROID = caps[77];
        xrCheckVpsAvailabilityAsyncANDROID = caps[78];
        xrCheckVpsAvailabilityCompleteANDROID = caps[79];
        xrCreateGeospatialAnchorANDROID = caps[80];
        xrCreateSurfaceAnchorAsyncANDROID = caps[81];
        xrCreateSurfaceAnchorCompleteANDROID = caps[82];
        xrSetGoogleCloudAuthAsyncANDROID = caps[83];
        xrSetGoogleCloudAuthCompleteANDROID = caps[84];
        xrCreateLightEstimatorANDROID = caps[85];
        xrDestroyLightEstimatorANDROID = caps[86];
        xrGetLightEstimateANDROID = caps[87];
        xrGetPassthroughCameraStateANDROID = caps[88];
        xrEnumeratePerformanceMetricsCounterPathsANDROID = caps[89];
        xrSetPerformanceMetricsStateANDROID = caps[90];
        xrGetPerformanceMetricsStateANDROID = caps[91];
        xrQueryPerformanceMetricsCounterANDROID = caps[92];
        xrEnumerateRaycastSupportedTrackableTypesANDROID = caps[93];
        xrRaycastANDROID = caps[94];
        xrEnumerateSupportedSemanticLabelSetsANDROID = caps[95];
        xrCreateSceneMeshingTrackerANDROID = caps[96];
        xrDestroySceneMeshingTrackerANDROID = caps[97];
        xrCreateSceneMeshSnapshotANDROID = caps[98];
        xrDestroySceneMeshSnapshotANDROID = caps[99];
        xrGetAllSubmeshStatesANDROID = caps[100];
        xrGetSubmeshDataANDROID = caps[101];
        xrCreateSpatialAnchorSpaceANDROID = caps[102];
        xrCreateSpatialAnchorSpaceFromIdANDROID = caps[103];
        xrCreateSpatialRaycastSnapshotANDROID = caps[104];
        xrEnumerateSpatialAnchorAttachableComponentsANDROID = caps[105];
        xrEnumerateSupportedTrackableTypesANDROID = caps[106];
        xrEnumerateSupportedAnchorTrackableTypesANDROID = caps[107];
        xrCreateTrackableTrackerANDROID = caps[108];
        xrDestroyTrackableTrackerANDROID = caps[109];
        xrGetAllTrackablesANDROID = caps[110];
        xrGetTrackablePlaneANDROID = caps[111];
        xrCreateAnchorSpaceANDROID = caps[112];
        xrCreateTrackableImageDatabaseAsyncANDROID = caps[113];
        xrCreateTrackableImageDatabaseCompleteANDROID = caps[114];
        xrDestroyTrackableImageDatabaseANDROID = caps[115];
        xrAddTrackableImageDatabaseANDROID = caps[116];
        xrRemoveTrackableImageDatabaseANDROID = caps[117];
        xrGetTrackableImageANDROID = caps[118];
        xrGetTrackableMarkerANDROID = caps[119];
        xrGetTrackableObjectANDROID = caps[120];
        xrGetTrackableQrCodeANDROID = caps[121];
        xrCreateBodyTrackerBD = caps[122];
        xrDestroyBodyTrackerBD = caps[123];
        xrLocateBodyJointsBD = caps[124];
        xrStartBodyTrackingCalibrationAppBD = caps[125];
        xrGetBodyTrackingStateBD = caps[126];
        xrEnumerateAvailableCamerasBD = caps[127];
        xrEnumerateCameraPropertyTypesBD = caps[128];
        xrGetCameraPropertiesBD = caps[129];
        xrEnumerateCameraCapabilityTypesBD = caps[130];
        xrGetCameraSupportedCapabilitiesBD = caps[131];
        xrCreateCameraDeviceAsyncBD = caps[132];
        xrCreateCameraDeviceCompleteBD = caps[133];
        xrDestroyCameraDeviceBD = caps[134];
        xrCreateCameraCaptureSessionAsyncBD = caps[135];
        xrCreateCameraCaptureSessionCompleteBD = caps[136];
        xrDestroyCameraCaptureSessionBD = caps[137];
        xrBeginCameraCaptureBD = caps[138];
        xrEndCameraCaptureBD = caps[139];
        xrAcquireCameraImageBD = caps[140];
        xrGetCameraImageDataBD = caps[141];
        xrReleaseCameraImageBD = caps[142];
        xrEnumerateFacialSimulationModesBD = caps[143];
        xrCreateFaceTrackerBD = caps[144];
        xrDestroyFaceTrackerBD = caps[145];
        xrGetFacialSimulationDataBD = caps[146];
        xrSetFacialSimulationModeBD = caps[147];
        xrGetFacialSimulationModeBD = caps[148];
        xrCreateSpatialAnchorAsyncBD = caps[149];
        xrCreateSpatialAnchorCompleteBD = caps[150];
        xrPersistSpatialAnchorAsyncBD = caps[151];
        xrPersistSpatialAnchorCompleteBD = caps[152];
        xrUnpersistSpatialAnchorAsyncBD = caps[153];
        xrUnpersistSpatialAnchorCompleteBD = caps[154];
        xrShareSpatialAnchorAsyncBD = caps[155];
        xrShareSpatialAnchorCompleteBD = caps[156];
        xrDownloadSharedSpatialAnchorAsyncBD = caps[157];
        xrDownloadSharedSpatialAnchorCompleteBD = caps[158];
        xrEnumerateSupportedAudioSampleRateBD = caps[159];
        xrQueryFramesPerBufferRangeBD = caps[160];
        xrCreateSpatialAudioRendererBD = caps[161];
        xrDestroySpatialAudioRendererBD = caps[162];
        xrCreateSoundObstacleMaterialBD = caps[163];
        xrUpdateSoundObstacleMaterialConfigBD = caps[164];
        xrDestroySoundObstacleMaterialBD = caps[165];
        xrCreateSoundObstacleBD = caps[166];
        xrUpdateSoundObstacleConfigBD = caps[167];
        xrDestroySoundObstacleBD = caps[168];
        xrCreateSoundObjectBD = caps[169];
        xrUpdateSoundObjectConfigBD = caps[170];
        xrSubmitSoundObjectBufferBD = caps[171];
        xrDestroySoundObjectBD = caps[172];
        xrCreateSoundFieldBD = caps[173];
        xrUpdateSoundFieldConfigBD = caps[174];
        xrSubmitSoundFieldBufferBD = caps[175];
        xrDestroySoundFieldBD = caps[176];
        xrWaitAudioPeriodBD = caps[177];
        xrEndAudioPeriodBD = caps[178];
        xrEnumerateEnvironmentTextureResolutionsBD = caps[179];
        xrEnumerateEnvironmentTexturePixelFormatsBD = caps[180];
        xrEnumerateEnvironmentTextureTransferTypesBD = caps[181];
        xrCaptureSceneAsyncBD = caps[182];
        xrCaptureSceneCompleteBD = caps[183];
        xrEnumerateSpatialEntityComponentTypesBD = caps[184];
        xrGetSpatialEntityUuidBD = caps[185];
        xrGetSpatialEntityComponentDataBD = caps[186];
        xrCreateSenseDataProviderBD = caps[187];
        xrStartSenseDataProviderAsyncBD = caps[188];
        xrStartSenseDataProviderCompleteBD = caps[189];
        xrGetSenseDataProviderStateBD = caps[190];
        xrQuerySenseDataAsyncBD = caps[191];
        xrQuerySenseDataCompleteBD = caps[192];
        xrDestroySenseDataSnapshotBD = caps[193];
        xrGetQueriedSenseDataBD = caps[194];
        xrStopSenseDataProviderBD = caps[195];
        xrDestroySenseDataProviderBD = caps[196];
        xrCreateSpatialEntityAnchorBD = caps[197];
        xrDestroyAnchorBD = caps[198];
        xrGetAnchorUuidBD = caps[199];
        xrCreateAnchorSpaceBD = caps[200];
        xrCreateAppConsumedSwapchainEXT = caps[201];
        xrDestroyAppConsumedSwapchainEXT = caps[202];
        xrGetAppConsumedSwapchainPropertiesEXT = caps[203];
        xrEnumerateAppConsumedSwapchainImagesEXT = caps[204];
        xrAcquireAppConsumedSwapchainImageEXT = caps[205];
        xrReleaseAppConsumedSwapchainImageEXT = caps[206];
        xrSetInputDeviceActiveEXT = caps[207];
        xrSetInputDeviceStateBoolEXT = caps[208];
        xrSetInputDeviceStateFloatEXT = caps[209];
        xrSetInputDeviceStateVector2fEXT = caps[210];
        xrSetInputDeviceLocationEXT = caps[211];
        xrSetDebugUtilsObjectNameEXT = caps[212];
        xrCreateDebugUtilsMessengerEXT = caps[213];
        xrDestroyDebugUtilsMessengerEXT = caps[214];
        xrSubmitDebugUtilsMessageEXT = caps[215];
        xrSessionBeginDebugUtilsLabelRegionEXT = caps[216];
        xrSessionEndDebugUtilsLabelRegionEXT = caps[217];
        xrSessionInsertDebugUtilsLabelEXT = caps[218];
        xrEnumerateSwapchainFormats2EXT = caps[219];
        xrPollFutureEXT = caps[220];
        xrCancelFutureEXT = caps[221];
        xrCreateHandTrackerEXT = caps[222];
        xrDestroyHandTrackerEXT = caps[223];
        xrLocateHandJointsEXT = caps[224];
        xrHapticParametricGetPropertiesEXT = caps[225];
        xrEnumerateInteractionRenderModelIdsEXT = caps[226];
        xrEnumerateRenderModelSubactionPathsEXT = caps[227];
        xrGetRenderModelPoseTopLevelUserPathEXT = caps[228];
        xrPerfSettingsSetPerformanceLevelEXT = caps[229];
        xrCreatePlaneDetectorEXT = caps[230];
        xrDestroyPlaneDetectorEXT = caps[231];
        xrBeginPlaneDetectionEXT = caps[232];
        xrGetPlaneDetectionStateEXT = caps[233];
        xrGetPlaneDetectionsEXT = caps[234];
        xrGetPlanePolygonBufferEXT = caps[235];
        xrCreateRenderModelEXT = caps[236];
        xrDestroyRenderModelEXT = caps[237];
        xrGetRenderModelPropertiesEXT = caps[238];
        xrCreateRenderModelSpaceEXT = caps[239];
        xrCreateRenderModelAssetEXT = caps[240];
        xrDestroyRenderModelAssetEXT = caps[241];
        xrGetRenderModelAssetDataEXT = caps[242];
        xrGetRenderModelAssetPropertiesEXT = caps[243];
        xrGetRenderModelStateEXT = caps[244];
        xrCreateSpatialAnchorEXT = caps[245];
        xrCreateSpatialContainerEXT = caps[246];
        xrDestroySpatialContainerEXT = caps[247];
        xrCreateSpatialContainerSpaceEXT = caps[248];
        xrRequestSpatialContainerVisibleEXT = caps[249];
        xrRequestSpatialContainerBoundsModeEXT = caps[250];
        xrGetSpatialContainerBoundsEXT = caps[251];
        xrGetSpatialContainerStateEXT = caps[252];
        xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT = caps[253];
        xrBeginSpatialContainerRenderingEXT = caps[254];
        xrEndSpatialContainerRenderingEXT = caps[255];
        xrLocateSpatialContainerViewsEXT = caps[256];
        xrEnumerateSpatialCapabilitiesEXT = caps[257];
        xrEnumerateSpatialCapabilityComponentTypesEXT = caps[258];
        xrEnumerateSpatialCapabilityFeaturesEXT = caps[259];
        xrCreateSpatialContextAsyncEXT = caps[260];
        xrCreateSpatialContextCompleteEXT = caps[261];
        xrDestroySpatialContextEXT = caps[262];
        xrCreateSpatialDiscoverySnapshotAsyncEXT = caps[263];
        xrCreateSpatialDiscoverySnapshotCompleteEXT = caps[264];
        xrQuerySpatialComponentDataEXT = caps[265];
        xrDestroySpatialSnapshotEXT = caps[266];
        xrCreateSpatialEntityFromIdEXT = caps[267];
        xrDestroySpatialEntityEXT = caps[268];
        xrCreateSpatialUpdateSnapshotEXT = caps[269];
        xrGetSpatialBufferStringEXT = caps[270];
        xrGetSpatialBufferUint8EXT = caps[271];
        xrGetSpatialBufferUint16EXT = caps[272];
        xrGetSpatialBufferUint32EXT = caps[273];
        xrGetSpatialBufferFloatEXT = caps[274];
        xrGetSpatialBufferVector2fEXT = caps[275];
        xrGetSpatialBufferVector3fEXT = caps[276];
        xrEnumerateSpatialArchetypesEXT = caps[277];
        xrEnumerateSpatialArchetypeComponentTypesEXT = caps[278];
        xrEnumerateSpatialReferenceImageFormatsEXT = caps[279];
        xrCreateSpatialImageTrackingDatabaseAsyncEXT = caps[280];
        xrCreateSpatialImageTrackingDatabaseCompleteEXT = caps[281];
        xrDestroySpatialImageTrackingDatabaseEXT = caps[282];
        xrEnumerateSpatialPersistenceScopesEXT = caps[283];
        xrCreateSpatialPersistenceContextAsyncEXT = caps[284];
        xrCreateSpatialPersistenceContextCompleteEXT = caps[285];
        xrDestroySpatialPersistenceContextEXT = caps[286];
        xrPersistSpatialEntityAsyncEXT = caps[287];
        xrPersistSpatialEntityCompleteEXT = caps[288];
        xrUnpersistSpatialEntityAsyncEXT = caps[289];
        xrUnpersistSpatialEntityCompleteEXT = caps[290];
        xrGetStationaryReferenceSpaceGenerationIdEXT = caps[291];
        xrThermalGetTemperatureTrendEXT = caps[292];
        xrCreateBodyTrackerFB = caps[293];
        xrDestroyBodyTrackerFB = caps[294];
        xrLocateBodyJointsFB = caps[295];
        xrGetBodySkeletonFB = caps[296];
        xrEnumerateColorSpacesFB = caps[297];
        xrSetColorSpaceFB = caps[298];
        xrEnumerateDisplayRefreshRatesFB = caps[299];
        xrGetDisplayRefreshRateFB = caps[300];
        xrRequestDisplayRefreshRateFB = caps[301];
        xrCreateEyeTrackerFB = caps[302];
        xrDestroyEyeTrackerFB = caps[303];
        xrGetEyeGazesFB = caps[304];
        xrCreateFaceTrackerFB = caps[305];
        xrDestroyFaceTrackerFB = caps[306];
        xrGetFaceExpressionWeightsFB = caps[307];
        xrCreateFaceTracker2FB = caps[308];
        xrDestroyFaceTracker2FB = caps[309];
        xrGetFaceExpressionWeights2FB = caps[310];
        xrCreateFoveationProfileFB = caps[311];
        xrDestroyFoveationProfileFB = caps[312];
        xrGetHandMeshFB = caps[313];
        xrGetDeviceSampleRateFB = caps[314];
        xrQuerySystemTrackedKeyboardFB = caps[315];
        xrCreateKeyboardSpaceFB = caps[316];
        xrCreatePassthroughFB = caps[317];
        xrDestroyPassthroughFB = caps[318];
        xrPassthroughStartFB = caps[319];
        xrPassthroughPauseFB = caps[320];
        xrCreatePassthroughLayerFB = caps[321];
        xrDestroyPassthroughLayerFB = caps[322];
        xrPassthroughLayerPauseFB = caps[323];
        xrPassthroughLayerResumeFB = caps[324];
        xrPassthroughLayerSetStyleFB = caps[325];
        xrCreateGeometryInstanceFB = caps[326];
        xrDestroyGeometryInstanceFB = caps[327];
        xrGeometryInstanceSetTransformFB = caps[328];
        xrPassthroughLayerSetKeyboardHandsIntensityFB = caps[329];
        xrEnumerateRenderModelPathsFB = caps[330];
        xrGetRenderModelPropertiesFB = caps[331];
        xrLoadRenderModelFB = caps[332];
        xrGetSpaceBoundingBox2DFB = caps[333];
        xrGetSpaceBoundingBox3DFB = caps[334];
        xrGetSpaceSemanticLabelsFB = caps[335];
        xrGetSpaceBoundary2DFB = caps[336];
        xrGetSpaceRoomLayoutFB = caps[337];
        xrRequestSceneCaptureFB = caps[338];
        xrCreateSpatialAnchorFB = caps[339];
        xrGetSpaceUuidFB = caps[340];
        xrEnumerateSpaceSupportedComponentsFB = caps[341];
        xrSetSpaceComponentStatusFB = caps[342];
        xrGetSpaceComponentStatusFB = caps[343];
        xrGetSpaceContainerFB = caps[344];
        xrQuerySpacesFB = caps[345];
        xrRetrieveSpaceQueryResultsFB = caps[346];
        xrShareSpacesFB = caps[347];
        xrSaveSpaceFB = caps[348];
        xrEraseSpaceFB = caps[349];
        xrSaveSpaceListFB = caps[350];
        xrCreateSpaceUserFB = caps[351];
        xrGetSpaceUserIdFB = caps[352];
        xrDestroySpaceUserFB = caps[353];
        xrUpdateSwapchainFB = caps[354];
        xrGetSwapchainStateFB = caps[355];
        xrCreateTriangleMeshFB = caps[356];
        xrDestroyTriangleMeshFB = caps[357];
        xrTriangleMeshGetVertexBufferFB = caps[358];
        xrTriangleMeshGetIndexBufferFB = caps[359];
        xrTriangleMeshBeginUpdateFB = caps[360];
        xrTriangleMeshEndUpdateFB = caps[361];
        xrTriangleMeshBeginVertexBufferUpdateFB = caps[362];
        xrTriangleMeshEndVertexBufferUpdateFB = caps[363];
        xrCreateSpatialAnchorHTC = caps[364];
        xrGetSpatialAnchorNameHTC = caps[365];
        xrCreateBodyTrackerHTC = caps[366];
        xrDestroyBodyTrackerHTC = caps[367];
        xrLocateBodyJointsHTC = caps[368];
        xrGetBodySkeletonHTC = caps[369];
        xrCreateFacialTrackerHTC = caps[370];
        xrDestroyFacialTrackerHTC = caps[371];
        xrGetFacialExpressionsHTC = caps[372];
        xrApplyFoveationHTC = caps[373];
        xrCreatePassthroughHTC = caps[374];
        xrDestroyPassthroughHTC = caps[375];
        xrEnumerateViveTrackerPathsHTCX = caps[376];
        xrConvertTimespecTimeToTimeKHR = caps[377];
        xrConvertTimeToTimespecTimeKHR = caps[378];
        xrResultToString2KHR = caps[379];
        xrStructureTypeToString2KHR = caps[380];
        xrLocateSpacesKHR = caps[381];
        xrGetOpenGLGraphicsRequirementsKHR = caps[382];
        xrGetVisibilityMaskKHR = caps[383];
        xrGetVulkanInstanceExtensionsKHR = caps[384];
        xrGetVulkanDeviceExtensionsKHR = caps[385];
        xrGetVulkanGraphicsDeviceKHR = caps[386];
        xrGetVulkanGraphicsRequirementsKHR = caps[387];
        xrCreateVulkanInstanceKHR = caps[388];
        xrCreateVulkanDeviceKHR = caps[389];
        xrGetVulkanGraphicsDevice2KHR = caps[390];
        xrGetVulkanGraphicsRequirements2KHR = caps[391];
        xrConvertWin32PerformanceCounterToTimeKHR = caps[392];
        xrConvertTimeToWin32PerformanceCounterKHR = caps[393];
        xrSuggestBodyTrackingCalibrationOverrideMETA = caps[394];
        xrResetBodyTrackingCalibrationMETA = caps[395];
        xrRequestBodyTrackingFidelityMETA = caps[396];
        xrRequestBoundaryVisibilityMETA = caps[397];
        xrStartColocationDiscoveryMETA = caps[398];
        xrStopColocationDiscoveryMETA = caps[399];
        xrStartColocationAdvertisementMETA = caps[400];
        xrStopColocationAdvertisementMETA = caps[401];
        xrCreateEnvironmentDepthProviderMETA = caps[402];
        xrDestroyEnvironmentDepthProviderMETA = caps[403];
        xrStartEnvironmentDepthProviderMETA = caps[404];
        xrStopEnvironmentDepthProviderMETA = caps[405];
        xrCreateEnvironmentDepthSwapchainMETA = caps[406];
        xrDestroyEnvironmentDepthSwapchainMETA = caps[407];
        xrEnumerateEnvironmentDepthSwapchainImagesMETA = caps[408];
        xrGetEnvironmentDepthSwapchainStateMETA = caps[409];
        xrAcquireEnvironmentDepthImageMETA = caps[410];
        xrSetEnvironmentDepthHandRemovalMETA = caps[411];
        xrCreateEnvironmentRaycasterAsyncMETA = caps[412];
        xrCreateEnvironmentRaycasterCompleteMETA = caps[413];
        xrDestroyEnvironmentRaycasterMETA = caps[414];
        xrPerformEnvironmentRaycastMETA = caps[415];
        xrGetFoveationEyeTrackedStateMETA = caps[416];
        xrSetHandTrackingFrequencyHintMETA = caps[417];
        xrCreatePassthroughColorLutMETA = caps[418];
        xrDestroyPassthroughColorLutMETA = caps[419];
        xrUpdatePassthroughColorLutMETA = caps[420];
        xrGetPassthroughPreferencesMETA = caps[421];
        xrEnumeratePerformanceMetricsCounterPathsMETA = caps[422];
        xrSetPerformanceMetricsStateMETA = caps[423];
        xrGetPerformanceMetricsStateMETA = caps[424];
        xrQueryPerformanceMetricsCounterMETA = caps[425];
        xrGetRecommendedLayerResolutionMETA = caps[426];
        xrResumeSimultaneousHandsAndControllersTrackingMETA = caps[427];
        xrPauseSimultaneousHandsAndControllersTrackingMETA = caps[428];
        xrDiscoverSpacesMETA = caps[429];
        xrRetrieveSpaceDiscoveryResultsMETA = caps[430];
        xrGetSpaceTriangleMeshMETA = caps[431];
        xrSaveSpacesMETA = caps[432];
        xrEraseSpacesMETA = caps[433];
        xrGetSpaceRoomMeshMETA = caps[434];
        xrGetSpaceRoomMeshFaceIndicesMETA = caps[435];
        xrShareSpacesMETA = caps[436];
        xrSetTilePropertiesHintMETA = caps[437];
        xrCreateVirtualKeyboardMETA = caps[438];
        xrDestroyVirtualKeyboardMETA = caps[439];
        xrCreateVirtualKeyboardSpaceMETA = caps[440];
        xrSuggestVirtualKeyboardLocationMETA = caps[441];
        xrGetVirtualKeyboardScaleMETA = caps[442];
        xrSetVirtualKeyboardModelVisibilityMETA = caps[443];
        xrGetVirtualKeyboardModelAnimationStatesMETA = caps[444];
        xrGetVirtualKeyboardDirtyTexturesMETA = caps[445];
        xrGetVirtualKeyboardTextureDataMETA = caps[446];
        xrSendVirtualKeyboardInputMETA = caps[447];
        xrChangeVirtualKeyboardTextContextMETA = caps[448];
        xrCreateSpaceFromCoordinateFrameUIDML = caps[449];
        xrCreateFacialExpressionClientML = caps[450];
        xrDestroyFacialExpressionClientML = caps[451];
        xrGetFacialExpressionBlendShapePropertiesML = caps[452];
        xrEnableLocalizationEventsML = caps[453];
        xrQueryLocalizationMapsML = caps[454];
        xrRequestMapLocalizationML = caps[455];
        xrImportLocalizationMapML = caps[456];
        xrCreateExportedLocalizationMapML = caps[457];
        xrDestroyExportedLocalizationMapML = caps[458];
        xrGetExportedLocalizationMapDataML = caps[459];
        xrCreateMarkerDetectorML = caps[460];
        xrDestroyMarkerDetectorML = caps[461];
        xrSnapshotMarkerDetectorML = caps[462];
        xrGetMarkerDetectorStateML = caps[463];
        xrGetMarkersML = caps[464];
        xrGetMarkerReprojectionErrorML = caps[465];
        xrGetMarkerLengthML = caps[466];
        xrGetMarkerNumberML = caps[467];
        xrGetMarkerStringML = caps[468];
        xrCreateMarkerSpaceML = caps[469];
        xrCreateSpatialAnchorsAsyncML = caps[470];
        xrCreateSpatialAnchorsCompleteML = caps[471];
        xrGetSpatialAnchorStateML = caps[472];
        xrCreateSpatialAnchorsStorageML = caps[473];
        xrDestroySpatialAnchorsStorageML = caps[474];
        xrQuerySpatialAnchorsAsyncML = caps[475];
        xrQuerySpatialAnchorsCompleteML = caps[476];
        xrPublishSpatialAnchorsAsyncML = caps[477];
        xrPublishSpatialAnchorsCompleteML = caps[478];
        xrDeleteSpatialAnchorsAsyncML = caps[479];
        xrDeleteSpatialAnchorsCompleteML = caps[480];
        xrUpdateSpatialAnchorsExpirationAsyncML = caps[481];
        xrUpdateSpatialAnchorsExpirationCompleteML = caps[482];
        xrSetSystemNotificationsML = caps[483];
        xrEnableUserCalibrationEventsML = caps[484];
        xrCreateWorldMeshDetectorML = caps[485];
        xrDestroyWorldMeshDetectorML = caps[486];
        xrRequestWorldMeshStateAsyncML = caps[487];
        xrRequestWorldMeshStateCompleteML = caps[488];
        xrGetWorldMeshBufferRecommendSizeML = caps[489];
        xrAllocateWorldMeshBufferML = caps[490];
        xrFreeWorldMeshBufferML = caps[491];
        xrRequestWorldMeshAsyncML = caps[492];
        xrRequestWorldMeshCompleteML = caps[493];
        xrApplyForceFeedbackCurlMNDX = caps[494];
        xrEnumerateReprojectionModesMSFT = caps[495];
        xrGetControllerModelKeyMSFT = caps[496];
        xrLoadControllerModelMSFT = caps[497];
        xrGetControllerModelPropertiesMSFT = caps[498];
        xrGetControllerModelStateMSFT = caps[499];
        xrCreateHandMeshSpaceMSFT = caps[500];
        xrUpdateHandMeshMSFT = caps[501];
        xrCreateSpatialAnchorFromPerceptionAnchorMSFT = caps[502];
        xrTryGetPerceptionAnchorFromSpatialAnchorMSFT = caps[503];
        xrGetSceneMarkerRawDataMSFT = caps[504];
        xrGetSceneMarkerDecodedStringMSFT = caps[505];
        xrEnumerateSceneComputeFeaturesMSFT = caps[506];
        xrCreateSceneObserverMSFT = caps[507];
        xrDestroySceneObserverMSFT = caps[508];
        xrCreateSceneMSFT = caps[509];
        xrDestroySceneMSFT = caps[510];
        xrComputeNewSceneMSFT = caps[511];
        xrGetSceneComputeStateMSFT = caps[512];
        xrGetSceneComponentsMSFT = caps[513];
        xrLocateSceneComponentsMSFT = caps[514];
        xrGetSceneMeshBuffersMSFT = caps[515];
        xrDeserializeSceneMSFT = caps[516];
        xrGetSerializedSceneFragmentDataMSFT = caps[517];
        xrCreateSpatialAnchorMSFT = caps[518];
        xrCreateSpatialAnchorSpaceMSFT = caps[519];
        xrDestroySpatialAnchorMSFT = caps[520];
        xrCreateSpatialAnchorStoreConnectionMSFT = caps[521];
        xrDestroySpatialAnchorStoreConnectionMSFT = caps[522];
        xrPersistSpatialAnchorMSFT = caps[523];
        xrEnumeratePersistedSpatialAnchorNamesMSFT = caps[524];
        xrCreateSpatialAnchorFromPersistedNameMSFT = caps[525];
        xrUnpersistSpatialAnchorMSFT = caps[526];
        xrClearSpatialAnchorStoreMSFT = caps[527];
        xrCreateSpatialGraphNodeSpaceMSFT = caps[528];
        xrTryCreateSpatialGraphStaticNodeBindingMSFT = caps[529];
        xrDestroySpatialGraphNodeBindingMSFT = caps[530];
        xrGetSpatialGraphNodeBindingPropertiesMSFT = caps[531];
        xrGetAudioOutputDeviceGuidOculus = caps[532];
        xrGetAudioInputDeviceGuidOculus = caps[533];
        xrEnumerateExternalCamerasOCULUS = caps[534];
        xrGetHandGestureQCOM = caps[535];
        xrSetTrackingOptimizationSettingsHintQCOM = caps[536];
        xrSetHdrMetadataSONY = caps[537];
        xrEnumerateColorSpacesSONY = caps[538];
        xrSetEnvironmentDepthEstimationVARJO = caps[539];
        xrSetMarkerTrackingVARJO = caps[540];
        xrSetMarkerTrackingTimeoutVARJO = caps[541];
        xrSetMarkerTrackingPredictionVARJO = caps[542];
        xrGetMarkerSizeVARJO = caps[543];
        xrCreateMarkerSpaceVARJO = caps[544];
        xrSetViewOffsetVARJO = caps[545];
    }

    private static boolean check_XR10(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("OpenXR10")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38,
            39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50
        },
            "xrDestroyInstance", "xrGetInstanceProperties", "xrPollEvent", "xrResultToString", "xrStructureTypeToString", "xrGetSystem",
            "xrGetSystemProperties", "xrEnumerateEnvironmentBlendModes", "xrCreateSession", "xrDestroySession", "xrEnumerateReferenceSpaces",
            "xrCreateReferenceSpace", "xrGetReferenceSpaceBoundsRect", "xrCreateActionSpace", "xrLocateSpace", "xrDestroySpace",
            "xrEnumerateViewConfigurations", "xrGetViewConfigurationProperties", "xrEnumerateViewConfigurationViews", "xrEnumerateSwapchainFormats",
            "xrCreateSwapchain", "xrDestroySwapchain", "xrEnumerateSwapchainImages", "xrAcquireSwapchainImage", "xrWaitSwapchainImage",
            "xrReleaseSwapchainImage", "xrBeginSession", "xrEndSession", "xrRequestExitSession", "xrWaitFrame", "xrBeginFrame", "xrEndFrame", "xrLocateViews",
            "xrStringToPath", "xrPathToString", "xrCreateActionSet", "xrDestroyActionSet", "xrCreateAction", "xrDestroyAction",
            "xrSuggestInteractionProfileBindings", "xrAttachSessionActionSets", "xrGetCurrentInteractionProfile", "xrGetActionStateBoolean",
            "xrGetActionStateFloat", "xrGetActionStateVector2f", "xrGetActionStatePose", "xrSyncActions", "xrEnumerateBoundSourcesForAction",
            "xrGetInputSourceLocalizedName", "xrApplyHapticFeedback", "xrStopHapticFeedback"
        ) || reportMissing("XR", "OpenXR10");
    }

    private static boolean check_XR11(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("OpenXR11")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            51
        },
            "xrLocateSpaces"
        ) || reportMissing("XR", "OpenXR11");
    }

    private static boolean check_ALMALENCE_digital_lens_control(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ALMALENCE_digital_lens_control")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            52
        },
            "xrSetDigitalLensControlALMALENCE"
        ) || reportMissing("XR", "XR_ALMALENCE_digital_lens_control");
    }

    private static boolean check_ANDROID_anchor_sharing_export(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_anchor_sharing_export")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            53, 54
        },
            "xrShareAnchorANDROID", "xrUnshareAnchorANDROID"
        ) || reportMissing("XR", "XR_ANDROID_anchor_sharing_export");
    }

    private static boolean check_ANDROID_composition_layer_passthrough_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_composition_layer_passthrough_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            55, 56, 57
        },
            "xrCreatePassthroughLayerANDROID", "xrDestroyPassthroughLayerANDROID", "xrSetPassthroughLayerMeshANDROID"
        ) || reportMissing("XR", "XR_ANDROID_composition_layer_passthrough_mesh");
    }

    private static boolean check_ANDROID_device_anchor_persistence(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_device_anchor_persistence")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            58, 59, 60, 61, 62, 63, 64, 65
        },
            "xrEnumerateSupportedPersistenceAnchorTypesANDROID", "xrCreateDeviceAnchorPersistenceANDROID", "xrDestroyDeviceAnchorPersistenceANDROID",
            "xrPersistAnchorANDROID", "xrGetAnchorPersistStateANDROID", "xrCreatePersistedAnchorSpaceANDROID", "xrEnumeratePersistedAnchorsANDROID",
            "xrUnpersistAnchorANDROID"
        ) || reportMissing("XR", "XR_ANDROID_device_anchor_persistence");
    }

    private static boolean check_ANDROID_eye_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_eye_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            66, 67, 68, 69
        },
            "xrCreateEyeTrackerANDROID", "xrDestroyEyeTrackerANDROID", "xrGetFineTrackingEyesInfoANDROID", "xrGetCoarseTrackingEyesInfoANDROID"
        ) || reportMissing("XR", "XR_ANDROID_eye_tracking");
    }

    private static boolean check_ANDROID_face_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_face_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            70, 71, 72, 73
        },
            "xrCreateFaceTrackerANDROID", "xrDestroyFaceTrackerANDROID", "xrGetFaceStateANDROID", "xrGetFaceCalibrationStateANDROID"
        ) || reportMissing("XR", "XR_ANDROID_face_tracking");
    }

    private static boolean check_ANDROID_geospatial(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_geospatial")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            74, 75, 76, 77, 78, 79
        },
            "xrCreateGeospatialTrackerANDROID", "xrDestroyGeospatialTrackerANDROID", "xrLocateGeospatialPoseFromPoseANDROID", "xrLocateGeospatialPoseANDROID",
            "xrCheckVpsAvailabilityAsyncANDROID", "xrCheckVpsAvailabilityCompleteANDROID"
        ) || reportMissing("XR", "XR_ANDROID_geospatial");
    }

    private static boolean check_ANDROID_geospatial_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_geospatial_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            80, 81, 82
        },
            "xrCreateGeospatialAnchorANDROID", "xrCreateSurfaceAnchorAsyncANDROID", "xrCreateSurfaceAnchorCompleteANDROID"
        ) || reportMissing("XR", "XR_ANDROID_geospatial_anchor");
    }

    private static boolean check_ANDROID_google_cloud_auth(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_google_cloud_auth")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            83, 84
        },
            "xrSetGoogleCloudAuthAsyncANDROID", "xrSetGoogleCloudAuthCompleteANDROID"
        ) || reportMissing("XR", "XR_ANDROID_google_cloud_auth");
    }

    private static boolean check_ANDROID_light_estimation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_light_estimation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            85, 86, 87
        },
            "xrCreateLightEstimatorANDROID", "xrDestroyLightEstimatorANDROID", "xrGetLightEstimateANDROID"
        ) || reportMissing("XR", "XR_ANDROID_light_estimation");
    }

    private static boolean check_ANDROID_passthrough_camera_state(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_passthrough_camera_state")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            88
        },
            "xrGetPassthroughCameraStateANDROID"
        ) || reportMissing("XR", "XR_ANDROID_passthrough_camera_state");
    }

    private static boolean check_ANDROID_performance_metrics(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_performance_metrics")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            89, 90, 91, 92
        },
            "xrEnumeratePerformanceMetricsCounterPathsANDROID", "xrSetPerformanceMetricsStateANDROID", "xrGetPerformanceMetricsStateANDROID",
            "xrQueryPerformanceMetricsCounterANDROID"
        ) || reportMissing("XR", "XR_ANDROID_performance_metrics");
    }

    private static boolean check_ANDROID_raycast(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_raycast")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            93, 94
        },
            "xrEnumerateRaycastSupportedTrackableTypesANDROID", "xrRaycastANDROID"
        ) || reportMissing("XR", "XR_ANDROID_raycast");
    }

    private static boolean check_ANDROID_scene_meshing(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_scene_meshing")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            95, 96, 97, 98, 99, 100, 101
        },
            "xrEnumerateSupportedSemanticLabelSetsANDROID", "xrCreateSceneMeshingTrackerANDROID", "xrDestroySceneMeshingTrackerANDROID",
            "xrCreateSceneMeshSnapshotANDROID", "xrDestroySceneMeshSnapshotANDROID", "xrGetAllSubmeshStatesANDROID", "xrGetSubmeshDataANDROID"
        ) || reportMissing("XR", "XR_ANDROID_scene_meshing");
    }

    private static boolean check_ANDROID_spatial_anchor_space(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_spatial_anchor_space")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            102, 103
        },
            "xrCreateSpatialAnchorSpaceANDROID", "xrCreateSpatialAnchorSpaceFromIdANDROID"
        ) || reportMissing("XR", "XR_ANDROID_spatial_anchor_space");
    }

    private static boolean check_ANDROID_spatial_discovery_raycast(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_spatial_discovery_raycast")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            104
        },
            "xrCreateSpatialRaycastSnapshotANDROID"
        ) || reportMissing("XR", "XR_ANDROID_spatial_discovery_raycast");
    }

    private static boolean check_ANDROID_spatial_entity_bound_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_spatial_entity_bound_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            105
        },
            "xrEnumerateSpatialAnchorAttachableComponentsANDROID"
        ) || reportMissing("XR", "XR_ANDROID_spatial_entity_bound_anchor");
    }

    private static boolean check_ANDROID_trackables(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_trackables")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            106, 107, 108, 109, 110, 111, 112
        },
            "xrEnumerateSupportedTrackableTypesANDROID", "xrEnumerateSupportedAnchorTrackableTypesANDROID", "xrCreateTrackableTrackerANDROID",
            "xrDestroyTrackableTrackerANDROID", "xrGetAllTrackablesANDROID", "xrGetTrackablePlaneANDROID", "xrCreateAnchorSpaceANDROID"
        ) || reportMissing("XR", "XR_ANDROID_trackables");
    }

    private static boolean check_ANDROID_trackables_image(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_trackables_image")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            113, 114, 115, 116, 117, 118
        },
            "xrCreateTrackableImageDatabaseAsyncANDROID", "xrCreateTrackableImageDatabaseCompleteANDROID", "xrDestroyTrackableImageDatabaseANDROID",
            "xrAddTrackableImageDatabaseANDROID", "xrRemoveTrackableImageDatabaseANDROID", "xrGetTrackableImageANDROID"
        ) || reportMissing("XR", "XR_ANDROID_trackables_image");
    }

    private static boolean check_ANDROID_trackables_marker(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_trackables_marker")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            119
        },
            "xrGetTrackableMarkerANDROID"
        ) || reportMissing("XR", "XR_ANDROID_trackables_marker");
    }

    private static boolean check_ANDROID_trackables_object(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_trackables_object")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            120
        },
            "xrGetTrackableObjectANDROID"
        ) || reportMissing("XR", "XR_ANDROID_trackables_object");
    }

    private static boolean check_ANDROID_trackables_qr_code(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ANDROID_trackables_qr_code")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            121
        },
            "xrGetTrackableQrCodeANDROID"
        ) || reportMissing("XR", "XR_ANDROID_trackables_qr_code");
    }

    private static boolean check_BD_body_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_body_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            122, 123, 124
        },
            "xrCreateBodyTrackerBD", "xrDestroyBodyTrackerBD", "xrLocateBodyJointsBD"
        ) || reportMissing("XR", "XR_BD_body_tracking");
    }

    private static boolean check_BD_body_tracking_auxiliary_metrics(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_body_tracking_auxiliary_metrics")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            125, 126
        },
            "xrStartBodyTrackingCalibrationAppBD", "xrGetBodyTrackingStateBD"
        ) || reportMissing("XR", "XR_BD_body_tracking_auxiliary_metrics");
    }

    private static boolean check_BD_camera_image(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_camera_image")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138, 139, 140, 141, 142
        },
            "xrEnumerateAvailableCamerasBD", "xrEnumerateCameraPropertyTypesBD", "xrGetCameraPropertiesBD", "xrEnumerateCameraCapabilityTypesBD",
            "xrGetCameraSupportedCapabilitiesBD", "xrCreateCameraDeviceAsyncBD", "xrCreateCameraDeviceCompleteBD", "xrDestroyCameraDeviceBD",
            "xrCreateCameraCaptureSessionAsyncBD", "xrCreateCameraCaptureSessionCompleteBD", "xrDestroyCameraCaptureSessionBD", "xrBeginCameraCaptureBD",
            "xrEndCameraCaptureBD", "xrAcquireCameraImageBD", "xrGetCameraImageDataBD", "xrReleaseCameraImageBD"
        ) || reportMissing("XR", "XR_BD_camera_image");
    }

    private static boolean check_BD_facial_simulation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_facial_simulation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            143, 144, 145, 146, 147, 148
        },
            "xrEnumerateFacialSimulationModesBD", "xrCreateFaceTrackerBD", "xrDestroyFaceTrackerBD", "xrGetFacialSimulationDataBD",
            "xrSetFacialSimulationModeBD", "xrGetFacialSimulationModeBD"
        ) || reportMissing("XR", "XR_BD_facial_simulation");
    }

    private static boolean check_BD_spatial_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            149, 150, 151, 152, 153, 154
        },
            "xrCreateSpatialAnchorAsyncBD", "xrCreateSpatialAnchorCompleteBD", "xrPersistSpatialAnchorAsyncBD", "xrPersistSpatialAnchorCompleteBD",
            "xrUnpersistSpatialAnchorAsyncBD", "xrUnpersistSpatialAnchorCompleteBD"
        ) || reportMissing("XR", "XR_BD_spatial_anchor");
    }

    private static boolean check_BD_spatial_anchor_sharing(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_anchor_sharing")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            155, 156, 157, 158
        },
            "xrShareSpatialAnchorAsyncBD", "xrShareSpatialAnchorCompleteBD", "xrDownloadSharedSpatialAnchorAsyncBD", "xrDownloadSharedSpatialAnchorCompleteBD"
        ) || reportMissing("XR", "XR_BD_spatial_anchor_sharing");
    }

    private static boolean check_BD_spatial_audio_rendering(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_audio_rendering")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178
        },
            "xrEnumerateSupportedAudioSampleRateBD", "xrQueryFramesPerBufferRangeBD", "xrCreateSpatialAudioRendererBD", "xrDestroySpatialAudioRendererBD",
            "xrCreateSoundObstacleMaterialBD", "xrUpdateSoundObstacleMaterialConfigBD", "xrDestroySoundObstacleMaterialBD", "xrCreateSoundObstacleBD",
            "xrUpdateSoundObstacleConfigBD", "xrDestroySoundObstacleBD", "xrCreateSoundObjectBD", "xrUpdateSoundObjectConfigBD", "xrSubmitSoundObjectBufferBD",
            "xrDestroySoundObjectBD", "xrCreateSoundFieldBD", "xrUpdateSoundFieldConfigBD", "xrSubmitSoundFieldBufferBD", "xrDestroySoundFieldBD",
            "xrWaitAudioPeriodBD", "xrEndAudioPeriodBD"
        ) || reportMissing("XR", "XR_BD_spatial_audio_rendering");
    }

    private static boolean check_BD_spatial_light_estimation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_light_estimation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            179, 180, 181
        },
            "xrEnumerateEnvironmentTextureResolutionsBD", "xrEnumerateEnvironmentTexturePixelFormatsBD", "xrEnumerateEnvironmentTextureTransferTypesBD"
        ) || reportMissing("XR", "XR_BD_spatial_light_estimation");
    }

    private static boolean check_BD_spatial_scene(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_scene")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            182, 183
        },
            "xrCaptureSceneAsyncBD", "xrCaptureSceneCompleteBD"
        ) || reportMissing("XR", "XR_BD_spatial_scene");
    }

    private static boolean check_BD_spatial_sensing(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_BD_spatial_sensing")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            184, 185, 186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200
        },
            "xrEnumerateSpatialEntityComponentTypesBD", "xrGetSpatialEntityUuidBD", "xrGetSpatialEntityComponentDataBD", "xrCreateSenseDataProviderBD",
            "xrStartSenseDataProviderAsyncBD", "xrStartSenseDataProviderCompleteBD", "xrGetSenseDataProviderStateBD", "xrQuerySenseDataAsyncBD",
            "xrQuerySenseDataCompleteBD", "xrDestroySenseDataSnapshotBD", "xrGetQueriedSenseDataBD", "xrStopSenseDataProviderBD",
            "xrDestroySenseDataProviderBD", "xrCreateSpatialEntityAnchorBD", "xrDestroyAnchorBD", "xrGetAnchorUuidBD", "xrCreateAnchorSpaceBD"
        ) || reportMissing("XR", "XR_BD_spatial_sensing");
    }

    private static boolean check_EXT_app_consumed_swapchain(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_app_consumed_swapchain")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            201, 202, 203, 204, 205, 206
        },
            "xrCreateAppConsumedSwapchainEXT", "xrDestroyAppConsumedSwapchainEXT", "xrGetAppConsumedSwapchainPropertiesEXT",
            "xrEnumerateAppConsumedSwapchainImagesEXT", "xrAcquireAppConsumedSwapchainImageEXT", "xrReleaseAppConsumedSwapchainImageEXT"
        ) || reportMissing("XR", "XR_EXT_app_consumed_swapchain");
    }

    private static boolean check_EXT_conformance_automation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_conformance_automation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            207, 208, 209, 210, 211
        },
            "xrSetInputDeviceActiveEXT", "xrSetInputDeviceStateBoolEXT", "xrSetInputDeviceStateFloatEXT", "xrSetInputDeviceStateVector2fEXT",
            "xrSetInputDeviceLocationEXT"
        ) || reportMissing("XR", "XR_EXT_conformance_automation");
    }

    private static boolean check_EXT_debug_utils(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_debug_utils")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            212, 213, 214, 215, 216, 217, 218
        },
            "xrSetDebugUtilsObjectNameEXT", "xrCreateDebugUtilsMessengerEXT", "xrDestroyDebugUtilsMessengerEXT", "xrSubmitDebugUtilsMessageEXT",
            "xrSessionBeginDebugUtilsLabelRegionEXT", "xrSessionEndDebugUtilsLabelRegionEXT", "xrSessionInsertDebugUtilsLabelEXT"
        ) || reportMissing("XR", "XR_EXT_debug_utils");
    }

    private static boolean check_EXT_enumerate_swapchain_formats2(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_enumerate_swapchain_formats2")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            219
        },
            "xrEnumerateSwapchainFormats2EXT"
        ) || reportMissing("XR", "XR_EXT_enumerate_swapchain_formats2");
    }

    private static boolean check_EXT_future(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_future")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            220, 221
        },
            "xrPollFutureEXT", "xrCancelFutureEXT"
        ) || reportMissing("XR", "XR_EXT_future");
    }

    private static boolean check_EXT_hand_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_hand_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            222, 223, 224
        },
            "xrCreateHandTrackerEXT", "xrDestroyHandTrackerEXT", "xrLocateHandJointsEXT"
        ) || reportMissing("XR", "XR_EXT_hand_tracking");
    }

    private static boolean check_EXT_haptic_parametric(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_haptic_parametric")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            225
        },
            "xrHapticParametricGetPropertiesEXT"
        ) || reportMissing("XR", "XR_EXT_haptic_parametric");
    }

    private static boolean check_EXT_interaction_render_model(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_interaction_render_model")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            226, 227, 228
        },
            "xrEnumerateInteractionRenderModelIdsEXT", "xrEnumerateRenderModelSubactionPathsEXT", "xrGetRenderModelPoseTopLevelUserPathEXT"
        ) || reportMissing("XR", "XR_EXT_interaction_render_model");
    }

    private static boolean check_EXT_performance_settings(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_performance_settings")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            229
        },
            "xrPerfSettingsSetPerformanceLevelEXT"
        ) || reportMissing("XR", "XR_EXT_performance_settings");
    }

    private static boolean check_EXT_plane_detection(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_plane_detection")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            230, 231, 232, 233, 234, 235
        },
            "xrCreatePlaneDetectorEXT", "xrDestroyPlaneDetectorEXT", "xrBeginPlaneDetectionEXT", "xrGetPlaneDetectionStateEXT", "xrGetPlaneDetectionsEXT",
            "xrGetPlanePolygonBufferEXT"
        ) || reportMissing("XR", "XR_EXT_plane_detection");
    }

    private static boolean check_EXT_render_model(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_render_model")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            236, 237, 238, 239, 240, 241, 242, 243, 244
        },
            "xrCreateRenderModelEXT", "xrDestroyRenderModelEXT", "xrGetRenderModelPropertiesEXT", "xrCreateRenderModelSpaceEXT", "xrCreateRenderModelAssetEXT",
            "xrDestroyRenderModelAssetEXT", "xrGetRenderModelAssetDataEXT", "xrGetRenderModelAssetPropertiesEXT", "xrGetRenderModelStateEXT"
        ) || reportMissing("XR", "XR_EXT_render_model");
    }

    private static boolean check_EXT_spatial_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            245
        },
            "xrCreateSpatialAnchorEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_anchor");
    }

    private static boolean check_EXT_spatial_container(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_container")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            246, 247, 248, 249, 250, 251, 252, 253
        },
            "xrCreateSpatialContainerEXT", "xrDestroySpatialContainerEXT", "xrCreateSpatialContainerSpaceEXT", "xrRequestSpatialContainerVisibleEXT",
            "xrRequestSpatialContainerBoundsModeEXT", "xrGetSpatialContainerBoundsEXT", "xrGetSpatialContainerStateEXT",
            "xrEnumerateSupportedSpatialContainerGraphicsPresentationsEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_container");
    }

    private static boolean check_EXT_spatial_container_self_rendering(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_container_self_rendering")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            254, 255, 256
        },
            "xrBeginSpatialContainerRenderingEXT", "xrEndSpatialContainerRenderingEXT", "xrLocateSpatialContainerViewsEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_container_self_rendering");
    }

    private static boolean check_EXT_spatial_entity(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_entity")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            257, 258, 259, 260, 261, 262, 263, 264, 265, 266, 267, 268, 269, 270, 271, 272, 273, 274, 275, 276
        },
            "xrEnumerateSpatialCapabilitiesEXT", "xrEnumerateSpatialCapabilityComponentTypesEXT", "xrEnumerateSpatialCapabilityFeaturesEXT",
            "xrCreateSpatialContextAsyncEXT", "xrCreateSpatialContextCompleteEXT", "xrDestroySpatialContextEXT", "xrCreateSpatialDiscoverySnapshotAsyncEXT",
            "xrCreateSpatialDiscoverySnapshotCompleteEXT", "xrQuerySpatialComponentDataEXT", "xrDestroySpatialSnapshotEXT", "xrCreateSpatialEntityFromIdEXT",
            "xrDestroySpatialEntityEXT", "xrCreateSpatialUpdateSnapshotEXT", "xrGetSpatialBufferStringEXT", "xrGetSpatialBufferUint8EXT",
            "xrGetSpatialBufferUint16EXT", "xrGetSpatialBufferUint32EXT", "xrGetSpatialBufferFloatEXT", "xrGetSpatialBufferVector2fEXT",
            "xrGetSpatialBufferVector3fEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_entity");
    }

    private static boolean check_EXT_spatial_entity_archetypes(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_entity_archetypes")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            277, 278
        },
            "xrEnumerateSpatialArchetypesEXT", "xrEnumerateSpatialArchetypeComponentTypesEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_entity_archetypes");
    }

    private static boolean check_EXT_spatial_image_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_image_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            279, 280, 281, 282
        },
            "xrEnumerateSpatialReferenceImageFormatsEXT", "xrCreateSpatialImageTrackingDatabaseAsyncEXT", "xrCreateSpatialImageTrackingDatabaseCompleteEXT",
            "xrDestroySpatialImageTrackingDatabaseEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_image_tracking");
    }

    private static boolean check_EXT_spatial_persistence(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_persistence")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            283, 284, 285, 286
        },
            "xrEnumerateSpatialPersistenceScopesEXT", "xrCreateSpatialPersistenceContextAsyncEXT", "xrCreateSpatialPersistenceContextCompleteEXT",
            "xrDestroySpatialPersistenceContextEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_persistence");
    }

    private static boolean check_EXT_spatial_persistence_operations(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_spatial_persistence_operations")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            287, 288, 289, 290
        },
            "xrPersistSpatialEntityAsyncEXT", "xrPersistSpatialEntityCompleteEXT", "xrUnpersistSpatialEntityAsyncEXT", "xrUnpersistSpatialEntityCompleteEXT"
        ) || reportMissing("XR", "XR_EXT_spatial_persistence_operations");
    }

    private static boolean check_EXT_stationary_reference_space(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_stationary_reference_space")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            291
        },
            "xrGetStationaryReferenceSpaceGenerationIdEXT"
        ) || reportMissing("XR", "XR_EXT_stationary_reference_space");
    }

    private static boolean check_EXT_thermal_query(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_EXT_thermal_query")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            292
        },
            "xrThermalGetTemperatureTrendEXT"
        ) || reportMissing("XR", "XR_EXT_thermal_query");
    }

    private static boolean check_FB_body_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_body_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            293, 294, 295, 296
        },
            "xrCreateBodyTrackerFB", "xrDestroyBodyTrackerFB", "xrLocateBodyJointsFB", "xrGetBodySkeletonFB"
        ) || reportMissing("XR", "XR_FB_body_tracking");
    }

    private static boolean check_FB_color_space(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_color_space")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            297, 298
        },
            "xrEnumerateColorSpacesFB", "xrSetColorSpaceFB"
        ) || reportMissing("XR", "XR_FB_color_space");
    }

    private static boolean check_FB_display_refresh_rate(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_display_refresh_rate")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            299, 300, 301
        },
            "xrEnumerateDisplayRefreshRatesFB", "xrGetDisplayRefreshRateFB", "xrRequestDisplayRefreshRateFB"
        ) || reportMissing("XR", "XR_FB_display_refresh_rate");
    }

    private static boolean check_FB_eye_tracking_social(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_eye_tracking_social")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            302, 303, 304
        },
            "xrCreateEyeTrackerFB", "xrDestroyEyeTrackerFB", "xrGetEyeGazesFB"
        ) || reportMissing("XR", "XR_FB_eye_tracking_social");
    }

    private static boolean check_FB_face_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_face_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            305, 306, 307
        },
            "xrCreateFaceTrackerFB", "xrDestroyFaceTrackerFB", "xrGetFaceExpressionWeightsFB"
        ) || reportMissing("XR", "XR_FB_face_tracking");
    }

    private static boolean check_FB_face_tracking2(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_face_tracking2")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            308, 309, 310
        },
            "xrCreateFaceTracker2FB", "xrDestroyFaceTracker2FB", "xrGetFaceExpressionWeights2FB"
        ) || reportMissing("XR", "XR_FB_face_tracking2");
    }

    private static boolean check_FB_foveation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_foveation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            311, 312
        },
            "xrCreateFoveationProfileFB", "xrDestroyFoveationProfileFB"
        ) || reportMissing("XR", "XR_FB_foveation");
    }

    private static boolean check_FB_hand_tracking_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_hand_tracking_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            313
        },
            "xrGetHandMeshFB"
        ) || reportMissing("XR", "XR_FB_hand_tracking_mesh");
    }

    private static boolean check_FB_haptic_pcm(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_haptic_pcm")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            314
        },
            "xrGetDeviceSampleRateFB"
        ) || reportMissing("XR", "XR_FB_haptic_pcm");
    }

    private static boolean check_FB_keyboard_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_keyboard_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            315, 316
        },
            "xrQuerySystemTrackedKeyboardFB", "xrCreateKeyboardSpaceFB"
        ) || reportMissing("XR", "XR_FB_keyboard_tracking");
    }

    private static boolean check_FB_passthrough(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_passthrough")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            317, 318, 319, 320, 321, 322, 323, 324, 325, 326, 327, 328
        },
            "xrCreatePassthroughFB", "xrDestroyPassthroughFB", "xrPassthroughStartFB", "xrPassthroughPauseFB", "xrCreatePassthroughLayerFB",
            "xrDestroyPassthroughLayerFB", "xrPassthroughLayerPauseFB", "xrPassthroughLayerResumeFB", "xrPassthroughLayerSetStyleFB",
            "xrCreateGeometryInstanceFB", "xrDestroyGeometryInstanceFB", "xrGeometryInstanceSetTransformFB"
        ) || reportMissing("XR", "XR_FB_passthrough");
    }

    private static boolean check_FB_passthrough_keyboard_hands(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_passthrough_keyboard_hands")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            329
        },
            "xrPassthroughLayerSetKeyboardHandsIntensityFB"
        ) || reportMissing("XR", "XR_FB_passthrough_keyboard_hands");
    }

    private static boolean check_FB_render_model(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_render_model")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            330, 331, 332
        },
            "xrEnumerateRenderModelPathsFB", "xrGetRenderModelPropertiesFB", "xrLoadRenderModelFB"
        ) || reportMissing("XR", "XR_FB_render_model");
    }

    private static boolean check_FB_scene(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_scene")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            333, 334, 335, 336, 337
        },
            "xrGetSpaceBoundingBox2DFB", "xrGetSpaceBoundingBox3DFB", "xrGetSpaceSemanticLabelsFB", "xrGetSpaceBoundary2DFB", "xrGetSpaceRoomLayoutFB"
        ) || reportMissing("XR", "XR_FB_scene");
    }

    private static boolean check_FB_scene_capture(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_scene_capture")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            338
        },
            "xrRequestSceneCaptureFB"
        ) || reportMissing("XR", "XR_FB_scene_capture");
    }

    private static boolean check_FB_spatial_entity(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            339, 340, 341, 342, 343
        },
            "xrCreateSpatialAnchorFB", "xrGetSpaceUuidFB", "xrEnumerateSpaceSupportedComponentsFB", "xrSetSpaceComponentStatusFB",
            "xrGetSpaceComponentStatusFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity");
    }

    private static boolean check_FB_spatial_entity_container(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_container")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            344
        },
            "xrGetSpaceContainerFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_container");
    }

    private static boolean check_FB_spatial_entity_query(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_query")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            345, 346
        },
            "xrQuerySpacesFB", "xrRetrieveSpaceQueryResultsFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_query");
    }

    private static boolean check_FB_spatial_entity_sharing(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_sharing")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            347
        },
            "xrShareSpacesFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_sharing");
    }

    private static boolean check_FB_spatial_entity_storage(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_storage")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            348, 349
        },
            "xrSaveSpaceFB", "xrEraseSpaceFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_storage");
    }

    private static boolean check_FB_spatial_entity_storage_batch(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_storage_batch")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            350
        },
            "xrSaveSpaceListFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_storage_batch");
    }

    private static boolean check_FB_spatial_entity_user(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_spatial_entity_user")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            351, 352, 353
        },
            "xrCreateSpaceUserFB", "xrGetSpaceUserIdFB", "xrDestroySpaceUserFB"
        ) || reportMissing("XR", "XR_FB_spatial_entity_user");
    }

    private static boolean check_FB_swapchain_update_state(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_swapchain_update_state")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            354, 355
        },
            "xrUpdateSwapchainFB", "xrGetSwapchainStateFB"
        ) || reportMissing("XR", "XR_FB_swapchain_update_state");
    }

    private static boolean check_FB_triangle_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_FB_triangle_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            356, 357, 358, 359, 360, 361, 362, 363
        },
            "xrCreateTriangleMeshFB", "xrDestroyTriangleMeshFB", "xrTriangleMeshGetVertexBufferFB", "xrTriangleMeshGetIndexBufferFB",
            "xrTriangleMeshBeginUpdateFB", "xrTriangleMeshEndUpdateFB", "xrTriangleMeshBeginVertexBufferUpdateFB", "xrTriangleMeshEndVertexBufferUpdateFB"
        ) || reportMissing("XR", "XR_FB_triangle_mesh");
    }

    private static boolean check_HTC_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTC_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            364, 365
        },
            "xrCreateSpatialAnchorHTC", "xrGetSpatialAnchorNameHTC"
        ) || reportMissing("XR", "XR_HTC_anchor");
    }

    private static boolean check_HTC_body_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTC_body_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            366, 367, 368, 369
        },
            "xrCreateBodyTrackerHTC", "xrDestroyBodyTrackerHTC", "xrLocateBodyJointsHTC", "xrGetBodySkeletonHTC"
        ) || reportMissing("XR", "XR_HTC_body_tracking");
    }

    private static boolean check_HTC_facial_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTC_facial_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            370, 371, 372
        },
            "xrCreateFacialTrackerHTC", "xrDestroyFacialTrackerHTC", "xrGetFacialExpressionsHTC"
        ) || reportMissing("XR", "XR_HTC_facial_tracking");
    }

    private static boolean check_HTC_foveation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTC_foveation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            373
        },
            "xrApplyFoveationHTC"
        ) || reportMissing("XR", "XR_HTC_foveation");
    }

    private static boolean check_HTC_passthrough(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTC_passthrough")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            374, 375
        },
            "xrCreatePassthroughHTC", "xrDestroyPassthroughHTC"
        ) || reportMissing("XR", "XR_HTC_passthrough");
    }

    private static boolean check_HTCX_vive_tracker_interaction(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_HTCX_vive_tracker_interaction")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            376
        },
            "xrEnumerateViveTrackerPathsHTCX"
        ) || reportMissing("XR", "XR_HTCX_vive_tracker_interaction");
    }

    private static boolean check_KHR_convert_timespec_time(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_convert_timespec_time")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            377, 378
        },
            "xrConvertTimespecTimeToTimeKHR", "xrConvertTimeToTimespecTimeKHR"
        ) || reportMissing("XR", "XR_KHR_convert_timespec_time");
    }

    private static boolean check_KHR_extended_result_name_lengths(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_extended_result_name_lengths")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            379
        },
            "xrResultToString2KHR"
        ) || reportMissing("XR", "XR_KHR_extended_result_name_lengths");
    }

    private static boolean check_KHR_extended_struct_name_lengths(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_extended_struct_name_lengths")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            380
        },
            "xrStructureTypeToString2KHR"
        ) || reportMissing("XR", "XR_KHR_extended_struct_name_lengths");
    }

    private static boolean check_KHR_locate_spaces(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_locate_spaces")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            381
        },
            "xrLocateSpacesKHR"
        ) || reportMissing("XR", "XR_KHR_locate_spaces");
    }

    private static boolean check_KHR_opengl_enable(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_opengl_enable")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            382
        },
            "xrGetOpenGLGraphicsRequirementsKHR"
        ) || reportMissing("XR", "XR_KHR_opengl_enable");
    }

    private static boolean check_KHR_visibility_mask(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_visibility_mask")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            383
        },
            "xrGetVisibilityMaskKHR"
        ) || reportMissing("XR", "XR_KHR_visibility_mask");
    }

    private static boolean check_KHR_vulkan_enable(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_vulkan_enable")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            384, 385, 386, 387
        },
            "xrGetVulkanInstanceExtensionsKHR", "xrGetVulkanDeviceExtensionsKHR", "xrGetVulkanGraphicsDeviceKHR", "xrGetVulkanGraphicsRequirementsKHR"
        ) || reportMissing("XR", "XR_KHR_vulkan_enable");
    }

    private static boolean check_KHR_vulkan_enable2(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_vulkan_enable2")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            388, 389, 390, 391
        },
            "xrCreateVulkanInstanceKHR", "xrCreateVulkanDeviceKHR", "xrGetVulkanGraphicsDevice2KHR", "xrGetVulkanGraphicsRequirements2KHR"
        ) || reportMissing("XR", "XR_KHR_vulkan_enable2");
    }

    private static boolean check_KHR_win32_convert_performance_counter_time(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_KHR_win32_convert_performance_counter_time")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            392, 393
        },
            "xrConvertWin32PerformanceCounterToTimeKHR", "xrConvertTimeToWin32PerformanceCounterKHR"
        ) || reportMissing("XR", "XR_KHR_win32_convert_performance_counter_time");
    }

    private static boolean check_META_body_tracking_calibration(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_body_tracking_calibration")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            394, 395
        },
            "xrSuggestBodyTrackingCalibrationOverrideMETA", "xrResetBodyTrackingCalibrationMETA"
        ) || reportMissing("XR", "XR_META_body_tracking_calibration");
    }

    private static boolean check_META_body_tracking_fidelity(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_body_tracking_fidelity")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            396
        },
            "xrRequestBodyTrackingFidelityMETA"
        ) || reportMissing("XR", "XR_META_body_tracking_fidelity");
    }

    private static boolean check_META_boundary_visibility(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_boundary_visibility")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            397
        },
            "xrRequestBoundaryVisibilityMETA"
        ) || reportMissing("XR", "XR_META_boundary_visibility");
    }

    private static boolean check_META_colocation_discovery(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_colocation_discovery")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            398, 399, 400, 401
        },
            "xrStartColocationDiscoveryMETA", "xrStopColocationDiscoveryMETA", "xrStartColocationAdvertisementMETA", "xrStopColocationAdvertisementMETA"
        ) || reportMissing("XR", "XR_META_colocation_discovery");
    }

    private static boolean check_META_environment_depth(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_environment_depth")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            402, 403, 404, 405, 406, 407, 408, 409, 410, 411
        },
            "xrCreateEnvironmentDepthProviderMETA", "xrDestroyEnvironmentDepthProviderMETA", "xrStartEnvironmentDepthProviderMETA",
            "xrStopEnvironmentDepthProviderMETA", "xrCreateEnvironmentDepthSwapchainMETA", "xrDestroyEnvironmentDepthSwapchainMETA",
            "xrEnumerateEnvironmentDepthSwapchainImagesMETA", "xrGetEnvironmentDepthSwapchainStateMETA", "xrAcquireEnvironmentDepthImageMETA",
            "xrSetEnvironmentDepthHandRemovalMETA"
        ) || reportMissing("XR", "XR_META_environment_depth");
    }

    private static boolean check_META_environment_raycast(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_environment_raycast")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            412, 413, 414, 415
        },
            "xrCreateEnvironmentRaycasterAsyncMETA", "xrCreateEnvironmentRaycasterCompleteMETA", "xrDestroyEnvironmentRaycasterMETA",
            "xrPerformEnvironmentRaycastMETA"
        ) || reportMissing("XR", "XR_META_environment_raycast");
    }

    private static boolean check_META_foveation_eye_tracked(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_foveation_eye_tracked")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            416
        },
            "xrGetFoveationEyeTrackedStateMETA"
        ) || reportMissing("XR", "XR_META_foveation_eye_tracked");
    }

    private static boolean check_META_hand_tracking_frequency_hint(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_hand_tracking_frequency_hint")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            417
        },
            "xrSetHandTrackingFrequencyHintMETA"
        ) || reportMissing("XR", "XR_META_hand_tracking_frequency_hint");
    }

    private static boolean check_META_passthrough_color_lut(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_passthrough_color_lut")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            418, 419, 420
        },
            "xrCreatePassthroughColorLutMETA", "xrDestroyPassthroughColorLutMETA", "xrUpdatePassthroughColorLutMETA"
        ) || reportMissing("XR", "XR_META_passthrough_color_lut");
    }

    private static boolean check_META_passthrough_preferences(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_passthrough_preferences")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            421
        },
            "xrGetPassthroughPreferencesMETA"
        ) || reportMissing("XR", "XR_META_passthrough_preferences");
    }

    private static boolean check_META_performance_metrics(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_performance_metrics")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            422, 423, 424, 425
        },
            "xrEnumeratePerformanceMetricsCounterPathsMETA", "xrSetPerformanceMetricsStateMETA", "xrGetPerformanceMetricsStateMETA",
            "xrQueryPerformanceMetricsCounterMETA"
        ) || reportMissing("XR", "XR_META_performance_metrics");
    }

    private static boolean check_META_recommended_layer_resolution(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_recommended_layer_resolution")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            426
        },
            "xrGetRecommendedLayerResolutionMETA"
        ) || reportMissing("XR", "XR_META_recommended_layer_resolution");
    }

    private static boolean check_META_simultaneous_hands_and_controllers(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_simultaneous_hands_and_controllers")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            427, 428
        },
            "xrResumeSimultaneousHandsAndControllersTrackingMETA", "xrPauseSimultaneousHandsAndControllersTrackingMETA"
        ) || reportMissing("XR", "XR_META_simultaneous_hands_and_controllers");
    }

    private static boolean check_META_spatial_entity_discovery(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_spatial_entity_discovery")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            429, 430
        },
            "xrDiscoverSpacesMETA", "xrRetrieveSpaceDiscoveryResultsMETA"
        ) || reportMissing("XR", "XR_META_spatial_entity_discovery");
    }

    private static boolean check_META_spatial_entity_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_spatial_entity_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            431
        },
            "xrGetSpaceTriangleMeshMETA"
        ) || reportMissing("XR", "XR_META_spatial_entity_mesh");
    }

    private static boolean check_META_spatial_entity_persistence(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_spatial_entity_persistence")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            432, 433
        },
            "xrSaveSpacesMETA", "xrEraseSpacesMETA"
        ) || reportMissing("XR", "XR_META_spatial_entity_persistence");
    }

    private static boolean check_META_spatial_entity_room_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_spatial_entity_room_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            434, 435
        },
            "xrGetSpaceRoomMeshMETA", "xrGetSpaceRoomMeshFaceIndicesMETA"
        ) || reportMissing("XR", "XR_META_spatial_entity_room_mesh");
    }

    private static boolean check_META_spatial_entity_sharing(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_spatial_entity_sharing")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            436
        },
            "xrShareSpacesMETA"
        ) || reportMissing("XR", "XR_META_spatial_entity_sharing");
    }

    private static boolean check_META_tile_properties_hint(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_tile_properties_hint")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            437
        },
            "xrSetTilePropertiesHintMETA"
        ) || reportMissing("XR", "XR_META_tile_properties_hint");
    }

    private static boolean check_META_virtual_keyboard(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_META_virtual_keyboard")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            438, 439, 440, 441, 442, 443, 444, 445, 446, 447, 448
        },
            "xrCreateVirtualKeyboardMETA", "xrDestroyVirtualKeyboardMETA", "xrCreateVirtualKeyboardSpaceMETA", "xrSuggestVirtualKeyboardLocationMETA",
            "xrGetVirtualKeyboardScaleMETA", "xrSetVirtualKeyboardModelVisibilityMETA", "xrGetVirtualKeyboardModelAnimationStatesMETA",
            "xrGetVirtualKeyboardDirtyTexturesMETA", "xrGetVirtualKeyboardTextureDataMETA", "xrSendVirtualKeyboardInputMETA",
            "xrChangeVirtualKeyboardTextContextMETA"
        ) || reportMissing("XR", "XR_META_virtual_keyboard");
    }

    private static boolean check_ML_compat(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_compat")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            449
        },
            "xrCreateSpaceFromCoordinateFrameUIDML"
        ) || reportMissing("XR", "XR_ML_compat");
    }

    private static boolean check_ML_facial_expression(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_facial_expression")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            450, 451, 452
        },
            "xrCreateFacialExpressionClientML", "xrDestroyFacialExpressionClientML", "xrGetFacialExpressionBlendShapePropertiesML"
        ) || reportMissing("XR", "XR_ML_facial_expression");
    }

    private static boolean check_ML_localization_map(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_localization_map")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            453, 454, 455, 456, 457, 458, 459
        },
            "xrEnableLocalizationEventsML", "xrQueryLocalizationMapsML", "xrRequestMapLocalizationML", "xrImportLocalizationMapML",
            "xrCreateExportedLocalizationMapML", "xrDestroyExportedLocalizationMapML", "xrGetExportedLocalizationMapDataML"
        ) || reportMissing("XR", "XR_ML_localization_map");
    }

    private static boolean check_ML_marker_understanding(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_marker_understanding")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            460, 461, 462, 463, 464, 465, 466, 467, 468, 469
        },
            "xrCreateMarkerDetectorML", "xrDestroyMarkerDetectorML", "xrSnapshotMarkerDetectorML", "xrGetMarkerDetectorStateML", "xrGetMarkersML",
            "xrGetMarkerReprojectionErrorML", "xrGetMarkerLengthML", "xrGetMarkerNumberML", "xrGetMarkerStringML", "xrCreateMarkerSpaceML"
        ) || reportMissing("XR", "XR_ML_marker_understanding");
    }

    private static boolean check_ML_spatial_anchors(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_spatial_anchors")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            470, 471, 472
        },
            "xrCreateSpatialAnchorsAsyncML", "xrCreateSpatialAnchorsCompleteML", "xrGetSpatialAnchorStateML"
        ) || reportMissing("XR", "XR_ML_spatial_anchors");
    }

    private static boolean check_ML_spatial_anchors_storage(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_spatial_anchors_storage")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            473, 474, 475, 476, 477, 478, 479, 480, 481, 482
        },
            "xrCreateSpatialAnchorsStorageML", "xrDestroySpatialAnchorsStorageML", "xrQuerySpatialAnchorsAsyncML", "xrQuerySpatialAnchorsCompleteML",
            "xrPublishSpatialAnchorsAsyncML", "xrPublishSpatialAnchorsCompleteML", "xrDeleteSpatialAnchorsAsyncML", "xrDeleteSpatialAnchorsCompleteML",
            "xrUpdateSpatialAnchorsExpirationAsyncML", "xrUpdateSpatialAnchorsExpirationCompleteML"
        ) || reportMissing("XR", "XR_ML_spatial_anchors_storage");
    }

    private static boolean check_ML_system_notifications(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_system_notifications")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            483
        },
            "xrSetSystemNotificationsML"
        ) || reportMissing("XR", "XR_ML_system_notifications");
    }

    private static boolean check_ML_user_calibration(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_user_calibration")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            484
        },
            "xrEnableUserCalibrationEventsML"
        ) || reportMissing("XR", "XR_ML_user_calibration");
    }

    private static boolean check_ML_world_mesh_detection(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_ML_world_mesh_detection")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            485, 486, 487, 488, 489, 490, 491, 492, 493
        },
            "xrCreateWorldMeshDetectorML", "xrDestroyWorldMeshDetectorML", "xrRequestWorldMeshStateAsyncML", "xrRequestWorldMeshStateCompleteML",
            "xrGetWorldMeshBufferRecommendSizeML", "xrAllocateWorldMeshBufferML", "xrFreeWorldMeshBufferML", "xrRequestWorldMeshAsyncML",
            "xrRequestWorldMeshCompleteML"
        ) || reportMissing("XR", "XR_ML_world_mesh_detection");
    }

    private static boolean check_MNDX_force_feedback_curl(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MNDX_force_feedback_curl")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            494
        },
            "xrApplyForceFeedbackCurlMNDX"
        ) || reportMissing("XR", "XR_MNDX_force_feedback_curl");
    }

    private static boolean check_MSFT_composition_layer_reprojection(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_composition_layer_reprojection")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            495
        },
            "xrEnumerateReprojectionModesMSFT"
        ) || reportMissing("XR", "XR_MSFT_composition_layer_reprojection");
    }

    private static boolean check_MSFT_controller_model(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_controller_model")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            496, 497, 498, 499
        },
            "xrGetControllerModelKeyMSFT", "xrLoadControllerModelMSFT", "xrGetControllerModelPropertiesMSFT", "xrGetControllerModelStateMSFT"
        ) || reportMissing("XR", "XR_MSFT_controller_model");
    }

    private static boolean check_MSFT_hand_tracking_mesh(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_hand_tracking_mesh")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            500, 501
        },
            "xrCreateHandMeshSpaceMSFT", "xrUpdateHandMeshMSFT"
        ) || reportMissing("XR", "XR_MSFT_hand_tracking_mesh");
    }

    private static boolean check_MSFT_perception_anchor_interop(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_perception_anchor_interop")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            502, 503
        },
            "xrCreateSpatialAnchorFromPerceptionAnchorMSFT", "xrTryGetPerceptionAnchorFromSpatialAnchorMSFT"
        ) || reportMissing("XR", "XR_MSFT_perception_anchor_interop");
    }

    private static boolean check_MSFT_scene_marker(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_scene_marker")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            504, 505
        },
            "xrGetSceneMarkerRawDataMSFT", "xrGetSceneMarkerDecodedStringMSFT"
        ) || reportMissing("XR", "XR_MSFT_scene_marker");
    }

    private static boolean check_MSFT_scene_understanding(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_scene_understanding")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            506, 507, 508, 509, 510, 511, 512, 513, 514, 515
        },
            "xrEnumerateSceneComputeFeaturesMSFT", "xrCreateSceneObserverMSFT", "xrDestroySceneObserverMSFT", "xrCreateSceneMSFT", "xrDestroySceneMSFT",
            "xrComputeNewSceneMSFT", "xrGetSceneComputeStateMSFT", "xrGetSceneComponentsMSFT", "xrLocateSceneComponentsMSFT", "xrGetSceneMeshBuffersMSFT"
        ) || reportMissing("XR", "XR_MSFT_scene_understanding");
    }

    private static boolean check_MSFT_scene_understanding_serialization(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_scene_understanding_serialization")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            516, 517
        },
            "xrDeserializeSceneMSFT", "xrGetSerializedSceneFragmentDataMSFT"
        ) || reportMissing("XR", "XR_MSFT_scene_understanding_serialization");
    }

    private static boolean check_MSFT_spatial_anchor(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_spatial_anchor")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            518, 519, 520
        },
            "xrCreateSpatialAnchorMSFT", "xrCreateSpatialAnchorSpaceMSFT", "xrDestroySpatialAnchorMSFT"
        ) || reportMissing("XR", "XR_MSFT_spatial_anchor");
    }

    private static boolean check_MSFT_spatial_anchor_persistence(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_spatial_anchor_persistence")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            521, 522, 523, 524, 525, 526, 527
        },
            "xrCreateSpatialAnchorStoreConnectionMSFT", "xrDestroySpatialAnchorStoreConnectionMSFT", "xrPersistSpatialAnchorMSFT",
            "xrEnumeratePersistedSpatialAnchorNamesMSFT", "xrCreateSpatialAnchorFromPersistedNameMSFT", "xrUnpersistSpatialAnchorMSFT",
            "xrClearSpatialAnchorStoreMSFT"
        ) || reportMissing("XR", "XR_MSFT_spatial_anchor_persistence");
    }

    private static boolean check_MSFT_spatial_graph_bridge(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_MSFT_spatial_graph_bridge")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            528, 529, 530, 531
        },
            "xrCreateSpatialGraphNodeSpaceMSFT", "xrTryCreateSpatialGraphStaticNodeBindingMSFT", "xrDestroySpatialGraphNodeBindingMSFT",
            "xrGetSpatialGraphNodeBindingPropertiesMSFT"
        ) || reportMissing("XR", "XR_MSFT_spatial_graph_bridge");
    }

    private static boolean check_OCULUS_audio_device_guid(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_OCULUS_audio_device_guid")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            532, 533
        },
            "xrGetAudioOutputDeviceGuidOculus", "xrGetAudioInputDeviceGuidOculus"
        ) || reportMissing("XR", "XR_OCULUS_audio_device_guid");
    }

    private static boolean check_OCULUS_external_camera(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_OCULUS_external_camera")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            534
        },
            "xrEnumerateExternalCamerasOCULUS"
        ) || reportMissing("XR", "XR_OCULUS_external_camera");
    }

    private static boolean check_QCOM_hand_tracking_gesture(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_QCOM_hand_tracking_gesture")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            535
        },
            "xrGetHandGestureQCOM"
        ) || reportMissing("XR", "XR_QCOM_hand_tracking_gesture");
    }

    private static boolean check_QCOM_tracking_optimization_settings(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_QCOM_tracking_optimization_settings")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            536
        },
            "xrSetTrackingOptimizationSettingsHintQCOM"
        ) || reportMissing("XR", "XR_QCOM_tracking_optimization_settings");
    }

    private static boolean check_SONY_hdr_metadata(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_SONY_hdr_metadata")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            537
        },
            "xrSetHdrMetadataSONY"
        ) || reportMissing("XR", "XR_SONY_hdr_metadata");
    }

    private static boolean check_SONY_swapchain_color_space(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_SONY_swapchain_color_space")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            538
        },
            "xrEnumerateColorSpacesSONY"
        ) || reportMissing("XR", "XR_SONY_swapchain_color_space");
    }

    private static boolean check_VARJO_environment_depth_estimation(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_VARJO_environment_depth_estimation")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            539
        },
            "xrSetEnvironmentDepthEstimationVARJO"
        ) || reportMissing("XR", "XR_VARJO_environment_depth_estimation");
    }

    private static boolean check_VARJO_marker_tracking(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_VARJO_marker_tracking")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            540, 541, 542, 543, 544
        },
            "xrSetMarkerTrackingVARJO", "xrSetMarkerTrackingTimeoutVARJO", "xrSetMarkerTrackingPredictionVARJO", "xrGetMarkerSizeVARJO",
            "xrCreateMarkerSpaceVARJO"
        ) || reportMissing("XR", "XR_VARJO_marker_tracking");
    }

    private static boolean check_VARJO_view_offset(FunctionProvider provider, MemorySegment[] caps, java.util.Set<String> ext) {
        if (!ext.contains("XR_VARJO_view_offset")) {
            return false;
        }

        return checkFunctions(provider, caps, new int[] {
            545
        },
            "xrSetViewOffsetVARJO"
        ) || reportMissing("XR", "XR_VARJO_view_offset");
    }

}
