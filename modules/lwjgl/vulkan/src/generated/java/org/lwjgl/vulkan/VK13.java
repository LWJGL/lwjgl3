/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.Struct;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class VK13 extends VK12 {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPhysicalDeviceToolProperties(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pToolCount, @FFMNullable @FFMPointer long pToolProperties);
        int CreatePrivateDataSlot(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pPrivateDataSlot);
        void DestroyPrivateDataSlot(MemorySegment __functionAddress, @FFMPointer long device, long privateDataSlot, @FFMNullable @FFMPointer long pAllocator);
        int SetPrivateData(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int objectType, long objectHandle, long privateDataSlot, long data);
        void GetPrivateData(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int objectType, long objectHandle, long privateDataSlot, @FFMPointer long pData);
        void CmdPipelineBarrier2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pDependencyInfo);
        void CmdWriteTimestamp2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long stage, long queryPool, @FFMUnsigned int query);
        int QueueSubmit2(MemorySegment __functionAddress, @FFMPointer long queue, @FFMUnsigned int submitCount, @FFMNullable @FFMPointer long pSubmits, long fence);
        void CmdCopyBuffer2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyBufferInfo);
        void CmdCopyImage2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyImageInfo);
        void CmdCopyBufferToImage2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyBufferToImageInfo);
        void CmdCopyImageToBuffer2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pCopyImageToBufferInfo);
        void GetDeviceBufferMemoryRequirements(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo, @FFMPointer long pMemoryRequirements);
        void GetDeviceImageMemoryRequirements(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo, @FFMPointer long pMemoryRequirements);
        void GetDeviceImageSparseMemoryRequirements(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo, @FFMPointer long pSparseMemoryRequirementCount, @FFMNullable @FFMPointer long pSparseMemoryRequirements);
        void CmdSetEvent2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long event, @FFMPointer long pDependencyInfo);
        void CmdResetEvent2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long event, long stageMask);
        void CmdWaitEvents2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int eventCount, @FFMPointer long pEvents, @FFMPointer long pDependencyInfos);
        void CmdBlitImage2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pBlitImageInfo);
        void CmdResolveImage2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pResolveImageInfo);
        void CmdBeginRendering(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pRenderingInfo);
        void CmdEndRendering(MemorySegment __functionAddress, @FFMPointer long commandBuffer);
        void CmdSetCullMode(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int cullMode);
        void CmdSetFrontFace(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int frontFace);
        void CmdSetPrimitiveTopology(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int primitiveTopology);
        void CmdSetViewportWithCount(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int viewportCount, @FFMPointer long pViewports);
        void CmdSetScissorWithCount(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int scissorCount, @FFMPointer long pScissors);
        void CmdBindVertexBuffers2(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstBinding, @FFMUnsigned int bindingCount, @FFMPointer long pBuffers, @FFMPointer long pOffsets, @FFMNullable @FFMPointer long pSizes, @FFMNullable @FFMPointer long pStrides);
        void CmdSetDepthTestEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthTestEnable);
        void CmdSetDepthWriteEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthWriteEnable);
        void CmdSetDepthCompareOp(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int depthCompareOp);
        void CmdSetDepthBoundsTestEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBoundsTestEnable);
        void CmdSetStencilTestEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean stencilTestEnable);
        void CmdSetStencilOp(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int faceMask, @FFMUnsigned int failOp, @FFMUnsigned int passOp, @FFMUnsigned int depthFailOp, @FFMUnsigned int compareOp);
        void CmdSetRasterizerDiscardEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean rasterizerDiscardEnable);
        void CmdSetDepthBiasEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBiasEnable);
        void CmdSetPrimitiveRestartEnable(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean primitiveRestartEnable);
    }

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VULKAN_1_3_FEATURES                         = 53,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_VULKAN_1_3_PROPERTIES                       = 54,
        VK_STRUCTURE_TYPE_RENDERING_INFO                                              = 1000044000,
        VK_STRUCTURE_TYPE_RENDERING_ATTACHMENT_INFO                                   = 1000044001,
        VK_STRUCTURE_TYPE_PIPELINE_RENDERING_CREATE_INFO                              = 1000044002,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DYNAMIC_RENDERING_FEATURES                  = 1000044003,
        VK_STRUCTURE_TYPE_COMMAND_BUFFER_INHERITANCE_RENDERING_INFO                   = 1000044004,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TEXTURE_COMPRESSION_ASTC_HDR_FEATURES       = 1000066000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INLINE_UNIFORM_BLOCK_FEATURES               = 1000138000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_INLINE_UNIFORM_BLOCK_PROPERTIES             = 1000138001,
        VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET_INLINE_UNIFORM_BLOCK                   = 1000138002,
        VK_STRUCTURE_TYPE_DESCRIPTOR_POOL_INLINE_UNIFORM_BLOCK_CREATE_INFO            = 1000138003,
        VK_STRUCTURE_TYPE_PIPELINE_CREATION_FEEDBACK_CREATE_INFO                      = 1000192000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_TERMINATE_INVOCATION_FEATURES        = 1000215000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SUBGROUP_SIZE_CONTROL_PROPERTIES            = 1000225000,
        VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_REQUIRED_SUBGROUP_SIZE_CREATE_INFO    = 1000225001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SUBGROUP_SIZE_CONTROL_FEATURES              = 1000225002,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TOOL_PROPERTIES                             = 1000245000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_DEMOTE_TO_HELPER_INVOCATION_FEATURES = 1000276000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_INTEGER_DOT_PRODUCT_FEATURES         = 1000280000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_INTEGER_DOT_PRODUCT_PROPERTIES       = 1000280001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TEXEL_BUFFER_ALIGNMENT_PROPERTIES           = 1000281001,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PRIVATE_DATA_FEATURES                       = 1000295000,
        VK_STRUCTURE_TYPE_DEVICE_PRIVATE_DATA_CREATE_INFO                             = 1000295001,
        VK_STRUCTURE_TYPE_PRIVATE_DATA_SLOT_CREATE_INFO                               = 1000295002,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_CREATION_CACHE_CONTROL_FEATURES    = 1000297000,
        VK_STRUCTURE_TYPE_MEMORY_BARRIER_2                                            = 1000314000,
        VK_STRUCTURE_TYPE_BUFFER_MEMORY_BARRIER_2                                     = 1000314001,
        VK_STRUCTURE_TYPE_IMAGE_MEMORY_BARRIER_2                                      = 1000314002,
        VK_STRUCTURE_TYPE_DEPENDENCY_INFO                                             = 1000314003,
        VK_STRUCTURE_TYPE_SUBMIT_INFO_2                                               = 1000314004,
        VK_STRUCTURE_TYPE_SEMAPHORE_SUBMIT_INFO                                       = 1000314005,
        VK_STRUCTURE_TYPE_COMMAND_BUFFER_SUBMIT_INFO                                  = 1000314006,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SYNCHRONIZATION_2_FEATURES                  = 1000314007,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_ZERO_INITIALIZE_WORKGROUP_MEMORY_FEATURES   = 1000325000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_IMAGE_ROBUSTNESS_FEATURES                   = 1000335000,
        VK_STRUCTURE_TYPE_COPY_BUFFER_INFO_2                                          = 1000337000,
        VK_STRUCTURE_TYPE_COPY_IMAGE_INFO_2                                           = 1000337001,
        VK_STRUCTURE_TYPE_COPY_BUFFER_TO_IMAGE_INFO_2                                 = 1000337002,
        VK_STRUCTURE_TYPE_COPY_IMAGE_TO_BUFFER_INFO_2                                 = 1000337003,
        VK_STRUCTURE_TYPE_BLIT_IMAGE_INFO_2                                           = 1000337004,
        VK_STRUCTURE_TYPE_RESOLVE_IMAGE_INFO_2                                        = 1000337005,
        VK_STRUCTURE_TYPE_BUFFER_COPY_2                                               = 1000337006,
        VK_STRUCTURE_TYPE_IMAGE_COPY_2                                                = 1000337007,
        VK_STRUCTURE_TYPE_IMAGE_BLIT_2                                                = 1000337008,
        VK_STRUCTURE_TYPE_BUFFER_IMAGE_COPY_2                                         = 1000337009,
        VK_STRUCTURE_TYPE_IMAGE_RESOLVE_2                                             = 1000337010,
        VK_STRUCTURE_TYPE_FORMAT_PROPERTIES_3                                         = 1000360000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_4_FEATURES                      = 1000413000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_MAINTENANCE_4_PROPERTIES                    = 1000413001,
        VK_STRUCTURE_TYPE_DEVICE_BUFFER_MEMORY_REQUIREMENTS                           = 1000413002,
        VK_STRUCTURE_TYPE_DEVICE_IMAGE_MEMORY_REQUIREMENTS                            = 1000413003;

    public static final int VK_OBJECT_TYPE_PRIVATE_DATA_SLOT = 1000295000;

    public static final int
        VK_IMAGE_LAYOUT_READ_ONLY_OPTIMAL  = 1000314000,
        VK_IMAGE_LAYOUT_ATTACHMENT_OPTIMAL = 1000314001;

    public static final int VK_PIPELINE_STAGE_NONE = 0;

    public static final int VK_ACCESS_NONE = 0;

    public static final int
        VK_FORMAT_ASTC_4x4_SFLOAT_BLOCK                     = 1000066000,
        VK_FORMAT_ASTC_5x4_SFLOAT_BLOCK                     = 1000066001,
        VK_FORMAT_ASTC_5x5_SFLOAT_BLOCK                     = 1000066002,
        VK_FORMAT_ASTC_6x5_SFLOAT_BLOCK                     = 1000066003,
        VK_FORMAT_ASTC_6x6_SFLOAT_BLOCK                     = 1000066004,
        VK_FORMAT_ASTC_8x5_SFLOAT_BLOCK                     = 1000066005,
        VK_FORMAT_ASTC_8x6_SFLOAT_BLOCK                     = 1000066006,
        VK_FORMAT_ASTC_8x8_SFLOAT_BLOCK                     = 1000066007,
        VK_FORMAT_ASTC_10x5_SFLOAT_BLOCK                    = 1000066008,
        VK_FORMAT_ASTC_10x6_SFLOAT_BLOCK                    = 1000066009,
        VK_FORMAT_ASTC_10x8_SFLOAT_BLOCK                    = 1000066010,
        VK_FORMAT_ASTC_10x10_SFLOAT_BLOCK                   = 1000066011,
        VK_FORMAT_ASTC_12x10_SFLOAT_BLOCK                   = 1000066012,
        VK_FORMAT_ASTC_12x12_SFLOAT_BLOCK                   = 1000066013,
        VK_FORMAT_G8_B8R8_2PLANE_444_UNORM                  = 1000330000,
        VK_FORMAT_G10X6_B10X6R10X6_2PLANE_444_UNORM_3PACK16 = 1000330001,
        VK_FORMAT_G12X4_B12X4R12X4_2PLANE_444_UNORM_3PACK16 = 1000330002,
        VK_FORMAT_G16_B16R16_2PLANE_444_UNORM               = 1000330003,
        VK_FORMAT_A4R4G4B4_UNORM_PACK16                     = 1000340000,
        VK_FORMAT_A4B4G4R4_UNORM_PACK16                     = 1000340001;

    public static final long
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_BIT                                                           = 0x1L,
        VK_FORMAT_FEATURE_2_STORAGE_IMAGE_BIT                                                           = 0x2L,
        VK_FORMAT_FEATURE_2_STORAGE_IMAGE_ATOMIC_BIT                                                    = 0x4L,
        VK_FORMAT_FEATURE_2_UNIFORM_TEXEL_BUFFER_BIT                                                    = 0x8L,
        VK_FORMAT_FEATURE_2_STORAGE_TEXEL_BUFFER_BIT                                                    = 0x10L,
        VK_FORMAT_FEATURE_2_STORAGE_TEXEL_BUFFER_ATOMIC_BIT                                             = 0x20L,
        VK_FORMAT_FEATURE_2_VERTEX_BUFFER_BIT                                                           = 0x40L,
        VK_FORMAT_FEATURE_2_COLOR_ATTACHMENT_BIT                                                        = 0x80L,
        VK_FORMAT_FEATURE_2_COLOR_ATTACHMENT_BLEND_BIT                                                  = 0x100L,
        VK_FORMAT_FEATURE_2_DEPTH_STENCIL_ATTACHMENT_BIT                                                = 0x200L,
        VK_FORMAT_FEATURE_2_BLIT_SRC_BIT                                                                = 0x400L,
        VK_FORMAT_FEATURE_2_BLIT_DST_BIT                                                                = 0x800L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_FILTER_LINEAR_BIT                                             = 0x1000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_FILTER_CUBIC_BIT                                              = 0x2000L,
        VK_FORMAT_FEATURE_2_TRANSFER_SRC_BIT                                                            = 0x4000L,
        VK_FORMAT_FEATURE_2_TRANSFER_DST_BIT                                                            = 0x8000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_FILTER_MINMAX_BIT                                             = 0x10000L,
        VK_FORMAT_FEATURE_2_MIDPOINT_CHROMA_SAMPLES_BIT                                                 = 0x20000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_YCBCR_CONVERSION_LINEAR_FILTER_BIT                            = 0x40000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_YCBCR_CONVERSION_SEPARATE_RECONSTRUCTION_FILTER_BIT           = 0x80000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_YCBCR_CONVERSION_CHROMA_RECONSTRUCTION_EXPLICIT_BIT           = 0x100000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_YCBCR_CONVERSION_CHROMA_RECONSTRUCTION_EXPLICIT_FORCEABLE_BIT = 0x200000L,
        VK_FORMAT_FEATURE_2_DISJOINT_BIT                                                                = 0x400000L,
        VK_FORMAT_FEATURE_2_COSITED_CHROMA_SAMPLES_BIT                                                  = 0x800000L,
        VK_FORMAT_FEATURE_2_STORAGE_READ_WITHOUT_FORMAT_BIT                                             = 0x80000000L,
        VK_FORMAT_FEATURE_2_STORAGE_WRITE_WITHOUT_FORMAT_BIT                                            = 0x100000000L,
        VK_FORMAT_FEATURE_2_SAMPLED_IMAGE_DEPTH_COMPARISON_BIT                                          = 0x200000000L;

    public static final int VK_IMAGE_ASPECT_NONE = 0;

    public static final int
        VK_PIPELINE_CREATE_FAIL_ON_PIPELINE_COMPILE_REQUIRED_BIT = 0x100,
        VK_PIPELINE_CREATE_EARLY_RETURN_ON_FAILURE_BIT           = 0x200;

    public static final int VK_PIPELINE_COMPILE_REQUIRED = 1000297000;

    public static final int VK_PIPELINE_CACHE_CREATE_EXTERNALLY_SYNCHRONIZED_BIT = 0x1;

    public static final int VK_EVENT_CREATE_DEVICE_ONLY_BIT = 0x1;

    public static final int
        VK_PIPELINE_SHADER_STAGE_CREATE_ALLOW_VARYING_SUBGROUP_SIZE_BIT = 0x1,
        VK_PIPELINE_SHADER_STAGE_CREATE_REQUIRE_FULL_SUBGROUPS_BIT      = 0x2;

    public static final int VK_DESCRIPTOR_TYPE_INLINE_UNIFORM_BLOCK = 1000138000;

    public static final int VK_ATTACHMENT_STORE_OP_NONE = 1000301000;

    public static final int
        VK_DYNAMIC_STATE_CULL_MODE                   = 1000267000,
        VK_DYNAMIC_STATE_FRONT_FACE                  = 1000267001,
        VK_DYNAMIC_STATE_PRIMITIVE_TOPOLOGY          = 1000267002,
        VK_DYNAMIC_STATE_VIEWPORT_WITH_COUNT         = 1000267003,
        VK_DYNAMIC_STATE_SCISSOR_WITH_COUNT          = 1000267004,
        VK_DYNAMIC_STATE_VERTEX_INPUT_BINDING_STRIDE = 1000267005,
        VK_DYNAMIC_STATE_DEPTH_TEST_ENABLE           = 1000267006,
        VK_DYNAMIC_STATE_DEPTH_WRITE_ENABLE          = 1000267007,
        VK_DYNAMIC_STATE_DEPTH_COMPARE_OP            = 1000267008,
        VK_DYNAMIC_STATE_DEPTH_BOUNDS_TEST_ENABLE    = 1000267009,
        VK_DYNAMIC_STATE_STENCIL_TEST_ENABLE         = 1000267010,
        VK_DYNAMIC_STATE_STENCIL_OP                  = 1000267011,
        VK_DYNAMIC_STATE_RASTERIZER_DISCARD_ENABLE   = 1000377001,
        VK_DYNAMIC_STATE_DEPTH_BIAS_ENABLE           = 1000377002,
        VK_DYNAMIC_STATE_PRIMITIVE_RESTART_ENABLE    = 1000377004;

    public static final int
        VK_TOOL_PURPOSE_VALIDATION_BIT          = 0x1,
        VK_TOOL_PURPOSE_PROFILING_BIT           = 0x2,
        VK_TOOL_PURPOSE_TRACING_BIT             = 0x4,
        VK_TOOL_PURPOSE_ADDITIONAL_FEATURES_BIT = 0x8,
        VK_TOOL_PURPOSE_MODIFYING_FEATURES_BIT  = 0x10;

    public static final long
        VK_PIPELINE_STAGE_2_NONE                               = 0L,
        VK_PIPELINE_STAGE_2_TOP_OF_PIPE_BIT                    = 0x1L,
        VK_PIPELINE_STAGE_2_DRAW_INDIRECT_BIT                  = 0x2L,
        VK_PIPELINE_STAGE_2_VERTEX_INPUT_BIT                   = 0x4L,
        VK_PIPELINE_STAGE_2_VERTEX_SHADER_BIT                  = 0x8L,
        VK_PIPELINE_STAGE_2_TESSELLATION_CONTROL_SHADER_BIT    = 0x10L,
        VK_PIPELINE_STAGE_2_TESSELLATION_EVALUATION_SHADER_BIT = 0x20L,
        VK_PIPELINE_STAGE_2_GEOMETRY_SHADER_BIT                = 0x40L,
        VK_PIPELINE_STAGE_2_FRAGMENT_SHADER_BIT                = 0x80L,
        VK_PIPELINE_STAGE_2_EARLY_FRAGMENT_TESTS_BIT           = 0x100L,
        VK_PIPELINE_STAGE_2_LATE_FRAGMENT_TESTS_BIT            = 0x200L,
        VK_PIPELINE_STAGE_2_COLOR_ATTACHMENT_OUTPUT_BIT        = 0x400L,
        VK_PIPELINE_STAGE_2_COMPUTE_SHADER_BIT                 = 0x800L,
        VK_PIPELINE_STAGE_2_ALL_TRANSFER_BIT                   = 0x1000L,
        VK_PIPELINE_STAGE_2_TRANSFER_BIT                       = 0x1000L,
        VK_PIPELINE_STAGE_2_BOTTOM_OF_PIPE_BIT                 = 0x2000L,
        VK_PIPELINE_STAGE_2_HOST_BIT                           = 0x4000L,
        VK_PIPELINE_STAGE_2_ALL_GRAPHICS_BIT                   = 0x8000L,
        VK_PIPELINE_STAGE_2_ALL_COMMANDS_BIT                   = 0x10000L,
        VK_PIPELINE_STAGE_2_COPY_BIT                           = 0x100000000L,
        VK_PIPELINE_STAGE_2_RESOLVE_BIT                        = 0x200000000L,
        VK_PIPELINE_STAGE_2_BLIT_BIT                           = 0x400000000L,
        VK_PIPELINE_STAGE_2_CLEAR_BIT                          = 0x800000000L,
        VK_PIPELINE_STAGE_2_INDEX_INPUT_BIT                    = 0x1000000000L,
        VK_PIPELINE_STAGE_2_VERTEX_ATTRIBUTE_INPUT_BIT         = 0x2000000000L,
        VK_PIPELINE_STAGE_2_PRE_RASTERIZATION_SHADERS_BIT      = 0x4000000000L;

    public static final long
        VK_ACCESS_2_NONE                               = 0L,
        VK_ACCESS_2_INDIRECT_COMMAND_READ_BIT          = 0x1L,
        VK_ACCESS_2_INDEX_READ_BIT                     = 0x2L,
        VK_ACCESS_2_VERTEX_ATTRIBUTE_READ_BIT          = 0x4L,
        VK_ACCESS_2_UNIFORM_READ_BIT                   = 0x8L,
        VK_ACCESS_2_INPUT_ATTACHMENT_READ_BIT          = 0x10L,
        VK_ACCESS_2_SHADER_READ_BIT                    = 0x20L,
        VK_ACCESS_2_SHADER_WRITE_BIT                   = 0x40L,
        VK_ACCESS_2_COLOR_ATTACHMENT_READ_BIT          = 0x80L,
        VK_ACCESS_2_COLOR_ATTACHMENT_WRITE_BIT         = 0x100L,
        VK_ACCESS_2_DEPTH_STENCIL_ATTACHMENT_READ_BIT  = 0x200L,
        VK_ACCESS_2_DEPTH_STENCIL_ATTACHMENT_WRITE_BIT = 0x400L,
        VK_ACCESS_2_TRANSFER_READ_BIT                  = 0x800L,
        VK_ACCESS_2_TRANSFER_WRITE_BIT                 = 0x1000L,
        VK_ACCESS_2_HOST_READ_BIT                      = 0x2000L,
        VK_ACCESS_2_HOST_WRITE_BIT                     = 0x4000L,
        VK_ACCESS_2_MEMORY_READ_BIT                    = 0x8000L,
        VK_ACCESS_2_MEMORY_WRITE_BIT                   = 0x10000L,
        VK_ACCESS_2_SHADER_SAMPLED_READ_BIT            = 0x100000000L,
        VK_ACCESS_2_SHADER_STORAGE_READ_BIT            = 0x200000000L,
        VK_ACCESS_2_SHADER_STORAGE_WRITE_BIT           = 0x400000000L;

    public static final int VK_SUBMIT_PROTECTED_BIT = 0x1;

    public static final int
        VK_PIPELINE_CREATION_FEEDBACK_VALID_BIT                          = 0x1,
        VK_PIPELINE_CREATION_FEEDBACK_APPLICATION_PIPELINE_CACHE_HIT_BIT = 0x2,
        VK_PIPELINE_CREATION_FEEDBACK_BASE_PIPELINE_ACCELERATION_BIT     = 0x4;

    public static final int
        VK_RENDERING_CONTENTS_SECONDARY_COMMAND_BUFFERS_BIT = 0x1,
        VK_RENDERING_SUSPENDING_BIT                         = 0x2,
        VK_RENDERING_RESUMING_BIT                           = 0x4;

    public static final int VK_API_VERSION_1_3 = VK_MAKE_API_VERSION(0, 1, 3, 0);

    protected VK13() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPhysicalDeviceToolProperties ] ---

    /** {@code VkResult vkGetPhysicalDeviceToolProperties(VkPhysicalDevice physicalDevice, uint32_t * pToolCount, VkPhysicalDeviceToolProperties * pToolProperties)} */
    public static int nvkGetPhysicalDeviceToolProperties(VkPhysicalDevice physicalDevice, long pToolCount, long pToolProperties) {
        var __functionAddress = physicalDevice.capabilities().vkGetPhysicalDeviceToolProperties;
        return $.GetPhysicalDeviceToolProperties(__functionAddress, physicalDevice.address(), pToolCount, pToolProperties);
    }

    /** {@code VkResult vkGetPhysicalDeviceToolProperties(VkPhysicalDevice physicalDevice, uint32_t * pToolCount, VkPhysicalDeviceToolProperties * pToolProperties)} */
    public static @NativeType("VkResult") int vkGetPhysicalDeviceToolProperties(VkPhysicalDevice physicalDevice, @NativeType("uint32_t *") IntBuffer pToolCount, @NativeType("VkPhysicalDeviceToolProperties *") VkPhysicalDeviceToolProperties.@Nullable Buffer pToolProperties) {
        if (CHECKS) {
            check(pToolCount, 1);
            checkSafe(pToolProperties, pToolCount.get(pToolCount.position()));
        }
        return nvkGetPhysicalDeviceToolProperties(physicalDevice, memAddress(pToolCount), memAddressSafe(pToolProperties));
    }

    // --- [ vkCreatePrivateDataSlot ] ---

    /** {@code VkResult vkCreatePrivateDataSlot(VkDevice device, VkPrivateDataSlotCreateInfo const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkPrivateDataSlot * pPrivateDataSlot)} */
    public static int nvkCreatePrivateDataSlot(VkDevice device, long pCreateInfo, long pAllocator, long pPrivateDataSlot) {
        var __functionAddress = device.capabilities().vkCreatePrivateDataSlot;
        return $.CreatePrivateDataSlot(__functionAddress, device.address(), pCreateInfo, pAllocator, pPrivateDataSlot);
    }

    /** {@code VkResult vkCreatePrivateDataSlot(VkDevice device, VkPrivateDataSlotCreateInfo const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkPrivateDataSlot * pPrivateDataSlot)} */
    public static @NativeType("VkResult") int vkCreatePrivateDataSlot(VkDevice device, @NativeType("VkPrivateDataSlotCreateInfo const *") VkPrivateDataSlotCreateInfo pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkPrivateDataSlot *") LongBuffer pPrivateDataSlot) {
        if (CHECKS) {
            check(pPrivateDataSlot, 1);
        }
        return nvkCreatePrivateDataSlot(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pPrivateDataSlot));
    }

    // --- [ vkDestroyPrivateDataSlot ] ---

    /** {@code void vkDestroyPrivateDataSlot(VkDevice device, VkPrivateDataSlot privateDataSlot, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyPrivateDataSlot(VkDevice device, long privateDataSlot, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyPrivateDataSlot;
        $.DestroyPrivateDataSlot(__functionAddress, device.address(), privateDataSlot, pAllocator);
    }

    /** {@code void vkDestroyPrivateDataSlot(VkDevice device, VkPrivateDataSlot privateDataSlot, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyPrivateDataSlot(VkDevice device, @NativeType("VkPrivateDataSlot") long privateDataSlot, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyPrivateDataSlot(device, privateDataSlot, memAddressSafe(pAllocator));
    }

    // --- [ vkSetPrivateData ] ---

    /** {@code VkResult vkSetPrivateData(VkDevice device, VkObjectType objectType, uint64_t objectHandle, VkPrivateDataSlot privateDataSlot, uint64_t data)} */
    public static @NativeType("VkResult") int vkSetPrivateData(VkDevice device, @NativeType("VkObjectType") int objectType, @NativeType("uint64_t") long objectHandle, @NativeType("VkPrivateDataSlot") long privateDataSlot, @NativeType("uint64_t") long data) {
        var __functionAddress = device.capabilities().vkSetPrivateData;
        return $.SetPrivateData(__functionAddress, device.address(), objectType, objectHandle, privateDataSlot, data);
    }

    // --- [ vkGetPrivateData ] ---

    /** {@code void vkGetPrivateData(VkDevice device, VkObjectType objectType, uint64_t objectHandle, VkPrivateDataSlot privateDataSlot, uint64_t * pData)} */
    public static void nvkGetPrivateData(VkDevice device, int objectType, long objectHandle, long privateDataSlot, long pData) {
        var __functionAddress = device.capabilities().vkGetPrivateData;
        $.GetPrivateData(__functionAddress, device.address(), objectType, objectHandle, privateDataSlot, pData);
    }

    /** {@code void vkGetPrivateData(VkDevice device, VkObjectType objectType, uint64_t objectHandle, VkPrivateDataSlot privateDataSlot, uint64_t * pData)} */
    public static void vkGetPrivateData(VkDevice device, @NativeType("VkObjectType") int objectType, @NativeType("uint64_t") long objectHandle, @NativeType("VkPrivateDataSlot") long privateDataSlot, @NativeType("uint64_t *") LongBuffer pData) {
        if (CHECKS) {
            check(pData, 1);
        }
        nvkGetPrivateData(device, objectType, objectHandle, privateDataSlot, memAddress(pData));
    }

    // --- [ vkCmdPipelineBarrier2 ] ---

    /** {@code void vkCmdPipelineBarrier2(VkCommandBuffer commandBuffer, VkDependencyInfo const * pDependencyInfo)} */
    public static void nvkCmdPipelineBarrier2(VkCommandBuffer commandBuffer, long pDependencyInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdPipelineBarrier2;
        if (CHECKS) {
            VkDependencyInfo.validate(pDependencyInfo);
        }
        $.CmdPipelineBarrier2(__functionAddress, commandBuffer.address(), pDependencyInfo);
    }

    /** {@code void vkCmdPipelineBarrier2(VkCommandBuffer commandBuffer, VkDependencyInfo const * pDependencyInfo)} */
    public static void vkCmdPipelineBarrier2(VkCommandBuffer commandBuffer, @NativeType("VkDependencyInfo const *") VkDependencyInfo pDependencyInfo) {
        nvkCmdPipelineBarrier2(commandBuffer, pDependencyInfo.address());
    }

    // --- [ vkCmdWriteTimestamp2 ] ---

    /** {@code void vkCmdWriteTimestamp2(VkCommandBuffer commandBuffer, VkPipelineStageFlags2 stage, VkQueryPool queryPool, uint32_t query)} */
    public static void vkCmdWriteTimestamp2(VkCommandBuffer commandBuffer, @NativeType("VkPipelineStageFlags2") long stage, @NativeType("VkQueryPool") long queryPool, @NativeType("uint32_t") int query) {
        var __functionAddress = commandBuffer.capabilities().vkCmdWriteTimestamp2;
        $.CmdWriteTimestamp2(__functionAddress, commandBuffer.address(), stage, queryPool, query);
    }

    // --- [ vkQueueSubmit2 ] ---

    /** {@code VkResult vkQueueSubmit2(VkQueue queue, uint32_t submitCount, VkSubmitInfo2 const * pSubmits, VkFence fence)} */
    public static int nvkQueueSubmit2(VkQueue queue, int submitCount, long pSubmits, long fence) {
        var __functionAddress = queue.capabilities().vkQueueSubmit2;
        if (CHECKS) {
            if (pSubmits != NULL) {
                Struct.validate(pSubmits, submitCount, VkSubmitInfo2.SIZEOF, VkSubmitInfo2::validate);
            }
        }
        return $.QueueSubmit2(__functionAddress, queue.address(), submitCount, pSubmits, fence);
    }

    /** {@code VkResult vkQueueSubmit2(VkQueue queue, uint32_t submitCount, VkSubmitInfo2 const * pSubmits, VkFence fence)} */
    public static @NativeType("VkResult") int vkQueueSubmit2(VkQueue queue, @NativeType("VkSubmitInfo2 const *") VkSubmitInfo2.@Nullable Buffer pSubmits, @NativeType("VkFence") long fence) {
        return nvkQueueSubmit2(queue, remainingSafe(pSubmits), memAddressSafe(pSubmits), fence);
    }

    // --- [ vkCmdCopyBuffer2 ] ---

    /** {@code void vkCmdCopyBuffer2(VkCommandBuffer commandBuffer, VkCopyBufferInfo2 const * pCopyBufferInfo)} */
    public static void nvkCmdCopyBuffer2(VkCommandBuffer commandBuffer, long pCopyBufferInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyBuffer2;
        if (CHECKS) {
            VkCopyBufferInfo2.validate(pCopyBufferInfo);
        }
        $.CmdCopyBuffer2(__functionAddress, commandBuffer.address(), pCopyBufferInfo);
    }

    /** {@code void vkCmdCopyBuffer2(VkCommandBuffer commandBuffer, VkCopyBufferInfo2 const * pCopyBufferInfo)} */
    public static void vkCmdCopyBuffer2(VkCommandBuffer commandBuffer, @NativeType("VkCopyBufferInfo2 const *") VkCopyBufferInfo2 pCopyBufferInfo) {
        nvkCmdCopyBuffer2(commandBuffer, pCopyBufferInfo.address());
    }

    // --- [ vkCmdCopyImage2 ] ---

    /** {@code void vkCmdCopyImage2(VkCommandBuffer commandBuffer, VkCopyImageInfo2 const * pCopyImageInfo)} */
    public static void nvkCmdCopyImage2(VkCommandBuffer commandBuffer, long pCopyImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyImage2;
        if (CHECKS) {
            VkCopyImageInfo2.validate(pCopyImageInfo);
        }
        $.CmdCopyImage2(__functionAddress, commandBuffer.address(), pCopyImageInfo);
    }

    /** {@code void vkCmdCopyImage2(VkCommandBuffer commandBuffer, VkCopyImageInfo2 const * pCopyImageInfo)} */
    public static void vkCmdCopyImage2(VkCommandBuffer commandBuffer, @NativeType("VkCopyImageInfo2 const *") VkCopyImageInfo2 pCopyImageInfo) {
        nvkCmdCopyImage2(commandBuffer, pCopyImageInfo.address());
    }

    // --- [ vkCmdCopyBufferToImage2 ] ---

    /** {@code void vkCmdCopyBufferToImage2(VkCommandBuffer commandBuffer, VkCopyBufferToImageInfo2 const * pCopyBufferToImageInfo)} */
    public static void nvkCmdCopyBufferToImage2(VkCommandBuffer commandBuffer, long pCopyBufferToImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyBufferToImage2;
        if (CHECKS) {
            VkCopyBufferToImageInfo2.validate(pCopyBufferToImageInfo);
        }
        $.CmdCopyBufferToImage2(__functionAddress, commandBuffer.address(), pCopyBufferToImageInfo);
    }

    /** {@code void vkCmdCopyBufferToImage2(VkCommandBuffer commandBuffer, VkCopyBufferToImageInfo2 const * pCopyBufferToImageInfo)} */
    public static void vkCmdCopyBufferToImage2(VkCommandBuffer commandBuffer, @NativeType("VkCopyBufferToImageInfo2 const *") VkCopyBufferToImageInfo2 pCopyBufferToImageInfo) {
        nvkCmdCopyBufferToImage2(commandBuffer, pCopyBufferToImageInfo.address());
    }

    // --- [ vkCmdCopyImageToBuffer2 ] ---

    /** {@code void vkCmdCopyImageToBuffer2(VkCommandBuffer commandBuffer, VkCopyImageToBufferInfo2 const * pCopyImageToBufferInfo)} */
    public static void nvkCmdCopyImageToBuffer2(VkCommandBuffer commandBuffer, long pCopyImageToBufferInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyImageToBuffer2;
        if (CHECKS) {
            VkCopyImageToBufferInfo2.validate(pCopyImageToBufferInfo);
        }
        $.CmdCopyImageToBuffer2(__functionAddress, commandBuffer.address(), pCopyImageToBufferInfo);
    }

    /** {@code void vkCmdCopyImageToBuffer2(VkCommandBuffer commandBuffer, VkCopyImageToBufferInfo2 const * pCopyImageToBufferInfo)} */
    public static void vkCmdCopyImageToBuffer2(VkCommandBuffer commandBuffer, @NativeType("VkCopyImageToBufferInfo2 const *") VkCopyImageToBufferInfo2 pCopyImageToBufferInfo) {
        nvkCmdCopyImageToBuffer2(commandBuffer, pCopyImageToBufferInfo.address());
    }

    // --- [ vkGetDeviceBufferMemoryRequirements ] ---

    /** {@code void vkGetDeviceBufferMemoryRequirements(VkDevice device, VkDeviceBufferMemoryRequirements const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void nvkGetDeviceBufferMemoryRequirements(VkDevice device, long pInfo, long pMemoryRequirements) {
        var __functionAddress = device.capabilities().vkGetDeviceBufferMemoryRequirements;
        if (CHECKS) {
            VkDeviceBufferMemoryRequirements.validate(pInfo);
        }
        $.GetDeviceBufferMemoryRequirements(__functionAddress, device.address(), pInfo, pMemoryRequirements);
    }

    /** {@code void vkGetDeviceBufferMemoryRequirements(VkDevice device, VkDeviceBufferMemoryRequirements const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void vkGetDeviceBufferMemoryRequirements(VkDevice device, @NativeType("VkDeviceBufferMemoryRequirements const *") VkDeviceBufferMemoryRequirements pInfo, @NativeType("VkMemoryRequirements2 *") VkMemoryRequirements2 pMemoryRequirements) {
        nvkGetDeviceBufferMemoryRequirements(device, pInfo.address(), pMemoryRequirements.address());
    }

    // --- [ vkGetDeviceImageMemoryRequirements ] ---

    /** {@code void vkGetDeviceImageMemoryRequirements(VkDevice device, VkDeviceImageMemoryRequirements const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void nvkGetDeviceImageMemoryRequirements(VkDevice device, long pInfo, long pMemoryRequirements) {
        var __functionAddress = device.capabilities().vkGetDeviceImageMemoryRequirements;
        if (CHECKS) {
            VkDeviceImageMemoryRequirements.validate(pInfo);
        }
        $.GetDeviceImageMemoryRequirements(__functionAddress, device.address(), pInfo, pMemoryRequirements);
    }

    /** {@code void vkGetDeviceImageMemoryRequirements(VkDevice device, VkDeviceImageMemoryRequirements const * pInfo, VkMemoryRequirements2 * pMemoryRequirements)} */
    public static void vkGetDeviceImageMemoryRequirements(VkDevice device, @NativeType("VkDeviceImageMemoryRequirements const *") VkDeviceImageMemoryRequirements pInfo, @NativeType("VkMemoryRequirements2 *") VkMemoryRequirements2 pMemoryRequirements) {
        nvkGetDeviceImageMemoryRequirements(device, pInfo.address(), pMemoryRequirements.address());
    }

    // --- [ vkGetDeviceImageSparseMemoryRequirements ] ---

    /** {@code void vkGetDeviceImageSparseMemoryRequirements(VkDevice device, VkDeviceImageMemoryRequirements const * pInfo, uint32_t * pSparseMemoryRequirementCount, VkSparseImageMemoryRequirements2 * pSparseMemoryRequirements)} */
    public static void nvkGetDeviceImageSparseMemoryRequirements(VkDevice device, long pInfo, long pSparseMemoryRequirementCount, long pSparseMemoryRequirements) {
        var __functionAddress = device.capabilities().vkGetDeviceImageSparseMemoryRequirements;
        if (CHECKS) {
            VkDeviceImageMemoryRequirements.validate(pInfo);
        }
        $.GetDeviceImageSparseMemoryRequirements(__functionAddress, device.address(), pInfo, pSparseMemoryRequirementCount, pSparseMemoryRequirements);
    }

    /** {@code void vkGetDeviceImageSparseMemoryRequirements(VkDevice device, VkDeviceImageMemoryRequirements const * pInfo, uint32_t * pSparseMemoryRequirementCount, VkSparseImageMemoryRequirements2 * pSparseMemoryRequirements)} */
    public static void vkGetDeviceImageSparseMemoryRequirements(VkDevice device, @NativeType("VkDeviceImageMemoryRequirements const *") VkDeviceImageMemoryRequirements pInfo, @NativeType("uint32_t *") IntBuffer pSparseMemoryRequirementCount, @NativeType("VkSparseImageMemoryRequirements2 *") VkSparseImageMemoryRequirements2.@Nullable Buffer pSparseMemoryRequirements) {
        if (CHECKS) {
            check(pSparseMemoryRequirementCount, 1);
            checkSafe(pSparseMemoryRequirements, pSparseMemoryRequirementCount.get(pSparseMemoryRequirementCount.position()));
        }
        nvkGetDeviceImageSparseMemoryRequirements(device, pInfo.address(), memAddress(pSparseMemoryRequirementCount), memAddressSafe(pSparseMemoryRequirements));
    }

    // --- [ vkCmdSetEvent2 ] ---

    /** {@code void vkCmdSetEvent2(VkCommandBuffer commandBuffer, VkEvent event, VkDependencyInfo const * pDependencyInfo)} */
    public static void nvkCmdSetEvent2(VkCommandBuffer commandBuffer, long event, long pDependencyInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetEvent2;
        if (CHECKS) {
            VkDependencyInfo.validate(pDependencyInfo);
        }
        $.CmdSetEvent2(__functionAddress, commandBuffer.address(), event, pDependencyInfo);
    }

    /** {@code void vkCmdSetEvent2(VkCommandBuffer commandBuffer, VkEvent event, VkDependencyInfo const * pDependencyInfo)} */
    public static void vkCmdSetEvent2(VkCommandBuffer commandBuffer, @NativeType("VkEvent") long event, @NativeType("VkDependencyInfo const *") VkDependencyInfo pDependencyInfo) {
        nvkCmdSetEvent2(commandBuffer, event, pDependencyInfo.address());
    }

    // --- [ vkCmdResetEvent2 ] ---

    /** {@code void vkCmdResetEvent2(VkCommandBuffer commandBuffer, VkEvent event, VkPipelineStageFlags2 stageMask)} */
    public static void vkCmdResetEvent2(VkCommandBuffer commandBuffer, @NativeType("VkEvent") long event, @NativeType("VkPipelineStageFlags2") long stageMask) {
        var __functionAddress = commandBuffer.capabilities().vkCmdResetEvent2;
        $.CmdResetEvent2(__functionAddress, commandBuffer.address(), event, stageMask);
    }

    // --- [ vkCmdWaitEvents2 ] ---

    /** {@code void vkCmdWaitEvents2(VkCommandBuffer commandBuffer, uint32_t eventCount, VkEvent const * pEvents, VkDependencyInfo const * pDependencyInfos)} */
    public static void nvkCmdWaitEvents2(VkCommandBuffer commandBuffer, int eventCount, long pEvents, long pDependencyInfos) {
        var __functionAddress = commandBuffer.capabilities().vkCmdWaitEvents2;
        if (CHECKS) {
            Struct.validate(pDependencyInfos, eventCount, VkDependencyInfo.SIZEOF, VkDependencyInfo::validate);
        }
        $.CmdWaitEvents2(__functionAddress, commandBuffer.address(), eventCount, pEvents, pDependencyInfos);
    }

    /** {@code void vkCmdWaitEvents2(VkCommandBuffer commandBuffer, uint32_t eventCount, VkEvent const * pEvents, VkDependencyInfo const * pDependencyInfos)} */
    public static void vkCmdWaitEvents2(VkCommandBuffer commandBuffer, @NativeType("VkEvent const *") LongBuffer pEvents, @NativeType("VkDependencyInfo const *") VkDependencyInfo.Buffer pDependencyInfos) {
        if (CHECKS) {
            check(pDependencyInfos, pEvents.remaining());
        }
        nvkCmdWaitEvents2(commandBuffer, pEvents.remaining(), memAddress(pEvents), pDependencyInfos.address());
    }

    // --- [ vkCmdBlitImage2 ] ---

    /** {@code void vkCmdBlitImage2(VkCommandBuffer commandBuffer, VkBlitImageInfo2 const * pBlitImageInfo)} */
    public static void nvkCmdBlitImage2(VkCommandBuffer commandBuffer, long pBlitImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBlitImage2;
        if (CHECKS) {
            VkBlitImageInfo2.validate(pBlitImageInfo);
        }
        $.CmdBlitImage2(__functionAddress, commandBuffer.address(), pBlitImageInfo);
    }

    /** {@code void vkCmdBlitImage2(VkCommandBuffer commandBuffer, VkBlitImageInfo2 const * pBlitImageInfo)} */
    public static void vkCmdBlitImage2(VkCommandBuffer commandBuffer, @NativeType("VkBlitImageInfo2 const *") VkBlitImageInfo2 pBlitImageInfo) {
        nvkCmdBlitImage2(commandBuffer, pBlitImageInfo.address());
    }

    // --- [ vkCmdResolveImage2 ] ---

    /** {@code void vkCmdResolveImage2(VkCommandBuffer commandBuffer, VkResolveImageInfo2 const * pResolveImageInfo)} */
    public static void nvkCmdResolveImage2(VkCommandBuffer commandBuffer, long pResolveImageInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdResolveImage2;
        if (CHECKS) {
            VkResolveImageInfo2.validate(pResolveImageInfo);
        }
        $.CmdResolveImage2(__functionAddress, commandBuffer.address(), pResolveImageInfo);
    }

    /** {@code void vkCmdResolveImage2(VkCommandBuffer commandBuffer, VkResolveImageInfo2 const * pResolveImageInfo)} */
    public static void vkCmdResolveImage2(VkCommandBuffer commandBuffer, @NativeType("VkResolveImageInfo2 const *") VkResolveImageInfo2 pResolveImageInfo) {
        nvkCmdResolveImage2(commandBuffer, pResolveImageInfo.address());
    }

    // --- [ vkCmdBeginRendering ] ---

    /** {@code void vkCmdBeginRendering(VkCommandBuffer commandBuffer, VkRenderingInfo const * pRenderingInfo)} */
    public static void nvkCmdBeginRendering(VkCommandBuffer commandBuffer, long pRenderingInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginRendering;
        if (CHECKS) {
            VkRenderingInfo.validate(pRenderingInfo);
        }
        $.CmdBeginRendering(__functionAddress, commandBuffer.address(), pRenderingInfo);
    }

    /** {@code void vkCmdBeginRendering(VkCommandBuffer commandBuffer, VkRenderingInfo const * pRenderingInfo)} */
    public static void vkCmdBeginRendering(VkCommandBuffer commandBuffer, @NativeType("VkRenderingInfo const *") VkRenderingInfo pRenderingInfo) {
        nvkCmdBeginRendering(commandBuffer, pRenderingInfo.address());
    }

    // --- [ vkCmdEndRendering ] ---

    /** {@code void vkCmdEndRendering(VkCommandBuffer commandBuffer)} */
    public static void vkCmdEndRendering(VkCommandBuffer commandBuffer) {
        var __functionAddress = commandBuffer.capabilities().vkCmdEndRendering;
        $.CmdEndRendering(__functionAddress, commandBuffer.address());
    }

    // --- [ vkCmdSetCullMode ] ---

    /** {@code void vkCmdSetCullMode(VkCommandBuffer commandBuffer, VkCullModeFlags cullMode)} */
    public static void vkCmdSetCullMode(VkCommandBuffer commandBuffer, @NativeType("VkCullModeFlags") int cullMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCullMode;
        $.CmdSetCullMode(__functionAddress, commandBuffer.address(), cullMode);
    }

    // --- [ vkCmdSetFrontFace ] ---

    /** {@code void vkCmdSetFrontFace(VkCommandBuffer commandBuffer, VkFrontFace frontFace)} */
    public static void vkCmdSetFrontFace(VkCommandBuffer commandBuffer, @NativeType("VkFrontFace") int frontFace) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetFrontFace;
        $.CmdSetFrontFace(__functionAddress, commandBuffer.address(), frontFace);
    }

    // --- [ vkCmdSetPrimitiveTopology ] ---

    /** {@code void vkCmdSetPrimitiveTopology(VkCommandBuffer commandBuffer, VkPrimitiveTopology primitiveTopology)} */
    public static void vkCmdSetPrimitiveTopology(VkCommandBuffer commandBuffer, @NativeType("VkPrimitiveTopology") int primitiveTopology) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPrimitiveTopology;
        $.CmdSetPrimitiveTopology(__functionAddress, commandBuffer.address(), primitiveTopology);
    }

    // --- [ vkCmdSetViewportWithCount ] ---

    /** {@code void vkCmdSetViewportWithCount(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void nvkCmdSetViewportWithCount(VkCommandBuffer commandBuffer, int viewportCount, long pViewports) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetViewportWithCount;
        $.CmdSetViewportWithCount(__functionAddress, commandBuffer.address(), viewportCount, pViewports);
    }

    /** {@code void vkCmdSetViewportWithCount(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void vkCmdSetViewportWithCount(VkCommandBuffer commandBuffer, @NativeType("VkViewport const *") VkViewport.Buffer pViewports) {
        nvkCmdSetViewportWithCount(commandBuffer, pViewports.remaining(), pViewports.address());
    }

    // --- [ vkCmdSetScissorWithCount ] ---

    /** {@code void vkCmdSetScissorWithCount(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void nvkCmdSetScissorWithCount(VkCommandBuffer commandBuffer, int scissorCount, long pScissors) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetScissorWithCount;
        $.CmdSetScissorWithCount(__functionAddress, commandBuffer.address(), scissorCount, pScissors);
    }

    /** {@code void vkCmdSetScissorWithCount(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void vkCmdSetScissorWithCount(VkCommandBuffer commandBuffer, @NativeType("VkRect2D const *") VkRect2D.Buffer pScissors) {
        nvkCmdSetScissorWithCount(commandBuffer, pScissors.remaining(), pScissors.address());
    }

    // --- [ vkCmdBindVertexBuffers2 ] ---

    /** {@code void vkCmdBindVertexBuffers2(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void nvkCmdBindVertexBuffers2(VkCommandBuffer commandBuffer, int firstBinding, int bindingCount, long pBuffers, long pOffsets, long pSizes, long pStrides) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindVertexBuffers2;
        $.CmdBindVertexBuffers2(__functionAddress, commandBuffer.address(), firstBinding, bindingCount, pBuffers, pOffsets, pSizes, pStrides);
    }

    /** {@code void vkCmdBindVertexBuffers2(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void vkCmdBindVertexBuffers2(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstBinding, @NativeType("VkBuffer const *") LongBuffer pBuffers, @NativeType("VkDeviceSize const *") LongBuffer pOffsets, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pSizes, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pStrides) {
        if (CHECKS) {
            check(pOffsets, pBuffers.remaining());
            checkSafe(pSizes, pBuffers.remaining());
            checkSafe(pStrides, pBuffers.remaining());
        }
        nvkCmdBindVertexBuffers2(commandBuffer, firstBinding, pBuffers.remaining(), memAddress(pBuffers), memAddress(pOffsets), memAddressSafe(pSizes), memAddressSafe(pStrides));
    }

    // --- [ vkCmdSetDepthTestEnable ] ---

    /** {@code void vkCmdSetDepthTestEnable(VkCommandBuffer commandBuffer, VkBool32 depthTestEnable)} */
    public static void vkCmdSetDepthTestEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthTestEnable;
        $.CmdSetDepthTestEnable(__functionAddress, commandBuffer.address(), depthTestEnable);
    }

    // --- [ vkCmdSetDepthWriteEnable ] ---

    /** {@code void vkCmdSetDepthWriteEnable(VkCommandBuffer commandBuffer, VkBool32 depthWriteEnable)} */
    public static void vkCmdSetDepthWriteEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthWriteEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthWriteEnable;
        $.CmdSetDepthWriteEnable(__functionAddress, commandBuffer.address(), depthWriteEnable);
    }

    // --- [ vkCmdSetDepthCompareOp ] ---

    /** {@code void vkCmdSetDepthCompareOp(VkCommandBuffer commandBuffer, VkCompareOp depthCompareOp)} */
    public static void vkCmdSetDepthCompareOp(VkCommandBuffer commandBuffer, @NativeType("VkCompareOp") int depthCompareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthCompareOp;
        $.CmdSetDepthCompareOp(__functionAddress, commandBuffer.address(), depthCompareOp);
    }

    // --- [ vkCmdSetDepthBoundsTestEnable ] ---

    /** {@code void vkCmdSetDepthBoundsTestEnable(VkCommandBuffer commandBuffer, VkBool32 depthBoundsTestEnable)} */
    public static void vkCmdSetDepthBoundsTestEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthBoundsTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthBoundsTestEnable;
        $.CmdSetDepthBoundsTestEnable(__functionAddress, commandBuffer.address(), depthBoundsTestEnable);
    }

    // --- [ vkCmdSetStencilTestEnable ] ---

    /** {@code void vkCmdSetStencilTestEnable(VkCommandBuffer commandBuffer, VkBool32 stencilTestEnable)} */
    public static void vkCmdSetStencilTestEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean stencilTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilTestEnable;
        $.CmdSetStencilTestEnable(__functionAddress, commandBuffer.address(), stencilTestEnable);
    }

    // --- [ vkCmdSetStencilOp ] ---

    /** {@code void vkCmdSetStencilOp(VkCommandBuffer commandBuffer, VkStencilFaceFlags faceMask, VkStencilOp failOp, VkStencilOp passOp, VkStencilOp depthFailOp, VkCompareOp compareOp)} */
    public static void vkCmdSetStencilOp(VkCommandBuffer commandBuffer, @NativeType("VkStencilFaceFlags") int faceMask, @NativeType("VkStencilOp") int failOp, @NativeType("VkStencilOp") int passOp, @NativeType("VkStencilOp") int depthFailOp, @NativeType("VkCompareOp") int compareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilOp;
        $.CmdSetStencilOp(__functionAddress, commandBuffer.address(), faceMask, failOp, passOp, depthFailOp, compareOp);
    }

    // --- [ vkCmdSetRasterizerDiscardEnable ] ---

    /** {@code void vkCmdSetRasterizerDiscardEnable(VkCommandBuffer commandBuffer, VkBool32 rasterizerDiscardEnable)} */
    public static void vkCmdSetRasterizerDiscardEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean rasterizerDiscardEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetRasterizerDiscardEnable;
        $.CmdSetRasterizerDiscardEnable(__functionAddress, commandBuffer.address(), rasterizerDiscardEnable);
    }

    // --- [ vkCmdSetDepthBiasEnable ] ---

    /** {@code void vkCmdSetDepthBiasEnable(VkCommandBuffer commandBuffer, VkBool32 depthBiasEnable)} */
    public static void vkCmdSetDepthBiasEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthBiasEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthBiasEnable;
        $.CmdSetDepthBiasEnable(__functionAddress, commandBuffer.address(), depthBiasEnable);
    }

    // --- [ vkCmdSetPrimitiveRestartEnable ] ---

    /** {@code void vkCmdSetPrimitiveRestartEnable(VkCommandBuffer commandBuffer, VkBool32 primitiveRestartEnable)} */
    public static void vkCmdSetPrimitiveRestartEnable(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean primitiveRestartEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPrimitiveRestartEnable;
        $.CmdSetPrimitiveRestartEnable(__functionAddress, commandBuffer.address(), primitiveRestartEnable);
    }

}