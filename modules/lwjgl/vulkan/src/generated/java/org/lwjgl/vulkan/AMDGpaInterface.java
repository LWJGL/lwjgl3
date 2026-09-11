/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class AMDGpaInterface {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateGpaSessionAMD(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pGpaSession);
        void DestroyGpaSessionAMD(MemorySegment __functionAddress, @FFMPointer long device, long gpaSession, @FFMNullable @FFMPointer long pAllocator);
        int SetGpaDeviceClockModeAMD(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        int GetGpaDeviceClockInfoAMD(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        int CmdBeginGpaSessionAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long gpaSession);
        int CmdEndGpaSessionAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long gpaSession);
        int CmdBeginGpaSampleAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long gpaSession, @FFMPointer long pGpaSampleBeginInfo, @FFMPointer long pSampleID);
        void CmdEndGpaSampleAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long gpaSession, @FFMUnsigned int sampleID);
        int GetGpaSessionStatusAMD(MemorySegment __functionAddress, @FFMPointer long device, long gpaSession);
        int GetGpaSessionResultsAMD(MemorySegment __functionAddress, @FFMPointer long device, long gpaSession, @FFMUnsigned int sampleID, @FFMPointer long pSizeInBytes, @FFMNullable @FFMPointer long pData);
        int ResetGpaSessionAMD(MemorySegment __functionAddress, @FFMPointer long device, long gpaSession);
        void CmdCopyGpaSessionResultsAMD(MemorySegment __functionAddress, @FFMPointer long commandBuffer, long gpaSession);
    }

    public static final int VK_AMD_GPA_INTERFACE_SPEC_VERSION = 1;

    public static final String VK_AMD_GPA_INTERFACE_EXTENSION_NAME = "VK_AMD_gpa_interface";

    public static final int VK_OBJECT_TYPE_GPA_SESSION_AMD = 1000133000;

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_GPA_FEATURES_AMD     = 1000133000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_GPA_PROPERTIES_AMD   = 1000133001,
        VK_STRUCTURE_TYPE_GPA_SAMPLE_BEGIN_INFO_AMD            = 1000133002,
        VK_STRUCTURE_TYPE_GPA_SESSION_CREATE_INFO_AMD          = 1000133003,
        VK_STRUCTURE_TYPE_GPA_DEVICE_CLOCK_MODE_INFO_AMD       = 1000133004,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_GPA_PROPERTIES_2_AMD = 1000133005,
        VK_STRUCTURE_TYPE_GPA_DEVICE_GET_CLOCK_INFO_AMD        = 1000133006;

    public static final int
        VK_GPA_SQ_SHADER_STAGE_PS_BIT_AMD = 0x1,
        VK_GPA_SQ_SHADER_STAGE_VS_BIT_AMD = 0x2,
        VK_GPA_SQ_SHADER_STAGE_GS_BIT_AMD = 0x4,
        VK_GPA_SQ_SHADER_STAGE_ES_BIT_AMD = 0x8,
        VK_GPA_SQ_SHADER_STAGE_HS_BIT_AMD = 0x10,
        VK_GPA_SQ_SHADER_STAGE_LS_BIT_AMD = 0x20,
        VK_GPA_SQ_SHADER_STAGE_CS_BIT_AMD = 0x40;

    public static final int
        VK_GPA_PERF_BLOCK_CPF_AMD      = 0,
        VK_GPA_PERF_BLOCK_IA_AMD       = 1,
        VK_GPA_PERF_BLOCK_VGT_AMD      = 2,
        VK_GPA_PERF_BLOCK_PA_AMD       = 3,
        VK_GPA_PERF_BLOCK_SC_AMD       = 4,
        VK_GPA_PERF_BLOCK_SPI_AMD      = 5,
        VK_GPA_PERF_BLOCK_SQ_AMD       = 6,
        VK_GPA_PERF_BLOCK_SX_AMD       = 7,
        VK_GPA_PERF_BLOCK_TA_AMD       = 8,
        VK_GPA_PERF_BLOCK_TD_AMD       = 9,
        VK_GPA_PERF_BLOCK_TCP_AMD      = 10,
        VK_GPA_PERF_BLOCK_TCC_AMD      = 11,
        VK_GPA_PERF_BLOCK_TCA_AMD      = 12,
        VK_GPA_PERF_BLOCK_DB_AMD       = 13,
        VK_GPA_PERF_BLOCK_CB_AMD       = 14,
        VK_GPA_PERF_BLOCK_GDS_AMD      = 15,
        VK_GPA_PERF_BLOCK_SRBM_AMD     = 16,
        VK_GPA_PERF_BLOCK_GRBM_AMD     = 17,
        VK_GPA_PERF_BLOCK_GRBM_SE_AMD  = 18,
        VK_GPA_PERF_BLOCK_RLC_AMD      = 19,
        VK_GPA_PERF_BLOCK_DMA_AMD      = 20,
        VK_GPA_PERF_BLOCK_MC_AMD       = 21,
        VK_GPA_PERF_BLOCK_CPG_AMD      = 22,
        VK_GPA_PERF_BLOCK_CPC_AMD      = 23,
        VK_GPA_PERF_BLOCK_WD_AMD       = 24,
        VK_GPA_PERF_BLOCK_TCS_AMD      = 25,
        VK_GPA_PERF_BLOCK_ATC_AMD      = 26,
        VK_GPA_PERF_BLOCK_ATC_L2_AMD   = 27,
        VK_GPA_PERF_BLOCK_MC_VM_L2_AMD = 28,
        VK_GPA_PERF_BLOCK_EA_AMD       = 29,
        VK_GPA_PERF_BLOCK_RPB_AMD      = 30,
        VK_GPA_PERF_BLOCK_RMI_AMD      = 31,
        VK_GPA_PERF_BLOCK_UMCCH_AMD    = 32,
        VK_GPA_PERF_BLOCK_GE_AMD       = 33,
        VK_GPA_PERF_BLOCK_GE1_AMD      = 33,
        VK_GPA_PERF_BLOCK_GL1A_AMD     = 34,
        VK_GPA_PERF_BLOCK_GL1C_AMD     = 35,
        VK_GPA_PERF_BLOCK_GL1CG_AMD    = 36,
        VK_GPA_PERF_BLOCK_GL2A_AMD     = 37,
        VK_GPA_PERF_BLOCK_GL2C_AMD     = 38,
        VK_GPA_PERF_BLOCK_CHA_AMD      = 39,
        VK_GPA_PERF_BLOCK_CHC_AMD      = 40,
        VK_GPA_PERF_BLOCK_CHCG_AMD     = 41,
        VK_GPA_PERF_BLOCK_GUS_AMD      = 42,
        VK_GPA_PERF_BLOCK_GCR_AMD      = 43,
        VK_GPA_PERF_BLOCK_PH_AMD       = 44,
        VK_GPA_PERF_BLOCK_UTCL1_AMD    = 45,
        VK_GPA_PERF_BLOCK_GE_DIST_AMD  = 46,
        VK_GPA_PERF_BLOCK_GE_SE_AMD    = 47,
        VK_GPA_PERF_BLOCK_DF_MALL_AMD  = 48,
        VK_GPA_PERF_BLOCK_SQ_WGP_AMD   = 49,
        VK_GPA_PERF_BLOCK_PC_AMD       = 50,
        VK_GPA_PERF_BLOCK_GL1XA_AMD    = 51,
        VK_GPA_PERF_BLOCK_GL1XC_AMD    = 52,
        VK_GPA_PERF_BLOCK_WGS_AMD      = 53,
        VK_GPA_PERF_BLOCK_EACPWD_AMD   = 54,
        VK_GPA_PERF_BLOCK_EASE_AMD     = 55,
        VK_GPA_PERF_BLOCK_RLCUSER_AMD  = 56,
        VK_GPA_PERF_BLOCK_RLCLOCAL_AMD = 56;

    public static final int
        VK_GPA_SAMPLE_TYPE_CUMULATIVE_AMD = 0,
        VK_GPA_SAMPLE_TYPE_TRACE_AMD      = 1,
        VK_GPA_SAMPLE_TYPE_TIMING_AMD     = 2;

    public static final int
        VK_GPA_DEVICE_CLOCK_MODE_DEFAULT_AMD    = 0,
        VK_GPA_DEVICE_CLOCK_MODE_QUERY_AMD      = 1,
        VK_GPA_DEVICE_CLOCK_MODE_PROFILING_AMD  = 2,
        VK_GPA_DEVICE_CLOCK_MODE_MIN_MEMORY_AMD = 3,
        VK_GPA_DEVICE_CLOCK_MODE_MIN_ENGINE_AMD = 4,
        VK_GPA_DEVICE_CLOCK_MODE_PEAK_AMD       = 5;

    protected AMDGpaInterface() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateGpaSessionAMD ] ---

    /** {@code VkResult vkCreateGpaSessionAMD(VkDevice device, VkGpaSessionCreateInfoAMD const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkGpaSessionAMD * pGpaSession)} */
    public static int nvkCreateGpaSessionAMD(VkDevice device, long pCreateInfo, long pAllocator, long pGpaSession) {
        var __functionAddress = device.capabilities().vkCreateGpaSessionAMD;
        return $.CreateGpaSessionAMD(__functionAddress, device.address(), pCreateInfo, pAllocator, pGpaSession);
    }

    /** {@code VkResult vkCreateGpaSessionAMD(VkDevice device, VkGpaSessionCreateInfoAMD const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkGpaSessionAMD * pGpaSession)} */
    public static @NativeType("VkResult") int vkCreateGpaSessionAMD(VkDevice device, @NativeType("VkGpaSessionCreateInfoAMD const *") VkGpaSessionCreateInfoAMD pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkGpaSessionAMD *") LongBuffer pGpaSession) {
        if (CHECKS) {
            check(pGpaSession, 1);
        }
        return nvkCreateGpaSessionAMD(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pGpaSession));
    }

    // --- [ vkDestroyGpaSessionAMD ] ---

    /** {@code void vkDestroyGpaSessionAMD(VkDevice device, VkGpaSessionAMD gpaSession, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyGpaSessionAMD(VkDevice device, long gpaSession, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyGpaSessionAMD;
        $.DestroyGpaSessionAMD(__functionAddress, device.address(), gpaSession, pAllocator);
    }

    /** {@code void vkDestroyGpaSessionAMD(VkDevice device, VkGpaSessionAMD gpaSession, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyGpaSessionAMD(VkDevice device, @NativeType("VkGpaSessionAMD") long gpaSession, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyGpaSessionAMD(device, gpaSession, memAddressSafe(pAllocator));
    }

    // --- [ vkSetGpaDeviceClockModeAMD ] ---

    /** {@code VkResult vkSetGpaDeviceClockModeAMD(VkDevice device, VkGpaDeviceClockModeInfoAMD * pInfo)} */
    public static int nvkSetGpaDeviceClockModeAMD(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkSetGpaDeviceClockModeAMD;
        return $.SetGpaDeviceClockModeAMD(__functionAddress, device.address(), pInfo);
    }

    /** {@code VkResult vkSetGpaDeviceClockModeAMD(VkDevice device, VkGpaDeviceClockModeInfoAMD * pInfo)} */
    public static @NativeType("VkResult") int vkSetGpaDeviceClockModeAMD(VkDevice device, @NativeType("VkGpaDeviceClockModeInfoAMD *") VkGpaDeviceClockModeInfoAMD pInfo) {
        return nvkSetGpaDeviceClockModeAMD(device, pInfo.address());
    }

    // --- [ vkGetGpaDeviceClockInfoAMD ] ---

    /** {@code VkResult vkGetGpaDeviceClockInfoAMD(VkDevice device, VkGpaDeviceGetClockInfoAMD * pInfo)} */
    public static int nvkGetGpaDeviceClockInfoAMD(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkGetGpaDeviceClockInfoAMD;
        return $.GetGpaDeviceClockInfoAMD(__functionAddress, device.address(), pInfo);
    }

    /** {@code VkResult vkGetGpaDeviceClockInfoAMD(VkDevice device, VkGpaDeviceGetClockInfoAMD * pInfo)} */
    public static @NativeType("VkResult") int vkGetGpaDeviceClockInfoAMD(VkDevice device, @NativeType("VkGpaDeviceGetClockInfoAMD *") VkGpaDeviceGetClockInfoAMD pInfo) {
        return nvkGetGpaDeviceClockInfoAMD(device, pInfo.address());
    }

    // --- [ vkCmdBeginGpaSessionAMD ] ---

    /** {@code VkResult vkCmdBeginGpaSessionAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession)} */
    public static @NativeType("VkResult") int vkCmdBeginGpaSessionAMD(VkCommandBuffer commandBuffer, @NativeType("VkGpaSessionAMD") long gpaSession) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginGpaSessionAMD;
        return $.CmdBeginGpaSessionAMD(__functionAddress, commandBuffer.address(), gpaSession);
    }

    // --- [ vkCmdEndGpaSessionAMD ] ---

    /** {@code VkResult vkCmdEndGpaSessionAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession)} */
    public static @NativeType("VkResult") int vkCmdEndGpaSessionAMD(VkCommandBuffer commandBuffer, @NativeType("VkGpaSessionAMD") long gpaSession) {
        var __functionAddress = commandBuffer.capabilities().vkCmdEndGpaSessionAMD;
        return $.CmdEndGpaSessionAMD(__functionAddress, commandBuffer.address(), gpaSession);
    }

    // --- [ vkCmdBeginGpaSampleAMD ] ---

    /** {@code VkResult vkCmdBeginGpaSampleAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession, VkGpaSampleBeginInfoAMD const * pGpaSampleBeginInfo, uint32_t * pSampleID)} */
    public static int nvkCmdBeginGpaSampleAMD(VkCommandBuffer commandBuffer, long gpaSession, long pGpaSampleBeginInfo, long pSampleID) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginGpaSampleAMD;
        if (CHECKS) {
            VkGpaSampleBeginInfoAMD.validate(pGpaSampleBeginInfo);
        }
        return $.CmdBeginGpaSampleAMD(__functionAddress, commandBuffer.address(), gpaSession, pGpaSampleBeginInfo, pSampleID);
    }

    /** {@code VkResult vkCmdBeginGpaSampleAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession, VkGpaSampleBeginInfoAMD const * pGpaSampleBeginInfo, uint32_t * pSampleID)} */
    public static @NativeType("VkResult") int vkCmdBeginGpaSampleAMD(VkCommandBuffer commandBuffer, @NativeType("VkGpaSessionAMD") long gpaSession, @NativeType("VkGpaSampleBeginInfoAMD const *") VkGpaSampleBeginInfoAMD pGpaSampleBeginInfo, @NativeType("uint32_t *") IntBuffer pSampleID) {
        return nvkCmdBeginGpaSampleAMD(commandBuffer, gpaSession, pGpaSampleBeginInfo.address(), memAddress(pSampleID));
    }

    // --- [ vkCmdEndGpaSampleAMD ] ---

    /** {@code void vkCmdEndGpaSampleAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession, uint32_t sampleID)} */
    public static void vkCmdEndGpaSampleAMD(VkCommandBuffer commandBuffer, @NativeType("VkGpaSessionAMD") long gpaSession, @NativeType("uint32_t") int sampleID) {
        var __functionAddress = commandBuffer.capabilities().vkCmdEndGpaSampleAMD;
        $.CmdEndGpaSampleAMD(__functionAddress, commandBuffer.address(), gpaSession, sampleID);
    }

    // --- [ vkGetGpaSessionStatusAMD ] ---

    /** {@code VkResult vkGetGpaSessionStatusAMD(VkDevice device, VkGpaSessionAMD gpaSession)} */
    public static @NativeType("VkResult") int vkGetGpaSessionStatusAMD(VkDevice device, @NativeType("VkGpaSessionAMD") long gpaSession) {
        var __functionAddress = device.capabilities().vkGetGpaSessionStatusAMD;
        return $.GetGpaSessionStatusAMD(__functionAddress, device.address(), gpaSession);
    }

    // --- [ vkGetGpaSessionResultsAMD ] ---

    /** {@code VkResult vkGetGpaSessionResultsAMD(VkDevice device, VkGpaSessionAMD gpaSession, uint32_t sampleID, size_t * pSizeInBytes, void * pData)} */
    public static int nvkGetGpaSessionResultsAMD(VkDevice device, long gpaSession, int sampleID, long pSizeInBytes, long pData) {
        var __functionAddress = device.capabilities().vkGetGpaSessionResultsAMD;
        return $.GetGpaSessionResultsAMD(__functionAddress, device.address(), gpaSession, sampleID, pSizeInBytes, pData);
    }

    /** {@code VkResult vkGetGpaSessionResultsAMD(VkDevice device, VkGpaSessionAMD gpaSession, uint32_t sampleID, size_t * pSizeInBytes, void * pData)} */
    public static @NativeType("VkResult") int vkGetGpaSessionResultsAMD(VkDevice device, @NativeType("VkGpaSessionAMD") long gpaSession, @NativeType("uint32_t") int sampleID, @NativeType("size_t *") PointerBuffer pSizeInBytes, @Nullable @NativeType("void *") ByteBuffer pData) {
        if (CHECKS) {
            check(pSizeInBytes, 1);
            checkSafe(pData, pSizeInBytes.get(pSizeInBytes.position()));
        }
        return nvkGetGpaSessionResultsAMD(device, gpaSession, sampleID, memAddress(pSizeInBytes), memAddressSafe(pData));
    }

    // --- [ vkResetGpaSessionAMD ] ---

    /** {@code VkResult vkResetGpaSessionAMD(VkDevice device, VkGpaSessionAMD gpaSession)} */
    public static @NativeType("VkResult") int vkResetGpaSessionAMD(VkDevice device, @NativeType("VkGpaSessionAMD") long gpaSession) {
        var __functionAddress = device.capabilities().vkResetGpaSessionAMD;
        return $.ResetGpaSessionAMD(__functionAddress, device.address(), gpaSession);
    }

    // --- [ vkCmdCopyGpaSessionResultsAMD ] ---

    /** {@code void vkCmdCopyGpaSessionResultsAMD(VkCommandBuffer commandBuffer, VkGpaSessionAMD gpaSession)} */
    public static void vkCmdCopyGpaSessionResultsAMD(VkCommandBuffer commandBuffer, @NativeType("VkGpaSessionAMD") long gpaSession) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCopyGpaSessionResultsAMD;
        $.CmdCopyGpaSessionResultsAMD(__functionAddress, commandBuffer.address(), gpaSession);
    }

}