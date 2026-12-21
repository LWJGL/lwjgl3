/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.util.*;

import org.lwjgl.system.*;

import static org.lwjgl.system.Checks.*;

/**
 * Reports the enabled capabilities and function pointers of a Vulkan {@code VkDevice}.
 * 
 * <p>The addresses are cached for future use. This class also allows developers to query the capabilities made available to the Vulkan device handle.</p>
 */
@SuppressWarnings("SimplifiableIfStatement")
public final class VKCapabilitiesDevice {

    /** Function pointers for VK10 */
    public final MemorySegment
        vkGetDeviceProcAddr,
        vkDestroyDevice,
        vkGetDeviceQueue,
        vkQueueSubmit,
        vkQueueWaitIdle,
        vkDeviceWaitIdle,
        vkAllocateMemory,
        vkFreeMemory,
        vkMapMemory,
        vkUnmapMemory,
        vkFlushMappedMemoryRanges,
        vkInvalidateMappedMemoryRanges,
        vkGetDeviceMemoryCommitment,
        vkBindBufferMemory,
        vkBindImageMemory,
        vkGetBufferMemoryRequirements,
        vkGetImageMemoryRequirements,
        vkGetImageSparseMemoryRequirements,
        vkQueueBindSparse,
        vkCreateFence,
        vkDestroyFence,
        vkResetFences,
        vkGetFenceStatus,
        vkWaitForFences,
        vkCreateSemaphore,
        vkDestroySemaphore,
        vkCreateQueryPool,
        vkDestroyQueryPool,
        vkGetQueryPoolResults,
        vkCreateBuffer,
        vkDestroyBuffer,
        vkCreateImage,
        vkDestroyImage,
        vkGetImageSubresourceLayout,
        vkCreateImageView,
        vkDestroyImageView,
        vkCreateCommandPool,
        vkDestroyCommandPool,
        vkResetCommandPool,
        vkAllocateCommandBuffers,
        vkFreeCommandBuffers,
        vkBeginCommandBuffer,
        vkEndCommandBuffer,
        vkResetCommandBuffer,
        vkCmdCopyBuffer,
        vkCmdCopyImage,
        vkCmdCopyBufferToImage,
        vkCmdCopyImageToBuffer,
        vkCmdUpdateBuffer,
        vkCmdFillBuffer,
        vkCmdPipelineBarrier,
        vkCmdBeginQuery,
        vkCmdEndQuery,
        vkCmdResetQueryPool,
        vkCmdWriteTimestamp,
        vkCmdCopyQueryPoolResults,
        vkCmdExecuteCommands,
        vkCreateEvent,
        vkDestroyEvent,
        vkGetEventStatus,
        vkSetEvent,
        vkResetEvent,
        vkCreateBufferView,
        vkDestroyBufferView,
        vkCreateShaderModule,
        vkDestroyShaderModule,
        vkCreatePipelineCache,
        vkDestroyPipelineCache,
        vkGetPipelineCacheData,
        vkMergePipelineCaches,
        vkCreateComputePipelines,
        vkDestroyPipeline,
        vkCreatePipelineLayout,
        vkDestroyPipelineLayout,
        vkCreateSampler,
        vkDestroySampler,
        vkCreateDescriptorSetLayout,
        vkDestroyDescriptorSetLayout,
        vkCreateDescriptorPool,
        vkDestroyDescriptorPool,
        vkResetDescriptorPool,
        vkAllocateDescriptorSets,
        vkFreeDescriptorSets,
        vkUpdateDescriptorSets,
        vkCmdBindPipeline,
        vkCmdBindDescriptorSets,
        vkCmdClearColorImage,
        vkCmdDispatch,
        vkCmdDispatchIndirect,
        vkCmdSetEvent,
        vkCmdResetEvent,
        vkCmdWaitEvents,
        vkCmdPushConstants,
        vkCreateGraphicsPipelines,
        vkCreateFramebuffer,
        vkDestroyFramebuffer,
        vkCreateRenderPass,
        vkDestroyRenderPass,
        vkGetRenderAreaGranularity,
        vkCmdSetViewport,
        vkCmdSetScissor,
        vkCmdSetLineWidth,
        vkCmdSetDepthBias,
        vkCmdSetBlendConstants,
        vkCmdSetDepthBounds,
        vkCmdSetStencilCompareMask,
        vkCmdSetStencilWriteMask,
        vkCmdSetStencilReference,
        vkCmdBindIndexBuffer,
        vkCmdBindVertexBuffers,
        vkCmdDraw,
        vkCmdDrawIndexed,
        vkCmdDrawIndirect,
        vkCmdDrawIndexedIndirect,
        vkCmdBlitImage,
        vkCmdClearDepthStencilImage,
        vkCmdClearAttachments,
        vkCmdResolveImage,
        vkCmdBeginRenderPass,
        vkCmdNextSubpass,
        vkCmdEndRenderPass;

    /** Function pointers for VK11 */
    public final MemorySegment
        vkBindBufferMemory2,
        vkBindImageMemory2,
        vkGetDeviceGroupPeerMemoryFeatures,
        vkCmdSetDeviceMask,
        vkGetImageMemoryRequirements2,
        vkGetBufferMemoryRequirements2,
        vkGetImageSparseMemoryRequirements2,
        vkTrimCommandPool,
        vkGetDeviceQueue2,
        vkCmdDispatchBase,
        vkCreateDescriptorUpdateTemplate,
        vkDestroyDescriptorUpdateTemplate,
        vkUpdateDescriptorSetWithTemplate,
        vkGetDescriptorSetLayoutSupport,
        vkCreateSamplerYcbcrConversion,
        vkDestroySamplerYcbcrConversion;

    /** Function pointers for VK12 */
    public final MemorySegment
        vkResetQueryPool,
        vkGetSemaphoreCounterValue,
        vkWaitSemaphores,
        vkSignalSemaphore,
        vkGetBufferDeviceAddress,
        vkGetBufferOpaqueCaptureAddress,
        vkGetDeviceMemoryOpaqueCaptureAddress,
        vkCmdDrawIndirectCount,
        vkCmdDrawIndexedIndirectCount,
        vkCreateRenderPass2,
        vkCmdBeginRenderPass2,
        vkCmdNextSubpass2,
        vkCmdEndRenderPass2;

    /** Function pointers for VK13 */
    public final MemorySegment
        vkCreatePrivateDataSlot,
        vkDestroyPrivateDataSlot,
        vkSetPrivateData,
        vkGetPrivateData,
        vkCmdPipelineBarrier2,
        vkCmdWriteTimestamp2,
        vkQueueSubmit2,
        vkCmdCopyBuffer2,
        vkCmdCopyImage2,
        vkCmdCopyBufferToImage2,
        vkCmdCopyImageToBuffer2,
        vkGetDeviceBufferMemoryRequirements,
        vkGetDeviceImageMemoryRequirements,
        vkGetDeviceImageSparseMemoryRequirements,
        vkCmdSetEvent2,
        vkCmdResetEvent2,
        vkCmdWaitEvents2,
        vkCmdBlitImage2,
        vkCmdResolveImage2,
        vkCmdBeginRendering,
        vkCmdEndRendering,
        vkCmdSetCullMode,
        vkCmdSetFrontFace,
        vkCmdSetPrimitiveTopology,
        vkCmdSetViewportWithCount,
        vkCmdSetScissorWithCount,
        vkCmdBindVertexBuffers2,
        vkCmdSetDepthTestEnable,
        vkCmdSetDepthWriteEnable,
        vkCmdSetDepthCompareOp,
        vkCmdSetDepthBoundsTestEnable,
        vkCmdSetStencilTestEnable,
        vkCmdSetStencilOp,
        vkCmdSetRasterizerDiscardEnable,
        vkCmdSetDepthBiasEnable,
        vkCmdSetPrimitiveRestartEnable;

    /** Function pointers for VK14 */
    public final MemorySegment
        vkMapMemory2,
        vkUnmapMemory2,
        vkGetDeviceImageSubresourceLayout,
        vkGetImageSubresourceLayout2,
        vkCopyMemoryToImage,
        vkCopyImageToMemory,
        vkCopyImageToImage,
        vkTransitionImageLayout,
        vkCmdPushDescriptorSet,
        vkCmdPushDescriptorSetWithTemplate,
        vkCmdBindDescriptorSets2,
        vkCmdPushConstants2,
        vkCmdPushDescriptorSet2,
        vkCmdPushDescriptorSetWithTemplate2,
        vkCmdSetLineStipple,
        vkCmdBindIndexBuffer2,
        vkGetRenderingAreaGranularity,
        vkCmdSetRenderingAttachmentLocations,
        vkCmdSetRenderingInputAttachmentIndices;

    /** Function pointers for AMD_anti_lag */
    public final MemorySegment
        vkAntiLagUpdateAMD;

    /** Function pointers for AMD_buffer_marker */
    public final MemorySegment
        vkCmdWriteBufferMarkerAMD,
        vkCmdWriteBufferMarker2AMD;

    /** Function pointers for AMD_display_native_hdr */
    public final MemorySegment
        vkSetLocalDimmingAMD;

    /** Function pointers for AMD_draw_indirect_count */
    public final MemorySegment
        vkCmdDrawIndirectCountAMD,
        vkCmdDrawIndexedIndirectCountAMD;

    /** Function pointers for AMD_gpa_interface */
    public final MemorySegment
        vkCreateGpaSessionAMD,
        vkDestroyGpaSessionAMD,
        vkSetGpaDeviceClockModeAMD,
        vkGetGpaDeviceClockInfoAMD,
        vkCmdBeginGpaSessionAMD,
        vkCmdEndGpaSessionAMD,
        vkCmdBeginGpaSampleAMD,
        vkCmdEndGpaSampleAMD,
        vkGetGpaSessionStatusAMD,
        vkGetGpaSessionResultsAMD,
        vkResetGpaSessionAMD,
        vkCmdCopyGpaSessionResultsAMD;

    /** Function pointers for AMD_shader_info */
    public final MemorySegment
        vkGetShaderInfoAMD;

    /** Function pointers for AMDX_shader_enqueue */
    public final MemorySegment
        vkCreateExecutionGraphPipelinesAMDX,
        vkGetExecutionGraphPipelineScratchSizeAMDX,
        vkGetExecutionGraphPipelineNodeIndexAMDX,
        vkCmdInitializeGraphScratchMemoryAMDX,
        vkCmdDispatchGraphAMDX,
        vkCmdDispatchGraphIndirectAMDX,
        vkCmdDispatchGraphIndirectCountAMDX;

    /** Function pointers for ANDROID_external_memory_android_hardware_buffer */
    public final MemorySegment
        vkGetAndroidHardwareBufferPropertiesANDROID,
        vkGetMemoryAndroidHardwareBufferANDROID;

    /** Function pointers for ARM_data_graph */
    public final MemorySegment
        vkCreateDataGraphPipelinesARM,
        vkCreateDataGraphPipelineSessionARM,
        vkGetDataGraphPipelineSessionBindPointRequirementsARM,
        vkGetDataGraphPipelineSessionMemoryRequirementsARM,
        vkBindDataGraphPipelineSessionMemoryARM,
        vkDestroyDataGraphPipelineSessionARM,
        vkCmdDispatchDataGraphARM,
        vkGetDataGraphPipelineAvailablePropertiesARM,
        vkGetDataGraphPipelinePropertiesARM;

    /** Function pointers for ARM_scheduling_controls */
    public final MemorySegment
        vkCmdSetDispatchParametersARM;

    /** Function pointers for ARM_shader_instrumentation */
    public final MemorySegment
        vkCreateShaderInstrumentationARM,
        vkDestroyShaderInstrumentationARM,
        vkCmdBeginShaderInstrumentationARM,
        vkCmdEndShaderInstrumentationARM,
        vkGetShaderInstrumentationValuesARM,
        vkClearShaderInstrumentationMetricsARM;

    /** Function pointers for ARM_tensors */
    public final MemorySegment
        vkCreateTensorARM,
        vkDestroyTensorARM,
        vkCreateTensorViewARM,
        vkDestroyTensorViewARM,
        vkGetTensorMemoryRequirementsARM,
        vkBindTensorMemoryARM,
        vkGetDeviceTensorMemoryRequirementsARM,
        vkCmdCopyTensorARM,
        vkGetTensorOpaqueCaptureDescriptorDataARM,
        vkGetTensorViewOpaqueCaptureDescriptorDataARM;

    /** Function pointers for EXT_attachment_feedback_loop_dynamic_state */
    public final MemorySegment
        vkCmdSetAttachmentFeedbackLoopEnableEXT;

    /** Function pointers for EXT_buffer_device_address */
    public final MemorySegment
        vkGetBufferDeviceAddressEXT;

    /** Function pointers for EXT_calibrated_timestamps */
    public final MemorySegment
        vkGetCalibratedTimestampsEXT;

    /** Function pointers for EXT_color_write_enable */
    public final MemorySegment
        vkCmdSetColorWriteEnableEXT;

    /** Function pointers for EXT_conditional_rendering */
    public final MemorySegment
        vkCmdBeginConditionalRenderingEXT,
        vkCmdEndConditionalRenderingEXT;

    /** Function pointers for EXT_cooperative_vector */
    public final MemorySegment
        vkConvertCooperativeVectorMatrixEXT,
        vkCmdConvertCooperativeVectorMatrixEXT;

    /** Function pointers for EXT_custom_resolve */
    public final MemorySegment
        vkCmdBeginCustomResolveEXT;

    /** Function pointers for EXT_debug_marker */
    public final MemorySegment
        vkDebugMarkerSetObjectTagEXT,
        vkDebugMarkerSetObjectNameEXT,
        vkCmdDebugMarkerBeginEXT,
        vkCmdDebugMarkerEndEXT,
        vkCmdDebugMarkerInsertEXT;

    /** Function pointers for EXT_depth_bias_control */
    public final MemorySegment
        vkCmdSetDepthBias2EXT;

    /** Function pointers for EXT_depth_clamp_control */
    public final MemorySegment
        vkCmdSetDepthClampRangeEXT;

    /** Function pointers for EXT_descriptor_buffer */
    public final MemorySegment
        vkGetDescriptorSetLayoutSizeEXT,
        vkGetDescriptorSetLayoutBindingOffsetEXT,
        vkGetDescriptorEXT,
        vkCmdBindDescriptorBuffersEXT,
        vkCmdSetDescriptorBufferOffsetsEXT,
        vkCmdBindDescriptorBufferEmbeddedSamplersEXT,
        vkGetBufferOpaqueCaptureDescriptorDataEXT,
        vkGetImageOpaqueCaptureDescriptorDataEXT,
        vkGetImageViewOpaqueCaptureDescriptorDataEXT,
        vkGetSamplerOpaqueCaptureDescriptorDataEXT,
        vkGetAccelerationStructureOpaqueCaptureDescriptorDataEXT;

    /** Function pointers for EXT_descriptor_heap */
    public final MemorySegment
        vkWriteSamplerDescriptorsEXT,
        vkWriteResourceDescriptorsEXT,
        vkCmdBindSamplerHeapEXT,
        vkCmdBindResourceHeapEXT,
        vkCmdPushDataEXT,
        vkGetImageOpaqueCaptureDataEXT,
        vkRegisterCustomBorderColorEXT,
        vkUnregisterCustomBorderColorEXT,
        vkGetTensorOpaqueCaptureDataARM;

    /** Function pointers for EXT_device_fault */
    public final MemorySegment
        vkGetDeviceFaultInfoEXT;

    /** Function pointers for EXT_device_generated_commands */
    public final MemorySegment
        vkGetGeneratedCommandsMemoryRequirementsEXT,
        vkCmdPreprocessGeneratedCommandsEXT,
        vkCmdExecuteGeneratedCommandsEXT,
        vkCreateIndirectCommandsLayoutEXT,
        vkDestroyIndirectCommandsLayoutEXT,
        vkCreateIndirectExecutionSetEXT,
        vkDestroyIndirectExecutionSetEXT,
        vkUpdateIndirectExecutionSetPipelineEXT,
        vkUpdateIndirectExecutionSetShaderEXT;

    /** Function pointers for EXT_discard_rectangles */
    public final MemorySegment
        vkCmdSetDiscardRectangleEXT,
        vkCmdSetDiscardRectangleEnableEXT,
        vkCmdSetDiscardRectangleModeEXT;

    /** Function pointers for EXT_display_control */
    public final MemorySegment
        vkDisplayPowerControlEXT,
        vkRegisterDeviceEventEXT,
        vkRegisterDisplayEventEXT,
        vkGetSwapchainCounterEXT;

    /** Function pointers for EXT_extended_dynamic_state */
    public final MemorySegment
        vkCmdSetCullModeEXT,
        vkCmdSetFrontFaceEXT,
        vkCmdSetPrimitiveTopologyEXT,
        vkCmdSetViewportWithCountEXT,
        vkCmdSetScissorWithCountEXT,
        vkCmdBindVertexBuffers2EXT,
        vkCmdSetDepthTestEnableEXT,
        vkCmdSetDepthWriteEnableEXT,
        vkCmdSetDepthCompareOpEXT,
        vkCmdSetDepthBoundsTestEnableEXT,
        vkCmdSetStencilTestEnableEXT,
        vkCmdSetStencilOpEXT;

    /** Function pointers for EXT_extended_dynamic_state2 */
    public final MemorySegment
        vkCmdSetPatchControlPointsEXT,
        vkCmdSetRasterizerDiscardEnableEXT,
        vkCmdSetDepthBiasEnableEXT,
        vkCmdSetLogicOpEXT,
        vkCmdSetPrimitiveRestartEnableEXT;

    /** Function pointers for EXT_extended_dynamic_state3 */
    public final MemorySegment
        vkCmdSetDepthClampEnableEXT,
        vkCmdSetPolygonModeEXT,
        vkCmdSetRasterizationSamplesEXT,
        vkCmdSetSampleMaskEXT,
        vkCmdSetAlphaToCoverageEnableEXT,
        vkCmdSetAlphaToOneEnableEXT,
        vkCmdSetLogicOpEnableEXT,
        vkCmdSetColorBlendEnableEXT,
        vkCmdSetColorBlendEquationEXT,
        vkCmdSetColorWriteMaskEXT,
        vkCmdSetTessellationDomainOriginEXT,
        vkCmdSetRasterizationStreamEXT,
        vkCmdSetConservativeRasterizationModeEXT,
        vkCmdSetExtraPrimitiveOverestimationSizeEXT,
        vkCmdSetDepthClipEnableEXT,
        vkCmdSetSampleLocationsEnableEXT,
        vkCmdSetColorBlendAdvancedEXT,
        vkCmdSetProvokingVertexModeEXT,
        vkCmdSetLineRasterizationModeEXT,
        vkCmdSetLineStippleEnableEXT,
        vkCmdSetDepthClipNegativeOneToOneEXT,
        vkCmdSetViewportWScalingEnableNV,
        vkCmdSetViewportSwizzleNV,
        vkCmdSetCoverageToColorEnableNV,
        vkCmdSetCoverageToColorLocationNV,
        vkCmdSetCoverageModulationModeNV,
        vkCmdSetCoverageModulationTableEnableNV,
        vkCmdSetCoverageModulationTableNV,
        vkCmdSetShadingRateImageEnableNV,
        vkCmdSetRepresentativeFragmentTestEnableNV,
        vkCmdSetCoverageReductionModeNV;

    /** Function pointers for EXT_external_memory_host */
    public final MemorySegment
        vkGetMemoryHostPointerPropertiesEXT;

    /** Function pointers for EXT_external_memory_metal */
    public final MemorySegment
        vkGetMemoryMetalHandleEXT,
        vkGetMemoryMetalHandlePropertiesEXT;

    /** Function pointers for EXT_fragment_density_map_offset */
    public final MemorySegment
        vkCmdEndRendering2EXT;

    /** Function pointers for EXT_full_screen_exclusive */
    public final MemorySegment
        vkAcquireFullScreenExclusiveModeEXT,
        vkReleaseFullScreenExclusiveModeEXT,
        vkGetDeviceGroupSurfacePresentModes2EXT;

    /** Function pointers for EXT_hdr_metadata */
    public final MemorySegment
        vkSetHdrMetadataEXT;

    /** Function pointers for EXT_host_image_copy */
    public final MemorySegment
        vkCopyMemoryToImageEXT,
        vkCopyImageToMemoryEXT,
        vkCopyImageToImageEXT,
        vkTransitionImageLayoutEXT,
        vkGetImageSubresourceLayout2EXT;

    /** Function pointers for EXT_host_query_reset */
    public final MemorySegment
        vkResetQueryPoolEXT;

    /** Function pointers for EXT_image_drm_format_modifier */
    public final MemorySegment
        vkGetImageDrmFormatModifierPropertiesEXT;

