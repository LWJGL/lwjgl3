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

public class EXTValidationCache {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateValidationCacheEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pValidationCache);
        void DestroyValidationCacheEXT(MemorySegment __functionAddress, @FFMPointer long device, long validationCache, @FFMNullable @FFMPointer long pAllocator);
        int MergeValidationCachesEXT(MemorySegment __functionAddress, @FFMPointer long device, long dstCache, @FFMUnsigned int srcCacheCount, @FFMPointer long pSrcCaches);
        int GetValidationCacheDataEXT(MemorySegment __functionAddress, @FFMPointer long device, long validationCache, @FFMPointer long pDataSize, @FFMNullable @FFMPointer long pData);
    }

    public static final int VK_EXT_VALIDATION_CACHE_SPEC_VERSION = 1;

    public static final String VK_EXT_VALIDATION_CACHE_EXTENSION_NAME = "VK_EXT_validation_cache";

    public static final int
        VK_STRUCTURE_TYPE_VALIDATION_CACHE_CREATE_INFO_EXT               = 1000160000,
        VK_STRUCTURE_TYPE_SHADER_MODULE_VALIDATION_CACHE_CREATE_INFO_EXT = 1000160001;

    public static final int VK_OBJECT_TYPE_VALIDATION_CACHE_EXT = 1000160000;

    public static final int VK_VALIDATION_CACHE_HEADER_VERSION_ONE_EXT = 1;

    protected EXTValidationCache() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateValidationCacheEXT ] ---

    /** {@code VkResult vkCreateValidationCacheEXT(VkDevice device, VkValidationCacheCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkValidationCacheEXT * pValidationCache)} */
    public static int nvkCreateValidationCacheEXT(VkDevice device, long pCreateInfo, long pAllocator, long pValidationCache) {
        var __functionAddress = device.capabilities().vkCreateValidationCacheEXT;
        if (CHECKS) {
            VkValidationCacheCreateInfoEXT.validate(pCreateInfo);
        }
        return $.CreateValidationCacheEXT(__functionAddress, device.address(), pCreateInfo, pAllocator, pValidationCache);
    }

    /** {@code VkResult vkCreateValidationCacheEXT(VkDevice device, VkValidationCacheCreateInfoEXT const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkValidationCacheEXT * pValidationCache)} */
    public static @NativeType("VkResult") int vkCreateValidationCacheEXT(VkDevice device, @NativeType("VkValidationCacheCreateInfoEXT const *") VkValidationCacheCreateInfoEXT pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkValidationCacheEXT *") LongBuffer pValidationCache) {
        if (CHECKS) {
            check(pValidationCache, 1);
        }
        return nvkCreateValidationCacheEXT(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pValidationCache));
    }

    // --- [ vkDestroyValidationCacheEXT ] ---

    /** {@code void vkDestroyValidationCacheEXT(VkDevice device, VkValidationCacheEXT validationCache, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyValidationCacheEXT(VkDevice device, long validationCache, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyValidationCacheEXT;
        $.DestroyValidationCacheEXT(__functionAddress, device.address(), validationCache, pAllocator);
    }

    /** {@code void vkDestroyValidationCacheEXT(VkDevice device, VkValidationCacheEXT validationCache, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyValidationCacheEXT(VkDevice device, @NativeType("VkValidationCacheEXT") long validationCache, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyValidationCacheEXT(device, validationCache, memAddressSafe(pAllocator));
    }

    // --- [ vkMergeValidationCachesEXT ] ---

    /** {@code VkResult vkMergeValidationCachesEXT(VkDevice device, VkValidationCacheEXT dstCache, uint32_t srcCacheCount, VkValidationCacheEXT const * pSrcCaches)} */
    public static int nvkMergeValidationCachesEXT(VkDevice device, long dstCache, int srcCacheCount, long pSrcCaches) {
        var __functionAddress = device.capabilities().vkMergeValidationCachesEXT;
        return $.MergeValidationCachesEXT(__functionAddress, device.address(), dstCache, srcCacheCount, pSrcCaches);
    }

    /** {@code VkResult vkMergeValidationCachesEXT(VkDevice device, VkValidationCacheEXT dstCache, uint32_t srcCacheCount, VkValidationCacheEXT const * pSrcCaches)} */
    public static @NativeType("VkResult") int vkMergeValidationCachesEXT(VkDevice device, @NativeType("VkValidationCacheEXT") long dstCache, @NativeType("VkValidationCacheEXT const *") LongBuffer pSrcCaches) {
        return nvkMergeValidationCachesEXT(device, dstCache, pSrcCaches.remaining(), memAddress(pSrcCaches));
    }

    // --- [ vkGetValidationCacheDataEXT ] ---

    /** {@code VkResult vkGetValidationCacheDataEXT(VkDevice device, VkValidationCacheEXT validationCache, size_t * pDataSize, void * pData)} */
    public static int nvkGetValidationCacheDataEXT(VkDevice device, long validationCache, long pDataSize, long pData) {
        var __functionAddress = device.capabilities().vkGetValidationCacheDataEXT;
        return $.GetValidationCacheDataEXT(__functionAddress, device.address(), validationCache, pDataSize, pData);
    }

    /** {@code VkResult vkGetValidationCacheDataEXT(VkDevice device, VkValidationCacheEXT validationCache, size_t * pDataSize, void * pData)} */
    public static @NativeType("VkResult") int vkGetValidationCacheDataEXT(VkDevice device, @NativeType("VkValidationCacheEXT") long validationCache, @NativeType("size_t *") PointerBuffer pDataSize, @Nullable @NativeType("void *") ByteBuffer pData) {
        if (CHECKS) {
            check(pDataSize, 1);
            checkSafe(pData, pDataSize.get(pDataSize.position()));
        }
        return nvkGetValidationCacheDataEXT(device, validationCache, memAddress(pDataSize), memAddressSafe(pData));
    }

}