/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.vma;

import org.jspecify.annotations.*;

import java.lang.invoke.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class Vma {

    static final class LazyInit {
        static final FFMConfig BINDER_CONFIG = ffmConfigBuilder(MethodHandles.lookup()).build();
    }

    private static final SharedLibrary VMA = Library.loadNative(Vma.class, "org.lwjgl.vma", Configuration.VMA_LIBRARY_NAME.get(Platform.mapLibraryNameBundled("lwjgl_vma")), true);

    static { apiSetupAllocator(VMA); }

    static final FFMConfig LIBRARY_CONFIG = apiGetFFMConfig(VMA, LazyInit.BINDER_CONFIG);

    public static final Binding $ = ffmGenerate(Binding.class, LIBRARY_CONFIG);

    @FFMPrefix("vma")
    public interface Binding {
        int CreateAllocator(@FFMPointer long pCreateInfo, @FFMPointer long pAllocator);
        void DestroyAllocator(@FFMPointer long allocator);
        void GetAllocatorInfo(@FFMPointer long allocator, @FFMPointer long pAllocatorInfo);
        void GetPhysicalDeviceProperties(@FFMPointer long allocator, @FFMPointer long ppPhysicalDeviceProperties);
        void GetMemoryProperties(@FFMPointer long allocator, @FFMPointer long ppPhysicalDeviceMemoryProperties);
        void GetMemoryTypeProperties(@FFMPointer long allocator, @FFMUnsigned int memoryTypeIndex, @FFMPointer long pFlags);
        void SetCurrentFrameIndex(@FFMPointer long allocator, @FFMUnsigned int frameIndex);
        void CalculateStatistics(@FFMPointer long allocator, @FFMPointer long pStats);
        void GetHeapBudgets(@FFMPointer long allocator, @FFMPointer long pBudget);
        int FindMemoryTypeIndex(@FFMPointer long allocator, @FFMUnsigned int memoryTypeBits, @FFMPointer long pAllocationCreateInfo, @FFMPointer long pMemoryTypeIndex);
        int FindMemoryTypeIndexForBufferInfo(@FFMPointer long allocator, @FFMPointer long pBufferCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMPointer long pMemoryTypeIndex);
        int FindMemoryTypeIndexForImageInfo(@FFMPointer long allocator, @FFMPointer long pImageCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMPointer long pMemoryTypeIndex);
        int CreatePool(@FFMPointer long allocator, @FFMPointer long pCreateInfo, @FFMPointer long pPool);
        void DestroyPool(@FFMPointer long allocator, @FFMPointer long pool);
        void GetPoolStatistics(@FFMPointer long allocator, @FFMPointer long pool, @FFMPointer long pPoolStats);
        void CalculatePoolStatistics(@FFMPointer long allocator, @FFMPointer long pool, @FFMPointer long pPoolStats);
        int CheckPoolCorruption(@FFMPointer long allocator, @FFMPointer long pool);
        void GetPoolName(@FFMPointer long allocator, @FFMPointer long pool, @FFMPointer long ppName);
        void SetPoolName(@FFMPointer long allocator, @FFMPointer long pool, @FFMNullable @FFMPointer long pName);
        int AllocateMemory(@FFMPointer long allocator, @FFMPointer long pVkMemoryRequirements, @FFMPointer long pCreateInfo, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int AllocateDedicatedMemory(@FFMPointer long allocator, @FFMPointer long pVkMemoryRequirements, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pMemoryAllocateNext, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int AllocateMemoryPages(@FFMPointer long allocator, @FFMPointer long pVkMemoryRequirements, @FFMPointer long pCreateInfo, long allocationCount, @FFMPointer long pAllocations, @FFMNullable @FFMPointer long pAllocationInfo);
        int AllocateMemoryForBuffer(@FFMPointer long allocator, long buffer, @FFMPointer long pCreateInfo, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int AllocateMemoryForImage(@FFMPointer long allocator, long image, @FFMPointer long pCreateInfo, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        void FreeMemory(@FFMPointer long allocator, @FFMNullable @FFMPointer long allocation);
        void FreeMemoryPages(@FFMPointer long allocator, long allocationCount, @FFMPointer long pAllocations);
        void GetAllocationInfo(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long pAllocationInfo);
        void GetAllocationInfo2(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long pAllocationInfo);
        void SetAllocationUserData(@FFMPointer long allocator, @FFMPointer long allocation, @FFMNullable @FFMPointer long pUserData);
        void SetAllocationName(@FFMPointer long allocator, @FFMPointer long allocation, @FFMNullable @FFMPointer long pName);
        void GetAllocationMemoryProperties(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long pFlags);
        int GetMemoryWin32Handle(@FFMPointer long allocator, @FFMPointer long allocation, @FFMNullable @FFMPointer long hTargetProcess, @FFMPointer long pHandle);
        int GetMemoryWin32Handle2(@FFMPointer long allocator, @FFMPointer long allocation, @FFMUnsigned int handleType, @FFMNullable @FFMPointer long hTargetProcess, @FFMPointer long pHandle);
        int MapMemory(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long ppData);
        void UnmapMemory(@FFMPointer long allocator, @FFMPointer long allocation);
        int FlushAllocation(@FFMPointer long allocator, @FFMPointer long allocation, long offset, long size);
        int InvalidateAllocation(@FFMPointer long allocator, @FFMPointer long allocation, long offset, long size);
        int FlushAllocations(@FFMPointer long allocator, @FFMUnsigned int allocationCount, @FFMPointer long allocations, @FFMNullable @FFMPointer long offsets, @FFMNullable @FFMPointer long sizes);
        int InvalidateAllocations(@FFMPointer long allocator, @FFMUnsigned int allocationCount, @FFMPointer long allocations, @FFMNullable @FFMPointer long offsets, @FFMNullable @FFMPointer long sizes);
        int CopyMemoryToAllocation(@FFMPointer long allocator, @FFMPointer long pSrcHostPointer, @FFMPointer long dstAllocation, long dstAllocationLocalOffset, long size);
        int CopyAllocationToMemory(@FFMPointer long allocator, @FFMPointer long srcAllocation, long srcAllocationLocalOffset, @FFMPointer long pDstHostPointer, long size);
        int CheckCorruption(@FFMPointer long allocator, @FFMUnsigned int memoryTypeBits);
        int BeginDefragmentation(@FFMPointer long allocator, @FFMPointer long pInfo, @FFMPointer long pContext);
        void EndDefragmentation(@FFMPointer long allocator, @FFMPointer long context, @FFMNullable @FFMPointer long pStats);
        int BeginDefragmentationPass(@FFMPointer long allocator, @FFMPointer long context, @FFMPointer long pInfo);
        int EndDefragmentationPass(@FFMPointer long allocator, @FFMPointer long context, @FFMPointer long pPassInfo);
        int BindBufferMemory(@FFMPointer long allocator, @FFMPointer long allocation, long buffer);
        int BindBufferMemory2(@FFMPointer long allocator, @FFMPointer long allocation, long allocationLocalOffset, long buffer, @FFMNullable @FFMPointer long pNext);
        int BindImageMemory(@FFMPointer long allocator, @FFMPointer long allocation, long image);
        int BindImageMemory2(@FFMPointer long allocator, @FFMPointer long allocation, long allocationLocalOffset, long image, @FFMNullable @FFMPointer long pNext);
        int CreateBuffer(@FFMPointer long allocator, @FFMPointer long pBufferCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMPointer long pBuffer, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int CreateDedicatedBuffer(@FFMPointer long allocator, @FFMPointer long pBufferCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMNullable @FFMPointer long pMemoryAllocateNext, @FFMPointer long pBuffer, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int CreateAliasingBuffer(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long pBufferCreateInfo, @FFMPointer long pBuffer);
        int CreateAliasingBuffer2(@FFMPointer long allocator, @FFMPointer long allocation, long allocationLocalOffset, @FFMPointer long pBufferCreateInfo, @FFMPointer long pBuffer);
        void DestroyBuffer(@FFMPointer long allocator, long buffer, @FFMNullable @FFMPointer long allocation);
        int CreateImage(@FFMPointer long allocator, @FFMPointer long pImageCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMPointer long pImage, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int CreateDedicatedImage(@FFMPointer long allocator, @FFMPointer long pImageCreateInfo, @FFMPointer long pAllocationCreateInfo, @FFMNullable @FFMPointer long pMemoryAllocateNext, @FFMPointer long pImage, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pAllocationInfo);
        int CreateAliasingImage(@FFMPointer long allocator, @FFMPointer long allocation, @FFMPointer long pImageCreateInfo, @FFMPointer long pImage);
        int CreateAliasingImage2(@FFMPointer long allocator, @FFMPointer long allocation, long allocationLocalOffset, @FFMPointer long pImageCreateInfo, @FFMPointer long pImage);
        void DestroyImage(@FFMPointer long allocator, long image, @FFMNullable @FFMPointer long allocation);
        int CreateVirtualBlock(@FFMPointer long pCreateInfo, @FFMPointer long pVirtualBlock);
        void DestroyVirtualBlock(@FFMPointer long virtualBlock);
        @FFMBooleanInt boolean IsVirtualBlockEmpty(@FFMPointer long virtualBlock);
        void GetVirtualAllocationInfo(@FFMPointer long virtualBlock, @FFMPointer long allocation, @FFMPointer long pVirtualAllocInfo);
        int VirtualAllocate(@FFMPointer long virtualBlock, @FFMPointer long pCreateInfo, @FFMPointer long pAllocation, @FFMNullable @FFMPointer long pOffset);
        void VirtualFree(@FFMPointer long virtualBlock, @FFMNullable @FFMPointer long allocation);
        void ClearVirtualBlock(@FFMPointer long virtualBlock);
        void SetVirtualAllocationUserData(@FFMPointer long virtualBlock, @FFMPointer long allocation, @FFMPointer long pUserData);
        void GetVirtualBlockStatistics(@FFMPointer long virtualBlock, @FFMPointer long pStats);
        void CalculateVirtualBlockStatistics(@FFMPointer long virtualBlock, @FFMPointer long pStats);
        void BuildVirtualBlockStatsString(@FFMPointer long virtualBlock, @FFMPointer long ppStatsString, @FFMBooleanInt boolean detailedMap);
        void FreeVirtualBlockStatsString(@FFMPointer long virtualBlock, @FFMPointer long pStatsString);
        void BuildStatsString(@FFMPointer long allocator, @FFMPointer long ppStatsString, @FFMBooleanInt boolean detailedMap);
        void FreeStatsString(@FFMPointer long allocator, @FFMPointer long pStatsString);
    }

    /** Returns the vma {@link SharedLibrary}. */
    public static SharedLibrary getLibrary() {
        return VMA;
    }

    public static final int VMA_VERSION = VK10.VK_MAKE_VERSION(3, 5, 0);

    public static final int
        VMA_ALLOCATOR_CREATE_EXTERNALLY_SYNCHRONIZED_BIT    = 0x1,
        VMA_ALLOCATOR_CREATE_KHR_DEDICATED_ALLOCATION_BIT   = 0x2,
        VMA_ALLOCATOR_CREATE_KHR_BIND_MEMORY2_BIT           = 0x4,
        VMA_ALLOCATOR_CREATE_EXT_MEMORY_BUDGET_BIT          = 0x8,
        VMA_ALLOCATOR_CREATE_AMD_DEVICE_COHERENT_MEMORY_BIT = 0x10,
        VMA_ALLOCATOR_CREATE_BUFFER_DEVICE_ADDRESS_BIT      = 0x20,
        VMA_ALLOCATOR_CREATE_EXT_MEMORY_PRIORITY_BIT        = 0x40,
        VMA_ALLOCATOR_CREATE_KHR_MAINTENANCE4_BIT           = 0x80,
        VMA_ALLOCATOR_CREATE_KHR_MAINTENANCE5_BIT           = 0x100,
        VMA_ALLOCATOR_CREATE_KHR_EXTERNAL_MEMORY_WIN32_BIT  = 0x200,
        VMA_ALLOCATOR_CREATE_KHR_EXTENDED_FLAGS_BIT         = 0x400;

    public static final int
        VMA_MEMORY_USAGE_UNKNOWN              = 0,
        VMA_MEMORY_USAGE_GPU_ONLY             = 1,
        VMA_MEMORY_USAGE_CPU_ONLY             = 2,
        VMA_MEMORY_USAGE_CPU_TO_GPU           = 3,
        VMA_MEMORY_USAGE_GPU_TO_CPU           = 4,
        VMA_MEMORY_USAGE_CPU_COPY             = 5,
        VMA_MEMORY_USAGE_GPU_LAZILY_ALLOCATED = 6,
        VMA_MEMORY_USAGE_AUTO                 = 7,
        VMA_MEMORY_USAGE_AUTO_PREFER_DEVICE   = 8,
        VMA_MEMORY_USAGE_AUTO_PREFER_HOST     = 9;

    public static final int
        VMA_ALLOCATION_CREATE_DEDICATED_MEMORY_BIT                   = 0x00000001,
        VMA_ALLOCATION_CREATE_NEVER_ALLOCATE_BIT                     = 0x00000002,
        VMA_ALLOCATION_CREATE_MAPPED_BIT                             = 0x00000004,
        VMA_ALLOCATION_CREATE_USER_DATA_COPY_STRING_BIT              = 0x00000020,
        VMA_ALLOCATION_CREATE_UPPER_ADDRESS_BIT                      = 0x00000040,
        VMA_ALLOCATION_CREATE_DONT_BIND_BIT                          = 0x00000080,
        VMA_ALLOCATION_CREATE_WITHIN_BUDGET_BIT                      = 0x00000100,
        VMA_ALLOCATION_CREATE_CAN_ALIAS_BIT                          = 0x00000200,
        VMA_ALLOCATION_CREATE_HOST_ACCESS_SEQUENTIAL_WRITE_BIT       = 0x00000400,
        VMA_ALLOCATION_CREATE_HOST_ACCESS_RANDOM_BIT                 = 0x00000800,
        VMA_ALLOCATION_CREATE_HOST_ACCESS_ALLOW_TRANSFER_INSTEAD_BIT = 0x00001000,
        VMA_ALLOCATION_CREATE_STRATEGY_MIN_MEMORY_BIT                = 0x00010000,
        VMA_ALLOCATION_CREATE_STRATEGY_MIN_TIME_BIT                  = 0x00020000,
        VMA_ALLOCATION_CREATE_STRATEGY_MIN_OFFSET_BIT                = 0x00040000,
        VMA_ALLOCATION_CREATE_STRATEGY_BEST_FIT_BIT                  = VMA_ALLOCATION_CREATE_STRATEGY_MIN_MEMORY_BIT,
        VMA_VMA_ALLOCATION_CREATE_STRATEGY_FIRST_FIT_BIT             = VMA_ALLOCATION_CREATE_STRATEGY_MIN_TIME_BIT,
        VMA_ALLOCATION_CREATE_STRATEGY_MASK                          = VMA_ALLOCATION_CREATE_STRATEGY_MIN_MEMORY_BIT | VMA_ALLOCATION_CREATE_STRATEGY_MIN_TIME_BIT | VMA_ALLOCATION_CREATE_STRATEGY_MIN_OFFSET_BIT;

    public static final int
        VMA_POOL_CREATE_IGNORE_BUFFER_IMAGE_GRANULARITY_BIT = 0x2,
        VMA_POOL_CREATE_LINEAR_ALGORITHM_BIT                = 0x4,
        VMA_POOL_CREATE_ALGORITHM_MASK                      = VMA_POOL_CREATE_LINEAR_ALGORITHM_BIT;

    public static final int
        VMA_DEFRAGMENTATION_FLAG_ALGORITHM_FAST_BIT      = 0x1,
        VMA_DEFRAGMENTATION_FLAG_ALGORITHM_BALANCED_BIT  = 0x2,
        VMA_DEFRAGMENTATION_FLAG_ALGORITHM_FULL_BIT      = 0x4,
        VMA_DEFRAGMENTATION_FLAG_ALGORITHM_EXTENSIVE_BIT = 0x8,
        VMA_DEFRAGMENTATION_FLAG_ALGORITHM_MASK          = VMA_DEFRAGMENTATION_FLAG_ALGORITHM_FAST_BIT | VMA_DEFRAGMENTATION_FLAG_ALGORITHM_BALANCED_BIT | VMA_DEFRAGMENTATION_FLAG_ALGORITHM_FULL_BIT | VMA_DEFRAGMENTATION_FLAG_ALGORITHM_EXTENSIVE_BIT;

    public static final int
        VMA_DEFRAGMENTATION_MOVE_OPERATION_COPY    = 0,
        VMA_DEFRAGMENTATION_MOVE_OPERATION_IGNORE  = 1,
        VMA_DEFRAGMENTATION_MOVE_OPERATION_DESTROY = 2;

    public static final int
        VMA_VIRTUAL_BLOCK_CREATE_LINEAR_ALGORITHM_BIT = 0x1,
        VMA_VIRTUAL_BLOCK_CREATE_ALGORITHM_MASK       = VMA_VIRTUAL_BLOCK_CREATE_LINEAR_ALGORITHM_BIT;

    public static final int
        VMA_VIRTUAL_ALLOCATION_CREATE_UPPER_ADDRESS_BIT       = VMA_ALLOCATION_CREATE_UPPER_ADDRESS_BIT,
        VMA_VIRTUAL_ALLOCATION_CREATE_STRATEGY_MIN_MEMORY_BIT = VMA_ALLOCATION_CREATE_STRATEGY_MIN_MEMORY_BIT,
        VMA_VIRTUAL_ALLOCATION_CREATE_STRATEGY_MIN_TIME_BIT   = VMA_ALLOCATION_CREATE_STRATEGY_MIN_TIME_BIT,
        VMA_VIRTUAL_ALLOCATION_CREATE_STRATEGY_MIN_OFFSET_BIT = VMA_ALLOCATION_CREATE_STRATEGY_MIN_OFFSET_BIT,
        VMA_VIRTUAL_ALLOCATION_CREATE_STRATEGY_MASK           = VMA_ALLOCATION_CREATE_STRATEGY_MASK;

    protected Vma() {
        throw new UnsupportedOperationException();
    }

    // --- [ vmaCreateAllocator ] ---

    /** {@code VkResult vmaCreateAllocator(VmaAllocatorCreateInfo const * pCreateInfo, VmaAllocator * pAllocator)} */
    public static int nvmaCreateAllocator(long pCreateInfo, long pAllocator) {
        if (CHECKS) {
            VmaAllocatorCreateInfo.validate(pCreateInfo);
        }
        return $.CreateAllocator(pCreateInfo, pAllocator);
    }

    /** {@code VkResult vmaCreateAllocator(VmaAllocatorCreateInfo const * pCreateInfo, VmaAllocator * pAllocator)} */
    public static @NativeType("VkResult") int vmaCreateAllocator(@NativeType("VmaAllocatorCreateInfo const *") VmaAllocatorCreateInfo pCreateInfo, @NativeType("VmaAllocator *") PointerBuffer pAllocator) {
        if (CHECKS) {
            check(pAllocator, 1);
        }
        return nvmaCreateAllocator(pCreateInfo.address(), memAddress(pAllocator));
    }

    // --- [ vmaDestroyAllocator ] ---

    /** {@code void vmaDestroyAllocator(VmaAllocator allocator)} */
    public static void vmaDestroyAllocator(@NativeType("VmaAllocator") long allocator) {
        $.DestroyAllocator(allocator);
    }

    // --- [ vmaGetAllocatorInfo ] ---

    /** {@code void vmaGetAllocatorInfo(VmaAllocator allocator, VmaAllocatorInfo * pAllocatorInfo)} */
    public static void vmaGetAllocatorInfo(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocatorInfo *") VmaAllocatorInfo pAllocatorInfo) {
        $.GetAllocatorInfo(allocator, pAllocatorInfo.address());
    }

    // --- [ vmaGetPhysicalDeviceProperties ] ---

    /** {@code void vmaGetPhysicalDeviceProperties(VmaAllocator allocator, VkPhysicalDeviceProperties const ** ppPhysicalDeviceProperties)} */
    public static void vmaGetPhysicalDeviceProperties(@NativeType("VmaAllocator") long allocator, @NativeType("VkPhysicalDeviceProperties const **") PointerBuffer ppPhysicalDeviceProperties) {
        if (CHECKS) {
            check(ppPhysicalDeviceProperties, 1);
        }
        $.GetPhysicalDeviceProperties(allocator, memAddress(ppPhysicalDeviceProperties));
    }

    // --- [ vmaGetMemoryProperties ] ---

    /** {@code void vmaGetMemoryProperties(VmaAllocator allocator, VkPhysicalDeviceMemoryProperties const ** ppPhysicalDeviceMemoryProperties)} */
    public static void vmaGetMemoryProperties(@NativeType("VmaAllocator") long allocator, @NativeType("VkPhysicalDeviceMemoryProperties const **") PointerBuffer ppPhysicalDeviceMemoryProperties) {
        if (CHECKS) {
            check(ppPhysicalDeviceMemoryProperties, 1);
        }
        $.GetMemoryProperties(allocator, memAddress(ppPhysicalDeviceMemoryProperties));
    }

    // --- [ vmaGetMemoryTypeProperties ] ---

    /** {@code void vmaGetMemoryTypeProperties(VmaAllocator allocator, uint32_t memoryTypeIndex, VkMemoryPropertyFlags * pFlags)} */
    public static void vmaGetMemoryTypeProperties(@NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int memoryTypeIndex, @NativeType("VkMemoryPropertyFlags *") IntBuffer pFlags) {
        if (CHECKS) {
            check(pFlags, 1);
        }
        $.GetMemoryTypeProperties(allocator, memoryTypeIndex, memAddress(pFlags));
    }

    // --- [ vmaSetCurrentFrameIndex ] ---

    /** {@code void vmaSetCurrentFrameIndex(VmaAllocator allocator, uint32_t frameIndex)} */
    public static void vmaSetCurrentFrameIndex(@NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int frameIndex) {
        $.SetCurrentFrameIndex(allocator, frameIndex);
    }

    // --- [ vmaCalculateStatistics ] ---

    /** {@code void vmaCalculateStatistics(VmaAllocator allocator, VmaTotalStatistics * pStats)} */
    public static void vmaCalculateStatistics(@NativeType("VmaAllocator") long allocator, @NativeType("VmaTotalStatistics *") VmaTotalStatistics pStats) {
        $.CalculateStatistics(allocator, pStats.address());
    }

    // --- [ vmaGetHeapBudgets ] ---

    /** {@code void vmaGetHeapBudgets(VmaAllocator allocator, VmaBudget * pBudget)} */
    public static void vmaGetHeapBudgets(@NativeType("VmaAllocator") long allocator, @NativeType("VmaBudget *") VmaBudget.Buffer pBudget) {
        $.GetHeapBudgets(allocator, pBudget.address());
    }

    // --- [ vmaFindMemoryTypeIndex ] ---

    /** {@code VkResult vmaFindMemoryTypeIndex(VmaAllocator allocator, uint32_t memoryTypeBits, VmaAllocationCreateInfo const * pAllocationCreateInfo, uint32_t * pMemoryTypeIndex)} */
    public static @NativeType("VkResult") int vmaFindMemoryTypeIndex(@NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int memoryTypeBits, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("uint32_t *") IntBuffer pMemoryTypeIndex) {
        if (CHECKS) {
            check(pMemoryTypeIndex, 1);
        }
        return $.FindMemoryTypeIndex(allocator, memoryTypeBits, pAllocationCreateInfo.address(), memAddress(pMemoryTypeIndex));
    }

    // --- [ vmaFindMemoryTypeIndexForBufferInfo ] ---

    /** {@code VkResult vmaFindMemoryTypeIndexForBufferInfo(VmaAllocator allocator, VkBufferCreateInfo const * pBufferCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, uint32_t * pMemoryTypeIndex)} */
    public static @NativeType("VkResult") int vmaFindMemoryTypeIndexForBufferInfo(@NativeType("VmaAllocator") long allocator, @NativeType("VkBufferCreateInfo const *") VkBufferCreateInfo pBufferCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("uint32_t *") IntBuffer pMemoryTypeIndex) {
        if (CHECKS) {
            check(pMemoryTypeIndex, 1);
        }
        return $.FindMemoryTypeIndexForBufferInfo(allocator, pBufferCreateInfo.address(), pAllocationCreateInfo.address(), memAddress(pMemoryTypeIndex));
    }

    // --- [ vmaFindMemoryTypeIndexForImageInfo ] ---

    /** {@code VkResult vmaFindMemoryTypeIndexForImageInfo(VmaAllocator allocator, VkImageCreateInfo const * pImageCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, uint32_t * pMemoryTypeIndex)} */
    public static @NativeType("VkResult") int vmaFindMemoryTypeIndexForImageInfo(@NativeType("VmaAllocator") long allocator, @NativeType("VkImageCreateInfo const *") VkImageCreateInfo pImageCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("uint32_t *") IntBuffer pMemoryTypeIndex) {
        if (CHECKS) {
            check(pMemoryTypeIndex, 1);
        }
        return $.FindMemoryTypeIndexForImageInfo(allocator, pImageCreateInfo.address(), pAllocationCreateInfo.address(), memAddress(pMemoryTypeIndex));
    }

    // --- [ vmaCreatePool ] ---

    /** {@code VkResult vmaCreatePool(VmaAllocator allocator, VmaPoolCreateInfo const * pCreateInfo, VmaPool * pPool)} */
    public static @NativeType("VkResult") int vmaCreatePool(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPoolCreateInfo const *") VmaPoolCreateInfo pCreateInfo, @NativeType("VmaPool *") PointerBuffer pPool) {
        if (CHECKS) {
            check(pPool, 1);
        }
        return $.CreatePool(allocator, pCreateInfo.address(), memAddress(pPool));
    }

    // --- [ vmaDestroyPool ] ---

    /** {@code void vmaDestroyPool(VmaAllocator allocator, VmaPool pool)} */
    public static void vmaDestroyPool(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool) {
        $.DestroyPool(allocator, pool);
    }

    // --- [ vmaGetPoolStatistics ] ---

    /** {@code void vmaGetPoolStatistics(VmaAllocator allocator, VmaPool pool, VmaStatistics * pPoolStats)} */
    public static void vmaGetPoolStatistics(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool, @NativeType("VmaStatistics *") VmaStatistics pPoolStats) {
        $.GetPoolStatistics(allocator, pool, pPoolStats.address());
    }

    // --- [ vmaCalculatePoolStatistics ] ---

    /** {@code void vmaCalculatePoolStatistics(VmaAllocator allocator, VmaPool pool, VmaDetailedStatistics * pPoolStats)} */
    public static void vmaCalculatePoolStatistics(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool, @NativeType("VmaDetailedStatistics *") VmaDetailedStatistics pPoolStats) {
        $.CalculatePoolStatistics(allocator, pool, pPoolStats.address());
    }

    // --- [ vmaCheckPoolCorruption ] ---

    /** {@code VkResult vmaCheckPoolCorruption(VmaAllocator allocator, VmaPool pool)} */
    public static @NativeType("VkResult") int vmaCheckPoolCorruption(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool) {
        return $.CheckPoolCorruption(allocator, pool);
    }

    // --- [ vmaGetPoolName ] ---

    /** {@code void vmaGetPoolName(VmaAllocator allocator, VmaPool pool, char const ** ppName)} */
    public static void vmaGetPoolName(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool, @NativeType("char const **") PointerBuffer ppName) {
        if (CHECKS) {
            check(ppName, 1);
        }
        $.GetPoolName(allocator, pool, memAddress(ppName));
    }

    // --- [ vmaSetPoolName ] ---

    /** {@code void vmaSetPoolName(VmaAllocator allocator, VmaPool pool, char const * pName)} */
    public static void vmaSetPoolName(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool, @Nullable @NativeType("char const *") ByteBuffer pName) {
        if (CHECKS) {
            checkNT1Safe(pName);
        }
        $.SetPoolName(allocator, pool, memAddressSafe(pName));
    }

    /** {@code void vmaSetPoolName(VmaAllocator allocator, VmaPool pool, char const * pName)} */
    public static void vmaSetPoolName(@NativeType("VmaAllocator") long allocator, @NativeType("VmaPool") long pool, @Nullable @NativeType("char const *") CharSequence pName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCIISafe(pName, true);
            var pNameEncoded = pName == null ? NULL : stack.getPointerAddress();
            $.SetPoolName(allocator, pool, pNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ vmaAllocateMemory ] ---

    /** {@code VkResult vmaAllocateMemory(VmaAllocator allocator, VkMemoryRequirements const * pVkMemoryRequirements, VmaAllocationCreateInfo const * pCreateInfo, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaAllocateMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VkMemoryRequirements const *") VkMemoryRequirements pVkMemoryRequirements, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pCreateInfo, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pAllocation, 1);
        }
        return $.AllocateMemory(allocator, pVkMemoryRequirements.address(), pCreateInfo.address(), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaAllocateDedicatedMemory ] ---

    /** {@code VkResult vmaAllocateDedicatedMemory(VmaAllocator allocator, VkMemoryRequirements const * pVkMemoryRequirements, VmaAllocationCreateInfo const * pCreateInfo, void * pMemoryAllocateNext, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaAllocateDedicatedMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VkMemoryRequirements const *") VkMemoryRequirements pVkMemoryRequirements, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pCreateInfo, @NativeType("void *") long pMemoryAllocateNext, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pAllocation, 1);
        }
        return $.AllocateDedicatedMemory(allocator, pVkMemoryRequirements.address(), pCreateInfo.address(), pMemoryAllocateNext, memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaAllocateMemoryPages ] ---

    /** {@code VkResult vmaAllocateMemoryPages(VmaAllocator allocator, VkMemoryRequirements const * pVkMemoryRequirements, VmaAllocationCreateInfo const * pCreateInfo, size_t allocationCount, VmaAllocation * pAllocations, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaAllocateMemoryPages(@NativeType("VmaAllocator") long allocator, @NativeType("VkMemoryRequirements const *") VkMemoryRequirements pVkMemoryRequirements, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pCreateInfo, @NativeType("VmaAllocation *") PointerBuffer pAllocations, @NativeType("VmaAllocationInfo *") VmaAllocationInfo.@Nullable Buffer pAllocationInfo) {
        if (CHECKS) {
            checkSafe(pAllocationInfo, pAllocations.remaining());
            check(pAllocations, 1);
        }
        return $.AllocateMemoryPages(allocator, pVkMemoryRequirements.address(), pCreateInfo.address(), (long)pAllocations.remaining(), memAddress(pAllocations), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaAllocateMemoryForBuffer ] ---

    /** {@code VkResult vmaAllocateMemoryForBuffer(VmaAllocator allocator, VkBuffer buffer, VmaAllocationCreateInfo const * pCreateInfo, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaAllocateMemoryForBuffer(@NativeType("VmaAllocator") long allocator, @NativeType("VkBuffer") long buffer, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pCreateInfo, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pAllocation, 1);
        }
        return $.AllocateMemoryForBuffer(allocator, buffer, pCreateInfo.address(), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaAllocateMemoryForImage ] ---

    /** {@code VkResult vmaAllocateMemoryForImage(VmaAllocator allocator, VkImage image, VmaAllocationCreateInfo const * pCreateInfo, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaAllocateMemoryForImage(@NativeType("VmaAllocator") long allocator, @NativeType("VkImage") long image, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pCreateInfo, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pAllocation, 1);
        }
        return $.AllocateMemoryForImage(allocator, image, pCreateInfo.address(), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaFreeMemory ] ---

    /** {@code void vmaFreeMemory(VmaAllocator allocator, VmaAllocation allocation)} */
    public static void vmaFreeMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation) {
        $.FreeMemory(allocator, allocation);
    }

    // --- [ vmaFreeMemoryPages ] ---

    /** {@code void vmaFreeMemoryPages(VmaAllocator allocator, size_t allocationCount, VmaAllocation const * pAllocations)} */
    public static void vmaFreeMemoryPages(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation const *") PointerBuffer pAllocations) {
        $.FreeMemoryPages(allocator, (long)pAllocations.remaining(), memAddress(pAllocations));
    }

    // --- [ vmaGetAllocationInfo ] ---

    /** {@code void vmaGetAllocationInfo(VmaAllocator allocator, VmaAllocation allocation, VmaAllocationInfo * pAllocationInfo)} */
    public static void vmaGetAllocationInfo(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        $.GetAllocationInfo(allocator, allocation, pAllocationInfo.address());
    }

    // --- [ vmaGetAllocationInfo2 ] ---

    /** {@code void vmaGetAllocationInfo2(VmaAllocator allocator, VmaAllocation allocation, VmaAllocationInfo2 * pAllocationInfo)} */
    public static void vmaGetAllocationInfo2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VmaAllocationInfo2 *") VmaAllocationInfo2 pAllocationInfo) {
        $.GetAllocationInfo2(allocator, allocation, pAllocationInfo.address());
    }

    // --- [ vmaSetAllocationUserData ] ---

    /** {@code void vmaSetAllocationUserData(VmaAllocator allocator, VmaAllocation allocation, void * pUserData)} */
    public static void vmaSetAllocationUserData(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("void *") long pUserData) {
        $.SetAllocationUserData(allocator, allocation, pUserData);
    }

    // --- [ vmaSetAllocationName ] ---

    /** {@code void vmaSetAllocationName(VmaAllocator allocator, VmaAllocation allocation, char const * pName)} */
    public static void vmaSetAllocationName(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @Nullable @NativeType("char const *") ByteBuffer pName) {
        if (CHECKS) {
            checkNT1Safe(pName);
        }
        $.SetAllocationName(allocator, allocation, memAddressSafe(pName));
    }

    /** {@code void vmaSetAllocationName(VmaAllocator allocator, VmaAllocation allocation, char const * pName)} */
    public static void vmaSetAllocationName(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @Nullable @NativeType("char const *") CharSequence pName) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(pName, true);
            var pNameEncoded = pName == null ? NULL : stack.getPointerAddress();
            $.SetAllocationName(allocator, allocation, pNameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ vmaGetAllocationMemoryProperties ] ---

    /** {@code void vmaGetAllocationMemoryProperties(VmaAllocator allocator, VmaAllocation allocation, VkMemoryPropertyFlags * pFlags)} */
    public static void vmaGetAllocationMemoryProperties(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkMemoryPropertyFlags *") IntBuffer pFlags) {
        if (CHECKS) {
            check(pFlags, 1);
        }
        $.GetAllocationMemoryProperties(allocator, allocation, memAddress(pFlags));
    }

    // --- [ vmaGetMemoryWin32Handle ] ---

    /** {@code VkResult vmaGetMemoryWin32Handle(VmaAllocator allocator, VmaAllocation allocation, HANDLE hTargetProcess, HANDLE * pHandle)} */
    public static @NativeType("VkResult") int vmaGetMemoryWin32Handle(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("HANDLE") long hTargetProcess, @NativeType("HANDLE *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        return $.GetMemoryWin32Handle(allocator, allocation, hTargetProcess, memAddress(pHandle));
    }

    // --- [ vmaGetMemoryWin32Handle2 ] ---

    /** {@code VkResult vmaGetMemoryWin32Handle2(VmaAllocator allocator, VmaAllocation allocation, VkExternalMemoryHandleTypeFlagBits handleType, HANDLE hTargetProcess, HANDLE * pHandle)} */
    public static @NativeType("VkResult") int vmaGetMemoryWin32Handle2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkExternalMemoryHandleTypeFlagBits") int handleType, @NativeType("HANDLE") long hTargetProcess, @NativeType("HANDLE *") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        return $.GetMemoryWin32Handle2(allocator, allocation, handleType, hTargetProcess, memAddress(pHandle));
    }

    // --- [ vmaMapMemory ] ---

    /** {@code VkResult vmaMapMemory(VmaAllocator allocator, VmaAllocation allocation, void ** ppData)} */
    public static @NativeType("VkResult") int vmaMapMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("void **") PointerBuffer ppData) {
        if (CHECKS) {
            check(ppData, 1);
        }
        return $.MapMemory(allocator, allocation, memAddress(ppData));
    }

    // --- [ vmaUnmapMemory ] ---

    /** {@code void vmaUnmapMemory(VmaAllocator allocator, VmaAllocation allocation)} */
    public static void vmaUnmapMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation) {
        $.UnmapMemory(allocator, allocation);
    }

    // --- [ vmaFlushAllocation ] ---

    /** {@code VkResult vmaFlushAllocation(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize offset, VkDeviceSize size)} */
    public static @NativeType("VkResult") int vmaFlushAllocation(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long offset, @NativeType("VkDeviceSize") long size) {
        return $.FlushAllocation(allocator, allocation, offset, size);
    }

    // --- [ vmaInvalidateAllocation ] ---

    /** {@code VkResult vmaInvalidateAllocation(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize offset, VkDeviceSize size)} */
    public static @NativeType("VkResult") int vmaInvalidateAllocation(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long offset, @NativeType("VkDeviceSize") long size) {
        return $.InvalidateAllocation(allocator, allocation, offset, size);
    }

    // --- [ vmaFlushAllocations ] ---

    /** {@code VkResult vmaFlushAllocations(VmaAllocator allocator, uint32_t allocationCount, VmaAllocation const * allocations, VkDeviceSize const * offsets, VkDeviceSize const * sizes)} */
    public static @NativeType("VkResult") int vmaFlushAllocations(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation const *") PointerBuffer allocations, @Nullable @NativeType("VkDeviceSize const *") LongBuffer offsets, @Nullable @NativeType("VkDeviceSize const *") LongBuffer sizes) {
        if (CHECKS) {
            checkSafe(offsets, allocations.remaining());
            checkSafe(sizes, allocations.remaining());
        }
        return $.FlushAllocations(allocator, allocations.remaining(), memAddress(allocations), memAddressSafe(offsets), memAddressSafe(sizes));
    }

    // --- [ vmaInvalidateAllocations ] ---

    /** {@code VkResult vmaInvalidateAllocations(VmaAllocator allocator, uint32_t allocationCount, VmaAllocation const * allocations, VkDeviceSize const * offsets, VkDeviceSize const * sizes)} */
    public static @NativeType("VkResult") int vmaInvalidateAllocations(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation const *") PointerBuffer allocations, @Nullable @NativeType("VkDeviceSize const *") LongBuffer offsets, @Nullable @NativeType("VkDeviceSize const *") LongBuffer sizes) {
        if (CHECKS) {
            checkSafe(offsets, allocations.remaining());
            checkSafe(sizes, allocations.remaining());
        }
        return $.InvalidateAllocations(allocator, allocations.remaining(), memAddress(allocations), memAddressSafe(offsets), memAddressSafe(sizes));
    }

    // --- [ vmaCopyMemoryToAllocation ] ---

    /** {@code VkResult vmaCopyMemoryToAllocation(VmaAllocator allocator, void const * pSrcHostPointer, VmaAllocation dstAllocation, VkDeviceSize dstAllocationLocalOffset, VkDeviceSize size)} */
    public static @NativeType("VkResult") int vmaCopyMemoryToAllocation(@NativeType("VmaAllocator") long allocator, @NativeType("void const *") ByteBuffer pSrcHostPointer, @NativeType("VmaAllocation") long dstAllocation, @NativeType("VkDeviceSize") long dstAllocationLocalOffset) {
        return $.CopyMemoryToAllocation(allocator, memAddress(pSrcHostPointer), dstAllocation, dstAllocationLocalOffset, (long)pSrcHostPointer.remaining());
    }

    // --- [ vmaCopyAllocationToMemory ] ---

    /** {@code VkResult vmaCopyAllocationToMemory(VmaAllocator allocator, VmaAllocation srcAllocation, VkDeviceSize srcAllocationLocalOffset, void * pDstHostPointer, VkDeviceSize size)} */
    public static @NativeType("VkResult") int vmaCopyAllocationToMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long srcAllocation, @NativeType("VkDeviceSize") long srcAllocationLocalOffset, @NativeType("void *") ByteBuffer pDstHostPointer) {
        return $.CopyAllocationToMemory(allocator, srcAllocation, srcAllocationLocalOffset, memAddress(pDstHostPointer), (long)pDstHostPointer.remaining());
    }

    // --- [ vmaCheckCorruption ] ---

    /** {@code VkResult vmaCheckCorruption(VmaAllocator allocator, uint32_t memoryTypeBits)} */
    public static @NativeType("VkResult") int vmaCheckCorruption(@NativeType("VmaAllocator") long allocator, @NativeType("uint32_t") int memoryTypeBits) {
        return $.CheckCorruption(allocator, memoryTypeBits);
    }

    // --- [ vmaBeginDefragmentation ] ---

    /** {@code VkResult vmaBeginDefragmentation(VmaAllocator allocator, VmaDefragmentationInfo const * pInfo, VmaDefragmentationContext * pContext)} */
    public static @NativeType("VkResult") int vmaBeginDefragmentation(@NativeType("VmaAllocator") long allocator, @NativeType("VmaDefragmentationInfo const *") VmaDefragmentationInfo pInfo, @NativeType("VmaDefragmentationContext *") PointerBuffer pContext) {
        if (CHECKS) {
            check(pContext, 1);
        }
        return $.BeginDefragmentation(allocator, pInfo.address(), memAddress(pContext));
    }

    // --- [ vmaEndDefragmentation ] ---

    /** {@code void vmaEndDefragmentation(VmaAllocator allocator, VmaDefragmentationContext context, VmaDefragmentationStats * pStats)} */
    public static void vmaEndDefragmentation(@NativeType("VmaAllocator") long allocator, @NativeType("VmaDefragmentationContext") long context, @Nullable @NativeType("VmaDefragmentationStats *") VmaDefragmentationStats pStats) {
        $.EndDefragmentation(allocator, context, memAddressSafe(pStats));
    }

    // --- [ vmaBeginDefragmentationPass ] ---

    /** {@code VkResult vmaBeginDefragmentationPass(VmaAllocator allocator, VmaDefragmentationContext context, VmaDefragmentationPassMoveInfo * pInfo)} */
    public static @NativeType("VkResult") int vmaBeginDefragmentationPass(@NativeType("VmaAllocator") long allocator, @NativeType("VmaDefragmentationContext") long context, @NativeType("VmaDefragmentationPassMoveInfo *") VmaDefragmentationPassMoveInfo pInfo) {
        return $.BeginDefragmentationPass(allocator, context, pInfo.address());
    }

    // --- [ vmaEndDefragmentationPass ] ---

    /** {@code VkResult vmaEndDefragmentationPass(VmaAllocator allocator, VmaDefragmentationContext context, VmaDefragmentationPassMoveInfo * pPassInfo)} */
    public static @NativeType("VkResult") int vmaEndDefragmentationPass(@NativeType("VmaAllocator") long allocator, @NativeType("VmaDefragmentationContext") long context, @NativeType("VmaDefragmentationPassMoveInfo *") VmaDefragmentationPassMoveInfo pPassInfo) {
        return $.EndDefragmentationPass(allocator, context, pPassInfo.address());
    }

    // --- [ vmaBindBufferMemory ] ---

    /** {@code VkResult vmaBindBufferMemory(VmaAllocator allocator, VmaAllocation allocation, VkBuffer buffer)} */
    public static @NativeType("VkResult") int vmaBindBufferMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkBuffer") long buffer) {
        return $.BindBufferMemory(allocator, allocation, buffer);
    }

    // --- [ vmaBindBufferMemory2 ] ---

    /** {@code VkResult vmaBindBufferMemory2(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize allocationLocalOffset, VkBuffer buffer, void const * pNext)} */
    public static @NativeType("VkResult") int vmaBindBufferMemory2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long allocationLocalOffset, @NativeType("VkBuffer") long buffer, @NativeType("void const *") long pNext) {
        return $.BindBufferMemory2(allocator, allocation, allocationLocalOffset, buffer, pNext);
    }

    // --- [ vmaBindImageMemory ] ---

    /** {@code VkResult vmaBindImageMemory(VmaAllocator allocator, VmaAllocation allocation, VkImage image)} */
    public static @NativeType("VkResult") int vmaBindImageMemory(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkImage") long image) {
        return $.BindImageMemory(allocator, allocation, image);
    }

    // --- [ vmaBindImageMemory2 ] ---

    /** {@code VkResult vmaBindImageMemory2(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize allocationLocalOffset, VkImage image, void const * pNext)} */
    public static @NativeType("VkResult") int vmaBindImageMemory2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long allocationLocalOffset, @NativeType("VkImage") long image, @NativeType("void const *") long pNext) {
        return $.BindImageMemory2(allocator, allocation, allocationLocalOffset, image, pNext);
    }

    // --- [ vmaCreateBuffer ] ---

    /** {@code VkResult vmaCreateBuffer(VmaAllocator allocator, VkBufferCreateInfo const * pBufferCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, VkBuffer * pBuffer, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaCreateBuffer(@NativeType("VmaAllocator") long allocator, @NativeType("VkBufferCreateInfo const *") VkBufferCreateInfo pBufferCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("VkBuffer *") LongBuffer pBuffer, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pBuffer, 1);
            check(pAllocation, 1);
        }
        return $.CreateBuffer(allocator, pBufferCreateInfo.address(), pAllocationCreateInfo.address(), memAddress(pBuffer), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaCreateDedicatedBuffer ] ---

    /** {@code VkResult vmaCreateDedicatedBuffer(VmaAllocator allocator, VkBufferCreateInfo const * pBufferCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, void * pMemoryAllocateNext, VkBuffer * pBuffer, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaCreateDedicatedBuffer(@NativeType("VmaAllocator") long allocator, @NativeType("VkBufferCreateInfo const *") VkBufferCreateInfo pBufferCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("void *") long pMemoryAllocateNext, @NativeType("VkBuffer *") LongBuffer pBuffer, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pBuffer, 1);
            check(pAllocation, 1);
        }
        return $.CreateDedicatedBuffer(allocator, pBufferCreateInfo.address(), pAllocationCreateInfo.address(), pMemoryAllocateNext, memAddress(pBuffer), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaCreateAliasingBuffer ] ---

    /** {@code VkResult vmaCreateAliasingBuffer(VmaAllocator allocator, VmaAllocation allocation, VkBufferCreateInfo const * pBufferCreateInfo, VkBuffer * pBuffer)} */
    public static @NativeType("VkResult") int vmaCreateAliasingBuffer(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkBufferCreateInfo const *") VkBufferCreateInfo pBufferCreateInfo, @NativeType("VkBuffer *") LongBuffer pBuffer) {
        if (CHECKS) {
            check(pBuffer, 1);
        }
        return $.CreateAliasingBuffer(allocator, allocation, pBufferCreateInfo.address(), memAddress(pBuffer));
    }

    // --- [ vmaCreateAliasingBuffer2 ] ---

    /** {@code VkResult vmaCreateAliasingBuffer2(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize allocationLocalOffset, VkBufferCreateInfo const * pBufferCreateInfo, VkBuffer * pBuffer)} */
    public static @NativeType("VkResult") int vmaCreateAliasingBuffer2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long allocationLocalOffset, @NativeType("VkBufferCreateInfo const *") VkBufferCreateInfo pBufferCreateInfo, @NativeType("VkBuffer *") LongBuffer pBuffer) {
        if (CHECKS) {
            check(pBuffer, 1);
        }
        return $.CreateAliasingBuffer2(allocator, allocation, allocationLocalOffset, pBufferCreateInfo.address(), memAddress(pBuffer));
    }

    // --- [ vmaDestroyBuffer ] ---

    /** {@code void vmaDestroyBuffer(VmaAllocator allocator, VkBuffer buffer, VmaAllocation allocation)} */
    public static void vmaDestroyBuffer(@NativeType("VmaAllocator") long allocator, @NativeType("VkBuffer") long buffer, @NativeType("VmaAllocation") long allocation) {
        $.DestroyBuffer(allocator, buffer, allocation);
    }

    // --- [ vmaCreateImage ] ---

    /** {@code VkResult vmaCreateImage(VmaAllocator allocator, VkImageCreateInfo const * pImageCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, VkImage * pImage, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaCreateImage(@NativeType("VmaAllocator") long allocator, @NativeType("VkImageCreateInfo const *") VkImageCreateInfo pImageCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("VkImage *") LongBuffer pImage, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pImage, 1);
            check(pAllocation, 1);
        }
        return $.CreateImage(allocator, pImageCreateInfo.address(), pAllocationCreateInfo.address(), memAddress(pImage), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaCreateDedicatedImage ] ---

    /** {@code VkResult vmaCreateDedicatedImage(VmaAllocator allocator, VkImageCreateInfo const * pImageCreateInfo, VmaAllocationCreateInfo const * pAllocationCreateInfo, void * pMemoryAllocateNext, VkImage * pImage, VmaAllocation * pAllocation, VmaAllocationInfo * pAllocationInfo)} */
    public static @NativeType("VkResult") int vmaCreateDedicatedImage(@NativeType("VmaAllocator") long allocator, @NativeType("VkImageCreateInfo const *") VkImageCreateInfo pImageCreateInfo, @NativeType("VmaAllocationCreateInfo const *") VmaAllocationCreateInfo pAllocationCreateInfo, @NativeType("void *") long pMemoryAllocateNext, @NativeType("VkImage *") LongBuffer pImage, @NativeType("VmaAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VmaAllocationInfo *") VmaAllocationInfo pAllocationInfo) {
        if (CHECKS) {
            check(pImage, 1);
            check(pAllocation, 1);
        }
        return $.CreateDedicatedImage(allocator, pImageCreateInfo.address(), pAllocationCreateInfo.address(), pMemoryAllocateNext, memAddress(pImage), memAddress(pAllocation), memAddressSafe(pAllocationInfo));
    }

    // --- [ vmaCreateAliasingImage ] ---

    /** {@code VkResult vmaCreateAliasingImage(VmaAllocator allocator, VmaAllocation allocation, VkImageCreateInfo const * pImageCreateInfo, VkImage * pImage)} */
    public static @NativeType("VkResult") int vmaCreateAliasingImage(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkImageCreateInfo const *") VkImageCreateInfo pImageCreateInfo, @NativeType("VkImage *") LongBuffer pImage) {
        if (CHECKS) {
            check(pImage, 1);
        }
        return $.CreateAliasingImage(allocator, allocation, pImageCreateInfo.address(), memAddress(pImage));
    }

    // --- [ vmaCreateAliasingImage2 ] ---

    /** {@code VkResult vmaCreateAliasingImage2(VmaAllocator allocator, VmaAllocation allocation, VkDeviceSize allocationLocalOffset, VkImageCreateInfo const * pImageCreateInfo, VkImage * pImage)} */
    public static @NativeType("VkResult") int vmaCreateAliasingImage2(@NativeType("VmaAllocator") long allocator, @NativeType("VmaAllocation") long allocation, @NativeType("VkDeviceSize") long allocationLocalOffset, @NativeType("VkImageCreateInfo const *") VkImageCreateInfo pImageCreateInfo, @NativeType("VkImage *") LongBuffer pImage) {
        if (CHECKS) {
            check(pImage, 1);
        }
        return $.CreateAliasingImage2(allocator, allocation, allocationLocalOffset, pImageCreateInfo.address(), memAddress(pImage));
    }

    // --- [ vmaDestroyImage ] ---

    /** {@code void vmaDestroyImage(VmaAllocator allocator, VkImage image, VmaAllocation allocation)} */
    public static void vmaDestroyImage(@NativeType("VmaAllocator") long allocator, @NativeType("VkImage") long image, @NativeType("VmaAllocation") long allocation) {
        $.DestroyImage(allocator, image, allocation);
    }

    // --- [ vmaCreateVirtualBlock ] ---

    /** {@code VkResult vmaCreateVirtualBlock(VmaVirtualBlockCreateInfo const * pCreateInfo, VmaVirtualBlock * pVirtualBlock)} */
    public static @NativeType("VkResult") int vmaCreateVirtualBlock(@NativeType("VmaVirtualBlockCreateInfo const *") VmaVirtualBlockCreateInfo pCreateInfo, @NativeType("VmaVirtualBlock *") PointerBuffer pVirtualBlock) {
        if (CHECKS) {
            check(pVirtualBlock, 1);
        }
        return $.CreateVirtualBlock(pCreateInfo.address(), memAddress(pVirtualBlock));
    }

    // --- [ vmaDestroyVirtualBlock ] ---

    /** {@code void vmaDestroyVirtualBlock(VmaVirtualBlock virtualBlock)} */
    public static void vmaDestroyVirtualBlock(@NativeType("VmaVirtualBlock") long virtualBlock) {
        $.DestroyVirtualBlock(virtualBlock);
    }

    // --- [ vmaIsVirtualBlockEmpty ] ---

    /** {@code VkBool32 vmaIsVirtualBlockEmpty(VmaVirtualBlock virtualBlock)} */
    public static @NativeType("VkBool32") boolean vmaIsVirtualBlockEmpty(@NativeType("VmaVirtualBlock") long virtualBlock) {
        return $.IsVirtualBlockEmpty(virtualBlock);
    }

    // --- [ vmaGetVirtualAllocationInfo ] ---

    /** {@code void vmaGetVirtualAllocationInfo(VmaVirtualBlock virtualBlock, VmaVirtualAllocation allocation, VmaVirtualAllocationInfo * pVirtualAllocInfo)} */
    public static void vmaGetVirtualAllocationInfo(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaVirtualAllocation") long allocation, @NativeType("VmaVirtualAllocationInfo *") VmaVirtualAllocationInfo pVirtualAllocInfo) {
        $.GetVirtualAllocationInfo(virtualBlock, allocation, pVirtualAllocInfo.address());
    }

    // --- [ vmaVirtualAllocate ] ---

    /** {@code VkResult vmaVirtualAllocate(VmaVirtualBlock virtualBlock, VmaVirtualAllocationCreateInfo const * pCreateInfo, VmaVirtualAllocation * pAllocation, VkDeviceSize * pOffset)} */
    public static @NativeType("VkResult") int vmaVirtualAllocate(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaVirtualAllocationCreateInfo const *") VmaVirtualAllocationCreateInfo pCreateInfo, @NativeType("VmaVirtualAllocation *") PointerBuffer pAllocation, @Nullable @NativeType("VkDeviceSize *") LongBuffer pOffset) {
        if (CHECKS) {
            check(pAllocation, 1);
            checkSafe(pOffset, 1);
        }
        return $.VirtualAllocate(virtualBlock, pCreateInfo.address(), memAddress(pAllocation), memAddressSafe(pOffset));
    }

    // --- [ vmaVirtualFree ] ---

    /** {@code void vmaVirtualFree(VmaVirtualBlock virtualBlock, VmaVirtualAllocation allocation)} */
    public static void vmaVirtualFree(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaVirtualAllocation") long allocation) {
        $.VirtualFree(virtualBlock, allocation);
    }

    // --- [ vmaClearVirtualBlock ] ---

    /** {@code void vmaClearVirtualBlock(VmaVirtualBlock virtualBlock)} */
    public static void vmaClearVirtualBlock(@NativeType("VmaVirtualBlock") long virtualBlock) {
        $.ClearVirtualBlock(virtualBlock);
    }

    // --- [ vmaSetVirtualAllocationUserData ] ---

    /** {@code void vmaSetVirtualAllocationUserData(VmaVirtualBlock virtualBlock, VmaVirtualAllocation allocation, void * pUserData)} */
    public static void vmaSetVirtualAllocationUserData(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaVirtualAllocation") long allocation, @NativeType("void *") long pUserData) {
        $.SetVirtualAllocationUserData(virtualBlock, allocation, pUserData);
    }

    // --- [ vmaGetVirtualBlockStatistics ] ---

    /** {@code void vmaGetVirtualBlockStatistics(VmaVirtualBlock virtualBlock, VmaStatistics * pStats)} */
    public static void vmaGetVirtualBlockStatistics(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaStatistics *") VmaStatistics pStats) {
        $.GetVirtualBlockStatistics(virtualBlock, pStats.address());
    }

    // --- [ vmaCalculateVirtualBlockStatistics ] ---

    /** {@code void vmaCalculateVirtualBlockStatistics(VmaVirtualBlock virtualBlock, VmaDetailedStatistics * pStats)} */
    public static void vmaCalculateVirtualBlockStatistics(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("VmaDetailedStatistics *") VmaDetailedStatistics pStats) {
        $.CalculateVirtualBlockStatistics(virtualBlock, pStats.address());
    }

    // --- [ vmaBuildVirtualBlockStatsString ] ---

    /** {@code void vmaBuildVirtualBlockStatsString(VmaVirtualBlock virtualBlock, char ** ppStatsString, VkBool32 detailedMap)} */
    public static void vmaBuildVirtualBlockStatsString(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("char **") PointerBuffer ppStatsString, @NativeType("VkBool32") boolean detailedMap) {
        if (CHECKS) {
            check(ppStatsString, 1);
        }
        $.BuildVirtualBlockStatsString(virtualBlock, memAddress(ppStatsString), detailedMap);
    }

    // --- [ vmaFreeVirtualBlockStatsString ] ---

    /** {@code void vmaFreeVirtualBlockStatsString(VmaVirtualBlock virtualBlock, char * pStatsString)} */
    public static void vmaFreeVirtualBlockStatsString(@NativeType("VmaVirtualBlock") long virtualBlock, @NativeType("char *") ByteBuffer pStatsString) {
        $.FreeVirtualBlockStatsString(virtualBlock, memAddress(pStatsString));
    }

    // --- [ vmaBuildStatsString ] ---

    /** {@code void vmaBuildStatsString(VmaAllocator allocator, char ** ppStatsString, VkBool32 detailedMap)} */
    public static void vmaBuildStatsString(@NativeType("VmaAllocator") long allocator, @NativeType("char **") PointerBuffer ppStatsString, @NativeType("VkBool32") boolean detailedMap) {
        if (CHECKS) {
            check(ppStatsString, 1);
        }
        $.BuildStatsString(allocator, memAddress(ppStatsString), detailedMap);
    }

    // --- [ vmaFreeStatsString ] ---

    /** {@code void vmaFreeStatsString(VmaAllocator allocator, char * pStatsString)} */
    public static void vmaFreeStatsString(@NativeType("VmaAllocator") long allocator, @NativeType("char *") ByteBuffer pStatsString) {
        $.FreeStatsString(allocator, memAddress(pStatsString));
    }

}