    /** Function pointers for EXT_line_rasterization */
    public final MemorySegment
        vkCmdSetLineStippleEXT;

    /** Function pointers for EXT_memory_decompression */
    public final MemorySegment
        vkCmdDecompressMemoryEXT,
        vkCmdDecompressMemoryIndirectCountEXT;

    /** Function pointers for EXT_mesh_shader */
    public final MemorySegment
        vkCmdDrawMeshTasksEXT,
        vkCmdDrawMeshTasksIndirectEXT,
        vkCmdDrawMeshTasksIndirectCountEXT;

    /** Function pointers for EXT_metal_objects */
    public final MemorySegment
        vkExportMetalObjectsEXT;

    /** Function pointers for EXT_multi_draw */
    public final MemorySegment
        vkCmdDrawMultiEXT,
        vkCmdDrawMultiIndexedEXT;

    /** Function pointers for EXT_opacity_micromap */
    public final MemorySegment
        vkCreateMicromapEXT,
        vkDestroyMicromapEXT,
        vkCmdBuildMicromapsEXT,
        vkBuildMicromapsEXT,
        vkCopyMicromapEXT,
        vkCopyMicromapToMemoryEXT,
        vkCopyMemoryToMicromapEXT,
        vkWriteMicromapsPropertiesEXT,
        vkCmdCopyMicromapEXT,
        vkCmdCopyMicromapToMemoryEXT,
        vkCmdCopyMemoryToMicromapEXT,
        vkCmdWriteMicromapsPropertiesEXT,
        vkGetDeviceMicromapCompatibilityEXT,
        vkGetMicromapBuildSizesEXT;

    /** Function pointers for EXT_pageable_device_local_memory */
    public final MemorySegment
        vkSetDeviceMemoryPriorityEXT;

    /** Function pointers for EXT_pipeline_properties */
    public final MemorySegment
        vkGetPipelinePropertiesEXT;

    /** Function pointers for EXT_present_timing */
    public final MemorySegment
        vkSetSwapchainPresentTimingQueueSizeEXT,
        vkGetSwapchainTimingPropertiesEXT,
        vkGetSwapchainTimeDomainPropertiesEXT,
        vkGetPastPresentationTimingEXT;

    /** Function pointers for EXT_primitive_restart_index */
    public final MemorySegment
        vkCmdSetPrimitiveRestartIndexEXT;

    /** Function pointers for EXT_private_data */
    public final MemorySegment
        vkCreatePrivateDataSlotEXT,
        vkDestroyPrivateDataSlotEXT,
        vkSetPrivateDataEXT,
        vkGetPrivateDataEXT;

    /** Function pointers for EXT_sample_locations */
    public final MemorySegment
        vkCmdSetSampleLocationsEXT;

    /** Function pointers for EXT_shader_module_identifier */
    public final MemorySegment
        vkGetShaderModuleIdentifierEXT,
        vkGetShaderModuleCreateInfoIdentifierEXT;

    /** Function pointers for EXT_shader_object */
    public final MemorySegment
        vkCreateShadersEXT,
        vkDestroyShaderEXT,
        vkGetShaderBinaryDataEXT,
        vkCmdBindShadersEXT,
        vkCmdSetVertexInputEXT;

    /** Function pointers for EXT_swapchain_maintenance1 */
    public final MemorySegment
        vkReleaseSwapchainImagesEXT;

    /** Function pointers for EXT_transform_feedback */
    public final MemorySegment
        vkCmdBindTransformFeedbackBuffersEXT,
        vkCmdBeginTransformFeedbackEXT,
        vkCmdEndTransformFeedbackEXT,
        vkCmdBeginQueryIndexedEXT,
        vkCmdEndQueryIndexedEXT,
        vkCmdDrawIndirectByteCountEXT;

    /** Function pointers for EXT_validation_cache */
    public final MemorySegment
        vkCreateValidationCacheEXT,
        vkDestroyValidationCacheEXT,
        vkMergeValidationCachesEXT,
        vkGetValidationCacheDataEXT;

    /** Function pointers for GOOGLE_display_timing */
    public final MemorySegment
        vkGetRefreshCycleDurationGOOGLE,
        vkGetPastPresentationTimingGOOGLE;

    /** Function pointers for HUAWEI_cluster_culling_shader */
    public final MemorySegment
        vkCmdDrawClusterHUAWEI,
        vkCmdDrawClusterIndirectHUAWEI;

    /** Function pointers for HUAWEI_invocation_mask */
    public final MemorySegment
        vkCmdBindInvocationMaskHUAWEI;

    /** Function pointers for HUAWEI_subpass_shading */
    public final MemorySegment
        vkGetDeviceSubpassShadingMaxWorkgroupSizeHUAWEI,
        vkCmdSubpassShadingHUAWEI;

    /** Function pointers for INTEL_performance_query */
    public final MemorySegment
        vkInitializePerformanceApiINTEL,
        vkUninitializePerformanceApiINTEL,
        vkCmdSetPerformanceMarkerINTEL,
        vkCmdSetPerformanceStreamMarkerINTEL,
        vkCmdSetPerformanceOverrideINTEL,
        vkAcquirePerformanceConfigurationINTEL,
        vkReleasePerformanceConfigurationINTEL,
        vkQueueSetPerformanceConfigurationINTEL,
        vkGetPerformanceParameterINTEL;

    /** Function pointers for KHR_acceleration_structure */
    public final MemorySegment
        vkCreateAccelerationStructureKHR,
        vkDestroyAccelerationStructureKHR,
        vkCmdBuildAccelerationStructuresKHR,
        vkCmdBuildAccelerationStructuresIndirectKHR,
        vkBuildAccelerationStructuresKHR,
        vkCopyAccelerationStructureKHR,
        vkCopyAccelerationStructureToMemoryKHR,
        vkCopyMemoryToAccelerationStructureKHR,
        vkWriteAccelerationStructuresPropertiesKHR,
        vkCmdCopyAccelerationStructureKHR,
        vkCmdCopyAccelerationStructureToMemoryKHR,
        vkCmdCopyMemoryToAccelerationStructureKHR,
        vkGetAccelerationStructureDeviceAddressKHR,
        vkCmdWriteAccelerationStructuresPropertiesKHR,
        vkGetDeviceAccelerationStructureCompatibilityKHR,
        vkGetAccelerationStructureBuildSizesKHR;

    /** Function pointers for KHR_bind_memory2 */
    public final MemorySegment
        vkBindBufferMemory2KHR,
        vkBindImageMemory2KHR;

    /** Function pointers for KHR_buffer_device_address */
    public final MemorySegment
        vkGetBufferDeviceAddressKHR,
        vkGetBufferOpaqueCaptureAddressKHR,
        vkGetDeviceMemoryOpaqueCaptureAddressKHR;

    /** Function pointers for KHR_calibrated_timestamps */
    public final MemorySegment
        vkGetCalibratedTimestampsKHR;

    /** Function pointers for KHR_copy_commands2 */
    public final MemorySegment
        vkCmdCopyBuffer2KHR,
        vkCmdCopyImage2KHR,
        vkCmdCopyBufferToImage2KHR,
        vkCmdCopyImageToBuffer2KHR,
        vkCmdBlitImage2KHR,
        vkCmdResolveImage2KHR;

    /** Function pointers for KHR_copy_memory_indirect */
    public final MemorySegment
        vkCmdCopyMemoryIndirectKHR,
        vkCmdCopyMemoryToImageIndirectKHR;

    /** Function pointers for KHR_create_renderpass2 */
    public final MemorySegment
        vkCreateRenderPass2KHR,
        vkCmdBeginRenderPass2KHR,
        vkCmdNextSubpass2KHR,
        vkCmdEndRenderPass2KHR;

    /** Function pointers for KHR_deferred_host_operations */
    public final MemorySegment
        vkCreateDeferredOperationKHR,
        vkDestroyDeferredOperationKHR,
        vkGetDeferredOperationMaxConcurrencyKHR,
        vkGetDeferredOperationResultKHR,
        vkDeferredOperationJoinKHR;

    /** Function pointers for KHR_descriptor_update_template */
    public final MemorySegment
        vkCreateDescriptorUpdateTemplateKHR,
        vkDestroyDescriptorUpdateTemplateKHR,
        vkUpdateDescriptorSetWithTemplateKHR,
        vkCmdPushDescriptorSetWithTemplateKHR;

    /** Function pointers for KHR_device_address_commands */
    public final MemorySegment
        vkCmdBindIndexBuffer3KHR,
        vkCmdBindVertexBuffers3KHR,
        vkCmdDrawIndirect2KHR,
        vkCmdDrawIndexedIndirect2KHR,
        vkCmdDispatchIndirect2KHR,
        vkCmdCopyMemoryKHR,
        vkCmdCopyMemoryToImageKHR,
        vkCmdCopyImageToMemoryKHR,
        vkCmdUpdateMemoryKHR,
        vkCmdFillMemoryKHR,
        vkCmdCopyQueryPoolResultsToMemoryKHR,
        vkCmdDrawIndirectCount2KHR,
        vkCmdDrawIndexedIndirectCount2KHR,
        vkCmdBeginConditionalRendering2EXT,
        vkCmdBindTransformFeedbackBuffers2EXT,
        vkCmdBeginTransformFeedback2EXT,
        vkCmdEndTransformFeedback2EXT,
        vkCmdDrawIndirectByteCount2EXT,
        vkCmdDrawMeshTasksIndirect2EXT,
        vkCmdDrawMeshTasksIndirectCount2EXT,
        vkCmdWriteMarkerToMemoryAMD,
        vkCreateAccelerationStructure2KHR;

    /** Function pointers for KHR_device_fault */
    public final MemorySegment
        vkGetDeviceFaultReportsKHR,
        vkGetDeviceFaultDebugInfoKHR;

    /** Function pointers for KHR_device_group */
    public final MemorySegment
        vkGetDeviceGroupPeerMemoryFeaturesKHR,
        vkCmdSetDeviceMaskKHR,
        vkCmdDispatchBaseKHR,
        vkGetDeviceGroupPresentCapabilitiesKHR,
        vkGetDeviceGroupSurfacePresentModesKHR,
        vkAcquireNextImage2KHR;

    /** Function pointers for KHR_display_swapchain */
    public final MemorySegment
        vkCreateSharedSwapchainsKHR;

    /** Function pointers for KHR_draw_indirect_count */
    public final MemorySegment
        vkCmdDrawIndirectCountKHR,
        vkCmdDrawIndexedIndirectCountKHR;

    /** Function pointers for KHR_dynamic_rendering */
    public final MemorySegment
        vkCmdBeginRenderingKHR,
        vkCmdEndRenderingKHR;

    /** Function pointers for KHR_dynamic_rendering_local_read */
    public final MemorySegment
        vkCmdSetRenderingAttachmentLocationsKHR,
        vkCmdSetRenderingInputAttachmentIndicesKHR;

    /** Function pointers for KHR_external_fence_fd */
    public final MemorySegment
        vkImportFenceFdKHR,
        vkGetFenceFdKHR;

    /** Function pointers for KHR_external_fence_win32 */
    public final MemorySegment
        vkImportFenceWin32HandleKHR,
        vkGetFenceWin32HandleKHR;

    /** Function pointers for KHR_external_memory_fd */
    public final MemorySegment
        vkGetMemoryFdKHR,
        vkGetMemoryFdPropertiesKHR;

    /** Function pointers for KHR_external_memory_win32 */
    public final MemorySegment
        vkGetMemoryWin32HandleKHR,
        vkGetMemoryWin32HandlePropertiesKHR;

    /** Function pointers for KHR_external_semaphore_fd */
    public final MemorySegment
        vkImportSemaphoreFdKHR,
        vkGetSemaphoreFdKHR;

    /** Function pointers for KHR_external_semaphore_win32 */
    public final MemorySegment
        vkImportSemaphoreWin32HandleKHR,
        vkGetSemaphoreWin32HandleKHR;

    /** Function pointers for KHR_fragment_shading_rate */
    public final MemorySegment
        vkCmdSetFragmentShadingRateKHR;

    /** Function pointers for KHR_get_memory_requirements2 */
    public final MemorySegment
        vkGetImageMemoryRequirements2KHR,
        vkGetBufferMemoryRequirements2KHR,
        vkGetImageSparseMemoryRequirements2KHR;

    /** Function pointers for KHR_line_rasterization */
    public final MemorySegment
        vkCmdSetLineStippleKHR;

    /** Function pointers for KHR_maintenance1 */
    public final MemorySegment
        vkTrimCommandPoolKHR;

    /** Function pointers for KHR_maintenance10 */
    public final MemorySegment
        vkCmdEndRendering2KHR;

    /** Function pointers for KHR_maintenance3 */
    public final MemorySegment
        vkGetDescriptorSetLayoutSupportKHR;

    /** Function pointers for KHR_maintenance4 */
    public final MemorySegment
        vkGetDeviceBufferMemoryRequirementsKHR,
        vkGetDeviceImageMemoryRequirementsKHR,
        vkGetDeviceImageSparseMemoryRequirementsKHR;

    /** Function pointers for KHR_maintenance5 */
    public final MemorySegment
        vkCmdBindIndexBuffer2KHR,
        vkGetRenderingAreaGranularityKHR,
        vkGetDeviceImageSubresourceLayoutKHR,
        vkGetImageSubresourceLayout2KHR;

    /** Function pointers for KHR_maintenance6 */
    public final MemorySegment
        vkCmdBindDescriptorSets2KHR,
        vkCmdPushConstants2KHR,
        vkCmdPushDescriptorSet2KHR,
        vkCmdPushDescriptorSetWithTemplate2KHR,
        vkCmdSetDescriptorBufferOffsets2EXT,
        vkCmdBindDescriptorBufferEmbeddedSamplers2EXT;

    /** Function pointers for KHR_map_memory2 */
    public final MemorySegment
        vkMapMemory2KHR,
        vkUnmapMemory2KHR;

    /** Function pointers for KHR_performance_query */
    public final MemorySegment
        vkAcquireProfilingLockKHR,
        vkReleaseProfilingLockKHR;

    /** Function pointers for KHR_pipeline_binary */
    public final MemorySegment
        vkCreatePipelineBinariesKHR,
        vkDestroyPipelineBinaryKHR,
        vkGetPipelineKeyKHR,
        vkGetPipelineBinaryDataKHR,
        vkReleaseCapturedPipelineDataKHR;

    /** Function pointers for KHR_pipeline_executable_properties */
    public final MemorySegment
        vkGetPipelineExecutablePropertiesKHR,
        vkGetPipelineExecutableStatisticsKHR,
        vkGetPipelineExecutableInternalRepresentationsKHR;

    /** Function pointers for KHR_present_wait */
    public final MemorySegment
        vkWaitForPresentKHR;

    /** Function pointers for KHR_present_wait2 */
    public final MemorySegment
        vkWaitForPresent2KHR;

    /** Function pointers for KHR_push_descriptor */
    public final MemorySegment
        vkCmdPushDescriptorSetKHR;

    /** Function pointers for KHR_ray_tracing_maintenance1 */
    public final MemorySegment
        vkCmdTraceRaysIndirect2KHR;

    /** Function pointers for KHR_ray_tracing_pipeline */
    public final MemorySegment
        vkCmdTraceRaysKHR,
        vkCreateRayTracingPipelinesKHR,
        vkGetRayTracingShaderGroupHandlesKHR,
        vkGetRayTracingCaptureReplayShaderGroupHandlesKHR,
        vkCmdTraceRaysIndirectKHR,
        vkGetRayTracingShaderGroupStackSizeKHR,
        vkCmdSetRayTracingPipelineStackSizeKHR;

    /** Function pointers for KHR_sampler_ycbcr_conversion */
    public final MemorySegment
        vkCreateSamplerYcbcrConversionKHR,
        vkDestroySamplerYcbcrConversionKHR;

    /** Function pointers for KHR_shared_presentable_image */
    public final MemorySegment
        vkGetSwapchainStatusKHR;

    /** Function pointers for KHR_swapchain */
    public final MemorySegment
        vkCreateSwapchainKHR,
        vkDestroySwapchainKHR,
        vkGetSwapchainImagesKHR,
        vkAcquireNextImageKHR,
        vkQueuePresentKHR;

    /** Function pointers for KHR_swapchain_maintenance1 */
    public final MemorySegment
        vkReleaseSwapchainImagesKHR;

    /** Function pointers for KHR_synchronization2 */
    public final MemorySegment
        vkCmdSetEvent2KHR,
        vkCmdResetEvent2KHR,
        vkCmdWaitEvents2KHR,
        vkCmdPipelineBarrier2KHR,
        vkCmdWriteTimestamp2KHR,
        vkQueueSubmit2KHR;

    /** Function pointers for KHR_timeline_semaphore */
    public final MemorySegment
        vkGetSemaphoreCounterValueKHR,
        vkWaitSemaphoresKHR,
        vkSignalSemaphoreKHR;

    /** Function pointers for KHR_video_decode_queue */
    public final MemorySegment
        vkCmdDecodeVideoKHR;

    /** Function pointers for KHR_video_encode_queue */
    public final MemorySegment
        vkGetEncodedVideoSessionParametersKHR,
        vkCmdEncodeVideoKHR;

    /** Function pointers for KHR_video_queue */
    public final MemorySegment
        vkCreateVideoSessionKHR,
        vkDestroyVideoSessionKHR,
        vkGetVideoSessionMemoryRequirementsKHR,
        vkBindVideoSessionMemoryKHR,
        vkCreateVideoSessionParametersKHR,
        vkUpdateVideoSessionParametersKHR,
        vkDestroyVideoSessionParametersKHR,
        vkCmdBeginVideoCodingKHR,
        vkCmdEndVideoCodingKHR,
        vkCmdControlVideoCodingKHR;

    /** Function pointers for NV_clip_space_w_scaling */
    public final MemorySegment
        vkCmdSetViewportWScalingNV;

    /** Function pointers for NV_cluster_acceleration_structure */
    public final MemorySegment
        vkGetClusterAccelerationStructureBuildSizesNV,
        vkCmdBuildClusterAccelerationStructureIndirectNV;

    /** Function pointers for NV_compute_occupancy_priority */
    public final MemorySegment
        vkCmdSetComputeOccupancyPriorityNV;

    /** Function pointers for NV_cooperative_vector */
    public final MemorySegment
        vkConvertCooperativeVectorMatrixNV,
        vkCmdConvertCooperativeVectorMatrixNV;

    /** Function pointers for NV_copy_memory_indirect */
    public final MemorySegment
        vkCmdCopyMemoryIndirectNV,
        vkCmdCopyMemoryToImageIndirectNV;

    /** Function pointers for NV_cuda_kernel_launch */
    public final MemorySegment
        vkCreateCudaModuleNV,
        vkGetCudaModuleCacheNV,
        vkCreateCudaFunctionNV,
        vkDestroyCudaModuleNV,
        vkDestroyCudaFunctionNV,
        vkCmdCudaLaunchKernelNV;

    /** Function pointers for NV_device_diagnostic_checkpoints */
    public final MemorySegment
        vkCmdSetCheckpointNV,
        vkGetQueueCheckpointDataNV,
        vkGetQueueCheckpointData2NV;

    /** Function pointers for NV_device_generated_commands */
    public final MemorySegment
        vkGetGeneratedCommandsMemoryRequirementsNV,
        vkCmdPreprocessGeneratedCommandsNV,
        vkCmdExecuteGeneratedCommandsNV,
        vkCmdBindPipelineShaderGroupNV,
        vkCreateIndirectCommandsLayoutNV,
        vkDestroyIndirectCommandsLayoutNV;

    /** Function pointers for NV_device_generated_commands_compute */
    public final MemorySegment
        vkGetPipelineIndirectMemoryRequirementsNV,
        vkCmdUpdatePipelineIndirectBufferNV,
        vkGetPipelineIndirectDeviceAddressNV;

    /** Function pointers for NV_external_compute_queue */
    public final MemorySegment
        vkCreateExternalComputeQueueNV,
        vkDestroyExternalComputeQueueNV,
        vkGetExternalComputeQueueDataNV;

    /** Function pointers for NV_external_memory_rdma */
    public final MemorySegment
        vkGetMemoryRemoteAddressNV;

    /** Function pointers for NV_external_memory_win32 */
    public final MemorySegment
        vkGetMemoryWin32HandleNV;

    /** Function pointers for NV_fragment_shading_rate_enums */
    public final MemorySegment
        vkCmdSetFragmentShadingRateEnumNV;

    /** Function pointers for NV_internal_handle */
    public final MemorySegment
        vkGetDeviceInternalHandleNV,
        vkGetQueueInternalHandleNV,
        vkGetCommandBufferInternalHandleNV;

