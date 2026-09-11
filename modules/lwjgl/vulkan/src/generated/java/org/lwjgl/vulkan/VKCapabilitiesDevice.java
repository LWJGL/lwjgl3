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

        var caps = new MemorySegment[699];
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
        vkCmdBeginCustomResolveEXT = caps[265];
        vkDebugMarkerSetObjectTagEXT = caps[266];
        vkDebugMarkerSetObjectNameEXT = caps[267];
        vkCmdDebugMarkerBeginEXT = caps[268];
        vkCmdDebugMarkerEndEXT = caps[269];
        vkCmdDebugMarkerInsertEXT = caps[270];
        vkCmdSetDepthBias2EXT = caps[271];
        vkCmdSetDepthClampRangeEXT = caps[272];
        vkGetDescriptorSetLayoutSizeEXT = caps[273];
        vkGetDescriptorSetLayoutBindingOffsetEXT = caps[274];
        vkGetDescriptorEXT = caps[275];
        vkCmdBindDescriptorBuffersEXT = caps[276];
        vkCmdSetDescriptorBufferOffsetsEXT = caps[277];
        vkCmdBindDescriptorBufferEmbeddedSamplersEXT = caps[278];
        vkGetBufferOpaqueCaptureDescriptorDataEXT = caps[279];
        vkGetImageOpaqueCaptureDescriptorDataEXT = caps[280];
        vkGetImageViewOpaqueCaptureDescriptorDataEXT = caps[281];
        vkGetSamplerOpaqueCaptureDescriptorDataEXT = caps[282];
        vkGetAccelerationStructureOpaqueCaptureDescriptorDataEXT = caps[283];
        vkWriteSamplerDescriptorsEXT = caps[284];
        vkWriteResourceDescriptorsEXT = caps[285];
        vkCmdBindSamplerHeapEXT = caps[286];
        vkCmdBindResourceHeapEXT = caps[287];
        vkCmdPushDataEXT = caps[288];
        vkGetImageOpaqueCaptureDataEXT = caps[289];
        vkRegisterCustomBorderColorEXT = caps[290];
        vkUnregisterCustomBorderColorEXT = caps[291];
        vkGetTensorOpaqueCaptureDataARM = caps[292];
        vkGetDeviceFaultInfoEXT = caps[293];
        vkGetGeneratedCommandsMemoryRequirementsEXT = caps[294];
        vkCmdPreprocessGeneratedCommandsEXT = caps[295];
        vkCmdExecuteGeneratedCommandsEXT = caps[296];
        vkCreateIndirectCommandsLayoutEXT = caps[297];
        vkDestroyIndirectCommandsLayoutEXT = caps[298];
        vkCreateIndirectExecutionSetEXT = caps[299];
        vkDestroyIndirectExecutionSetEXT = caps[300];
        vkUpdateIndirectExecutionSetPipelineEXT = caps[301];
        vkUpdateIndirectExecutionSetShaderEXT = caps[302];
        vkCmdSetDiscardRectangleEXT = caps[303];
        vkCmdSetDiscardRectangleEnableEXT = caps[304];
        vkCmdSetDiscardRectangleModeEXT = caps[305];
        vkDisplayPowerControlEXT = caps[306];
        vkRegisterDeviceEventEXT = caps[307];
        vkRegisterDisplayEventEXT = caps[308];
        vkGetSwapchainCounterEXT = caps[309];
        vkCmdSetCullModeEXT = caps[310];
        vkCmdSetFrontFaceEXT = caps[311];
        vkCmdSetPrimitiveTopologyEXT = caps[312];
        vkCmdSetViewportWithCountEXT = caps[313];
        vkCmdSetScissorWithCountEXT = caps[314];
        vkCmdBindVertexBuffers2EXT = caps[315];
        vkCmdSetDepthTestEnableEXT = caps[316];
        vkCmdSetDepthWriteEnableEXT = caps[317];
        vkCmdSetDepthCompareOpEXT = caps[318];
        vkCmdSetDepthBoundsTestEnableEXT = caps[319];
        vkCmdSetStencilTestEnableEXT = caps[320];
        vkCmdSetStencilOpEXT = caps[321];
        vkCmdSetPatchControlPointsEXT = caps[322];
        vkCmdSetRasterizerDiscardEnableEXT = caps[323];
        vkCmdSetDepthBiasEnableEXT = caps[324];
        vkCmdSetLogicOpEXT = caps[325];
        vkCmdSetPrimitiveRestartEnableEXT = caps[326];
        vkCmdSetDepthClampEnableEXT = caps[327];
        vkCmdSetPolygonModeEXT = caps[328];
        vkCmdSetRasterizationSamplesEXT = caps[329];
        vkCmdSetSampleMaskEXT = caps[330];
        vkCmdSetAlphaToCoverageEnableEXT = caps[331];
        vkCmdSetAlphaToOneEnableEXT = caps[332];
        vkCmdSetLogicOpEnableEXT = caps[333];
        vkCmdSetColorBlendEnableEXT = caps[334];
        vkCmdSetColorBlendEquationEXT = caps[335];
        vkCmdSetColorWriteMaskEXT = caps[336];
        vkCmdSetTessellationDomainOriginEXT = caps[337];
        vkCmdSetRasterizationStreamEXT = caps[338];
        vkCmdSetConservativeRasterizationModeEXT = caps[339];
        vkCmdSetExtraPrimitiveOverestimationSizeEXT = caps[340];
        vkCmdSetDepthClipEnableEXT = caps[341];
        vkCmdSetSampleLocationsEnableEXT = caps[342];
        vkCmdSetColorBlendAdvancedEXT = caps[343];
        vkCmdSetProvokingVertexModeEXT = caps[344];
        vkCmdSetLineRasterizationModeEXT = caps[345];
        vkCmdSetLineStippleEnableEXT = caps[346];
        vkCmdSetDepthClipNegativeOneToOneEXT = caps[347];
        vkCmdSetViewportWScalingEnableNV = caps[348];
        vkCmdSetViewportSwizzleNV = caps[349];
        vkCmdSetCoverageToColorEnableNV = caps[350];
        vkCmdSetCoverageToColorLocationNV = caps[351];
        vkCmdSetCoverageModulationModeNV = caps[352];
        vkCmdSetCoverageModulationTableEnableNV = caps[353];
        vkCmdSetCoverageModulationTableNV = caps[354];
        vkCmdSetShadingRateImageEnableNV = caps[355];
        vkCmdSetRepresentativeFragmentTestEnableNV = caps[356];
        vkCmdSetCoverageReductionModeNV = caps[357];
        vkGetMemoryHostPointerPropertiesEXT = caps[358];
        vkGetMemoryMetalHandleEXT = caps[359];
        vkGetMemoryMetalHandlePropertiesEXT = caps[360];
        vkCmdEndRendering2EXT = caps[361];
        vkAcquireFullScreenExclusiveModeEXT = caps[362];
        vkReleaseFullScreenExclusiveModeEXT = caps[363];
        vkGetDeviceGroupSurfacePresentModes2EXT = caps[364];
        vkSetHdrMetadataEXT = caps[365];
        vkCopyMemoryToImageEXT = caps[366];
        vkCopyImageToMemoryEXT = caps[367];
        vkCopyImageToImageEXT = caps[368];
        vkTransitionImageLayoutEXT = caps[369];
        vkGetImageSubresourceLayout2EXT = caps[370];
        vkResetQueryPoolEXT = caps[371];
        vkGetImageDrmFormatModifierPropertiesEXT = caps[372];
        vkCmdSetLineStippleEXT = caps[373];
        vkCmdDecompressMemoryEXT = caps[374];
        vkCmdDecompressMemoryIndirectCountEXT = caps[375];
        vkCmdDrawMeshTasksEXT = caps[376];
        vkCmdDrawMeshTasksIndirectEXT = caps[377];
        vkCmdDrawMeshTasksIndirectCountEXT = caps[378];
        vkExportMetalObjectsEXT = caps[379];
        vkCmdDrawMultiEXT = caps[380];
        vkCmdDrawMultiIndexedEXT = caps[381];
        vkCreateMicromapEXT = caps[382];
        vkDestroyMicromapEXT = caps[383];
        vkCmdBuildMicromapsEXT = caps[384];
        vkBuildMicromapsEXT = caps[385];
        vkCopyMicromapEXT = caps[386];
        vkCopyMicromapToMemoryEXT = caps[387];
        vkCopyMemoryToMicromapEXT = caps[388];
        vkWriteMicromapsPropertiesEXT = caps[389];
        vkCmdCopyMicromapEXT = caps[390];
        vkCmdCopyMicromapToMemoryEXT = caps[391];
        vkCmdCopyMemoryToMicromapEXT = caps[392];
        vkCmdWriteMicromapsPropertiesEXT = caps[393];
        vkGetDeviceMicromapCompatibilityEXT = caps[394];
        vkGetMicromapBuildSizesEXT = caps[395];
        vkSetDeviceMemoryPriorityEXT = caps[396];
        vkGetPipelinePropertiesEXT = caps[397];
        vkSetSwapchainPresentTimingQueueSizeEXT = caps[398];
        vkGetSwapchainTimingPropertiesEXT = caps[399];
        vkGetSwapchainTimeDomainPropertiesEXT = caps[400];
        vkGetPastPresentationTimingEXT = caps[401];
        vkCmdSetPrimitiveRestartIndexEXT = caps[402];
        vkCreatePrivateDataSlotEXT = caps[403];
        vkDestroyPrivateDataSlotEXT = caps[404];
        vkSetPrivateDataEXT = caps[405];
        vkGetPrivateDataEXT = caps[406];
        vkCmdSetSampleLocationsEXT = caps[407];
        vkGetShaderModuleIdentifierEXT = caps[408];
        vkGetShaderModuleCreateInfoIdentifierEXT = caps[409];
        vkCreateShadersEXT = caps[410];
        vkDestroyShaderEXT = caps[411];
        vkGetShaderBinaryDataEXT = caps[412];
        vkCmdBindShadersEXT = caps[413];
        vkCmdSetVertexInputEXT = caps[414];
        vkReleaseSwapchainImagesEXT = caps[415];
        vkCmdBindTransformFeedbackBuffersEXT = caps[416];
        vkCmdBeginTransformFeedbackEXT = caps[417];
        vkCmdEndTransformFeedbackEXT = caps[418];
        vkCmdBeginQueryIndexedEXT = caps[419];
        vkCmdEndQueryIndexedEXT = caps[420];
        vkCmdDrawIndirectByteCountEXT = caps[421];
        vkCreateValidationCacheEXT = caps[422];
        vkDestroyValidationCacheEXT = caps[423];
        vkMergeValidationCachesEXT = caps[424];
        vkGetValidationCacheDataEXT = caps[425];
        vkGetRefreshCycleDurationGOOGLE = caps[426];
        vkGetPastPresentationTimingGOOGLE = caps[427];
        vkCmdDrawClusterHUAWEI = caps[428];
        vkCmdDrawClusterIndirectHUAWEI = caps[429];
        vkCmdBindInvocationMaskHUAWEI = caps[430];
        vkGetDeviceSubpassShadingMaxWorkgroupSizeHUAWEI = caps[431];
        vkCmdSubpassShadingHUAWEI = caps[432];
        vkInitializePerformanceApiINTEL = caps[433];
        vkUninitializePerformanceApiINTEL = caps[434];
        vkCmdSetPerformanceMarkerINTEL = caps[435];
        vkCmdSetPerformanceStreamMarkerINTEL = caps[436];
        vkCmdSetPerformanceOverrideINTEL = caps[437];
        vkAcquirePerformanceConfigurationINTEL = caps[438];
        vkReleasePerformanceConfigurationINTEL = caps[439];
        vkQueueSetPerformanceConfigurationINTEL = caps[440];
        vkGetPerformanceParameterINTEL = caps[441];
        vkCreateAccelerationStructureKHR = caps[442];
        vkDestroyAccelerationStructureKHR = caps[443];
        vkCmdBuildAccelerationStructuresKHR = caps[444];
        vkCmdBuildAccelerationStructuresIndirectKHR = caps[445];
        vkBuildAccelerationStructuresKHR = caps[446];
        vkCopyAccelerationStructureKHR = caps[447];
        vkCopyAccelerationStructureToMemoryKHR = caps[448];
        vkCopyMemoryToAccelerationStructureKHR = caps[449];
        vkWriteAccelerationStructuresPropertiesKHR = caps[450];
        vkCmdCopyAccelerationStructureKHR = caps[451];
        vkCmdCopyAccelerationStructureToMemoryKHR = caps[452];
        vkCmdCopyMemoryToAccelerationStructureKHR = caps[453];
        vkGetAccelerationStructureDeviceAddressKHR = caps[454];
        vkCmdWriteAccelerationStructuresPropertiesKHR = caps[455];
        vkGetDeviceAccelerationStructureCompatibilityKHR = caps[456];
        vkGetAccelerationStructureBuildSizesKHR = caps[457];
        vkBindBufferMemory2KHR = caps[458];
        vkBindImageMemory2KHR = caps[459];
        vkGetBufferDeviceAddressKHR = caps[460];
        vkGetBufferOpaqueCaptureAddressKHR = caps[461];
        vkGetDeviceMemoryOpaqueCaptureAddressKHR = caps[462];
        vkGetCalibratedTimestampsKHR = caps[463];
        vkCmdCopyBuffer2KHR = caps[464];
        vkCmdCopyImage2KHR = caps[465];
        vkCmdCopyBufferToImage2KHR = caps[466];
        vkCmdCopyImageToBuffer2KHR = caps[467];
        vkCmdBlitImage2KHR = caps[468];
        vkCmdResolveImage2KHR = caps[469];
        vkCmdCopyMemoryIndirectKHR = caps[470];
        vkCmdCopyMemoryToImageIndirectKHR = caps[471];
        vkCreateRenderPass2KHR = caps[472];
        vkCmdBeginRenderPass2KHR = caps[473];
        vkCmdNextSubpass2KHR = caps[474];
        vkCmdEndRenderPass2KHR = caps[475];
        vkCreateDeferredOperationKHR = caps[476];
        vkDestroyDeferredOperationKHR = caps[477];
        vkGetDeferredOperationMaxConcurrencyKHR = caps[478];
        vkGetDeferredOperationResultKHR = caps[479];
        vkDeferredOperationJoinKHR = caps[480];
        vkCreateDescriptorUpdateTemplateKHR = caps[481];
        vkDestroyDescriptorUpdateTemplateKHR = caps[482];
        vkUpdateDescriptorSetWithTemplateKHR = caps[483];
        vkCmdPushDescriptorSetWithTemplateKHR = caps[484];
        vkCmdBindIndexBuffer3KHR = caps[485];
        vkCmdBindVertexBuffers3KHR = caps[486];
        vkCmdDrawIndirect2KHR = caps[487];
        vkCmdDrawIndexedIndirect2KHR = caps[488];
        vkCmdDispatchIndirect2KHR = caps[489];
        vkCmdCopyMemoryKHR = caps[490];
        vkCmdCopyMemoryToImageKHR = caps[491];
        vkCmdCopyImageToMemoryKHR = caps[492];
        vkCmdUpdateMemoryKHR = caps[493];
        vkCmdFillMemoryKHR = caps[494];
        vkCmdCopyQueryPoolResultsToMemoryKHR = caps[495];
        vkCmdDrawIndirectCount2KHR = caps[496];
        vkCmdDrawIndexedIndirectCount2KHR = caps[497];
        vkCmdBeginConditionalRendering2EXT = caps[498];
        vkCmdBindTransformFeedbackBuffers2EXT = caps[499];
        vkCmdBeginTransformFeedback2EXT = caps[500];
        vkCmdEndTransformFeedback2EXT = caps[501];
        vkCmdDrawIndirectByteCount2EXT = caps[502];
        vkCmdDrawMeshTasksIndirect2EXT = caps[503];
        vkCmdDrawMeshTasksIndirectCount2EXT = caps[504];
        vkCmdWriteMarkerToMemoryAMD = caps[505];
        vkCreateAccelerationStructure2KHR = caps[506];
        vkGetDeviceFaultReportsKHR = caps[507];
        vkGetDeviceFaultDebugInfoKHR = caps[508];
        vkGetDeviceGroupPeerMemoryFeaturesKHR = caps[509];
        vkCmdSetDeviceMaskKHR = caps[510];
        vkCmdDispatchBaseKHR = caps[511];
        vkGetDeviceGroupPresentCapabilitiesKHR = caps[512];
        vkGetDeviceGroupSurfacePresentModesKHR = caps[513];
        vkAcquireNextImage2KHR = caps[514];
        vkCreateSharedSwapchainsKHR = caps[515];
        vkCmdDrawIndirectCountKHR = caps[516];
        vkCmdDrawIndexedIndirectCountKHR = caps[517];
        vkCmdBeginRenderingKHR = caps[518];
        vkCmdEndRenderingKHR = caps[519];
        vkCmdSetRenderingAttachmentLocationsKHR = caps[520];
        vkCmdSetRenderingInputAttachmentIndicesKHR = caps[521];
        vkImportFenceFdKHR = caps[522];
        vkGetFenceFdKHR = caps[523];
        vkImportFenceWin32HandleKHR = caps[524];
        vkGetFenceWin32HandleKHR = caps[525];
        vkGetMemoryFdKHR = caps[526];
        vkGetMemoryFdPropertiesKHR = caps[527];
        vkGetMemoryWin32HandleKHR = caps[528];
        vkGetMemoryWin32HandlePropertiesKHR = caps[529];
        vkImportSemaphoreFdKHR = caps[530];
        vkGetSemaphoreFdKHR = caps[531];
        vkImportSemaphoreWin32HandleKHR = caps[532];
        vkGetSemaphoreWin32HandleKHR = caps[533];
        vkCmdSetFragmentShadingRateKHR = caps[534];
        vkGetImageMemoryRequirements2KHR = caps[535];
        vkGetBufferMemoryRequirements2KHR = caps[536];
        vkGetImageSparseMemoryRequirements2KHR = caps[537];
        vkCmdSetLineStippleKHR = caps[538];
        vkTrimCommandPoolKHR = caps[539];
        vkCmdEndRendering2KHR = caps[540];
        vkGetDescriptorSetLayoutSupportKHR = caps[541];
        vkGetDeviceBufferMemoryRequirementsKHR = caps[542];
        vkGetDeviceImageMemoryRequirementsKHR = caps[543];
        vkGetDeviceImageSparseMemoryRequirementsKHR = caps[544];
        vkCmdBindIndexBuffer2KHR = caps[545];
        vkGetRenderingAreaGranularityKHR = caps[546];
        vkGetDeviceImageSubresourceLayoutKHR = caps[547];
        vkGetImageSubresourceLayout2KHR = caps[548];
        vkCmdBindDescriptorSets2KHR = caps[549];
        vkCmdPushConstants2KHR = caps[550];
        vkCmdPushDescriptorSet2KHR = caps[551];
        vkCmdPushDescriptorSetWithTemplate2KHR = caps[552];
        vkCmdSetDescriptorBufferOffsets2EXT = caps[553];
        vkCmdBindDescriptorBufferEmbeddedSamplers2EXT = caps[554];
        vkMapMemory2KHR = caps[555];
        vkUnmapMemory2KHR = caps[556];
        vkAcquireProfilingLockKHR = caps[557];
        vkReleaseProfilingLockKHR = caps[558];
        vkCreatePipelineBinariesKHR = caps[559];
        vkDestroyPipelineBinaryKHR = caps[560];
        vkGetPipelineKeyKHR = caps[561];
        vkGetPipelineBinaryDataKHR = caps[562];
        vkReleaseCapturedPipelineDataKHR = caps[563];
        vkGetPipelineExecutablePropertiesKHR = caps[564];
        vkGetPipelineExecutableStatisticsKHR = caps[565];
        vkGetPipelineExecutableInternalRepresentationsKHR = caps[566];
        vkWaitForPresentKHR = caps[567];
        vkWaitForPresent2KHR = caps[568];
        vkCmdPushDescriptorSetKHR = caps[569];
        vkCmdTraceRaysIndirect2KHR = caps[570];
        vkCmdTraceRaysKHR = caps[571];
        vkCreateRayTracingPipelinesKHR = caps[572];
        vkGetRayTracingShaderGroupHandlesKHR = caps[573];
        vkGetRayTracingCaptureReplayShaderGroupHandlesKHR = caps[574];
        vkCmdTraceRaysIndirectKHR = caps[575];
        vkGetRayTracingShaderGroupStackSizeKHR = caps[576];
        vkCmdSetRayTracingPipelineStackSizeKHR = caps[577];
        vkCreateSamplerYcbcrConversionKHR = caps[578];
        vkDestroySamplerYcbcrConversionKHR = caps[579];
        vkGetSwapchainStatusKHR = caps[580];
        vkCreateSwapchainKHR = caps[581];
        vkDestroySwapchainKHR = caps[582];
        vkGetSwapchainImagesKHR = caps[583];
        vkAcquireNextImageKHR = caps[584];
        vkQueuePresentKHR = caps[585];
        vkReleaseSwapchainImagesKHR = caps[586];
        vkCmdSetEvent2KHR = caps[587];
        vkCmdResetEvent2KHR = caps[588];
        vkCmdWaitEvents2KHR = caps[589];
        vkCmdPipelineBarrier2KHR = caps[590];
        vkCmdWriteTimestamp2KHR = caps[591];
        vkQueueSubmit2KHR = caps[592];
        vkGetSemaphoreCounterValueKHR = caps[593];
        vkWaitSemaphoresKHR = caps[594];
        vkSignalSemaphoreKHR = caps[595];
        vkCmdDecodeVideoKHR = caps[596];
        vkGetEncodedVideoSessionParametersKHR = caps[597];
        vkCmdEncodeVideoKHR = caps[598];
        vkCreateVideoSessionKHR = caps[599];
        vkDestroyVideoSessionKHR = caps[600];
        vkGetVideoSessionMemoryRequirementsKHR = caps[601];
        vkBindVideoSessionMemoryKHR = caps[602];
        vkCreateVideoSessionParametersKHR = caps[603];
        vkUpdateVideoSessionParametersKHR = caps[604];
        vkDestroyVideoSessionParametersKHR = caps[605];
        vkCmdBeginVideoCodingKHR = caps[606];
        vkCmdEndVideoCodingKHR = caps[607];
        vkCmdControlVideoCodingKHR = caps[608];
        vkCmdSetViewportWScalingNV = caps[609];
        vkGetClusterAccelerationStructureBuildSizesNV = caps[610];
        vkCmdBuildClusterAccelerationStructureIndirectNV = caps[611];
        vkCmdSetComputeOccupancyPriorityNV = caps[612];
        vkConvertCooperativeVectorMatrixNV = caps[613];
        vkCmdConvertCooperativeVectorMatrixNV = caps[614];
        vkCmdCopyMemoryIndirectNV = caps[615];
        vkCmdCopyMemoryToImageIndirectNV = caps[616];
        vkCreateCudaModuleNV = caps[617];
        vkGetCudaModuleCacheNV = caps[618];
        vkCreateCudaFunctionNV = caps[619];
        vkDestroyCudaModuleNV = caps[620];
        vkDestroyCudaFunctionNV = caps[621];
        vkCmdCudaLaunchKernelNV = caps[622];
        vkCmdSetCheckpointNV = caps[623];
        vkGetQueueCheckpointDataNV = caps[624];
        vkGetQueueCheckpointData2NV = caps[625];
        vkGetGeneratedCommandsMemoryRequirementsNV = caps[626];
        vkCmdPreprocessGeneratedCommandsNV = caps[627];
        vkCmdExecuteGeneratedCommandsNV = caps[628];
        vkCmdBindPipelineShaderGroupNV = caps[629];
        vkCreateIndirectCommandsLayoutNV = caps[630];
        vkDestroyIndirectCommandsLayoutNV = caps[631];
        vkGetPipelineIndirectMemoryRequirementsNV = caps[632];
        vkCmdUpdatePipelineIndirectBufferNV = caps[633];
        vkGetPipelineIndirectDeviceAddressNV = caps[634];
        vkCreateExternalComputeQueueNV = caps[635];
        vkDestroyExternalComputeQueueNV = caps[636];
        vkGetExternalComputeQueueDataNV = caps[637];
        vkGetMemoryRemoteAddressNV = caps[638];
        vkGetMemoryWin32HandleNV = caps[639];
        vkCmdSetFragmentShadingRateEnumNV = caps[640];
        vkSetLatencySleepModeLegacyNV = caps[641];
        vkLatencySleepLegacyNV = caps[642];
        vkSetLatencyMarkerLegacyNV = caps[643];
        vkGetLatencyTimingsLegacyNV = caps[644];
        vkQueueNotifyOutOfBandLegacyNV = caps[645];
        vkGetSleepStatusLegacyNV = caps[646];
        vkShutdownLatencyDeviceLegacyNV = caps[647];
        vkSetLatencySleepModeNV = caps[648];
        vkLatencySleepNV = caps[649];
        vkSetLatencyMarkerNV = caps[650];
        vkGetLatencyTimingsNV = caps[651];
        vkQueueNotifyOutOfBandNV = caps[652];
        vkCmdDecompressMemoryNV = caps[653];
        vkCmdDecompressMemoryIndirectCountNV = caps[654];
        vkCmdDrawMeshTasksNV = caps[655];
        vkCmdDrawMeshTasksIndirectNV = caps[656];
        vkCmdDrawMeshTasksIndirectCountNV = caps[657];
        vkCreateOpticalFlowSessionNV = caps[658];
        vkDestroyOpticalFlowSessionNV = caps[659];
        vkBindOpticalFlowSessionImageNV = caps[660];
        vkCmdOpticalFlowExecuteNV = caps[661];
        vkGetPartitionedAccelerationStructuresBuildSizesNV = caps[662];
        vkCmdBuildPartitionedAccelerationStructuresNV = caps[663];
        vkCreateAccelerationStructureNV = caps[664];
        vkDestroyAccelerationStructureNV = caps[665];
        vkGetAccelerationStructureMemoryRequirementsNV = caps[666];
        vkBindAccelerationStructureMemoryNV = caps[667];
        vkCmdBuildAccelerationStructureNV = caps[668];
        vkCmdCopyAccelerationStructureNV = caps[669];
        vkCmdTraceRaysNV = caps[670];
        vkCreateRayTracingPipelinesNV = caps[671];
        vkGetRayTracingShaderGroupHandlesNV = caps[672];
        vkGetAccelerationStructureHandleNV = caps[673];
        vkCmdWriteAccelerationStructuresPropertiesNV = caps[674];
        vkCompileDeferredNV = caps[675];
        vkCmdSetExclusiveScissorEnableNV = caps[676];
        vkCmdSetExclusiveScissorNV = caps[677];
        vkCmdBindShadingRateImageNV = caps[678];
        vkCmdSetViewportShadingRatePaletteNV = caps[679];
        vkCmdSetCoarseSampleOrderNV = caps[680];
        vkCreateCuModuleNVX = caps[681];
        vkCreateCuFunctionNVX = caps[682];
        vkDestroyCuModuleNVX = caps[683];
        vkDestroyCuFunctionNVX = caps[684];
        vkCmdCuLaunchKernelNVX = caps[685];
        vkGetImageViewHandleNVX = caps[686];
        vkGetImageViewHandle64NVX = caps[687];
        vkGetImageViewAddressNVX = caps[688];
        vkGetDeviceCombinedImageSamplerIndexNVX = caps[689];
        vkQueueSetPerfHintQCOM = caps[690];
        vkCmdBindTileMemoryQCOM = caps[691];
        vkGetFramebufferTilePropertiesQCOM = caps[692];
        vkGetDynamicRenderingTilePropertiesQCOM = caps[693];
        vkCmdDispatchTileQCOM = caps[694];
        vkCmdBeginPerTileExecutionQCOM = caps[695];
        vkCmdEndPerTileExecutionQCOM = caps[696];
        vkGetDescriptorSetLayoutHostMappingInfoVALVE = caps[697];
        vkGetDescriptorSetHostMappingVALVE = caps[698];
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

    private static void check_EXT_custom_resolve(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_custom_resolve")) {
            return;
        }

        var flag0 = ext.contains("VK_KHR_dynamic_rendering") || ext.contains("Vulkan13") ? 0 : Integer.MIN_VALUE;

        var _ = checkFunctions(provider, caps, new int[] {
            flag0 + 265
        },
            "vkCmdBeginCustomResolveEXT"
        ) || reportMissing("VK", "VK_EXT_custom_resolve");
    }

    private static void check_EXT_debug_marker(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_debug_marker")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            266, 267, 268, 269, 270
        },
            "vkDebugMarkerSetObjectTagEXT", "vkDebugMarkerSetObjectNameEXT", "vkCmdDebugMarkerBeginEXT", "vkCmdDebugMarkerEndEXT", "vkCmdDebugMarkerInsertEXT"
        ) || reportMissing("VK", "VK_EXT_debug_marker");
    }

    private static void check_EXT_depth_bias_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_depth_bias_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            271
        },
            "vkCmdSetDepthBias2EXT"
        ) || reportMissing("VK", "VK_EXT_depth_bias_control");
    }

    private static void check_EXT_depth_clamp_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_depth_clamp_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            272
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
            273, 274, 275, 276, 277, 278, 279, 280, 281, 282, flag0 + 283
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
            284, 285, 286, 287, 288, 289, flag0 + 290, flag0 + 291, flag2 + 292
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
            293
        },
            "vkGetDeviceFaultInfoEXT"
        ) || reportMissing("VK", "VK_EXT_device_fault");
    }

    private static void check_EXT_device_generated_commands(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_device_generated_commands")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            294, 295, 296, 297, 298, 299, 300, 301, 302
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
            303, 304, 305
        },
            "vkCmdSetDiscardRectangleEXT", "vkCmdSetDiscardRectangleEnableEXT", "vkCmdSetDiscardRectangleModeEXT"
        ) || reportMissing("VK", "VK_EXT_discard_rectangles");
    }

    private static void check_EXT_display_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_display_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            306, 307, 308, 309
        },
            "vkDisplayPowerControlEXT", "vkRegisterDeviceEventEXT", "vkRegisterDisplayEventEXT", "vkGetSwapchainCounterEXT"
        ) || reportMissing("VK", "VK_EXT_display_control");
    }

    private static void check_EXT_extended_dynamic_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_extended_dynamic_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            310, 311, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321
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
            322, 323, 324, 325, 326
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
            327, 328, 329, 330, 331, 332, 333, 334, 335, 336, flag0 + 337, flag1 + 338, flag2 + 339, flag2 + 340, flag4 + 341, flag5 + 342, flag6 + 343,
            flag7 + 344, flag8 + 345, flag8 + 346, flag10 + 347, flag11 + 348, flag12 + 349, flag13 + 350, flag13 + 351, flag15 + 352, flag15 + 353,
            flag15 + 354, flag18 + 355, flag19 + 356, flag20 + 357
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
            358
        },
            "vkGetMemoryHostPointerPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_external_memory_host");
    }

    private static void check_EXT_external_memory_metal(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_external_memory_metal")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            359, 360
        },
            "vkGetMemoryMetalHandleEXT", "vkGetMemoryMetalHandlePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_external_memory_metal");
    }

    private static void check_EXT_fragment_density_map_offset(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_fragment_density_map_offset")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            361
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
            362, 363, flag0 + 364
        },
            "vkAcquireFullScreenExclusiveModeEXT", "vkReleaseFullScreenExclusiveModeEXT", "vkGetDeviceGroupSurfacePresentModes2EXT"
        ) || reportMissing("VK", "VK_EXT_full_screen_exclusive");
    }

    private static void check_EXT_hdr_metadata(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_hdr_metadata")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            365
        },
            "vkSetHdrMetadataEXT"
        ) || reportMissing("VK", "VK_EXT_hdr_metadata");
    }

    private static void check_EXT_host_image_copy(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_host_image_copy")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            366, 367, 368, 369, 370
        },
            "vkCopyMemoryToImageEXT", "vkCopyImageToMemoryEXT", "vkCopyImageToImageEXT", "vkTransitionImageLayoutEXT", "vkGetImageSubresourceLayout2EXT"
        ) || reportMissing("VK", "VK_EXT_host_image_copy");
    }

    private static void check_EXT_host_query_reset(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_host_query_reset")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            371
        },
            "vkResetQueryPoolEXT"
        ) || reportMissing("VK", "VK_EXT_host_query_reset");
    }

    private static void check_EXT_image_compression_control(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_image_compression_control")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            370
        },
            "vkGetImageSubresourceLayout2EXT"
        ) || reportMissing("VK", "VK_EXT_image_compression_control");
    }

    private static void check_EXT_image_drm_format_modifier(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_image_drm_format_modifier")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            372
        },
            "vkGetImageDrmFormatModifierPropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_image_drm_format_modifier");
    }

    private static void check_EXT_line_rasterization(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_line_rasterization")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            373
        },
            "vkCmdSetLineStippleEXT"
        ) || reportMissing("VK", "VK_EXT_line_rasterization");
    }

    private static void check_EXT_memory_decompression(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_memory_decompression")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            374, 375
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
            376, 377, flag0 + 378
        },
            "vkCmdDrawMeshTasksEXT", "vkCmdDrawMeshTasksIndirectEXT", "vkCmdDrawMeshTasksIndirectCountEXT"
        ) || reportMissing("VK", "VK_EXT_mesh_shader");
    }

    private static void check_EXT_metal_objects(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_metal_objects")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            379
        },
            "vkExportMetalObjectsEXT"
        ) || reportMissing("VK", "VK_EXT_metal_objects");
    }

    private static void check_EXT_multi_draw(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_multi_draw")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            380, 381
        },
            "vkCmdDrawMultiEXT", "vkCmdDrawMultiIndexedEXT"
        ) || reportMissing("VK", "VK_EXT_multi_draw");
    }

    private static void check_EXT_opacity_micromap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_opacity_micromap")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            382, 383, 384, 385, 386, 387, 388, 389, 390, 391, 392, 393, 394, 395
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
            396
        },
            "vkSetDeviceMemoryPriorityEXT"
        ) || reportMissing("VK", "VK_EXT_pageable_device_local_memory");
    }

    private static void check_EXT_pipeline_properties(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_pipeline_properties")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            397
        },
            "vkGetPipelinePropertiesEXT"
        ) || reportMissing("VK", "VK_EXT_pipeline_properties");
    }

    private static void check_EXT_present_timing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_present_timing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            398, 399, 400, 401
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
            402
        },
            "vkCmdSetPrimitiveRestartIndexEXT"
        ) || reportMissing("VK", "VK_EXT_primitive_restart_index");
    }

    private static void check_EXT_private_data(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_private_data")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            403, 404, 405, 406
        },
            "vkCreatePrivateDataSlotEXT", "vkDestroyPrivateDataSlotEXT", "vkSetPrivateDataEXT", "vkGetPrivateDataEXT"
        ) || reportMissing("VK", "VK_EXT_private_data");
    }

    private static void check_EXT_sample_locations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_sample_locations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            407
        },
            "vkCmdSetSampleLocationsEXT"
        ) || reportMissing("VK", "VK_EXT_sample_locations");
    }

    private static void check_EXT_shader_module_identifier(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_shader_module_identifier")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            408, 409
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
            410, 411, 412, 413, 310, 311, 312, 313, 314, 315, 316, 317, 318, 319, 320, 321, 414, 322, 323, 324, 325, 326, 337, 327, 328, 329, 330, 331, 332,
            333, 334, 335, 336, flag0 + 338, flag1 + 339, flag1 + 340, flag3 + 341, flag4 + 342, flag5 + 343, flag6 + 344, flag7 + 345, flag7 + 346,
            flag9 + 347, flag10 + 348, flag11 + 349, flag12 + 350, flag12 + 351, flag14 + 352, flag14 + 353, flag14 + 354, flag17 + 355, flag18 + 356,
            flag19 + 357, flag20 + 272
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
            415
        },
            "vkReleaseSwapchainImagesEXT"
        ) || reportMissing("VK", "VK_EXT_swapchain_maintenance1");
    }

    private static void check_EXT_transform_feedback(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_transform_feedback")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            416, 417, 418, 419, 420, 421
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
            422, 423, 424, 425
        },
            "vkCreateValidationCacheEXT", "vkDestroyValidationCacheEXT", "vkMergeValidationCachesEXT", "vkGetValidationCacheDataEXT"
        ) || reportMissing("VK", "VK_EXT_validation_cache");
    }

    private static void check_EXT_vertex_input_dynamic_state(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_EXT_vertex_input_dynamic_state")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            414
        },
            "vkCmdSetVertexInputEXT"
        ) || reportMissing("VK", "VK_EXT_vertex_input_dynamic_state");
    }

    private static void check_GOOGLE_display_timing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_GOOGLE_display_timing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            426, 427
        },
            "vkGetRefreshCycleDurationGOOGLE", "vkGetPastPresentationTimingGOOGLE"
        ) || reportMissing("VK", "VK_GOOGLE_display_timing");
    }

    private static void check_HUAWEI_cluster_culling_shader(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_cluster_culling_shader")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            428, 429
        },
            "vkCmdDrawClusterHUAWEI", "vkCmdDrawClusterIndirectHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_cluster_culling_shader");
    }

    private static void check_HUAWEI_invocation_mask(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_invocation_mask")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            430
        },
            "vkCmdBindInvocationMaskHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_invocation_mask");
    }

    private static void check_HUAWEI_subpass_shading(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_HUAWEI_subpass_shading")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            431, 432
        },
            "vkGetDeviceSubpassShadingMaxWorkgroupSizeHUAWEI", "vkCmdSubpassShadingHUAWEI"
        ) || reportMissing("VK", "VK_HUAWEI_subpass_shading");
    }

    private static void check_INTEL_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_INTEL_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            433, 434, 435, 436, 437, 438, 439, 440, 441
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
            442, 443, 444, 445, 446, 447, 448, 449, 450, 451, 452, 453, 454, 455, 456, 457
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
            458, 459
        },
            "vkBindBufferMemory2KHR", "vkBindImageMemory2KHR"
        ) || reportMissing("VK", "VK_KHR_bind_memory2");
    }

    private static void check_KHR_buffer_device_address(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_buffer_device_address")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            460, 461, 462
        },
            "vkGetBufferDeviceAddressKHR", "vkGetBufferOpaqueCaptureAddressKHR", "vkGetDeviceMemoryOpaqueCaptureAddressKHR"
        ) || reportMissing("VK", "VK_KHR_buffer_device_address");
    }

    private static void check_KHR_calibrated_timestamps(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_calibrated_timestamps")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            463
        },
            "vkGetCalibratedTimestampsKHR"
        ) || reportMissing("VK", "VK_KHR_calibrated_timestamps");
    }

    private static void check_KHR_copy_commands2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_copy_commands2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            464, 465, 466, 467, 468, 469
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
            470, 471
        },
            "vkCmdCopyMemoryIndirectKHR", "vkCmdCopyMemoryToImageIndirectKHR"
        ) || reportMissing("VK", "VK_KHR_copy_memory_indirect");
    }

    private static void check_KHR_create_renderpass2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_create_renderpass2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            472, 473, 474, 475
        },
            "vkCreateRenderPass2KHR", "vkCmdBeginRenderPass2KHR", "vkCmdNextSubpass2KHR", "vkCmdEndRenderPass2KHR"
        ) || reportMissing("VK", "VK_KHR_create_renderpass2");
    }

    private static void check_KHR_deferred_host_operations(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_deferred_host_operations")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            476, 477, 478, 479, 480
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
            481, 482, 483, flag0 + 484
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
            485, 486, 487, 488, 489, 490, 491, 492, 493, 494, 495, flag0 + 496, flag0 + 497, flag2 + 498, flag3 + 499, flag3 + 500, flag3 + 501, flag3 + 502,
            flag7 + 503, flag8 + 504, flag9 + 505, flag10 + 506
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
            507, 508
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
            509, 510, 511, flag0 + 512, flag0 + 513, flag2 + 514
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
            515
        },
            "vkCreateSharedSwapchainsKHR"
        ) || reportMissing("VK", "VK_KHR_display_swapchain");
    }

    private static void check_KHR_draw_indirect_count(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_draw_indirect_count")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            516, 517
        },
            "vkCmdDrawIndirectCountKHR", "vkCmdDrawIndexedIndirectCountKHR"
        ) || reportMissing("VK", "VK_KHR_draw_indirect_count");
    }

    private static void check_KHR_dynamic_rendering(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_dynamic_rendering")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            518, 519
        },
            "vkCmdBeginRenderingKHR", "vkCmdEndRenderingKHR"
        ) || reportMissing("VK", "VK_KHR_dynamic_rendering");
    }

    private static void check_KHR_dynamic_rendering_local_read(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_dynamic_rendering_local_read")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            520, 521
        },
            "vkCmdSetRenderingAttachmentLocationsKHR", "vkCmdSetRenderingInputAttachmentIndicesKHR"
        ) || reportMissing("VK", "VK_KHR_dynamic_rendering_local_read");
    }

    private static void check_KHR_external_fence_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_fence_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            522, 523
        },
            "vkImportFenceFdKHR", "vkGetFenceFdKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_fd");
    }

    private static void check_KHR_external_fence_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_fence_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            524, 525
        },
            "vkImportFenceWin32HandleKHR", "vkGetFenceWin32HandleKHR"
        ) || reportMissing("VK", "VK_KHR_external_fence_win32");
    }

    private static void check_KHR_external_memory_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            526, 527
        },
            "vkGetMemoryFdKHR", "vkGetMemoryFdPropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_fd");
    }

    private static void check_KHR_external_memory_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_memory_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            528, 529
        },
            "vkGetMemoryWin32HandleKHR", "vkGetMemoryWin32HandlePropertiesKHR"
        ) || reportMissing("VK", "VK_KHR_external_memory_win32");
    }

    private static void check_KHR_external_semaphore_fd(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_fd")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            530, 531
        },
            "vkImportSemaphoreFdKHR", "vkGetSemaphoreFdKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_fd");
    }

    private static void check_KHR_external_semaphore_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_external_semaphore_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            532, 533
        },
            "vkImportSemaphoreWin32HandleKHR", "vkGetSemaphoreWin32HandleKHR"
        ) || reportMissing("VK", "VK_KHR_external_semaphore_win32");
    }

    private static void check_KHR_fragment_shading_rate(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_fragment_shading_rate")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            534
        },
            "vkCmdSetFragmentShadingRateKHR"
        ) || reportMissing("VK", "VK_KHR_fragment_shading_rate");
    }

    private static void check_KHR_get_memory_requirements2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_get_memory_requirements2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            535, 536, 537
        },
            "vkGetImageMemoryRequirements2KHR", "vkGetBufferMemoryRequirements2KHR", "vkGetImageSparseMemoryRequirements2KHR"
        ) || reportMissing("VK", "VK_KHR_get_memory_requirements2");
    }

    private static void check_KHR_line_rasterization(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_line_rasterization")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            538
        },
            "vkCmdSetLineStippleKHR"
        ) || reportMissing("VK", "VK_KHR_line_rasterization");
    }

    private static void check_KHR_maintenance1(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance1")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            539
        },
            "vkTrimCommandPoolKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance1");
    }

    private static void check_KHR_maintenance10(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance10")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            540
        },
            "vkCmdEndRendering2KHR"
        ) || reportMissing("VK", "VK_KHR_maintenance10");
    }

    private static void check_KHR_maintenance3(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance3")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            541
        },
            "vkGetDescriptorSetLayoutSupportKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance3");
    }

    private static void check_KHR_maintenance4(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance4")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            542, 543, 544
        },
            "vkGetDeviceBufferMemoryRequirementsKHR", "vkGetDeviceImageMemoryRequirementsKHR", "vkGetDeviceImageSparseMemoryRequirementsKHR"
        ) || reportMissing("VK", "VK_KHR_maintenance4");
    }

    private static void check_KHR_maintenance5(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_maintenance5")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            545, 546, 547, 548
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
            549, 550, flag0 + 551, flag0 + 552, flag2 + 553, flag2 + 554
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
            555, 556
        },
            "vkMapMemory2KHR", "vkUnmapMemory2KHR"
        ) || reportMissing("VK", "VK_KHR_map_memory2");
    }

    private static void check_KHR_performance_query(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_performance_query")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            557, 558
        },
            "vkAcquireProfilingLockKHR", "vkReleaseProfilingLockKHR"
        ) || reportMissing("VK", "VK_KHR_performance_query");
    }

    private static void check_KHR_pipeline_binary(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_pipeline_binary")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            559, 560, 561, 562, 563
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
            564, 565, 566
        },
            "vkGetPipelineExecutablePropertiesKHR", "vkGetPipelineExecutableStatisticsKHR", "vkGetPipelineExecutableInternalRepresentationsKHR"
        ) || reportMissing("VK", "VK_KHR_pipeline_executable_properties");
    }

    private static void check_KHR_present_wait(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_present_wait")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            567
        },
            "vkWaitForPresentKHR"
        ) || reportMissing("VK", "VK_KHR_present_wait");
    }

    private static void check_KHR_present_wait2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_present_wait2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            568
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
            569, flag0 + 484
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
            flag0 + 570
        },
            "vkCmdTraceRaysIndirect2KHR"
        ) || reportMissing("VK", "VK_KHR_ray_tracing_maintenance1");
    }

    private static void check_KHR_ray_tracing_pipeline(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_ray_tracing_pipeline")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            571, 572, 573, 574, 575, 576, 577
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
            578, 579
        },
            "vkCreateSamplerYcbcrConversionKHR", "vkDestroySamplerYcbcrConversionKHR"
        ) || reportMissing("VK", "VK_KHR_sampler_ycbcr_conversion");
    }

    private static void check_KHR_shared_presentable_image(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_shared_presentable_image")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            580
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
            581, 582, 583, 584, 585, flag0 + 512, flag0 + 513, flag0 + 514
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
            586
        },
            "vkReleaseSwapchainImagesKHR"
        ) || reportMissing("VK", "VK_KHR_swapchain_maintenance1");
    }

    private static void check_KHR_synchronization2(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_synchronization2")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            587, 588, 589, 590, 591, 592
        },
            "vkCmdSetEvent2KHR", "vkCmdResetEvent2KHR", "vkCmdWaitEvents2KHR", "vkCmdPipelineBarrier2KHR", "vkCmdWriteTimestamp2KHR", "vkQueueSubmit2KHR"
        ) || reportMissing("VK", "VK_KHR_synchronization2");
    }

    private static void check_KHR_timeline_semaphore(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_timeline_semaphore")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            593, 594, 595
        },
            "vkGetSemaphoreCounterValueKHR", "vkWaitSemaphoresKHR", "vkSignalSemaphoreKHR"
        ) || reportMissing("VK", "VK_KHR_timeline_semaphore");
    }

    private static void check_KHR_video_decode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_decode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            596
        },
            "vkCmdDecodeVideoKHR"
        ) || reportMissing("VK", "VK_KHR_video_decode_queue");
    }

    private static void check_KHR_video_encode_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_encode_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            597, 598
        },
            "vkGetEncodedVideoSessionParametersKHR", "vkCmdEncodeVideoKHR"
        ) || reportMissing("VK", "VK_KHR_video_encode_queue");
    }

    private static void check_KHR_video_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_KHR_video_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            599, 600, 601, 602, 603, 604, 605, 606, 607, 608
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
            609
        },
            "vkCmdSetViewportWScalingNV"
        ) || reportMissing("VK", "VK_NV_clip_space_w_scaling");
    }

    private static void check_NV_cluster_acceleration_structure(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cluster_acceleration_structure")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            610, 611
        },
            "vkGetClusterAccelerationStructureBuildSizesNV", "vkCmdBuildClusterAccelerationStructureIndirectNV"
        ) || reportMissing("VK", "VK_NV_cluster_acceleration_structure");
    }

    private static void check_NV_compute_occupancy_priority(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_compute_occupancy_priority")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            612
        },
            "vkCmdSetComputeOccupancyPriorityNV"
        ) || reportMissing("VK", "VK_NV_compute_occupancy_priority");
    }

    private static void check_NV_cooperative_vector(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cooperative_vector")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            613, 614
        },
            "vkConvertCooperativeVectorMatrixNV", "vkCmdConvertCooperativeVectorMatrixNV"
        ) || reportMissing("VK", "VK_NV_cooperative_vector");
    }

    private static void check_NV_copy_memory_indirect(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_copy_memory_indirect")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            615, 616
        },
            "vkCmdCopyMemoryIndirectNV", "vkCmdCopyMemoryToImageIndirectNV"
        ) || reportMissing("VK", "VK_NV_copy_memory_indirect");
    }

    private static void check_NV_cuda_kernel_launch(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_cuda_kernel_launch")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            617, 618, 619, 620, 621, 622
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
            623, 624, flag0 + 625
        },
            "vkCmdSetCheckpointNV", "vkGetQueueCheckpointDataNV", "vkGetQueueCheckpointData2NV"
        ) || reportMissing("VK", "VK_NV_device_diagnostic_checkpoints");
    }

    private static void check_NV_device_generated_commands(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_device_generated_commands")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            626, 627, 628, 629, 630, 631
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
            632, 633, 634
        },
            "vkGetPipelineIndirectMemoryRequirementsNV", "vkCmdUpdatePipelineIndirectBufferNV", "vkGetPipelineIndirectDeviceAddressNV"
        ) || reportMissing("VK", "VK_NV_device_generated_commands_compute");
    }

    private static void check_NV_external_compute_queue(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_compute_queue")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            635, 636, 637
        },
            "vkCreateExternalComputeQueueNV", "vkDestroyExternalComputeQueueNV", "vkGetExternalComputeQueueDataNV"
        ) || reportMissing("VK", "VK_NV_external_compute_queue");
    }

    private static void check_NV_external_memory_rdma(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_rdma")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            638
        },
            "vkGetMemoryRemoteAddressNV"
        ) || reportMissing("VK", "VK_NV_external_memory_rdma");
    }

    private static void check_NV_external_memory_win32(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_external_memory_win32")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            639
        },
            "vkGetMemoryWin32HandleNV"
        ) || reportMissing("VK", "VK_NV_external_memory_win32");
    }

    private static void check_NV_fragment_shading_rate_enums(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_fragment_shading_rate_enums")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            640
        },
            "vkCmdSetFragmentShadingRateEnumNV"
        ) || reportMissing("VK", "VK_NV_fragment_shading_rate_enums");
    }

    private static void check_NV_low_latency(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_low_latency")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            641, 642, 643, 644, 645, 646, 647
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
            648, 649, 650, 651, 652
        },
            "vkSetLatencySleepModeNV", "vkLatencySleepNV", "vkSetLatencyMarkerNV", "vkGetLatencyTimingsNV", "vkQueueNotifyOutOfBandNV"
        ) || reportMissing("VK", "VK_NV_low_latency2");
    }

    private static void check_NV_memory_decompression(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_memory_decompression")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            653, 654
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
            655, 656, flag0 + 657
        },
            "vkCmdDrawMeshTasksNV", "vkCmdDrawMeshTasksIndirectNV", "vkCmdDrawMeshTasksIndirectCountNV"
        ) || reportMissing("VK", "VK_NV_mesh_shader");
    }

    private static void check_NV_optical_flow(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_optical_flow")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            658, 659, 660, 661
        },
            "vkCreateOpticalFlowSessionNV", "vkDestroyOpticalFlowSessionNV", "vkBindOpticalFlowSessionImageNV", "vkCmdOpticalFlowExecuteNV"
        ) || reportMissing("VK", "VK_NV_optical_flow");
    }

    private static void check_NV_partitioned_acceleration_structure(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_partitioned_acceleration_structure")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            662, 663
        },
            "vkGetPartitionedAccelerationStructuresBuildSizesNV", "vkCmdBuildPartitionedAccelerationStructuresNV"
        ) || reportMissing("VK", "VK_NV_partitioned_acceleration_structure");
    }

    private static void check_NV_ray_tracing(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_ray_tracing")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            664, 665, 666, 667, 668, 669, 670, 671, 672, 673, 674, 675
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
            676, 677
        },
            "vkCmdSetExclusiveScissorEnableNV", "vkCmdSetExclusiveScissorNV"
        ) || reportMissing("VK", "VK_NV_scissor_exclusive");
    }

    private static void check_NV_shading_rate_image(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NV_shading_rate_image")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            678, 679, 680
        },
            "vkCmdBindShadingRateImageNV", "vkCmdSetViewportShadingRatePaletteNV", "vkCmdSetCoarseSampleOrderNV"
        ) || reportMissing("VK", "VK_NV_shading_rate_image");
    }

    private static void check_NVX_binary_import(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NVX_binary_import")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            681, 682, 683, 684, 685
        },
            "vkCreateCuModuleNVX", "vkCreateCuFunctionNVX", "vkDestroyCuModuleNVX", "vkDestroyCuFunctionNVX", "vkCmdCuLaunchKernelNVX"
        ) || reportMissing("VK", "VK_NVX_binary_import");
    }

    private static void check_NVX_image_view_handle(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_NVX_image_view_handle")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            686, 687, 688, 689
        },
            "vkGetImageViewHandleNVX", "vkGetImageViewHandle64NVX", "vkGetImageViewAddressNVX", "vkGetDeviceCombinedImageSamplerIndexNVX"
        ) || reportMissing("VK", "VK_NVX_image_view_handle");
    }

    private static void check_QCOM_queue_perf_hint(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_queue_perf_hint")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            690
        },
            "vkQueueSetPerfHintQCOM"
        ) || reportMissing("VK", "VK_QCOM_queue_perf_hint");
    }

    private static void check_QCOM_tile_memory_heap(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_memory_heap")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            691
        },
            "vkCmdBindTileMemoryQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_memory_heap");
    }

    private static void check_QCOM_tile_properties(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_properties")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            692, 693
        },
            "vkGetFramebufferTilePropertiesQCOM", "vkGetDynamicRenderingTilePropertiesQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_properties");
    }

    private static void check_QCOM_tile_shading(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_QCOM_tile_shading")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            694, 695, 696
        },
            "vkCmdDispatchTileQCOM", "vkCmdBeginPerTileExecutionQCOM", "vkCmdEndPerTileExecutionQCOM"
        ) || reportMissing("VK", "VK_QCOM_tile_shading");
    }

    private static void check_VALVE_descriptor_set_host_mapping(FunctionProvider provider, MemorySegment[] caps, Set<String> ext) {
        if (!ext.contains("VK_VALVE_descriptor_set_host_mapping")) {
            return;
        }

        var _ = checkFunctions(provider, caps, new int[] {
            697, 698
        },
            "vkGetDescriptorSetLayoutHostMappingInfoVALVE", "vkGetDescriptorSetHostMappingVALVE"
        ) || reportMissing("VK", "VK_VALVE_descriptor_set_host_mapping");
    }

}
