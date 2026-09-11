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
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTExtendedDynamicState {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdSetCullModeEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int cullMode);
        void CmdSetFrontFaceEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int frontFace);
        void CmdSetPrimitiveTopologyEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int primitiveTopology);
        void CmdSetViewportWithCountEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int viewportCount, @FFMPointer long pViewports);
        void CmdSetScissorWithCountEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int scissorCount, @FFMPointer long pScissors);
        void CmdBindVertexBuffers2EXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int firstBinding, @FFMUnsigned int bindingCount, @FFMPointer long pBuffers, @FFMPointer long pOffsets, @FFMNullable @FFMPointer long pSizes, @FFMNullable @FFMPointer long pStrides);
        void CmdSetDepthTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthTestEnable);
        void CmdSetDepthWriteEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthWriteEnable);
        void CmdSetDepthCompareOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int depthCompareOp);
        void CmdSetDepthBoundsTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean depthBoundsTestEnable);
        void CmdSetStencilTestEnableEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMBooleanInt boolean stencilTestEnable);
        void CmdSetStencilOpEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMUnsigned int faceMask, @FFMUnsigned int failOp, @FFMUnsigned int passOp, @FFMUnsigned int depthFailOp, @FFMUnsigned int compareOp);
    }

    public static final int VK_EXT_EXTENDED_DYNAMIC_STATE_SPEC_VERSION = 1;

    public static final String VK_EXT_EXTENDED_DYNAMIC_STATE_EXTENSION_NAME = "VK_EXT_extended_dynamic_state";

    public static final int VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_EXTENDED_DYNAMIC_STATE_FEATURES_EXT = 1000267000;

    public static final int
        VK_DYNAMIC_STATE_CULL_MODE_EXT                   = 1000267000,
        VK_DYNAMIC_STATE_FRONT_FACE_EXT                  = 1000267001,
        VK_DYNAMIC_STATE_PRIMITIVE_TOPOLOGY_EXT          = 1000267002,
        VK_DYNAMIC_STATE_VIEWPORT_WITH_COUNT_EXT         = 1000267003,
        VK_DYNAMIC_STATE_SCISSOR_WITH_COUNT_EXT          = 1000267004,
        VK_DYNAMIC_STATE_VERTEX_INPUT_BINDING_STRIDE_EXT = 1000267005,
        VK_DYNAMIC_STATE_DEPTH_TEST_ENABLE_EXT           = 1000267006,
        VK_DYNAMIC_STATE_DEPTH_WRITE_ENABLE_EXT          = 1000267007,
        VK_DYNAMIC_STATE_DEPTH_COMPARE_OP_EXT            = 1000267008,
        VK_DYNAMIC_STATE_DEPTH_BOUNDS_TEST_ENABLE_EXT    = 1000267009,
        VK_DYNAMIC_STATE_STENCIL_TEST_ENABLE_EXT         = 1000267010,
        VK_DYNAMIC_STATE_STENCIL_OP_EXT                  = 1000267011;

    protected EXTExtendedDynamicState() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdSetCullModeEXT ] ---

    /** {@code void vkCmdSetCullModeEXT(VkCommandBuffer commandBuffer, VkCullModeFlags cullMode)} */
    public static void vkCmdSetCullModeEXT(VkCommandBuffer commandBuffer, @NativeType("VkCullModeFlags") int cullMode) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetCullModeEXT;
        $.CmdSetCullModeEXT(__functionAddress, commandBuffer.address(), cullMode);
    }

    // --- [ vkCmdSetFrontFaceEXT ] ---

    /** {@code void vkCmdSetFrontFaceEXT(VkCommandBuffer commandBuffer, VkFrontFace frontFace)} */
    public static void vkCmdSetFrontFaceEXT(VkCommandBuffer commandBuffer, @NativeType("VkFrontFace") int frontFace) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetFrontFaceEXT;
        $.CmdSetFrontFaceEXT(__functionAddress, commandBuffer.address(), frontFace);
    }

    // --- [ vkCmdSetPrimitiveTopologyEXT ] ---

    /** {@code void vkCmdSetPrimitiveTopologyEXT(VkCommandBuffer commandBuffer, VkPrimitiveTopology primitiveTopology)} */
    public static void vkCmdSetPrimitiveTopologyEXT(VkCommandBuffer commandBuffer, @NativeType("VkPrimitiveTopology") int primitiveTopology) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetPrimitiveTopologyEXT;
        $.CmdSetPrimitiveTopologyEXT(__functionAddress, commandBuffer.address(), primitiveTopology);
    }

    // --- [ vkCmdSetViewportWithCountEXT ] ---

    /** {@code void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void nvkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, int viewportCount, long pViewports) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetViewportWithCountEXT;
        $.CmdSetViewportWithCountEXT(__functionAddress, commandBuffer.address(), viewportCount, pViewports);
    }

    /** {@code void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, uint32_t viewportCount, VkViewport const * pViewports)} */
    public static void vkCmdSetViewportWithCountEXT(VkCommandBuffer commandBuffer, @NativeType("VkViewport const *") VkViewport.Buffer pViewports) {
        nvkCmdSetViewportWithCountEXT(commandBuffer, pViewports.remaining(), pViewports.address());
    }

    // --- [ vkCmdSetScissorWithCountEXT ] ---

    /** {@code void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void nvkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, int scissorCount, long pScissors) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetScissorWithCountEXT;
        $.CmdSetScissorWithCountEXT(__functionAddress, commandBuffer.address(), scissorCount, pScissors);
    }

    /** {@code void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, uint32_t scissorCount, VkRect2D const * pScissors)} */
    public static void vkCmdSetScissorWithCountEXT(VkCommandBuffer commandBuffer, @NativeType("VkRect2D const *") VkRect2D.Buffer pScissors) {
        nvkCmdSetScissorWithCountEXT(commandBuffer, pScissors.remaining(), pScissors.address());
    }

    // --- [ vkCmdBindVertexBuffers2EXT ] ---

    /** {@code void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void nvkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, int firstBinding, int bindingCount, long pBuffers, long pOffsets, long pSizes, long pStrides) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBindVertexBuffers2EXT;
        $.CmdBindVertexBuffers2EXT(__functionAddress, commandBuffer.address(), firstBinding, bindingCount, pBuffers, pOffsets, pSizes, pStrides);
    }

    /** {@code void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, uint32_t firstBinding, uint32_t bindingCount, VkBuffer const * pBuffers, VkDeviceSize const * pOffsets, VkDeviceSize const * pSizes, VkDeviceSize const * pStrides)} */
    public static void vkCmdBindVertexBuffers2EXT(VkCommandBuffer commandBuffer, @NativeType("uint32_t") int firstBinding, @NativeType("VkBuffer const *") LongBuffer pBuffers, @NativeType("VkDeviceSize const *") LongBuffer pOffsets, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pSizes, @Nullable @NativeType("VkDeviceSize const *") LongBuffer pStrides) {
        if (CHECKS) {
            check(pOffsets, pBuffers.remaining());
            checkSafe(pSizes, pBuffers.remaining());
            checkSafe(pStrides, pBuffers.remaining());
        }
        nvkCmdBindVertexBuffers2EXT(commandBuffer, firstBinding, pBuffers.remaining(), memAddress(pBuffers), memAddress(pOffsets), memAddressSafe(pSizes), memAddressSafe(pStrides));
    }

    // --- [ vkCmdSetDepthTestEnableEXT ] ---

    /** {@code void vkCmdSetDepthTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthTestEnable)} */
    public static void vkCmdSetDepthTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthTestEnableEXT;
        $.CmdSetDepthTestEnableEXT(__functionAddress, commandBuffer.address(), depthTestEnable);
    }

    // --- [ vkCmdSetDepthWriteEnableEXT ] ---

    /** {@code void vkCmdSetDepthWriteEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthWriteEnable)} */
    public static void vkCmdSetDepthWriteEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthWriteEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthWriteEnableEXT;
        $.CmdSetDepthWriteEnableEXT(__functionAddress, commandBuffer.address(), depthWriteEnable);
    }

    // --- [ vkCmdSetDepthCompareOpEXT ] ---

    /** {@code void vkCmdSetDepthCompareOpEXT(VkCommandBuffer commandBuffer, VkCompareOp depthCompareOp)} */
    public static void vkCmdSetDepthCompareOpEXT(VkCommandBuffer commandBuffer, @NativeType("VkCompareOp") int depthCompareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthCompareOpEXT;
        $.CmdSetDepthCompareOpEXT(__functionAddress, commandBuffer.address(), depthCompareOp);
    }

    // --- [ vkCmdSetDepthBoundsTestEnableEXT ] ---

    /** {@code void vkCmdSetDepthBoundsTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 depthBoundsTestEnable)} */
    public static void vkCmdSetDepthBoundsTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean depthBoundsTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetDepthBoundsTestEnableEXT;
        $.CmdSetDepthBoundsTestEnableEXT(__functionAddress, commandBuffer.address(), depthBoundsTestEnable);
    }

    // --- [ vkCmdSetStencilTestEnableEXT ] ---

    /** {@code void vkCmdSetStencilTestEnableEXT(VkCommandBuffer commandBuffer, VkBool32 stencilTestEnable)} */
    public static void vkCmdSetStencilTestEnableEXT(VkCommandBuffer commandBuffer, @NativeType("VkBool32") boolean stencilTestEnable) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilTestEnableEXT;
        $.CmdSetStencilTestEnableEXT(__functionAddress, commandBuffer.address(), stencilTestEnable);
    }

    // --- [ vkCmdSetStencilOpEXT ] ---

    /** {@code void vkCmdSetStencilOpEXT(VkCommandBuffer commandBuffer, VkStencilFaceFlags faceMask, VkStencilOp failOp, VkStencilOp passOp, VkStencilOp depthFailOp, VkCompareOp compareOp)} */
    public static void vkCmdSetStencilOpEXT(VkCommandBuffer commandBuffer, @NativeType("VkStencilFaceFlags") int faceMask, @NativeType("VkStencilOp") int failOp, @NativeType("VkStencilOp") int passOp, @NativeType("VkStencilOp") int depthFailOp, @NativeType("VkCompareOp") int compareOp) {
        var __functionAddress = commandBuffer.capabilities().vkCmdSetStencilOpEXT;
        $.CmdSetStencilOpEXT(__functionAddress, commandBuffer.address(), faceMask, failOp, passOp, depthFailOp, compareOp);
    }

}