    /** Function pointers for NV_low_latency */
    public final MemorySegment
        vkSetLatencySleepModeLegacyNV,
        vkLatencySleepLegacyNV,
        vkSetLatencyMarkerLegacyNV,
        vkGetLatencyTimingsLegacyNV,
        vkQueueNotifyOutOfBandLegacyNV,
        vkGetSleepStatusLegacyNV,
        vkShutdownLatencyDeviceLegacyNV;

    /** Function pointers for NV_low_latency2 */
    public final MemorySegment
        vkSetLatencySleepModeNV,
        vkLatencySleepNV,
        vkSetLatencyMarkerNV,
        vkGetLatencyTimingsNV,
        vkQueueNotifyOutOfBandNV;

    /** Function pointers for NV_memory_decompression */
    public final MemorySegment
        vkCmdDecompressMemoryNV,
        vkCmdDecompressMemoryIndirectCountNV;

    /** Function pointers for NV_mesh_shader */
    public final MemorySegment
        vkCmdDrawMeshTasksNV,
        vkCmdDrawMeshTasksIndirectNV,
        vkCmdDrawMeshTasksIndirectCountNV;

    /** Function pointers for NV_optical_flow */
    public final MemorySegment
        vkCreateOpticalFlowSessionNV,
        vkDestroyOpticalFlowSessionNV,
        vkBindOpticalFlowSessionImageNV,
        vkCmdOpticalFlowExecuteNV;

    /** Function pointers for NV_partitioned_acceleration_structure */
    public final MemorySegment
        vkGetPartitionedAccelerationStructuresBuildSizesNV,
        vkCmdBuildPartitionedAccelerationStructuresNV;

    /** Function pointers for NV_ray_tracing */
    public final MemorySegment
        vkCreateAccelerationStructureNV,
        vkDestroyAccelerationStructureNV,
        vkGetAccelerationStructureMemoryRequirementsNV,
        vkBindAccelerationStructureMemoryNV,
        vkCmdBuildAccelerationStructureNV,
        vkCmdCopyAccelerationStructureNV,
        vkCmdTraceRaysNV,
        vkCreateRayTracingPipelinesNV,
        vkGetRayTracingShaderGroupHandlesNV,
        vkGetAccelerationStructureHandleNV,
        vkCmdWriteAccelerationStructuresPropertiesNV,
        vkCompileDeferredNV;

    /** Function pointers for NV_scissor_exclusive */
    public final MemorySegment
        vkCmdSetExclusiveScissorEnableNV,
        vkCmdSetExclusiveScissorNV;

    /** Function pointers for NV_shading_rate_image */
    public final MemorySegment
        vkCmdBindShadingRateImageNV,
        vkCmdSetViewportShadingRatePaletteNV,
        vkCmdSetCoarseSampleOrderNV;

    /** Function pointers for NVX_binary_import */
    public final MemorySegment
        vkCreateCuModuleNVX,
        vkCreateCuFunctionNVX,
        vkDestroyCuModuleNVX,
        vkDestroyCuFunctionNVX,
        vkCmdCuLaunchKernelNVX;

    /** Function pointers for NVX_image_view_handle */
    public final MemorySegment
        vkGetImageViewHandleNVX,
        vkGetImageViewHandle64NVX,
        vkGetImageViewAddressNVX,
        vkGetDeviceCombinedImageSamplerIndexNVX;

    /** Function pointers for QCOM_queue_perf_hint */
    public final MemorySegment
        vkQueueSetPerfHintQCOM;

    /** Function pointers for QCOM_tile_memory_heap */
    public final MemorySegment
        vkCmdBindTileMemoryQCOM;

    /** Function pointers for QCOM_tile_properties */
    public final MemorySegment
        vkGetFramebufferTilePropertiesQCOM,
        vkGetDynamicRenderingTilePropertiesQCOM;

    /** Function pointers for QCOM_tile_shading */
    public final MemorySegment
        vkCmdDispatchTileQCOM,
        vkCmdBeginPerTileExecutionQCOM,
        vkCmdEndPerTileExecutionQCOM;

    /** Function pointers for VALVE_descriptor_set_host_mapping */
    public final MemorySegment
        vkGetDescriptorSetLayoutHostMappingInfoVALVE,
        vkGetDescriptorSetHostMappingVALVE;

    /** The Vulkan API version number. */
    public final int apiVersion;


    VKCapabilitiesDevice(FunctionProvider provider, VKCapabilitiesInstance capsInstance, int apiVersion, Set<String> ext) {
        this.apiVersion = apiVersion;

        var caps = new MemorySegment[704];
        Arrays.fill(caps, MemorySegment.NULL);

        check_VK10(provider, caps, ext);
        check_VK11(provider, caps, ext);
        check_VK12(provider, caps, ext);
        check_VK13(provider, caps, ext);
        check_VK14(provider, caps, ext);
        check_AMD_anti_lag(provider, caps, ext);
        check_AMD_buffer_marker(provider, caps, ext);
        check_AMD_display_native_hdr(provider, caps, ext);
        check_AMD_draw_indirect_count(provider, caps, ext);
        check_AMD_gpa_interface(provider, caps, ext);
        check_AMD_shader_info(provider, caps, ext);
        check_AMDX_shader_enqueue(provider, caps, ext);
        check_ANDROID_external_memory_android_hardware_buffer(provider, caps, ext);
        check_ARM_data_graph(provider, caps, ext);
        check_ARM_scheduling_controls(provider, caps, ext);
        check_ARM_shader_instrumentation(provider, caps, ext);
        check_ARM_tensors(provider, caps, ext);
        check_EXT_attachment_feedback_loop_dynamic_state(provider, caps, ext);
        check_EXT_buffer_device_address(provider, caps, ext);
        check_EXT_calibrated_timestamps(provider, caps, ext);
        check_EXT_color_write_enable(provider, caps, ext);
        check_EXT_conditional_rendering(provider, caps, ext);
        check_EXT_cooperative_vector(provider, caps, ext);
        check_EXT_custom_resolve(provider, caps, ext);
        check_EXT_debug_marker(provider, caps, ext);
        check_EXT_depth_bias_control(provider, caps, ext);
        check_EXT_depth_clamp_control(provider, caps, ext);
        check_EXT_descriptor_buffer(provider, caps, ext);
        check_EXT_descriptor_heap(provider, caps, ext);
        check_EXT_device_fault(provider, caps, ext);
        check_EXT_device_generated_commands(provider, caps, ext);
        check_EXT_discard_rectangles(provider, caps, ext);
        check_EXT_display_control(provider, caps, ext);
        check_EXT_extended_dynamic_state(provider, caps, ext);
        check_EXT_extended_dynamic_state2(provider, caps, ext);
        check_EXT_extended_dynamic_state3(provider, caps, ext);
        check_EXT_external_memory_host(provider, caps, ext);
        check_EXT_external_memory_metal(provider, caps, ext);
        check_EXT_fragment_density_map_offset(provider, caps, ext);
        check_EXT_full_screen_exclusive(provider, caps, ext);
        check_EXT_hdr_metadata(provider, caps, ext);
        check_EXT_host_image_copy(provider, caps, ext);
        check_EXT_host_query_reset(provider, caps, ext);
        check_EXT_image_compression_control(provider, caps, ext);
        check_EXT_image_drm_format_modifier(provider, caps, ext);
        check_EXT_line_rasterization(provider, caps, ext);
        check_EXT_memory_decompression(provider, caps, ext);
        check_EXT_mesh_shader(provider, caps, ext);
        check_EXT_metal_objects(provider, caps, ext);
        check_EXT_multi_draw(provider, caps, ext);
        check_EXT_opacity_micromap(provider, caps, ext);
        check_EXT_pageable_device_local_memory(provider, caps, ext);
        check_EXT_pipeline_properties(provider, caps, ext);
        check_EXT_present_timing(provider, caps, ext);
        check_EXT_primitive_restart_index(provider, caps, ext);
        check_EXT_private_data(provider, caps, ext);
        check_EXT_sample_locations(provider, caps, ext);
        check_EXT_shader_module_identifier(provider, caps, ext);
        check_EXT_shader_object(provider, caps, ext);
        check_EXT_swapchain_maintenance1(provider, caps, ext);
        check_EXT_transform_feedback(provider, caps, ext);
        check_EXT_validation_cache(provider, caps, ext);
        check_EXT_vertex_input_dynamic_state(provider, caps, ext);
        check_GOOGLE_display_timing(provider, caps, ext);
        check_HUAWEI_cluster_culling_shader(provider, caps, ext);
        check_HUAWEI_invocation_mask(provider, caps, ext);
        check_HUAWEI_subpass_shading(provider, caps, ext);
        check_INTEL_performance_query(provider, caps, ext);
        check_KHR_acceleration_structure(provider, caps, ext);
        check_KHR_bind_memory2(provider, caps, ext);
        check_KHR_buffer_device_address(provider, caps, ext);
        check_KHR_calibrated_timestamps(provider, caps, ext);
        check_KHR_copy_commands2(provider, caps, ext);
        check_KHR_copy_memory_indirect(provider, caps, ext);
        check_KHR_create_renderpass2(provider, caps, ext);
        check_KHR_deferred_host_operations(provider, caps, ext);
        check_KHR_descriptor_update_template(provider, caps, ext);
        check_KHR_device_address_commands(provider, caps, ext);
        check_KHR_device_fault(provider, caps, ext);
        check_KHR_device_group(provider, caps, ext);
        check_KHR_display_swapchain(provider, caps, ext);
        check_KHR_draw_indirect_count(provider, caps, ext);
        check_KHR_dynamic_rendering(provider, caps, ext);
        check_KHR_dynamic_rendering_local_read(provider, caps, ext);
        check_KHR_external_fence_fd(provider, caps, ext);
        check_KHR_external_fence_win32(provider, caps, ext);
        check_KHR_external_memory_fd(provider, caps, ext);
        check_KHR_external_memory_win32(provider, caps, ext);
        check_KHR_external_semaphore_fd(provider, caps, ext);
        check_KHR_external_semaphore_win32(provider, caps, ext);
        check_KHR_fragment_shading_rate(provider, caps, ext);
        check_KHR_get_memory_requirements2(provider, caps, ext);
        check_KHR_line_rasterization(provider, caps, ext);
        check_KHR_maintenance1(provider, caps, ext);
        check_KHR_maintenance10(provider, caps, ext);
        check_KHR_maintenance3(provider, caps, ext);
        check_KHR_maintenance4(provider, caps, ext);
        check_KHR_maintenance5(provider, caps, ext);
        check_KHR_maintenance6(provider, caps, ext);
        check_KHR_map_memory2(provider, caps, ext);
        check_KHR_performance_query(provider, caps, ext);
        check_KHR_pipeline_binary(provider, caps, ext);
        check_KHR_pipeline_executable_properties(provider, caps, ext);
        check_KHR_present_wait(provider, caps, ext);
        check_KHR_present_wait2(provider, caps, ext);
        check_KHR_push_descriptor(provider, caps, ext);
        check_KHR_ray_tracing_maintenance1(provider, caps, ext);
        check_KHR_ray_tracing_pipeline(provider, caps, ext);
        check_KHR_sampler_ycbcr_conversion(provider, caps, ext);
        check_KHR_shared_presentable_image(provider, caps, ext);
        check_KHR_swapchain(provider, caps, ext);
        check_KHR_swapchain_maintenance1(provider, caps, ext);
        check_KHR_synchronization2(provider, caps, ext);
        check_KHR_timeline_semaphore(provider, caps, ext);
        check_KHR_video_decode_queue(provider, caps, ext);
        check_KHR_video_encode_queue(provider, caps, ext);
        check_KHR_video_queue(provider, caps, ext);
        check_NV_clip_space_w_scaling(provider, caps, ext);
        check_NV_cluster_acceleration_structure(provider, caps, ext);
        check_NV_compute_occupancy_priority(provider, caps, ext);
        check_NV_cooperative_vector(provider, caps, ext);
        check_NV_copy_memory_indirect(provider, caps, ext);
        check_NV_cuda_kernel_launch(provider, caps, ext);
        check_NV_device_diagnostic_checkpoints(provider, caps, ext);
        check_NV_device_generated_commands(provider, caps, ext);
        check_NV_device_generated_commands_compute(provider, caps, ext);
        check_NV_external_compute_queue(provider, caps, ext);
        check_NV_external_memory_rdma(provider, caps, ext);
        check_NV_external_memory_win32(provider, caps, ext);
        check_NV_fragment_shading_rate_enums(provider, caps, ext);
        check_NV_internal_handle(provider, caps, ext);
        check_NV_low_latency(provider, caps, ext);
        check_NV_low_latency2(provider, caps, ext);
        check_NV_memory_decompression(provider, caps, ext);
        check_NV_mesh_shader(provider, caps, ext);
        check_NV_optical_flow(provider, caps, ext);
        check_NV_partitioned_acceleration_structure(provider, caps, ext);
        check_NV_ray_tracing(provider, caps, ext);
        check_NV_scissor_exclusive(provider, caps, ext);
        check_NV_shading_rate_image(provider, caps, ext);
        check_NVX_binary_import(provider, caps, ext);
        check_NVX_image_view_handle(provider, caps, ext);
        check_QCOM_queue_perf_hint(provider, caps, ext);
        check_QCOM_tile_memory_heap(provider, caps, ext);
        check_QCOM_tile_properties(provider, caps, ext);
        check_QCOM_tile_shading(provider, caps, ext);
        check_VALVE_descriptor_set_host_mapping(provider, caps, ext);

        vkGetDeviceProcAddr = caps[0];
        vkDestroyDevice = caps[1];
        vkGetDeviceQueue = caps[2];
        vkQueueSubmit = caps[3];
        vkQueueWaitIdle = caps[4];
        vkDeviceWaitIdle = caps[5];
        vkAllocateMemory = caps[6];
        vkFreeMemory = caps[7];
        vkMapMemory = caps[8];
        vkUnmapMemory = caps[9];
        vkFlushMappedMemoryRanges = caps[10];
        vkInvalidateMappedMemoryRanges = caps[11];
        vkGetDeviceMemoryCommitment = caps[12];
        vkBindBufferMemory = caps[13];
        vkBindImageMemory = caps[14];
        vkGetBufferMemoryRequirements = caps[15];
        vkGetImageMemoryRequirements = caps[16];
        vkGetImageSparseMemoryRequirements = caps[17];
        vkQueueBindSparse = caps[18];
        vkCreateFence = caps[19];
        vkDestroyFence = caps[20];
        vkResetFences = caps[21];
        vkGetFenceStatus = caps[22];
        vkWaitForFences = caps[23];
        vkCreateSemaphore = caps[24];
        vkDestroySemaphore = caps[25];
        vkCreateQueryPool = caps[26];
        vkDestroyQueryPool = caps[27];
        vkGetQueryPoolResults = caps[28];
        vkCreateBuffer = caps[29];
        vkDestroyBuffer = caps[30];
        vkCreateImage = caps[31];
        vkDestroyImage = caps[32];
        vkGetImageSubresourceLayout = caps[33];
        vkCreateImageView = caps[34];
        vkDestroyImageView = caps[35];
        vkCreateCommandPool = caps[36];
        vkDestroyCommandPool = caps[37];
        vkResetCommandPool = caps[38];
        vkAllocateCommandBuffers = caps[39];
        vkFreeCommandBuffers = caps[40];
        vkBeginCommandBuffer = caps[41];
        vkEndCommandBuffer = caps[42];
        vkResetCommandBuffer = caps[43];
        vkCmdCopyBuffer = caps[44];
        vkCmdCopyImage = caps[45];
        vkCmdCopyBufferToImage = caps[46];
        vkCmdCopyImageToBuffer = caps[47];
        vkCmdUpdateBuffer = caps[48];
        vkCmdFillBuffer = caps[49];
        vkCmdPipelineBarrier = caps[50];
        vkCmdBeginQuery = caps[51];
        vkCmdEndQuery = caps[52];
        vkCmdResetQueryPool = caps[53];
        vkCmdWriteTimestamp = caps[54];
        vkCmdCopyQueryPoolResults = caps[55];
        vkCmdExecuteCommands = caps[56];
        vkCreateEvent = caps[57];
        vkDestroyEvent = caps[58];
        vkGetEventStatus = caps[59];
        vkSetEvent = caps[60];
        vkResetEvent = caps[61];
        vkCreateBufferView = caps[62];
        vkDestroyBufferView = caps[63];
        vkCreateShaderModule = caps[64];
        vkDestroyShaderModule = caps[65];
        vkCreatePipelineCache = caps[66];
        vkDestroyPipelineCache = caps[67];
        vkGetPipelineCacheData = caps[68];
        vkMergePipelineCaches = caps[69];
        vkCreateComputePipelines = caps[70];
        vkDestroyPipeline = caps[71];
        vkCreatePipelineLayout = caps[72];
        vkDestroyPipelineLayout = caps[73];
        vkCreateSampler = caps[74];
        vkDestroySampler = caps[75];
        vkCreateDescriptorSetLayout = caps[76];
        vkDestroyDescriptorSetLayout = caps[77];
        vkCreateDescriptorPool = caps[78];
        vkDestroyDescriptorPool = caps[79];
        vkResetDescriptorPool = caps[80];
        vkAllocateDescriptorSets = caps[81];
        vkFreeDescriptorSets = caps[82];
        vkUpdateDescriptorSets = caps[83];
        vkCmdBindPipeline = caps[84];
        vkCmdBindDescriptorSets = caps[85];
        vkCmdClearColorImage = caps[86];
        vkCmdDispatch = caps[87];
        vkCmdDispatchIndirect = caps[88];
        vkCmdSetEvent = caps[89];
        vkCmdResetEvent = caps[90];
        vkCmdWaitEvents = caps[91];
        vkCmdPushConstants = caps[92];
        vkCreateGraphicsPipelines = caps[93];
        vkCreateFramebuffer = caps[94];
        vkDestroyFramebuffer = caps[95];
        vkCreateRenderPass = caps[96];
        vkDestroyRenderPass = caps[97];
        vkGetRenderAreaGranularity = caps[98];
        vkCmdSetViewport = caps[99];
        vkCmdSetScissor = caps[100];
        vkCmdSetLineWidth = caps[101];
        vkCmdSetDepthBias = caps[102];
        vkCmdSetBlendConstants = caps[103];
        vkCmdSetDepthBounds = caps[104];
        vkCmdSetStencilCompareMask = caps[105];
        vkCmdSetStencilWriteMask = caps[106];
        vkCmdSetStencilReference = caps[107];
        vkCmdBindIndexBuffer = caps[108];
        vkCmdBindVertexBuffers = caps[109];
        vkCmdDraw = caps[110];
        vkCmdDrawIndexed = caps[111];
        vkCmdDrawIndirect = caps[112];
        vkCmdDrawIndexedIndirect = caps[113];
        vkCmdBlitImage = caps[114];
        vkCmdClearDepthStencilImage = caps[115];
        vkCmdClearAttachments = caps[116];
        vkCmdResolveImage = caps[117];
        vkCmdBeginRenderPass = caps[118];
        vkCmdNextSubpass = caps[119];
        vkCmdEndRenderPass = caps[120];
        vkBindBufferMemory2 = caps[121];
        vkBindImageMemory2 = caps[122];
        vkGetDeviceGroupPeerMemoryFeatures = caps[123];
        vkCmdSetDeviceMask = caps[124];
        vkGetImageMemoryRequirements2 = caps[125];
        vkGetBufferMemoryRequirements2 = caps[126];
        vkGetImageSparseMemoryRequirements2 = caps[127];
        vkTrimCommandPool = caps[128];
        vkGetDeviceQueue2 = caps[129];
        vkCmdDispatchBase = caps[130];
        vkCreateDescriptorUpdateTemplate = caps[131];
        vkDestroyDescriptorUpdateTemplate = caps[132];
        vkUpdateDescriptorSetWithTemplate = caps[133];
        vkGetDescriptorSetLayoutSupport = caps[134];
        vkCreateSamplerYcbcrConversion = caps[135];
        vkDestroySamplerYcbcrConversion = caps[136];
        vkResetQueryPool = caps[137];
        vkGetSemaphoreCounterValue = caps[138];
        vkWaitSemaphores = caps[139];
        vkSignalSemaphore = caps[140];
        vkGetBufferDeviceAddress = caps[141];
        vkGetBufferOpaqueCaptureAddress = caps[142];
        vkGetDeviceMemoryOpaqueCaptureAddress = caps[143];
        vkCmdDrawIndirectCount = caps[144];
        vkCmdDrawIndexedIndirectCount = caps[145];
        vkCreateRenderPass2 = caps[146];
        vkCmdBeginRenderPass2 = caps[147];
        vkCmdNextSubpass2 = caps[148];
        vkCmdEndRenderPass2 = caps[149];
        vkCreatePrivateDataSlot = caps[150];
        vkDestroyPrivateDataSlot = caps[151];
        vkSetPrivateData = caps[152];
        vkGetPrivateData = caps[153];
        vkCmdPipelineBarrier2 = caps[154];
        vkCmdWriteTimestamp2 = caps[155];
        vkQueueSubmit2 = caps[156];
        vkCmdCopyBuffer2 = caps[157];
        vkCmdCopyImage2 = caps[158];
        vkCmdCopyBufferToImage2 = caps[159];
        vkCmdCopyImageToBuffer2 = caps[160];
        vkGetDeviceBufferMemoryRequirements = caps[161];
        vkGetDeviceImageMemoryRequirements = caps[162];
        vkGetDeviceImageSparseMemoryRequirements = caps[163];
        vkCmdSetEvent2 = caps[164];
        vkCmdResetEvent2 = caps[165];
        vkCmdWaitEvents2 = caps[166];
        vkCmdBlitImage2 = caps[167];
        vkCmdResolveImage2 = caps[168];
        vkCmdBeginRendering = caps[169];
        vkCmdEndRendering = caps[170];
        vkCmdSetCullMode = caps[171];
        vkCmdSetFrontFace = caps[172];
        vkCmdSetPrimitiveTopology = caps[173];
        vkCmdSetViewportWithCount = caps[174];
        vkCmdSetScissorWithCount = caps[175];
        vkCmdBindVertexBuffers2 = caps[176];
        vkCmdSetDepthTestEnable = caps[177];
        vkCmdSetDepthWriteEnable = caps[178];
        vkCmdSetDepthCompareOp = caps[179];
        vkCmdSetDepthBoundsTestEnable = caps[180];
        vkCmdSetStencilTestEnable = caps[181];
        vkCmdSetStencilOp = caps[182];
        vkCmdSetRasterizerDiscardEnable = caps[183];
        vkCmdSetDepthBiasEnable = caps[184];
        vkCmdSetPrimitiveRestartEnable = caps[185];
        vkMapMemory2 = caps[186];
        vkUnmapMemory2 = caps[187];
        vkGetDeviceImageSubresourceLayout = caps[188];
        vkGetImageSubresourceLayout2 = caps[189];
        vkCopyMemoryToImage = caps[190];
        vkCopyImageToMemory = caps[191];
        vkCopyImageToImage = caps[192];
        vkTransitionImageLayout = caps[193];
        vkCmdPushDescriptorSet = caps[194];
        vkCmdPushDescriptorSetWithTemplate = caps[195];
        vkCmdBindDescriptorSets2 = caps[196];
        vkCmdPushConstants2 = caps[197];
        vkCmdPushDescriptorSet2 = caps[198];
        vkCmdPushDescriptorSetWithTemplate2 = caps[199];
        vkCmdSetLineStipple = caps[200];
        vkCmdBindIndexBuffer2 = caps[201];
        vkGetRenderingAreaGranularity = caps[202];
        vkCmdSetRenderingAttachmentLocations = caps[203];
        vkCmdSetRenderingInputAttachmentIndices = caps[204];
        vkAntiLagUpdateAMD = caps[205];
        vkCmdWriteBufferMarkerAMD = caps[206];
        vkCmdWriteBufferMarker2AMD = caps[207];
        vkSetLocalDimmingAMD = caps[208];
        vkCmdDrawIndirectCountAMD = caps[209];
        vkCmdDrawIndexedIndirectCountAMD = caps[210];
        vkCreateGpaSessionAMD = caps[211];
        vkDestroyGpaSessionAMD = caps[212];
        vkSetGpaDeviceClockModeAMD = caps[213];
        vkGetGpaDeviceClockInfoAMD = caps[214];
        vkCmdBeginGpaSessionAMD = caps[215];
        vkCmdEndGpaSessionAMD = caps[216];
        vkCmdBeginGpaSampleAMD = caps[217];
        vkCmdEndGpaSampleAMD = caps[218];
        vkGetGpaSessionStatusAMD = caps[219];
        vkGetGpaSessionResultsAMD = caps[220];
        vkResetGpaSessionAMD = caps[221];
        vkCmdCopyGpaSessionResultsAMD = caps[222];
        vkGetShaderInfoAMD = caps[223];
        vkCreateExecutionGraphPipelinesAMDX = caps[224];
        vkGetExecutionGraphPipelineScratchSizeAMDX = caps[225];
        vkGetExecutionGraphPipelineNodeIndexAMDX = caps[226];
        vkCmdInitializeGraphScratchMemoryAMDX = caps[227];
        vkCmdDispatchGraphAMDX = caps[228];
        vkCmdDispatchGraphIndirectAMDX = caps[229];
        vkCmdDispatchGraphIndirectCountAMDX = caps[230];
        vkGetAndroidHardwareBufferPropertiesANDROID = caps[231];
        vkGetMemoryAndroidHardwareBufferANDROID = caps[232];
        vkCreateDataGraphPipelinesARM = caps[233];
        vkCreateDataGraphPipelineSessionARM = caps[234];
        vkGetDataGraphPipelineSessionBindPointRequirementsARM = caps[235];
        vkGetDataGraphPipelineSessionMemoryRequirementsARM = caps[236];
        vkBindDataGraphPipelineSessionMemoryARM = caps[237];
        vkDestroyDataGraphPipelineSessionARM = caps[238];
        vkCmdDispatchDataGraphARM = caps[239];
        vkGetDataGraphPipelineAvailablePropertiesARM = caps[240];
        vkGetDataGraphPipelinePropertiesARM = caps[241];
        vkCmdSetDispatchParametersARM = caps[242];
        vkCreateShaderInstrumentationARM = caps[243];
        vkDestroyShaderInstrumentationARM = caps[244];
        vkCmdBeginShaderInstrumentationARM = caps[245];
        vkCmdEndShaderInstrumentationARM = caps[246];
        vkGetShaderInstrumentationValuesARM = caps[247];
        vkClearShaderInstrumentationMetricsARM = caps[248];
        vkCreateTensorARM = caps[249];
        vkDestroyTensorARM = caps[250];
        vkCreateTensorViewARM = caps[251];
        vkDestroyTensorViewARM = caps[252];
        vkGetTensorMemoryRequirementsARM = caps[253];
        vkBindTensorMemoryARM = caps[254];
        vkGetDeviceTensorMemoryRequirementsARM = caps[255];
        vkCmdCopyTensorARM = caps[256];
        vkGetTensorOpaqueCaptureDescriptorDataARM = caps[257];
        vkGetTensorViewOpaqueCaptureDescriptorDataARM = caps[258];
        vkCmdSetAttachmentFeedbackLoopEnableEXT = caps[259];
        vkGetBufferDeviceAddressEXT = caps[260];
        vkGetCalibratedTimestampsEXT = caps[261];
        vkCmdSetColorWriteEnableEXT = caps[262];
        vkCmdBeginConditionalRenderingEXT = caps[263];
        vkCmdEndConditionalRenderingEXT = caps[264];
        vkConvertCooperativeVectorMatrixEXT = caps[265];
        vkCmdConvertCooperativeVectorMatrixEXT = caps[266];
        vkCmdBeginCustomResolveEXT = caps[267];
        vkDebugMarkerSetObjectTagEXT = caps[268];
        vkDebugMarkerSetObjectNameEXT = caps[269];
        vkCmdDebugMarkerBeginEXT = caps[270];
        vkCmdDebugMarkerEndEXT = caps[271];
        vkCmdDebugMarkerInsertEXT = caps[272];
        vkCmdSetDepthBias2EXT = caps[273];
        vkCmdSetDepthClampRangeEXT = caps[274];
        vkGetDescriptorSetLayoutSizeEXT = caps[275];
        vkGetDescriptorSetLayoutBindingOffsetEXT = caps[276];
        vkGetDescriptorEXT = caps[277];
        vkCmdBindDescriptorBuffersEXT = caps[278];
        vkCmdSetDescriptorBufferOffsetsEXT = caps[279];
        vkCmdBindDescriptorBufferEmbeddedSamplersEXT = caps[280];
        vkGetBufferOpaqueCaptureDescriptorDataEXT = caps[281];
        vkGetImageOpaqueCaptureDescriptorDataEXT = caps[282];
        vkGetImageViewOpaqueCaptureDescriptorDataEXT = caps[283];
        vkGetSamplerOpaqueCaptureDescriptorDataEXT = caps[284];
        vkGetAccelerationStructureOpaqueCaptureDescriptorDataEXT = caps[285];
        vkWriteSamplerDescriptorsEXT = caps[286];
        vkWriteResourceDescriptorsEXT = caps[287];
        vkCmdBindSamplerHeapEXT = caps[288];
        vkCmdBindResourceHeapEXT = caps[289];
        vkCmdPushDataEXT = caps[290];
        vkGetImageOpaqueCaptureDataEXT = caps[291];
        vkRegisterCustomBorderColorEXT = caps[292];
        vkUnregisterCustomBorderColorEXT = caps[293];
        vkGetTensorOpaqueCaptureDataARM = caps[294];
        vkGetDeviceFaultInfoEXT = caps[295];
        vkGetGeneratedCommandsMemoryRequirementsEXT = caps[296];
        vkCmdPreprocessGeneratedCommandsEXT = caps[297];
        vkCmdExecuteGeneratedCommandsEXT = caps[298];
        vkCreateIndirectCommandsLayoutEXT = caps[299];
        vkDestroyIndirectCommandsLayoutEXT = caps[300];
        vkCreateIndirectExecutionSetEXT = caps[301];
        vkDestroyIndirectExecutionSetEXT = caps[302];
        vkUpdateIndirectExecutionSetPipelineEXT = caps[303];
        vkUpdateIndirectExecutionSetShaderEXT = caps[304];
        vkCmdSetDiscardRectangleEXT = caps[305];
        vkCmdSetDiscardRectangleEnableEXT = caps[306];
        vkCmdSetDiscardRectangleModeEXT = caps[307];
        vkDisplayPowerControlEXT = caps[308];
        vkRegisterDeviceEventEXT = caps[309];
        vkRegisterDisplayEventEXT = caps[310];
        vkGetSwapchainCounterEXT = caps[311];
        vkCmdSetCullModeEXT = caps[312];
        vkCmdSetFrontFaceEXT = caps[313];
        vkCmdSetPrimitiveTopologyEXT = caps[314];
        vkCmdSetViewportWithCountEXT = caps[315];
        vkCmdSetScissorWithCountEXT = caps[316];
        vkCmdBindVertexBuffers2EXT = caps[317];
        vkCmdSetDepthTestEnableEXT = caps[318];
        vkCmdSetDepthWriteEnableEXT = caps[319];
        vkCmdSetDepthCompareOpEXT = caps[320];
        vkCmdSetDepthBoundsTestEnableEXT = caps[321];
        vkCmdSetStencilTestEnableEXT = caps[322];
        vkCmdSetStencilOpEXT = caps[323];
        vkCmdSetPatchControlPointsEXT = caps[324];
        vkCmdSetRasterizerDiscardEnableEXT = caps[325];
        vkCmdSetDepthBiasEnableEXT = caps[326];
        vkCmdSetLogicOpEXT = caps[327];
        vkCmdSetPrimitiveRestartEnableEXT = caps[328];
        vkCmdSetDepthClampEnableEXT = caps[329];
        vkCmdSetPolygonModeEXT = caps[330];
        vkCmdSetRasterizationSamplesEXT = caps[331];
        vkCmdSetSampleMaskEXT = caps[332];
        vkCmdSetAlphaToCoverageEnableEXT = caps[333];
        vkCmdSetAlphaToOneEnableEXT = caps[334];
        vkCmdSetLogicOpEnableEXT = caps[335];
        vkCmdSetColorBlendEnableEXT = caps[336];
        vkCmdSetColorBlendEquationEXT = caps[337];
        vkCmdSetColorWriteMaskEXT = caps[338];
        vkCmdSetTessellationDomainOriginEXT = caps[339];
        vkCmdSetRasterizationStreamEXT = caps[340];
        vkCmdSetConservativeRasterizationModeEXT = caps[341];
        vkCmdSetExtraPrimitiveOverestimationSizeEXT = caps[342];
        vkCmdSetDepthClipEnableEXT = caps[343];
        vkCmdSetSampleLocationsEnableEXT = caps[344];
        vkCmdSetColorBlendAdvancedEXT = caps[345];
        vkCmdSetProvokingVertexModeEXT = caps[346];
        vkCmdSetLineRasterizationModeEXT = caps[347];
        vkCmdSetLineStippleEnableEXT = caps[348];
        vkCmdSetDepthClipNegativeOneToOneEXT = caps[349];
        vkCmdSetViewportWScalingEnableNV = caps[350];
        vkCmdSetViewportSwizzleNV = caps[351];
        vkCmdSetCoverageToColorEnableNV = caps[352];
        vkCmdSetCoverageToColorLocationNV = caps[353];
        vkCmdSetCoverageModulationModeNV = caps[354];
        vkCmdSetCoverageModulationTableEnableNV = caps[355];
        vkCmdSetCoverageModulationTableNV = caps[356];
        vkCmdSetShadingRateImageEnableNV = caps[357];
        vkCmdSetRepresentativeFragmentTestEnableNV = caps[358];
        vkCmdSetCoverageReductionModeNV = caps[359];
        vkGetMemoryHostPointerPropertiesEXT = caps[360];
        vkGetMemoryMetalHandleEXT = caps[361];
        vkGetMemoryMetalHandlePropertiesEXT = caps[362];
        vkCmdEndRendering2EXT = caps[363];
        vkAcquireFullScreenExclusiveModeEXT = caps[364];
        vkReleaseFullScreenExclusiveModeEXT = caps[365];
        vkGetDeviceGroupSurfacePresentModes2EXT = caps[366];
        vkSetHdrMetadataEXT = caps[367];
        vkCopyMemoryToImageEXT = caps[368];
        vkCopyImageToMemoryEXT = caps[369];
        vkCopyImageToImageEXT = caps[370];
        vkTransitionImageLayoutEXT = caps[371];
        vkGetImageSubresourceLayout2EXT = caps[372];
        vkResetQueryPoolEXT = caps[373];
        vkGetImageDrmFormatModifierPropertiesEXT = caps[374];
        vkCmdSetLineStippleEXT = caps[375];
        vkCmdDecompressMemoryEXT = caps[376];
        vkCmdDecompressMemoryIndirectCountEXT = caps[377];
        vkCmdDrawMeshTasksEXT = caps[378];
        vkCmdDrawMeshTasksIndirectEXT = caps[379];
        vkCmdDrawMeshTasksIndirectCountEXT = caps[380];
        vkExportMetalObjectsEXT = caps[381];
        vkCmdDrawMultiEXT = caps[382];
        vkCmdDrawMultiIndexedEXT = caps[383];
        vkCreateMicromapEXT = caps[384];
        vkDestroyMicromapEXT = caps[385];
        vkCmdBuildMicromapsEXT = caps[386];
        vkBuildMicromapsEXT = caps[387];
        vkCopyMicromapEXT = caps[388];
        vkCopyMicromapToMemoryEXT = caps[389];
        vkCopyMemoryToMicromapEXT = caps[390];
        vkWriteMicromapsPropertiesEXT = caps[391];
        vkCmdCopyMicromapEXT = caps[392];
        vkCmdCopyMicromapToMemoryEXT = caps[393];
        vkCmdCopyMemoryToMicromapEXT = caps[394];
        vkCmdWriteMicromapsPropertiesEXT = caps[395];
        vkGetDeviceMicromapCompatibilityEXT = caps[396];
        vkGetMicromapBuildSizesEXT = caps[397];
        vkSetDeviceMemoryPriorityEXT = caps[398];
        vkGetPipelinePropertiesEXT = caps[399];
        vkSetSwapchainPresentTimingQueueSizeEXT = caps[400];
        vkGetSwapchainTimingPropertiesEXT = caps[401];
        vkGetSwapchainTimeDomainPropertiesEXT = caps[402];
        vkGetPastPresentationTimingEXT = caps[403];
        vkCmdSetPrimitiveRestartIndexEXT = caps[404];
        vkCreatePrivateDataSlotEXT = caps[405];
        vkDestroyPrivateDataSlotEXT = caps[406];
        vkSetPrivateDataEXT = caps[407];
        vkGetPrivateDataEXT = caps[408];
        vkCmdSetSampleLocationsEXT = caps[409];
        vkGetShaderModuleIdentifierEXT = caps[410];
        vkGetShaderModuleCreateInfoIdentifierEXT = caps[411];
        vkCreateShadersEXT = caps[412];
        vkDestroyShaderEXT = caps[413];
        vkGetShaderBinaryDataEXT = caps[414];
        vkCmdBindShadersEXT = caps[415];
        vkCmdSetVertexInputEXT = caps[416];
        vkReleaseSwapchainImagesEXT = caps[417];
        vkCmdBindTransformFeedbackBuffersEXT = caps[418];
        vkCmdBeginTransformFeedbackEXT = caps[419];
        vkCmdEndTransformFeedbackEXT = caps[420];
        vkCmdBeginQueryIndexedEXT = caps[421];
        vkCmdEndQueryIndexedEXT = caps[422];
        vkCmdDrawIndirectByteCountEXT = caps[423];
        vkCreateValidationCacheEXT = caps[424];
        vkDestroyValidationCacheEXT = caps[425];
        vkMergeValidationCachesEXT = caps[426];
        vkGetValidationCacheDataEXT = caps[427];
        vkGetRefreshCycleDurationGOOGLE = caps[428];
        vkGetPastPresentationTimingGOOGLE = caps[429];
        vkCmdDrawClusterHUAWEI = caps[430];
        vkCmdDrawClusterIndirectHUAWEI = caps[431];
        vkCmdBindInvocationMaskHUAWEI = caps[432];
        vkGetDeviceSubpassShadingMaxWorkgroupSizeHUAWEI = caps[433];
        vkCmdSubpassShadingHUAWEI = caps[434];
        vkInitializePerformanceApiINTEL = caps[435];
        vkUninitializePerformanceApiINTEL = caps[436];
        vkCmdSetPerformanceMarkerINTEL = caps[437];
        vkCmdSetPerformanceStreamMarkerINTEL = caps[438];
        vkCmdSetPerformanceOverrideINTEL = caps[439];
        vkAcquirePerformanceConfigurationINTEL = caps[440];
        vkReleasePerformanceConfigurationINTEL = caps[441];
        vkQueueSetPerformanceConfigurationINTEL = caps[442];
        vkGetPerformanceParameterINTEL = caps[443];
        vkCreateAccelerationStructureKHR = caps[444];
        vkDestroyAccelerationStructureKHR = caps[445];
        vkCmdBuildAccelerationStructuresKHR = caps[446];
        vkCmdBuildAccelerationStructuresIndirectKHR = caps[447];
        vkBuildAccelerationStructuresKHR = caps[448];
        vkCopyAccelerationStructureKHR = caps[449];
        vkCopyAccelerationStructureToMemoryKHR = caps[450];
        vkCopyMemoryToAccelerationStructureKHR = caps[451];
        vkWriteAccelerationStructuresPropertiesKHR = caps[452];
        vkCmdCopyAccelerationStructureKHR = caps[453];
        vkCmdCopyAccelerationStructureToMemoryKHR = caps[454];
        vkCmdCopyMemoryToAccelerationStructureKHR = caps[455];
        vkGetAccelerationStructureDeviceAddressKHR = caps[456];
        vkCmdWriteAccelerationStructuresPropertiesKHR = caps[457];
        vkGetDeviceAccelerationStructureCompatibilityKHR = caps[458];
        vkGetAccelerationStructureBuildSizesKHR = caps[459];
        vkBindBufferMemory2KHR = caps[460];
        vkBindImageMemory2KHR = caps[461];
        vkGetBufferDeviceAddressKHR = caps[462];
        vkGetBufferOpaqueCaptureAddressKHR = caps[463];
        vkGetDeviceMemoryOpaqueCaptureAddressKHR = caps[464];
        vkGetCalibratedTimestampsKHR = caps[465];
        vkCmdCopyBuffer2KHR = caps[466];
        vkCmdCopyImage2KHR = caps[467];
        vkCmdCopyBufferToImage2KHR = caps[468];
        vkCmdCopyImageToBuffer2KHR = caps[469];
        vkCmdBlitImage2KHR = caps[470];
        vkCmdResolveImage2KHR = caps[471];
        vkCmdCopyMemoryIndirectKHR = caps[472];
        vkCmdCopyMemoryToImageIndirectKHR = caps[473];
        vkCreateRenderPass2KHR = caps[474];
        vkCmdBeginRenderPass2KHR = caps[475];
        vkCmdNextSubpass2KHR = caps[476];
        vkCmdEndRenderPass2KHR = caps[477];
        vkCreateDeferredOperationKHR = caps[478];
        vkDestroyDeferredOperationKHR = caps[479];
        vkGetDeferredOperationMaxConcurrencyKHR = caps[480];
        vkGetDeferredOperationResultKHR = caps[481];
        vkDeferredOperationJoinKHR = caps[482];
        vkCreateDescriptorUpdateTemplateKHR = caps[483];
        vkDestroyDescriptorUpdateTemplateKHR = caps[484];
        vkUpdateDescriptorSetWithTemplateKHR = caps[485];
        vkCmdPushDescriptorSetWithTemplateKHR = caps[486];
        vkCmdBindIndexBuffer3KHR = caps[487];
        vkCmdBindVertexBuffers3KHR = caps[488];
        vkCmdDrawIndirect2KHR = caps[489];
        vkCmdDrawIndexedIndirect2KHR = caps[490];
        vkCmdDispatchIndirect2KHR = caps[491];
        vkCmdCopyMemoryKHR = caps[492];
        vkCmdCopyMemoryToImageKHR = caps[493];
        vkCmdCopyImageToMemoryKHR = caps[494];
        vkCmdUpdateMemoryKHR = caps[495];
        vkCmdFillMemoryKHR = caps[496];
        vkCmdCopyQueryPoolResultsToMemoryKHR = caps[497];
        vkCmdDrawIndirectCount2KHR = caps[498];
        vkCmdDrawIndexedIndirectCount2KHR = caps[499];
        vkCmdBeginConditionalRendering2EXT = caps[500];
        vkCmdBindTransformFeedbackBuffers2EXT = caps[501];
        vkCmdBeginTransformFeedback2EXT = caps[502];
        vkCmdEndTransformFeedback2EXT = caps[503];
        vkCmdDrawIndirectByteCount2EXT = caps[504];
        vkCmdDrawMeshTasksIndirect2EXT = caps[505];
        vkCmdDrawMeshTasksIndirectCount2EXT = caps[506];
        vkCmdWriteMarkerToMemoryAMD = caps[507];
        vkCreateAccelerationStructure2KHR = caps[508];
        vkGetDeviceFaultReportsKHR = caps[509];
        vkGetDeviceFaultDebugInfoKHR = caps[510];
        vkGetDeviceGroupPeerMemoryFeaturesKHR = caps[511];
        vkCmdSetDeviceMaskKHR = caps[512];
        vkCmdDispatchBaseKHR = caps[513];
        vkGetDeviceGroupPresentCapabilitiesKHR = caps[514];
        vkGetDeviceGroupSurfacePresentModesKHR = caps[515];
        vkAcquireNextImage2KHR = caps[516];
        vkCreateSharedSwapchainsKHR = caps[517];
        vkCmdDrawIndirectCountKHR = caps[518];
        vkCmdDrawIndexedIndirectCountKHR = caps[519];
        vkCmdBeginRenderingKHR = caps[520];
        vkCmdEndRenderingKHR = caps[521];
        vkCmdSetRenderingAttachmentLocationsKHR = caps[522];
        vkCmdSetRenderingInputAttachmentIndicesKHR = caps[523];
        vkImportFenceFdKHR = caps[524];
        vkGetFenceFdKHR = caps[525];
        vkImportFenceWin32HandleKHR = caps[526];
        vkGetFenceWin32HandleKHR = caps[527];
        vkGetMemoryFdKHR = caps[528];
        vkGetMemoryFdPropertiesKHR = caps[529];
        vkGetMemoryWin32HandleKHR = caps[530];
        vkGetMemoryWin32HandlePropertiesKHR = caps[531];
        vkImportSemaphoreFdKHR = caps[532];
        vkGetSemaphoreFdKHR = caps[533];
        vkImportSemaphoreWin32HandleKHR = caps[534];
        vkGetSemaphoreWin32HandleKHR = caps[535];
        vkCmdSetFragmentShadingRateKHR = caps[536];
        vkGetImageMemoryRequirements2KHR = caps[537];
        vkGetBufferMemoryRequirements2KHR = caps[538];
        vkGetImageSparseMemoryRequirements2KHR = caps[539];
        vkCmdSetLineStippleKHR = caps[540];
        vkTrimCommandPoolKHR = caps[541];
        vkCmdEndRendering2KHR = caps[542];
        vkGetDescriptorSetLayoutSupportKHR = caps[543];
        vkGetDeviceBufferMemoryRequirementsKHR = caps[544];
        vkGetDeviceImageMemoryRequirementsKHR = caps[545];
        vkGetDeviceImageSparseMemoryRequirementsKHR = caps[546];
        vkCmdBindIndexBuffer2KHR = caps[547];
        vkGetRenderingAreaGranularityKHR = caps[548];
        vkGetDeviceImageSubresourceLayoutKHR = caps[549];
        vkGetImageSubresourceLayout2KHR = caps[550];
        vkCmdBindDescriptorSets2KHR = caps[551];
        vkCmdPushConstants2KHR = caps[552];
        vkCmdPushDescriptorSet2KHR = caps[553];
        vkCmdPushDescriptorSetWithTemplate2KHR = caps[554];
        vkCmdSetDescriptorBufferOffsets2EXT = caps[555];
        vkCmdBindDescriptorBufferEmbeddedSamplers2EXT = caps[556];
        vkMapMemory2KHR = caps[557];
        vkUnmapMemory2KHR = caps[558];
        vkAcquireProfilingLockKHR = caps[559];
        vkReleaseProfilingLockKHR = caps[560];
        vkCreatePipelineBinariesKHR = caps[561];
        vkDestroyPipelineBinaryKHR = caps[562];
        vkGetPipelineKeyKHR = caps[563];
        vkGetPipelineBinaryDataKHR = caps[564];
        vkReleaseCapturedPipelineDataKHR = caps[565];
        vkGetPipelineExecutablePropertiesKHR = caps[566];
        vkGetPipelineExecutableStatisticsKHR = caps[567];
        vkGetPipelineExecutableInternalRepresentationsKHR = caps[568];
        vkWaitForPresentKHR = caps[569];
        vkWaitForPresent2KHR = caps[570];
        vkCmdPushDescriptorSetKHR = caps[571];
        vkCmdTraceRaysIndirect2KHR = caps[572];
        vkCmdTraceRaysKHR = caps[573];
        vkCreateRayTracingPipelinesKHR = caps[574];
        vkGetRayTracingShaderGroupHandlesKHR = caps[575];
        vkGetRayTracingCaptureReplayShaderGroupHandlesKHR = caps[576];
        vkCmdTraceRaysIndirectKHR = caps[577];
        vkGetRayTracingShaderGroupStackSizeKHR = caps[578];
        vkCmdSetRayTracingPipelineStackSizeKHR = caps[579];
        vkCreateSamplerYcbcrConversionKHR = caps[580];
        vkDestroySamplerYcbcrConversionKHR = caps[581];
        vkGetSwapchainStatusKHR = caps[582];
        vkCreateSwapchainKHR = caps[583];
        vkDestroySwapchainKHR = caps[584];
        vkGetSwapchainImagesKHR = caps[585];
        vkAcquireNextImageKHR = caps[586];
        vkQueuePresentKHR = caps[587];
        vkReleaseSwapchainImagesKHR = caps[588];
        vkCmdSetEvent2KHR = caps[589];
        vkCmdResetEvent2KHR = caps[590];
        vkCmdWaitEvents2KHR = caps[591];
        vkCmdPipelineBarrier2KHR = caps[592];
        vkCmdWriteTimestamp2KHR = caps[593];
        vkQueueSubmit2KHR = caps[594];
        vkGetSemaphoreCounterValueKHR = caps[595];
        vkWaitSemaphoresKHR = caps[596];
        vkSignalSemaphoreKHR = caps[597];
        vkCmdDecodeVideoKHR = caps[598];
        vkGetEncodedVideoSessionParametersKHR = caps[599];
        vkCmdEncodeVideoKHR = caps[600];
        vkCreateVideoSessionKHR = caps[601];
        vkDestroyVideoSessionKHR = caps[602];
        vkGetVideoSessionMemoryRequirementsKHR = caps[603];
        vkBindVideoSessionMemoryKHR = caps[604];
        vkCreateVideoSessionParametersKHR = caps[605];
        vkUpdateVideoSessionParametersKHR = caps[606];
        vkDestroyVideoSessionParametersKHR = caps[607];
        vkCmdBeginVideoCodingKHR = caps[608];
        vkCmdEndVideoCodingKHR = caps[609];
        vkCmdControlVideoCodingKHR = caps[610];
        vkCmdSetViewportWScalingNV = caps[611];
        vkGetClusterAccelerationStructureBuildSizesNV = caps[612];
        vkCmdBuildClusterAccelerationStructureIndirectNV = caps[613];
        vkCmdSetComputeOccupancyPriorityNV = caps[614];
        vkConvertCooperativeVectorMatrixNV = caps[615];
        vkCmdConvertCooperativeVectorMatrixNV = caps[616];
        vkCmdCopyMemoryIndirectNV = caps[617];
        vkCmdCopyMemoryToImageIndirectNV = caps[618];
        vkCreateCudaModuleNV = caps[619];
        vkGetCudaModuleCacheNV = caps[620];
        vkCreateCudaFunctionNV = caps[621];
        vkDestroyCudaModuleNV = caps[622];
        vkDestroyCudaFunctionNV = caps[623];
        vkCmdCudaLaunchKernelNV = caps[624];
        vkCmdSetCheckpointNV = caps[625];
        vkGetQueueCheckpointDataNV = caps[626];
        vkGetQueueCheckpointData2NV = caps[627];
        vkGetGeneratedCommandsMemoryRequirementsNV = caps[628];
        vkCmdPreprocessGeneratedCommandsNV = caps[629];
        vkCmdExecuteGeneratedCommandsNV = caps[630];
        vkCmdBindPipelineShaderGroupNV = caps[631];
        vkCreateIndirectCommandsLayoutNV = caps[632];
        vkDestroyIndirectCommandsLayoutNV = caps[633];
        vkGetPipelineIndirectMemoryRequirementsNV = caps[634];
        vkCmdUpdatePipelineIndirectBufferNV = caps[635];
        vkGetPipelineIndirectDeviceAddressNV = caps[636];
        vkCreateExternalComputeQueueNV = caps[637];
        vkDestroyExternalComputeQueueNV = caps[638];
        vkGetExternalComputeQueueDataNV = caps[639];
        vkGetMemoryRemoteAddressNV = caps[640];
        vkGetMemoryWin32HandleNV = caps[641];
        vkCmdSetFragmentShadingRateEnumNV = caps[642];
        vkGetDeviceInternalHandleNV = caps[643];
        vkGetQueueInternalHandleNV = caps[644];
        vkGetCommandBufferInternalHandleNV = caps[645];
        vkSetLatencySleepModeLegacyNV = caps[646];
        vkLatencySleepLegacyNV = caps[647];
        vkSetLatencyMarkerLegacyNV = caps[648];
        vkGetLatencyTimingsLegacyNV = caps[649];
        vkQueueNotifyOutOfBandLegacyNV = caps[650];
        vkGetSleepStatusLegacyNV = caps[651];
        vkShutdownLatencyDeviceLegacyNV = caps[652];
        vkSetLatencySleepModeNV = caps[653];
        vkLatencySleepNV = caps[654];
        vkSetLatencyMarkerNV = caps[655];
        vkGetLatencyTimingsNV = caps[656];
        vkQueueNotifyOutOfBandNV = caps[657];
        vkCmdDecompressMemoryNV = caps[658];
        vkCmdDecompressMemoryIndirectCountNV = caps[659];
        vkCmdDrawMeshTasksNV = caps[660];
        vkCmdDrawMeshTasksIndirectNV = caps[661];
        vkCmdDrawMeshTasksIndirectCountNV = caps[662];
        vkCreateOpticalFlowSessionNV = caps[663];
        vkDestroyOpticalFlowSessionNV = caps[664];
        vkBindOpticalFlowSessionImageNV = caps[665];
        vkCmdOpticalFlowExecuteNV = caps[666];
        vkGetPartitionedAccelerationStructuresBuildSizesNV = caps[667];
        vkCmdBuildPartitionedAccelerationStructuresNV = caps[668];
        vkCreateAccelerationStructureNV = caps[669];
        vkDestroyAccelerationStructureNV = caps[670];
        vkGetAccelerationStructureMemoryRequirementsNV = caps[671];
        vkBindAccelerationStructureMemoryNV = caps[672];
        vkCmdBuildAccelerationStructureNV = caps[673];
        vkCmdCopyAccelerationStructureNV = caps[674];
        vkCmdTraceRaysNV = caps[675];
        vkCreateRayTracingPipelinesNV = caps[676];
        vkGetRayTracingShaderGroupHandlesNV = caps[677];
        vkGetAccelerationStructureHandleNV = caps[678];
        vkCmdWriteAccelerationStructuresPropertiesNV = caps[679];
        vkCompileDeferredNV = caps[680];
        vkCmdSetExclusiveScissorEnableNV = caps[681];
        vkCmdSetExclusiveScissorNV = caps[682];
        vkCmdBindShadingRateImageNV = caps[683];
        vkCmdSetViewportShadingRatePaletteNV = caps[684];
        vkCmdSetCoarseSampleOrderNV = caps[685];
        vkCreateCuModuleNVX = caps[686];
        vkCreateCuFunctionNVX = caps[687];
        vkDestroyCuModuleNVX = caps[688];
        vkDestroyCuFunctionNVX = caps[689];
        vkCmdCuLaunchKernelNVX = caps[690];
        vkGetImageViewHandleNVX = caps[691];
        vkGetImageViewHandle64NVX = caps[692];
        vkGetImageViewAddressNVX = caps[693];
        vkGetDeviceCombinedImageSamplerIndexNVX = caps[694];
        vkQueueSetPerfHintQCOM = caps[695];
        vkCmdBindTileMemoryQCOM = caps[696];
        vkGetFramebufferTilePropertiesQCOM = caps[697];
        vkGetDynamicRenderingTilePropertiesQCOM = caps[698];
        vkCmdDispatchTileQCOM = caps[699];
        vkCmdBeginPerTileExecutionQCOM = caps[700];
        vkCmdEndPerTileExecutionQCOM = caps[701];
        vkGetDescriptorSetLayoutHostMappingInfoVALVE = caps[702];
        vkGetDescriptorSetHostMappingVALVE = caps[703];
    }

    private static void check_VK10(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan10")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38,
            39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75,
            76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109,
            110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120
        },
            "vkGetDeviceProcAddr", "vkDestroyDevice", "vkGetDeviceQueue", "vkQueueSubmit", "vkQueueWaitIdle", "vkDeviceWaitIdle", "vkAllocateMemory",
            "vkFreeMemory", "vkMapMemory", "vkUnmapMemory", "vkFlushMappedMemoryRanges", "vkInvalidateMappedMemoryRanges", "vkGetDeviceMemoryCommitment",
            "vkBindBufferMemory", "vkBindImageMemory", "vkGetBufferMemoryRequirements", "vkGetImageMemoryRequirements", "vkGetImageSparseMemoryRequirements",
            "vkQueueBindSparse", "vkCreateFence", "vkDestroyFence", "vkResetFences", "vkGetFenceStatus", "vkWaitForFences", "vkCreateSemaphore",
            "vkDestroySemaphore", "vkCreateQueryPool", "vkDestroyQueryPool", "vkGetQueryPoolResults", "vkCreateBuffer", "vkDestroyBuffer", "vkCreateImage",
            "vkDestroyImage", "vkGetImageSubresourceLayout", "vkCreateImageView", "vkDestroyImageView", "vkCreateCommandPool", "vkDestroyCommandPool",
            "vkResetCommandPool", "vkAllocateCommandBuffers", "vkFreeCommandBuffers", "vkBeginCommandBuffer", "vkEndCommandBuffer", "vkResetCommandBuffer",
            "vkCmdCopyBuffer", "vkCmdCopyImage", "vkCmdCopyBufferToImage", "vkCmdCopyImageToBuffer", "vkCmdUpdateBuffer", "vkCmdFillBuffer",
            "vkCmdPipelineBarrier", "vkCmdBeginQuery", "vkCmdEndQuery", "vkCmdResetQueryPool", "vkCmdWriteTimestamp", "vkCmdCopyQueryPoolResults",
            "vkCmdExecuteCommands", "vkCreateEvent", "vkDestroyEvent", "vkGetEventStatus", "vkSetEvent", "vkResetEvent", "vkCreateBufferView",
            "vkDestroyBufferView", "vkCreateShaderModule", "vkDestroyShaderModule", "vkCreatePipelineCache", "vkDestroyPipelineCache", "vkGetPipelineCacheData",
            "vkMergePipelineCaches", "vkCreateComputePipelines", "vkDestroyPipeline", "vkCreatePipelineLayout", "vkDestroyPipelineLayout", "vkCreateSampler",
            "vkDestroySampler", "vkCreateDescriptorSetLayout", "vkDestroyDescriptorSetLayout", "vkCreateDescriptorPool", "vkDestroyDescriptorPool",
            "vkResetDescriptorPool", "vkAllocateDescriptorSets", "vkFreeDescriptorSets", "vkUpdateDescriptorSets", "vkCmdBindPipeline",
            "vkCmdBindDescriptorSets", "vkCmdClearColorImage", "vkCmdDispatch", "vkCmdDispatchIndirect", "vkCmdSetEvent", "vkCmdResetEvent", "vkCmdWaitEvents",
            "vkCmdPushConstants", "vkCreateGraphicsPipelines", "vkCreateFramebuffer", "vkDestroyFramebuffer", "vkCreateRenderPass", "vkDestroyRenderPass",
            "vkGetRenderAreaGranularity", "vkCmdSetViewport", "vkCmdSetScissor", "vkCmdSetLineWidth", "vkCmdSetDepthBias", "vkCmdSetBlendConstants",
            "vkCmdSetDepthBounds", "vkCmdSetStencilCompareMask", "vkCmdSetStencilWriteMask", "vkCmdSetStencilReference", "vkCmdBindIndexBuffer",
            "vkCmdBindVertexBuffers", "vkCmdDraw", "vkCmdDrawIndexed", "vkCmdDrawIndirect", "vkCmdDrawIndexedIndirect", "vkCmdBlitImage",
            "vkCmdClearDepthStencilImage", "vkCmdClearAttachments", "vkCmdResolveImage", "vkCmdBeginRenderPass", "vkCmdNextSubpass", "vkCmdEndRenderPass"
        ) || reportMissing("VK", "Vulkan10");
    }

    private static void check_VK11(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan11")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136
        },
            "vkBindBufferMemory2", "vkBindImageMemory2", "vkGetDeviceGroupPeerMemoryFeatures", "vkCmdSetDeviceMask", "vkGetImageMemoryRequirements2",
            "vkGetBufferMemoryRequirements2", "vkGetImageSparseMemoryRequirements2", "vkTrimCommandPool", "vkGetDeviceQueue2", "vkCmdDispatchBase",
            "vkCreateDescriptorUpdateTemplate", "vkDestroyDescriptorUpdateTemplate", "vkUpdateDescriptorSetWithTemplate", "vkGetDescriptorSetLayoutSupport",
            "vkCreateSamplerYcbcrConversion", "vkDestroySamplerYcbcrConversion"
        ) || reportMissing("VK", "Vulkan11");
    }

    private static void check_VK12(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan12")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            137, 138, 139, 140, 141, 142, 143, 144, 145, 146, 147, 148, 149
        },
            "vkResetQueryPool", "vkGetSemaphoreCounterValue", "vkWaitSemaphores", "vkSignalSemaphore", "vkGetBufferDeviceAddress",
            "vkGetBufferOpaqueCaptureAddress", "vkGetDeviceMemoryOpaqueCaptureAddress", "vkCmdDrawIndirectCount", "vkCmdDrawIndexedIndirectCount",
            "vkCreateRenderPass2", "vkCmdBeginRenderPass2", "vkCmdNextSubpass2", "vkCmdEndRenderPass2"
        ) || reportMissing("VK", "Vulkan12");
    }

    private static void check_VK13(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan13")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            150, 151, 152, 153, 154, 155, 156, 157, 158, 159, 160, 161, 162, 163, 164, 165, 166, 167, 168, 169, 170, 171, 172, 173, 174, 175, 176, 177, 178,
            179, 180, 181, 182, 183, 184, 185
        },
            "vkCreatePrivateDataSlot", "vkDestroyPrivateDataSlot", "vkSetPrivateData", "vkGetPrivateData", "vkCmdPipelineBarrier2", "vkCmdWriteTimestamp2",
            "vkQueueSubmit2", "vkCmdCopyBuffer2", "vkCmdCopyImage2", "vkCmdCopyBufferToImage2", "vkCmdCopyImageToBuffer2",
            "vkGetDeviceBufferMemoryRequirements", "vkGetDeviceImageMemoryRequirements", "vkGetDeviceImageSparseMemoryRequirements", "vkCmdSetEvent2",
            "vkCmdResetEvent2", "vkCmdWaitEvents2", "vkCmdBlitImage2", "vkCmdResolveImage2", "vkCmdBeginRendering", "vkCmdEndRendering", "vkCmdSetCullMode",
            "vkCmdSetFrontFace", "vkCmdSetPrimitiveTopology", "vkCmdSetViewportWithCount", "vkCmdSetScissorWithCount", "vkCmdBindVertexBuffers2",
            "vkCmdSetDepthTestEnable", "vkCmdSetDepthWriteEnable", "vkCmdSetDepthCompareOp", "vkCmdSetDepthBoundsTestEnable", "vkCmdSetStencilTestEnable",
            "vkCmdSetStencilOp", "vkCmdSetRasterizerDiscardEnable", "vkCmdSetDepthBiasEnable", "vkCmdSetPrimitiveRestartEnable"
        ) || reportMissing("VK", "Vulkan13");
    }

    private static void check_VK14(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("Vulkan14")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            186, 187, 188, 189, 190, 191, 192, 193, 194, 195, 196, 197, 198, 199, 200, 201, 202, 203, 204
        },
            "vkMapMemory2", "vkUnmapMemory2", "vkGetDeviceImageSubresourceLayout", "vkGetImageSubresourceLayout2", "vkCopyMemoryToImage", "vkCopyImageToMemory",
            "vkCopyImageToImage", "vkTransitionImageLayout", "vkCmdPushDescriptorSet", "vkCmdPushDescriptorSetWithTemplate", "vkCmdBindDescriptorSets2",
            "vkCmdPushConstants2", "vkCmdPushDescriptorSet2", "vkCmdPushDescriptorSetWithTemplate2", "vkCmdSetLineStipple", "vkCmdBindIndexBuffer2",
            "vkGetRenderingAreaGranularity", "vkCmdSetRenderingAttachmentLocations", "vkCmdSetRenderingInputAttachmentIndices"
        ) || reportMissing("VK", "Vulkan14");
    }

    private static void check_AMD_anti_lag(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_anti_lag")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            205
        },
            "vkAntiLagUpdateAMD"
        ) || reportMissing("VK", "VK_AMD_anti_lag");
    }

    private static void check_AMD_buffer_marker(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_buffer_marker")) {
            return;
        }

        var flag0 = ext.contains("Vulkan13") || ext.contains("VK_KHR_synchronization2") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            206, flag0 + 207
        },
            "vkCmdWriteBufferMarkerAMD", "vkCmdWriteBufferMarker2AMD"
        ) || reportMissing("VK", "VK_AMD_buffer_marker");
    }

    private static void check_AMD_display_native_hdr(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_display_native_hdr")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            208
        },
            "vkSetLocalDimmingAMD"
        ) || reportMissing("VK", "VK_AMD_display_native_hdr");
    }

    private static void check_AMD_draw_indirect_count(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_draw_indirect_count")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            209, 210
        },
            "vkCmdDrawIndirectCountAMD", "vkCmdDrawIndexedIndirectCountAMD"
        ) || reportMissing("VK", "VK_AMD_draw_indirect_count");
    }

    private static void check_AMD_gpa_interface(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_gpa_interface")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            211, 212, 213, 214, 215, 216, 217, 218, 219, 220, 221, 222
        },
            "vkCreateGpaSessionAMD", "vkDestroyGpaSessionAMD", "vkSetGpaDeviceClockModeAMD", "vkGetGpaDeviceClockInfoAMD", "vkCmdBeginGpaSessionAMD",
            "vkCmdEndGpaSessionAMD", "vkCmdBeginGpaSampleAMD", "vkCmdEndGpaSampleAMD", "vkGetGpaSessionStatusAMD", "vkGetGpaSessionResultsAMD",
            "vkResetGpaSessionAMD", "vkCmdCopyGpaSessionResultsAMD"
        ) || reportMissing("VK", "VK_AMD_gpa_interface");
    }

    private static void check_AMD_shader_info(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMD_shader_info")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            223
        },
            "vkGetShaderInfoAMD"
        ) || reportMissing("VK", "VK_AMD_shader_info");
    }

    private static void check_AMDX_shader_enqueue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_AMDX_shader_enqueue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            224, 225, 226, 227, 228, 229, 230
        },
            "vkCreateExecutionGraphPipelinesAMDX", "vkGetExecutionGraphPipelineScratchSizeAMDX", "vkGetExecutionGraphPipelineNodeIndexAMDX",
            "vkCmdInitializeGraphScratchMemoryAMDX", "vkCmdDispatchGraphAMDX", "vkCmdDispatchGraphIndirectAMDX", "vkCmdDispatchGraphIndirectCountAMDX"
        ) || reportMissing("VK", "VK_AMDX_shader_enqueue");
    }

    private static void check_ANDROID_external_memory_android_hardware_buffer(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ANDROID_external_memory_android_hardware_buffer")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            231, 232
        },
            "vkGetAndroidHardwareBufferPropertiesANDROID", "vkGetMemoryAndroidHardwareBufferANDROID"
        ) || reportMissing("VK", "VK_ANDROID_external_memory_android_hardware_buffer");
    }

    private static void check_ARM_data_graph(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_data_graph")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            233, 234, 235, 236, 237, 238, 239, 240, 241
        },
            "vkCreateDataGraphPipelinesARM", "vkCreateDataGraphPipelineSessionARM", "vkGetDataGraphPipelineSessionBindPointRequirementsARM",
            "vkGetDataGraphPipelineSessionMemoryRequirementsARM", "vkBindDataGraphPipelineSessionMemoryARM", "vkDestroyDataGraphPipelineSessionARM",
            "vkCmdDispatchDataGraphARM", "vkGetDataGraphPipelineAvailablePropertiesARM", "vkGetDataGraphPipelinePropertiesARM"
        ) || reportMissing("VK", "VK_ARM_data_graph");
    }

    private static void check_ARM_scheduling_controls(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_scheduling_controls")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            242
        },
            "vkCmdSetDispatchParametersARM"
        ) || reportMissing("VK", "VK_ARM_scheduling_controls");
    }

    private static void check_ARM_shader_instrumentation(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_shader_instrumentation")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            243, 244, 245, 246, 247, 248
        },
            "vkCreateShaderInstrumentationARM", "vkDestroyShaderInstrumentationARM", "vkCmdBeginShaderInstrumentationARM", "vkCmdEndShaderInstrumentationARM",
            "vkGetShaderInstrumentationValuesARM", "vkClearShaderInstrumentationMetricsARM"
        ) || reportMissing("VK", "VK_ARM_shader_instrumentation");
    }

    private static void check_ARM_tensors(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_ARM_tensors")) {
            return;
        }

        var flag0 = ext.contains("VK_EXT_descriptor_buffer") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            249, 250, 251, 252, 253, 254, 255, 256, flag0 + 257, flag0 + 258
        },
            "vkCreateTensorARM", "vkDestroyTensorARM", "vkCreateTensorViewARM", "vkDestroyTensorViewARM", "vkGetTensorMemoryRequirementsARM",
            "vkBindTensorMemoryARM", "vkGetDeviceTensorMemoryRequirementsARM", "vkCmdCopyTensorARM", "vkGetTensorOpaqueCaptureDescriptorDataARM",
            "vkGetTensorViewOpaqueCaptureDescriptorDataARM"
        ) || reportMissing("VK", "VK_ARM_tensors");
    }

    private static void check_EXT_attachment_feedback_loop_dynamic_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_attachment_feedback_loop_dynamic_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            259
        },
            "vkCmdSetAttachmentFeedbackLoopEnableEXT"
        ) || reportMissing("VK", "VK_EXT_attachment_feedback_loop_dynamic_state");
    }

    private static void check_EXT_buffer_device_address(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_buffer_device_address")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            260
        },
            "vkGetBufferDeviceAddressEXT"
        ) || reportMissing("VK", "VK_EXT_buffer_device_address");
    }

    private static void check_EXT_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            261
        },
            "vkGetCalibratedTimestampsEXT"
        ) || reportMissing("VK", "VK_EXT_calibrated_timestamps");
    }

    private static void check_EXT_color_write_enable(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_color_write_enable")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            262
        },
            "vkCmdSetColorWriteEnableEXT"
        ) || reportMissing("VK", "VK_EXT_color_write_enable");
    }

    private static void check_EXT_conditional_rendering(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_conditional_rendering")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            263, 264
        },
            "vkCmdBeginConditionalRenderingEXT", "vkCmdEndConditionalRenderingEXT"
        ) || reportMissing("VK", "VK_EXT_conditional_rendering");
    }

    private static void check_EXT_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            265, 266
        },
            "vkConvertCooperativeVectorMatrixEXT", "vkCmdConvertCooperativeVectorMatrixEXT"
        ) || reportMissing("VK", "VK_EXT_cooperative_vector");
    }

    private static void check_EXT_custom_resolve(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_custom_resolve")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_dynamic_rendering") || ext.contains("Vulkan13") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            flag0 + 267
        },
            "vkCmdBeginCustomResolveEXT"
        ) || reportMissing("VK", "VK_EXT_custom_resolve");
    }

    private static void check_EXT_debug_marker(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_marker")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            268, 269, 270, 271, 272
        },
            "vkDebugMarkerSetObjectTagEXT", "vkDebugMarkerSetObjectNameEXT", "vkCmdDebugMarkerBeginEXT", "vkCmdDebugMarkerEndEXT", "vkCmdDebugMarkerInsertEXT"
        ) || reportMissing("VK", "VK_EXT_debug_marker");
    }

    private static void check_EXT_depth_bias_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_depth_bias_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            273
        },
            "vkCmdSetDepthBias2EXT"
        ) || reportMissing("VK", "VK_EXT_depth_bias_control");
    }

    private static void check_EXT_depth_clamp_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_depth_clamp_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            274
        },
            "vkCmdSetDepthClampRangeEXT"
        ) || reportMissing("VK", "VK_EXT_depth_clamp_control");
    }

    private static void check_EXT_descriptor_buffer(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_descriptor_buffer")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_acceleration_structure") || ext.contains("VK_NV_ray_tracing") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            275, 276, 277, 278, 279, 280, 281, 282, 283, 284, flag0 + 285
        },
            "vkGetDescriptorSetLayoutSizeEXT", "vkGetDescriptorSetLayoutBindingOffsetEXT", "vkGetDescriptorEXT", "vkCmdBindDescriptorBuffersEXT",
            "vkCmdSetDescriptorBufferOffsetsEXT", "vkCmdBindDescriptorBufferEmbeddedSamplersEXT", "vkGetBufferOpaqueCaptureDescriptorDataEXT",
            "vkGetImageOpaqueCaptureDescriptorDataEXT", "vkGetImageViewOpaqueCaptureDescriptorDataEXT", "vkGetSamplerOpaqueCaptureDescriptorDataEXT",
            "vkGetAccelerationStructureOpaqueCaptureDescriptorDataEXT"
        ) || reportMissing("VK", "VK_EXT_descriptor_buffer");
    }

    private static void check_EXT_descriptor_heap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_descriptor_heap")) {
            return;
        }

        var flag0 = ext.contains("VK_EXT_custom_border_color") ? 0 : Integer.MIN_VALUE;
        var flag2 = ext.contains("VK_ARM_tensors") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            286, 287, 288, 289, 290, 291, flag0 + 292, flag0 + 293, flag2 + 294
        },
            "vkWriteSamplerDescriptorsEXT", "vkWriteResourceDescriptorsEXT", "vkCmdBindSamplerHeapEXT", "vkCmdBindResourceHeapEXT", "vkCmdPushDataEXT",
            "vkGetImageOpaqueCaptureDataEXT", "vkRegisterCustomBorderColorEXT", "vkUnregisterCustomBorderColorEXT", "vkGetTensorOpaqueCaptureDataARM"
        ) || reportMissing("VK", "VK_EXT_descriptor_heap");
    }

    private static void check_EXT_device_fault(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_device_fault")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            295
        },
            "vkGetDeviceFaultInfoEXT"
        ) || reportMissing("VK", "VK_EXT_device_fault");
    }

    private static void check_EXT_device_generated_commands(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_device_generated_commands")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            296, 297, 298, 299, 300, 301, 302, 303, 304
        },
            "vkGetGeneratedCommandsMemoryRequirementsEXT", "vkCmdPreprocessGeneratedCommandsEXT", "vkCmdExecuteGeneratedCommandsEXT",
            "vkCreateIndirectCommandsLayoutEXT", "vkDestroyIndirectCommandsLayoutEXT", "vkCreateIndirectExecutionSetEXT", "vkDestroyIndirectExecutionSetEXT",
            "vkUpdateIndirectExecutionSetPipelineEXT", "vkUpdateIndirectExecutionSetShaderEXT"
        ) || reportMissing("VK", "VK_EXT_device_generated_commands");
    }

    private static void check_EXT_discard_rectangles(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_discard_rectangles")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            305, 306, 307
        },
            "vkCmdSetDiscardRectangleEXT", "vkCmdSetDiscardRectangleEnableEXT", "vkCmdSetDiscardRectangleModeEXT"
        ) || reportMissing("VK", "VK_EXT_discard_rectangles");
    }

    private static void check_EXT_display_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_display_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            308, 309, 310, 311
        },
            "vkDisplayPowerControlEXT", "vkRegisterDeviceEventEXT", "vkRegisterDisplayEventEXT", "vkGetSwapchainCounterEXT"
        ) || reportMissing("VK", "VK_EXT_display_control");
    }

    private static void check_EXT_extended_dynamic_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_extended_dynamic_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 322, 323
        },
            "vkCmdSetCullModeEXT", "vkCmdSetFrontFaceEXT", "vkCmdSetPrimitiveTopologyEXT", "vkCmdSetViewportWithCountEXT", "vkCmdSetScissorWithCountEXT",
            "vkCmdBindVertexBuffers2EXT", "vkCmdSetDepthTestEnableEXT", "vkCmdSetDepthWriteEnableEXT", "vkCmdSetDepthCompareOpEXT",
            "vkCmdSetDepthBoundsTestEnableEXT", "vkCmdSetStencilTestEnableEXT", "vkCmdSetStencilOpEXT"
        ) || reportMissing("VK", "VK_EXT_extended_dynamic_state");
    }

    private static void check_EXT_extended_dynamic_state2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_extended_dynamic_state2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            324, 325, 326, 327, 328
        },
            "vkCmdSetPatchControlPointsEXT", "vkCmdSetRasterizerDiscardEnableEXT", "vkCmdSetDepthBiasEnableEXT", "vkCmdSetLogicOpEXT",
            "vkCmdSetPrimitiveRestartEnableEXT"
        ) || reportMissing("VK", "VK_EXT_extended_dynamic_state2");
    }

    private static void check_EXT_extended_dynamic_state3(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_extended_dynamic_state3")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_maintenance2") || ext.contains("Vulkan11") ? 0 : Integer.MIN_VALUE;
        var flag1 = ext.contains("VK_EXT_transform_feedback") ? 0 : Integer.MIN_VALUE;
        var flag2 = ext.contains("VK_EXT_conservative_rasterization") ? 0 : Integer.MIN_VALUE;
        var flag4 = ext.contains("VK_EXT_depth_clip_enable") ? 0 : Integer.MIN_VALUE;
        var flag5 = ext.contains("VK_EXT_sample_locations") ? 0 : Integer.MIN_VALUE;
        var flag6 = ext.contains("VK_EXT_blend_operation_advanced") ? 0 : Integer.MIN_VALUE;
        var flag7 = ext.contains("VK_EXT_provoking_vertex") ? 0 : Integer.MIN_VALUE;
        var flag8 = ext.contains("Vulkan14") || ext.contains("VK_KHR_line_rasterization") || ext.contains("VK_EXT_line_rasterization") ? 0 : Integer.MIN_VALUE;
        var flag10 = ext.contains("VK_EXT_depth_clip_control") ? 0 : Integer.MIN_VALUE;
        var flag11 = ext.contains("VK_NV_clip_space_w_scaling") ? 0 : Integer.MIN_VALUE;
        var flag12 = ext.contains("VK_NV_viewport_swizzle") ? 0 : Integer.MIN_VALUE;
        var flag13 = ext.contains("VK_NV_fragment_coverage_to_color") ? 0 : Integer.MIN_VALUE;
        var flag15 = ext.contains("VK_NV_framebuffer_mixed_samples") ? 0 : Integer.MIN_VALUE;
        var flag18 = ext.contains("VK_NV_shading_rate_image") ? 0 : Integer.MIN_VALUE;
        var flag19 = ext.contains("VK_NV_representative_fragment_test") ? 0 : Integer.MIN_VALUE;
        var flag20 = ext.contains("VK_NV_coverage_reduction_mode") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            329, 330, 331, 332, 333, 334, 335, 336, 337, 338, flag0 + 339, flag1 + 340, flag2 + 341, flag2 + 342, flag4 + 343, flag5 + 344, flag6 + 345,
            flag7 + 346, flag8 + 347, flag8 + 348, flag10 + 349, flag11 + 350, flag12 + 351, flag13 + 352, flag13 + 353, flag15 + 354, flag15 + 355,
            flag15 + 356, flag18 + 357, flag19 + 358, flag20 + 359
        },
            "vkCmdSetDepthClampEnableEXT", "vkCmdSetPolygonModeEXT", "vkCmdSetRasterizationSamplesEXT", "vkCmdSetSampleMaskEXT",
            "vkCmdSetAlphaToCoverageEnableEXT", "vkCmdSetAlphaToOneEnableEXT", "vkCmdSetLogicOpEnableEXT", "vkCmdSetColorBlendEnableEXT",
            "vkCmdSetColorBlendEquationEXT", "vkCmdSetColorWriteMaskEXT", "vkCmdSetTessellationDomainOriginEXT", "vkCmdSetRasterizationStreamEXT",
            "vkCmdSetConservativeRasterizationModeEXT", "vkCmdSetExtraPrimitiveOverestimationSizeEXT", "vkCmdSetDepthClipEnableEXT",
            "vkCmdSetSampleLocationsEnableEXT", "vkCmdSetColorBlendAdvancedEXT", "vkCmdSetProvokingVertexModeEXT", "vkCmdSetLineRasterizationModeEXT",
            "vkCmdSetLineStippleEnableEXT", "vkCmdSetDepthClipNegativeOneToOneEXT", "vkCmdSetViewportWScalingEnableNV", "vkCmdSetViewportSwizzleNV",
            "vkCmdSetCoverageToColorEnableNV", "vkCmdSetCoverageToColorLocationNV", "vkCmdSetCoverageModulationModeNV",
            "vkCmdSetCoverageModulationTableEnableNV", "vkCmdSetCoverageModulationTableNV", "vkCmdSetShadingRateImageEnableNV",
            "vkCmdSetRepresentativeFragmentTestEnableNV", "vkCmdSetCoverageReductionModeNV"
        ) || reportMissing("VK", "VK_EXT_extended_dynamic_state3");
    }

    private static void check_EXT_external_memory_host(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_external_memory_host")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            360
        },
            "vkGetMemoryHostPointerPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_external_memory_host");
    }

    private static void check_EXT_external_memory_metal(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_external_memory_metal")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            361, 362
        },
            "vkGetMemoryMetalHandleEXT", "vkGetMemoryMetalHandlePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_external_memory_metal");
    }

    private static void check_EXT_fragment_density_map_offset(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_fragment_density_map_offset")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            363
        },
            "vkCmdEndRendering2EXT"
        ) || reportMissing("VK", "VK_EXT_fragment_density_map_offset");
    }

    private static void check_EXT_full_screen_exclusive(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_full_screen_exclusive")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_device_group") || ext.contains("Vulkan11") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            364, 365, flag0 + 366
        },
            "vkAcquireFullScreenExclusiveModeEXT", "vkReleaseFullScreenExclusiveModeEXT", "vkGetDeviceGroupSurfacePresentModes2EXT"
        ) || reportMissing("VK", "VK_EXT_full_screen_exclusive");
    }

    private static void check_EXT_hdr_metadata(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_hdr_metadata")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            367
        },
            "vkSetHdrMetadataEXT"
        ) || reportMissing("VK", "VK_EXT_hdr_metadata");
    }

    private static void check_EXT_host_image_copy(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_host_image_copy")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            368, 369, 370, 371, 372
        },
            "vkCopyMemoryToImageEXT", "vkCopyImageToMemoryEXT", "vkCopyImageToImageEXT", "vkTransitionImageLayoutEXT", "vkGetImageSubresourceLayout2EXT"
        ) || reportMissing("VK", "VK_EXT_host_image_copy");
    }

    private static void check_EXT_host_query_reset(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_host_query_reset")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            373
        },
            "vkResetQueryPoolEXT"
        ) || reportMissing("VK", "VK_EXT_host_query_reset");
    }

    private static void check_EXT_image_compression_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_image_compression_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            372
        },
            "vkGetImageSubresourceLayout2EXT"
        ) || reportMissing("VK", "VK_EXT_image_compression_control");
    }

    private static void check_EXT_image_drm_format_modifier(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_image_drm_format_modifier")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            374
        },
            "vkGetImageDrmFormatModifierPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_image_drm_format_modifier");
    }

    private static void check_EXT_line_rasterization(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_line_rasterization")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            375
        },
            "vkCmdSetLineStippleEXT"
        ) || reportMissing("VK", "VK_EXT_line_rasterization");
    }

    private static void check_EXT_memory_decompression(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_memory_decompression")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            376, 377
        },
            "vkCmdDecompressMemoryEXT", "vkCmdDecompressMemoryIndirectCountEXT"
        ) || reportMissing("VK", "VK_EXT_memory_decompression");
    }

    private static void check_EXT_mesh_shader(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_mesh_shader")) {
            return;
        }

        var flag0 = ext.contains("Vulkan12") || ext.contains("VK_KHR_draw_indirect_count") || ext.contains("VK_AMD_draw_indirect_count") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            378, 379, flag0 + 380
        },
            "vkCmdDrawMeshTasksEXT", "vkCmdDrawMeshTasksIndirectEXT", "vkCmdDrawMeshTasksIndirectCountEXT"
        ) || reportMissing("VK", "VK_EXT_mesh_shader");
    }

    private static void check_EXT_metal_objects(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_metal_objects")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            381
        },
            "vkExportMetalObjectsEXT"
        ) || reportMissing("VK", "VK_EXT_metal_objects");
    }

    private static void check_EXT_multi_draw(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_multi_draw")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            382, 383
        },
            "vkCmdDrawMultiEXT", "vkCmdDrawMultiIndexedEXT"
        ) || reportMissing("VK", "VK_EXT_multi_draw");
    }

    private static void check_EXT_opacity_micromap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_opacity_micromap")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            384, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395, 396, 397
        },
            "vkCreateMicromapEXT", "vkDestroyMicromapEXT", "vkCmdBuildMicromapsEXT", "vkBuildMicromapsEXT", "vkCopyMicromapEXT", "vkCopyMicromapToMemoryEXT",
            "vkCopyMemoryToMicromapEXT", "vkWriteMicromapsPropertiesEXT", "vkCmdCopyMicromapEXT", "vkCmdCopyMicromapToMemoryEXT",
            "vkCmdCopyMemoryToMicromapEXT", "vkCmdWriteMicromapsPropertiesEXT", "vkGetDeviceMicromapCompatibilityEXT", "vkGetMicromapBuildSizesEXT"
        ) || reportMissing("VK", "VK_EXT_opacity_micromap");
    }

    private static void check_EXT_pageable_device_local_memory(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_pageable_device_local_memory")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            398
        },
            "vkSetDeviceMemoryPriorityEXT"
        ) || reportMissing("VK", "VK_EXT_pageable_device_local_memory");
    }

    private static void check_EXT_pipeline_properties(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_pipeline_properties")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            399
        },
            "vkGetPipelinePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_pipeline_properties");
    }

    private static void check_EXT_present_timing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_present_timing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            400, 401, 402, 403
        },
            "vkSetSwapchainPresentTimingQueueSizeEXT", "vkGetSwapchainTimingPropertiesEXT", "vkGetSwapchainTimeDomainPropertiesEXT",
            "vkGetPastPresentationTimingEXT"
        ) || reportMissing("VK", "VK_EXT_present_timing");
    }

    private static void check_EXT_primitive_restart_index(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_primitive_restart_index")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            404
        },
            "vkCmdSetPrimitiveRestartIndexEXT"
        ) || reportMissing("VK", "VK_EXT_primitive_restart_index");
    }

    private static void check_EXT_private_data(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_private_data")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            405, 406, 407, 408
        },
            "vkCreatePrivateDataSlotEXT", "vkDestroyPrivateDataSlotEXT", "vkSetPrivateDataEXT", "vkGetPrivateDataEXT"
        ) || reportMissing("VK", "VK_EXT_private_data");
    }

    private static void check_EXT_sample_locations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_sample_locations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            409
        },
            "vkCmdSetSampleLocationsEXT"
        ) || reportMissing("VK", "VK_EXT_sample_locations");
    }

    private static void check_EXT_shader_module_identifier(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_shader_module_identifier")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            410, 411
        },
            "vkGetShaderModuleIdentifierEXT", "vkGetShaderModuleCreateInfoIdentifierEXT"
        ) || reportMissing("VK", "VK_EXT_shader_module_identifier");
    }

    private static void check_EXT_shader_object(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_shader_object")) {
            return;
        }

        var flag0 = ext.contains("VK_EXT_transform_feedback") ? 0 : Integer.MIN_VALUE;
        var flag1 = ext.contains("VK_EXT_conservative_rasterization") ? 0 : Integer.MIN_VALUE;
        var flag3 = ext.contains("VK_EXT_depth_clip_enable") ? 0 : Integer.MIN_VALUE;
        var flag4 = ext.contains("VK_EXT_sample_locations") ? 0 : Integer.MIN_VALUE;
        var flag5 = ext.contains("VK_EXT_blend_operation_advanced") ? 0 : Integer.MIN_VALUE;
        var flag6 = ext.contains("VK_EXT_provoking_vertex") ? 0 : Integer.MIN_VALUE;
        var flag7 = ext.contains("Vulkan14") || ext.contains("VK_KHR_line_rasterization") || ext.contains("VK_EXT_line_rasterization") ? 0 : Integer.MIN_VALUE;
        var flag9 = ext.contains("VK_EXT_depth_clip_control") ? 0 : Integer.MIN_VALUE;
        var flag10 = ext.contains("VK_NV_clip_space_w_scaling") ? 0 : Integer.MIN_VALUE;
        var flag11 = ext.contains("VK_NV_viewport_swizzle") ? 0 : Integer.MIN_VALUE;
        var flag12 = ext.contains("VK_NV_fragment_coverage_to_color") ? 0 : Integer.MIN_VALUE;
        var flag14 = ext.contains("VK_NV_framebuffer_mixed_samples") ? 0 : Integer.MIN_VALUE;
        var flag17 = ext.contains("VK_NV_shading_rate_image") ? 0 : Integer.MIN_VALUE;
        var flag18 = ext.contains("VK_NV_representative_fragment_test") ? 0 : Integer.MIN_VALUE;
        var flag19 = ext.contains("VK_NV_coverage_reduction_mode") ? 0 : Integer.MIN_VALUE;
        var flag20 = ext.contains("VK_EXT_depth_clamp_control") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            412, 413, 414, 415, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 322, 323, 416, 324, 325, 326, 327, 328, 339, 329, 330, 331, 332, 333, 334,
            335, 336, 337, 338, flag0 + 340, flag1 + 341, flag1 + 342, flag3 + 343, flag4 + 344, flag5 + 345, flag6 + 346, flag7 + 347, flag7 + 348,
            flag9 + 349, flag10 + 350, flag11 + 351, flag12 + 352, flag12 + 353, flag14 + 354, flag14 + 355, flag14 + 356, flag17 + 357, flag18 + 358,
            flag19 + 359, flag20 + 274
        },
            "vkCreateShadersEXT", "vkDestroyShaderEXT", "vkGetShaderBinaryDataEXT", "vkCmdBindShadersEXT", "vkCmdSetCullModeEXT", "vkCmdSetFrontFaceEXT",
            "vkCmdSetPrimitiveTopologyEXT", "vkCmdSetViewportWithCountEXT", "vkCmdSetScissorWithCountEXT", "vkCmdBindVertexBuffers2EXT",
            "vkCmdSetDepthTestEnableEXT", "vkCmdSetDepthWriteEnableEXT", "vkCmdSetDepthCompareOpEXT", "vkCmdSetDepthBoundsTestEnableEXT",
            "vkCmdSetStencilTestEnableEXT", "vkCmdSetStencilOpEXT", "vkCmdSetVertexInputEXT", "vkCmdSetPatchControlPointsEXT",
            "vkCmdSetRasterizerDiscardEnableEXT", "vkCmdSetDepthBiasEnableEXT", "vkCmdSetLogicOpEXT", "vkCmdSetPrimitiveRestartEnableEXT",
            "vkCmdSetTessellationDomainOriginEXT", "vkCmdSetDepthClampEnableEXT", "vkCmdSetPolygonModeEXT", "vkCmdSetRasterizationSamplesEXT",
            "vkCmdSetSampleMaskEXT", "vkCmdSetAlphaToCoverageEnableEXT", "vkCmdSetAlphaToOneEnableEXT", "vkCmdSetLogicOpEnableEXT",
            "vkCmdSetColorBlendEnableEXT", "vkCmdSetColorBlendEquationEXT", "vkCmdSetColorWriteMaskEXT", "vkCmdSetRasterizationStreamEXT",
            "vkCmdSetConservativeRasterizationModeEXT", "vkCmdSetExtraPrimitiveOverestimationSizeEXT", "vkCmdSetDepthClipEnableEXT",
            "vkCmdSetSampleLocationsEnableEXT", "vkCmdSetColorBlendAdvancedEXT", "vkCmdSetProvokingVertexModeEXT", "vkCmdSetLineRasterizationModeEXT",
            "vkCmdSetLineStippleEnableEXT", "vkCmdSetDepthClipNegativeOneToOneEXT", "vkCmdSetViewportWScalingEnableNV", "vkCmdSetViewportSwizzleNV",
            "vkCmdSetCoverageToColorEnableNV", "vkCmdSetCoverageToColorLocationNV", "vkCmdSetCoverageModulationModeNV",
            "vkCmdSetCoverageModulationTableEnableNV", "vkCmdSetCoverageModulationTableNV", "vkCmdSetShadingRateImageEnableNV",
            "vkCmdSetRepresentativeFragmentTestEnableNV", "vkCmdSetCoverageReductionModeNV", "vkCmdSetDepthClampRangeEXT"
        ) || reportMissing("VK", "VK_EXT_shader_object");
    }

    private static void check_EXT_swapchain_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_swapchain_maintenance1")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            417
        },
            "vkReleaseSwapchainImagesEXT"
        ) || reportMissing("VK", "VK_EXT_swapchain_maintenance1");
    }

    private static void check_EXT_transform_feedback(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_transform_feedback")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            418, 419, 420, 421, 422, 423
        },
            "vkCmdBindTransformFeedbackBuffersEXT", "vkCmdBeginTransformFeedbackEXT", "vkCmdEndTransformFeedbackEXT", "vkCmdBeginQueryIndexedEXT",
            "vkCmdEndQueryIndexedEXT", "vkCmdDrawIndirectByteCountEXT"
        ) || reportMissing("VK", "VK_EXT_transform_feedback");
    }

    private static void check_EXT_validation_cache(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_validation_cache")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            424, 425, 426, 427
        },
            "vkCreateValidationCacheEXT", "vkDestroyValidationCacheEXT", "vkMergeValidationCachesEXT", "vkGetValidationCacheDataEXT"
        ) || reportMissing("VK", "VK_EXT_validation_cache");
    }

    private static void check_EXT_vertex_input_dynamic_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_vertex_input_dynamic_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            416
        },
            "vkCmdSetVertexInputEXT"
        ) || reportMissing("VK", "VK_EXT_vertex_input_dynamic_state");
    }

    private static void check_GOOGLE_display_timing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_GOOGLE_display_timing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            428, 429
        },
            "vkGetRefreshCycleDurationGOOGLE", "vkGetPastPresentationTimingGOOGLE"
        ) || reportMissing("VK", "VK_GOOGLE_display_timing");
    }

    private static void check_HUAWEI_cluster_culling_shader(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_cluster_culling_shader")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            430, 431
        },
            "vkCmdDrawClusterHUAWEI", "vkCmdDrawClusterIndirectHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_cluster_culling_shader");
    }

    private static void check_HUAWEI_invocation_mask(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_invocation_mask")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            432
        },
            "vkCmdBindInvocationMaskHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_invocation_mask");
    }

    private static void check_HUAWEI_subpass_shading(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_subpass_shading")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            433, 434
        },
            "vkGetDeviceSubpassShadingMaxWorkgroupSizeHUAWEI", "vkCmdSubpassShadingHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_subpass_shading");
    }

    private static void check_INTEL_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_INTEL_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            435, 436, 437, 438, 439, 440, 441, 442, 443
        },
            "vkInitializePerformanceApiINTEL", "vkUninitializePerformanceApiINTEL", "vkCmdSetPerformanceMarkerINTEL", "vkCmdSetPerformanceStreamMarkerINTEL",
            "vkCmdSetPerformanceOverrideINTEL", "vkAcquirePerformanceConfigurationINTEL", "vkReleasePerformanceConfigurationINTEL",
            "vkQueueSetPerformanceConfigurationINTEL", "vkGetPerformanceParameterINTEL"
        ) || reportMissing("VK", "VK_INTEL_performance_query");
    }

    private static void check_KHR_acceleration_structure(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_acceleration_structure")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            444, 445, 446, 447, 448, 449, 450, 451, 452, 453, 454, 455, 456, 457, 458, 459
        },
            "vkCreateAccelerationStructureKHR", "vkDestroyAccelerationStructureKHR", "vkCmdBuildAccelerationStructuresKHR",
            "vkCmdBuildAccelerationStructuresIndirectKHR", "vkBuildAccelerationStructuresKHR", "vkCopyAccelerationStructureKHR",
            "vkCopyAccelerationStructureToMemoryKHR", "vkCopyMemoryToAccelerationStructureKHR", "vkWriteAccelerationStructuresPropertiesKHR",
            "vkCmdCopyAccelerationStructureKHR", "vkCmdCopyAccelerationStructureToMemoryKHR", "vkCmdCopyMemoryToAccelerationStructureKHR",
            "vkGetAccelerationStructureDeviceAddressKHR", "vkCmdWriteAccelerationStructuresPropertiesKHR", "vkGetDeviceAccelerationStructureCompatibilityKHR",
            "vkGetAccelerationStructureBuildSizesKHR"
        ) || reportMissing("VK", "VK_KHR_acceleration_structure");
    }

    private static void check_KHR_bind_memory2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_bind_memory2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            460, 461
        },
            "vkBindBufferMemory2KHR", "vkBindImageMemory2KHR"
        ) || reportMissing("VK", "VK_KHR_bind_memory2");
    }

    private static void check_KHR_buffer_device_address(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_buffer_device_address")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            462, 463, 464
        },
            "vkGetBufferDeviceAddressKHR", "vkGetBufferOpaqueCaptureAddressKHR", "vkGetDeviceMemoryOpaqueCaptureAddressKHR"
        ) || reportMissing("VK", "VK_KHR_buffer_device_address");
    }

    private static void check_KHR_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            465
        },
            "vkGetCalibratedTimestampsKHR"
        ) || reportMissing("VK", "VK_KHR_calibrated_timestamps");
    }

    private static void check_KHR_copy_commands2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_copy_commands2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            466, 467, 468, 469, 470, 471
        },
            "vkCmdCopyBuffer2KHR", "vkCmdCopyImage2KHR", "vkCmdCopyBufferToImage2KHR", "vkCmdCopyImageToBuffer2KHR", "vkCmdBlitImage2KHR",
            "vkCmdResolveImage2KHR"
        ) || reportMissing("VK", "VK_KHR_copy_commands2");
    }

    private static void check_KHR_copy_memory_indirect(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_copy_memory_indirect")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            472, 473
        },
            "vkCmdCopyMemoryIndirectKHR", "vkCmdCopyMemoryToImageIndirectKHR"
        ) || reportMissing("VK", "VK_KHR_copy_memory_indirect");
    }

    private static void check_KHR_create_renderpass2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_create_renderpass2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            474, 475, 476, 477
        },
            "vkCreateRenderPass2KHR", "vkCmdBeginRenderPass2KHR", "vkCmdNextSubpass2KHR", "vkCmdEndRenderPass2KHR"
        ) || reportMissing("VK", "VK_KHR_create_renderpass2");
    }

    private static void check_KHR_deferred_host_operations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_deferred_host_operations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            478, 479, 480, 481, 482
        },
            "vkCreateDeferredOperationKHR", "vkDestroyDeferredOperationKHR", "vkGetDeferredOperationMaxConcurrencyKHR", "vkGetDeferredOperationResultKHR",
            "vkDeferredOperationJoinKHR"
        ) || reportMissing("VK", "VK_KHR_deferred_host_operations");
    }

    private static void check_KHR_descriptor_update_template(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_descriptor_update_template")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_push_descriptor") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            483, 484, 485, flag0 + 486
        },
            "vkCreateDescriptorUpdateTemplateKHR", "vkDestroyDescriptorUpdateTemplateKHR", "vkUpdateDescriptorSetWithTemplateKHR",
            "vkCmdPushDescriptorSetWithTemplateKHR"
        ) || reportMissing("VK", "VK_KHR_descriptor_update_template");
    }

    private static void check_KHR_device_address_commands(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_address_commands")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_draw_indirect_count") || ext.contains("Vulkan12") ? 0 : Integer.MIN_VALUE;
        var flag2 = ext.contains("VK_EXT_conditional_rendering") ? 0 : Integer.MIN_VALUE;
        var flag3 = ext.contains("VK_EXT_transform_feedback") ? 0 : Integer.MIN_VALUE;
        var flag7 = ext.contains("VK_EXT_mesh_shader") ? 0 : Integer.MIN_VALUE;
        var flag8 = (ext.contains("VK_KHR_draw_indirect_count") || ext.contains("Vulkan12")) && ext.contains("VK_EXT_mesh_shader") ? 0 : Integer.MIN_VALUE;
        var flag9 = ext.contains("VK_AMD_buffer_marker") ? 0 : Integer.MIN_VALUE;
        var flag10 = ext.contains("VK_KHR_acceleration_structure") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            487, 488, 489, 490, 491, 492, 493, 494, 495, 496, 497, flag0 + 498, flag0 + 499, flag2 + 500, flag3 + 501, flag3 + 502, flag3 + 503, flag3 + 504,
            flag7 + 505, flag8 + 506, flag9 + 507, flag10 + 508
        },
            "vkCmdBindIndexBuffer3KHR", "vkCmdBindVertexBuffers3KHR", "vkCmdDrawIndirect2KHR", "vkCmdDrawIndexedIndirect2KHR", "vkCmdDispatchIndirect2KHR",
            "vkCmdCopyMemoryKHR", "vkCmdCopyMemoryToImageKHR", "vkCmdCopyImageToMemoryKHR", "vkCmdUpdateMemoryKHR", "vkCmdFillMemoryKHR",
            "vkCmdCopyQueryPoolResultsToMemoryKHR", "vkCmdDrawIndirectCount2KHR", "vkCmdDrawIndexedIndirectCount2KHR", "vkCmdBeginConditionalRendering2EXT",
            "vkCmdBindTransformFeedbackBuffers2EXT", "vkCmdBeginTransformFeedback2EXT", "vkCmdEndTransformFeedback2EXT", "vkCmdDrawIndirectByteCount2EXT",
            "vkCmdDrawMeshTasksIndirect2EXT", "vkCmdDrawMeshTasksIndirectCount2EXT", "vkCmdWriteMarkerToMemoryAMD", "vkCreateAccelerationStructure2KHR"
        ) || reportMissing("VK", "VK_KHR_device_address_commands");
    }

    private static void check_KHR_device_fault(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_fault")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            509, 510
        },
            "vkGetDeviceFaultReportsKHR", "vkGetDeviceFaultDebugInfoKHR"
        ) || reportMissing("VK", "VK_KHR_device_fault");
    }

    private static void check_KHR_device_group(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_device_group")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_surface") ? 0 : Integer.MIN_VALUE;
        var flag2 = ext.contains("VK_KHR_swapchain") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            511, 512, 513, flag0 + 514, flag0 + 515, flag2 + 516
        },
            "vkGetDeviceGroupPeerMemoryFeaturesKHR", "vkCmdSetDeviceMaskKHR", "vkCmdDispatchBaseKHR", "vkGetDeviceGroupPresentCapabilitiesKHR",
            "vkGetDeviceGroupSurfacePresentModesKHR", "vkAcquireNextImage2KHR"
        ) || reportMissing("VK", "VK_KHR_device_group");
    }

    private static void check_KHR_display_swapchain(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_display_swapchain")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            517
        },
            "vkCreateSharedSwapchainsKHR"
        ) || reportMissing("VK", "VK_KHR_display_swapchain");
    }

    private static void check_KHR_draw_indirect_count(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_draw_indirect_count")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            518, 519
        },
            "vkCmdDrawIndirectCountKHR", "vkCmdDrawIndexedIndirectCountKHR"
        ) || reportMissing("VK", "VK_KHR_draw_indirect_count");
    }

    private static void check_KHR_dynamic_rendering(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_dynamic_rendering")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            520, 521
        },
            "vkCmdBeginRenderingKHR", "vkCmdEndRenderingKHR"
        ) || reportMissing("VK", "VK_KHR_dynamic_rendering");
    }

    private static void check_KHR_dynamic_rendering_local_read(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_dynamic_rendering_local_read")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            522, 523
        },
            "vkCmdSetRenderingAttachmentLocationsKHR", "vkCmdSetRenderingInputAttachmentIndicesKHR"
        ) || reportMissing("VK", "VK_KHR_dynamic_rendering_local_read");
    }

    private static void check_KHR_external_fence_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_fence_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            524, 525
        },
            "vkImportFenceFdKHR", "vkGetFenceFdKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_fd");
    }

    private static void check_KHR_external_fence_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_fence_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            526, 527
        },
            "vkImportFenceWin32HandleKHR", "vkGetFenceWin32HandleKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_win32");
    }

    private static void check_KHR_external_memory_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            528, 529
        },
            "vkGetMemoryFdKHR", "vkGetMemoryFdPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_fd");
    }

    private static void check_KHR_external_memory_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            530, 531
        },
            "vkGetMemoryWin32HandleKHR", "vkGetMemoryWin32HandlePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_win32");
    }

    private static void check_KHR_external_semaphore_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            532, 533
        },
            "vkImportSemaphoreFdKHR", "vkGetSemaphoreFdKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_fd");
    }

    private static void check_KHR_external_semaphore_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            534, 535
        },
            "vkImportSemaphoreWin32HandleKHR", "vkGetSemaphoreWin32HandleKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_win32");
    }

    private static void check_KHR_fragment_shading_rate(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_fragment_shading_rate")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            536
        },
            "vkCmdSetFragmentShadingRateKHR"
        ) || reportMissing("VK", "VK_KHR_fragment_shading_rate");
    }

    private static void check_KHR_get_memory_requirements2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_memory_requirements2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            537, 538, 539
        },
            "vkGetImageMemoryRequirements2KHR", "vkGetBufferMemoryRequirements2KHR", "vkGetImageSparseMemoryRequirements2KHR"
        ) || reportMissing("VK", "VK_KHR_get_memory_requirements2");
    }

    private static void check_KHR_line_rasterization(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_line_rasterization")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            540
        },
            "vkCmdSetLineStippleKHR"
        ) || reportMissing("VK", "VK_KHR_line_rasterization");
    }

    private static void check_KHR_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance1")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            541
        },
            "vkTrimCommandPoolKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance1");
    }

    private static void check_KHR_maintenance10(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance10")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            542
        },
            "vkCmdEndRendering2KHR"
        ) || reportMissing("VK", "VK_KHR_maintenance10");
    }

    private static void check_KHR_maintenance3(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance3")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            543
        },
            "vkGetDescriptorSetLayoutSupportKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance3");
    }

    private static void check_KHR_maintenance4(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance4")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            544, 545, 546
        },
            "vkGetDeviceBufferMemoryRequirementsKHR", "vkGetDeviceImageMemoryRequirementsKHR", "vkGetDeviceImageSparseMemoryRequirementsKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance4");
    }

    private static void check_KHR_maintenance5(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance5")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            547, 548, 549, 550
        },
            "vkCmdBindIndexBuffer2KHR", "vkGetRenderingAreaGranularityKHR", "vkGetDeviceImageSubresourceLayoutKHR", "vkGetImageSubresourceLayout2KHR"
        ) || reportMissing("VK", "VK_KHR_maintenance5");
    }

    private static void check_KHR_maintenance6(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance6")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_push_descriptor") ? 0 : Integer.MIN_VALUE;
        var flag2 = ext.contains("VK_EXT_descriptor_buffer") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            551, 552, flag0 + 553, flag0 + 554, flag2 + 555, flag2 + 556
        },
            "vkCmdBindDescriptorSets2KHR", "vkCmdPushConstants2KHR", "vkCmdPushDescriptorSet2KHR", "vkCmdPushDescriptorSetWithTemplate2KHR",
            "vkCmdSetDescriptorBufferOffsets2EXT", "vkCmdBindDescriptorBufferEmbeddedSamplers2EXT"
        ) || reportMissing("VK", "VK_KHR_maintenance6");
    }

    private static void check_KHR_map_memory2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_map_memory2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            557, 558
        },
            "vkMapMemory2KHR", "vkUnmapMemory2KHR"
        ) || reportMissing("VK", "VK_KHR_map_memory2");
    }

    private static void check_KHR_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            559, 560
        },
            "vkAcquireProfilingLockKHR", "vkReleaseProfilingLockKHR"
        ) || reportMissing("VK", "VK_KHR_performance_query");
    }

    private static void check_KHR_pipeline_binary(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_pipeline_binary")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            561, 562, 563, 564, 565
        },
            "vkCreatePipelineBinariesKHR", "vkDestroyPipelineBinaryKHR", "vkGetPipelineKeyKHR", "vkGetPipelineBinaryDataKHR",
            "vkReleaseCapturedPipelineDataKHR"
        ) || reportMissing("VK", "VK_KHR_pipeline_binary");
    }

    private static void check_KHR_pipeline_executable_properties(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_pipeline_executable_properties")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            566, 567, 568
        },
            "vkGetPipelineExecutablePropertiesKHR", "vkGetPipelineExecutableStatisticsKHR", "vkGetPipelineExecutableInternalRepresentationsKHR"
        ) || reportMissing("VK", "VK_KHR_pipeline_executable_properties");
    }

    private static void check_KHR_present_wait(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_present_wait")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            569
        },
            "vkWaitForPresentKHR"
        ) || reportMissing("VK", "VK_KHR_present_wait");
    }

    private static void check_KHR_present_wait2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_present_wait2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            570
        },
            "vkWaitForPresent2KHR"
        ) || reportMissing("VK", "VK_KHR_present_wait2");
    }

    private static void check_KHR_push_descriptor(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_push_descriptor")) {
            return;
        }

        var flag0 = ext.contains("Vulkan11") || ext.contains("VK_KHR_descriptor_update_template") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            571, flag0 + 486
        },
            "vkCmdPushDescriptorSetKHR", "vkCmdPushDescriptorSetWithTemplateKHR"
        ) || reportMissing("VK", "VK_KHR_push_descriptor");
    }

    private static void check_KHR_ray_tracing_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_ray_tracing_maintenance1")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_ray_tracing_pipeline") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            flag0 + 572
        },
            "vkCmdTraceRaysIndirect2KHR"
        ) || reportMissing("VK", "VK_KHR_ray_tracing_maintenance1");
    }

    private static void check_KHR_ray_tracing_pipeline(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_ray_tracing_pipeline")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            573, 574, 575, 576, 577, 578, 579
        },
            "vkCmdTraceRaysKHR", "vkCreateRayTracingPipelinesKHR", "vkGetRayTracingShaderGroupHandlesKHR", "vkGetRayTracingCaptureReplayShaderGroupHandlesKHR",
            "vkCmdTraceRaysIndirectKHR", "vkGetRayTracingShaderGroupStackSizeKHR", "vkCmdSetRayTracingPipelineStackSizeKHR"
        ) || reportMissing("VK", "VK_KHR_ray_tracing_pipeline");
    }

    private static void check_KHR_sampler_ycbcr_conversion(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_sampler_ycbcr_conversion")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            580, 581
        },
            "vkCreateSamplerYcbcrConversionKHR", "vkDestroySamplerYcbcrConversionKHR"
        ) || reportMissing("VK", "VK_KHR_sampler_ycbcr_conversion");
    }

    private static void check_KHR_shared_presentable_image(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_shared_presentable_image")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            582
        },
            "vkGetSwapchainStatusKHR"
        ) || reportMissing("VK", "VK_KHR_shared_presentable_image");
    }

    private static void check_KHR_swapchain(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_swapchain")) {
            return;
        }

        var flag0 = ext.contains("Vulkan11") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            583, 584, 585, 586, 587, flag0 + 514, flag0 + 515, flag0 + 516
        },
            "vkCreateSwapchainKHR", "vkDestroySwapchainKHR", "vkGetSwapchainImagesKHR", "vkAcquireNextImageKHR", "vkQueuePresentKHR",
            "vkGetDeviceGroupPresentCapabilitiesKHR", "vkGetDeviceGroupSurfacePresentModesKHR", "vkAcquireNextImage2KHR"
        ) || reportMissing("VK", "VK_KHR_swapchain");
    }

    private static void check_KHR_swapchain_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_swapchain_maintenance1")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            588
        },
            "vkReleaseSwapchainImagesKHR"
        ) || reportMissing("VK", "VK_KHR_swapchain_maintenance1");
    }

    private static void check_KHR_synchronization2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_synchronization2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            589, 590, 591, 592, 593, 594
        },
            "vkCmdSetEvent2KHR", "vkCmdResetEvent2KHR", "vkCmdWaitEvents2KHR", "vkCmdPipelineBarrier2KHR", "vkCmdWriteTimestamp2KHR", "vkQueueSubmit2KHR"
        ) || reportMissing("VK", "VK_KHR_synchronization2");
    }

    private static void check_KHR_timeline_semaphore(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_timeline_semaphore")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            595, 596, 597
        },
            "vkGetSemaphoreCounterValueKHR", "vkWaitSemaphoresKHR", "vkSignalSemaphoreKHR"
        ) || reportMissing("VK", "VK_KHR_timeline_semaphore");
    }

    private static void check_KHR_video_decode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_decode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            598
        },
            "vkCmdDecodeVideoKHR"
        ) || reportMissing("VK", "VK_KHR_video_decode_queue");
    }

    private static void check_KHR_video_encode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_encode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            599, 600
        },
            "vkGetEncodedVideoSessionParametersKHR", "vkCmdEncodeVideoKHR"
        ) || reportMissing("VK", "VK_KHR_video_encode_queue");
    }

    private static void check_KHR_video_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            601, 602, 603, 604, 605, 606, 607, 608, 609, 610
        },
            "vkCreateVideoSessionKHR", "vkDestroyVideoSessionKHR", "vkGetVideoSessionMemoryRequirementsKHR", "vkBindVideoSessionMemoryKHR",
            "vkCreateVideoSessionParametersKHR", "vkUpdateVideoSessionParametersKHR", "vkDestroyVideoSessionParametersKHR", "vkCmdBeginVideoCodingKHR",
            "vkCmdEndVideoCodingKHR", "vkCmdControlVideoCodingKHR"
        ) || reportMissing("VK", "VK_KHR_video_queue");
    }

    private static void check_NV_clip_space_w_scaling(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_clip_space_w_scaling")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            611
        },
            "vkCmdSetViewportWScalingNV"
        ) || reportMissing("VK", "VK_NV_clip_space_w_scaling");
    }

    private static void check_NV_cluster_acceleration_structure(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cluster_acceleration_structure")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            612, 613
        },
            "vkGetClusterAccelerationStructureBuildSizesNV", "vkCmdBuildClusterAccelerationStructureIndirectNV"
        ) || reportMissing("VK", "VK_NV_cluster_acceleration_structure");
    }

    private static void check_NV_compute_occupancy_priority(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_compute_occupancy_priority")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            614
        },
            "vkCmdSetComputeOccupancyPriorityNV"
        ) || reportMissing("VK", "VK_NV_compute_occupancy_priority");
    }

    private static void check_NV_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            615, 616
        },
            "vkConvertCooperativeVectorMatrixNV", "vkCmdConvertCooperativeVectorMatrixNV"
        ) || reportMissing("VK", "VK_NV_cooperative_vector");
    }

    private static void check_NV_copy_memory_indirect(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_copy_memory_indirect")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            617, 618
        },
            "vkCmdCopyMemoryIndirectNV", "vkCmdCopyMemoryToImageIndirectNV"
        ) || reportMissing("VK", "VK_NV_copy_memory_indirect");
    }

    private static void check_NV_cuda_kernel_launch(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cuda_kernel_launch")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            619, 620, 621, 622, 623, 624
        },
            "vkCreateCudaModuleNV", "vkGetCudaModuleCacheNV", "vkCreateCudaFunctionNV", "vkDestroyCudaModuleNV", "vkDestroyCudaFunctionNV",
            "vkCmdCudaLaunchKernelNV"
        ) || reportMissing("VK", "VK_NV_cuda_kernel_launch");
    }

    private static void check_NV_device_diagnostic_checkpoints(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_device_diagnostic_checkpoints")) {
            return;
        }

        var flag0 = ext.contains("Vulkan13") || ext.contains("VK_KHR_synchronization2") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            625, 626, flag0 + 627
        },
            "vkCmdSetCheckpointNV", "vkGetQueueCheckpointDataNV", "vkGetQueueCheckpointData2NV"
        ) || reportMissing("VK", "VK_NV_device_diagnostic_checkpoints");
    }

    private static void check_NV_device_generated_commands(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_device_generated_commands")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            628, 629, 630, 631, 632, 633
        },
            "vkGetGeneratedCommandsMemoryRequirementsNV", "vkCmdPreprocessGeneratedCommandsNV", "vkCmdExecuteGeneratedCommandsNV",
            "vkCmdBindPipelineShaderGroupNV", "vkCreateIndirectCommandsLayoutNV", "vkDestroyIndirectCommandsLayoutNV"
        ) || reportMissing("VK", "VK_NV_device_generated_commands");
    }

    private static void check_NV_device_generated_commands_compute(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_device_generated_commands_compute")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            634, 635, 636
        },
            "vkGetPipelineIndirectMemoryRequirementsNV", "vkCmdUpdatePipelineIndirectBufferNV", "vkGetPipelineIndirectDeviceAddressNV"
        ) || reportMissing("VK", "VK_NV_device_generated_commands_compute");
    }

    private static void check_NV_external_compute_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_compute_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            637, 638, 639
        },
            "vkCreateExternalComputeQueueNV", "vkDestroyExternalComputeQueueNV", "vkGetExternalComputeQueueDataNV"
        ) || reportMissing("VK", "VK_NV_external_compute_queue");
    }

    private static void check_NV_external_memory_rdma(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_rdma")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            640
        },
            "vkGetMemoryRemoteAddressNV"
        ) || reportMissing("VK", "VK_NV_external_memory_rdma");
    }

    private static void check_NV_external_memory_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            641
        },
            "vkGetMemoryWin32HandleNV"
        ) || reportMissing("VK", "VK_NV_external_memory_win32");
    }

    private static void check_NV_fragment_shading_rate_enums(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_fragment_shading_rate_enums")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            642
        },
            "vkCmdSetFragmentShadingRateEnumNV"
        ) || reportMissing("VK", "VK_NV_fragment_shading_rate_enums");
    }

    private static void check_NV_internal_handle(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_internal_handle")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            643, 644, 645
        },
            "vkGetDeviceInternalHandleNV", "vkGetQueueInternalHandleNV", "vkGetCommandBufferInternalHandleNV"
        ) || reportMissing("VK", "VK_NV_internal_handle");
    }

    private static void check_NV_low_latency(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_low_latency")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            646, 647, 648, 649, 650, 651, 652
        },
            "vkSetLatencySleepModeLegacyNV", "vkLatencySleepLegacyNV", "vkSetLatencyMarkerLegacyNV", "vkGetLatencyTimingsLegacyNV",
            "vkQueueNotifyOutOfBandLegacyNV", "vkGetSleepStatusLegacyNV", "vkShutdownLatencyDeviceLegacyNV"
        ) || reportMissing("VK", "VK_NV_low_latency");
    }

    private static void check_NV_low_latency2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_low_latency2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            653, 654, 655, 656, 657
        },
            "vkSetLatencySleepModeNV", "vkLatencySleepNV", "vkSetLatencyMarkerNV", "vkGetLatencyTimingsNV", "vkQueueNotifyOutOfBandNV"
        ) || reportMissing("VK", "VK_NV_low_latency2");
    }

    private static void check_NV_memory_decompression(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_memory_decompression")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            658, 659
        },
            "vkCmdDecompressMemoryNV", "vkCmdDecompressMemoryIndirectCountNV"
        ) || reportMissing("VK", "VK_NV_memory_decompression");
    }

    private static void check_NV_mesh_shader(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_mesh_shader")) {
            return;
        }

        var flag0 = ext.contains("Vulkan12") || ext.contains("VK_KHR_draw_indirect_count") || ext.contains("VK_AMD_draw_indirect_count") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            660, 661, flag0 + 662
        },
            "vkCmdDrawMeshTasksNV", "vkCmdDrawMeshTasksIndirectNV", "vkCmdDrawMeshTasksIndirectCountNV"
        ) || reportMissing("VK", "VK_NV_mesh_shader");
    }

    private static void check_NV_optical_flow(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_optical_flow")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            663, 664, 665, 666
        },
            "vkCreateOpticalFlowSessionNV", "vkDestroyOpticalFlowSessionNV", "vkBindOpticalFlowSessionImageNV", "vkCmdOpticalFlowExecuteNV"
        ) || reportMissing("VK", "VK_NV_optical_flow");
    }

    private static void check_NV_partitioned_acceleration_structure(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_partitioned_acceleration_structure")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            667, 668
        },
            "vkGetPartitionedAccelerationStructuresBuildSizesNV", "vkCmdBuildPartitionedAccelerationStructuresNV"
        ) || reportMissing("VK", "VK_NV_partitioned_acceleration_structure");
    }

    private static void check_NV_ray_tracing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_ray_tracing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, 680
        },
            "vkCreateAccelerationStructureNV", "vkDestroyAccelerationStructureNV", "vkGetAccelerationStructureMemoryRequirementsNV",
            "vkBindAccelerationStructureMemoryNV", "vkCmdBuildAccelerationStructureNV", "vkCmdCopyAccelerationStructureNV", "vkCmdTraceRaysNV",
            "vkCreateRayTracingPipelinesNV", "vkGetRayTracingShaderGroupHandlesNV", "vkGetAccelerationStructureHandleNV",
            "vkCmdWriteAccelerationStructuresPropertiesNV", "vkCompileDeferredNV"
        ) || reportMissing("VK", "VK_NV_ray_tracing");
    }

    private static void check_NV_scissor_exclusive(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_scissor_exclusive")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            681, 682
        },
            "vkCmdSetExclusiveScissorEnableNV", "vkCmdSetExclusiveScissorNV"
        ) || reportMissing("VK", "VK_NV_scissor_exclusive");
    }

    private static void check_NV_shading_rate_image(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_shading_rate_image")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            683, 684, 685
        },
            "vkCmdBindShadingRateImageNV", "vkCmdSetViewportShadingRatePaletteNV", "vkCmdSetCoarseSampleOrderNV"
        ) || reportMissing("VK", "VK_NV_shading_rate_image");
    }

    private static void check_NVX_binary_import(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NVX_binary_import")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            686, 687, 688, 689, 690
        },
            "vkCreateCuModuleNVX", "vkCreateCuFunctionNVX", "vkDestroyCuModuleNVX", "vkDestroyCuFunctionNVX", "vkCmdCuLaunchKernelNVX"
        ) || reportMissing("VK", "VK_NVX_binary_import");
    }

    private static void check_NVX_image_view_handle(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NVX_image_view_handle")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            691, 692, 693, 694
        },
            "vkGetImageViewHandleNVX", "vkGetImageViewHandle64NVX", "vkGetImageViewAddressNVX", "vkGetDeviceCombinedImageSamplerIndexNVX"
        ) || reportMissing("VK", "VK_NVX_image_view_handle");
    }

    private static void check_QCOM_queue_perf_hint(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_queue_perf_hint")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            695
        },
            "vkQueueSetPerfHintQCOM"
        ) || reportMissing("VK", "VK_QCOM_queue_perf_hint");
    }

    private static void check_QCOM_tile_memory_heap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_memory_heap")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            696
        },
            "vkCmdBindTileMemoryQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_memory_heap");
    }

    private static void check_QCOM_tile_properties(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_properties")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            697, 698
        },
            "vkGetFramebufferTilePropertiesQCOM", "vkGetDynamicRenderingTilePropertiesQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_properties");
    }

    private static void check_QCOM_tile_shading(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_shading")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            699, 700, 701
        },
            "vkCmdDispatchTileQCOM", "vkCmdBeginPerTileExecutionQCOM", "vkCmdEndPerTileExecutionQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_shading");
    }

    private static void check_VALVE_descriptor_set_host_mapping(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_VALVE_descriptor_set_host_mapping")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            702, 703
        },
            "vkGetDescriptorSetLayoutHostMappingInfoVALVE", "vkGetDescriptorSetHostMappingVALVE"
        ) || reportMissing("VK", "VK_VALVE_descriptor_set_host_mapping");
    }

}
