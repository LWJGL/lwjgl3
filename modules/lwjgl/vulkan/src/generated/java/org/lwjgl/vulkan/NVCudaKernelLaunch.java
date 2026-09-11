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

public class NVCudaKernelLaunch {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateCudaModuleNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pModule);
        int GetCudaModuleCacheNV(MemorySegment __functionAddress, @FFMPointer long device, long module, @FFMPointer long pCacheSize, @FFMNullable @FFMPointer long pCacheData);
        int CreateCudaFunctionNV(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pFunction);
        void DestroyCudaModuleNV(MemorySegment __functionAddress, @FFMPointer long device, long module, @FFMNullable @FFMPointer long pAllocator);
        void DestroyCudaFunctionNV(MemorySegment __functionAddress, @FFMPointer long device, long function, @FFMNullable @FFMPointer long pAllocator);
        void CmdCudaLaunchKernelNV(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pLaunchInfo);
    }

    public static final int VK_NV_CUDA_KERNEL_LAUNCH_SPEC_VERSION = 2;

    public static final String VK_NV_CUDA_KERNEL_LAUNCH_EXTENSION_NAME = "VK_NV_cuda_kernel_launch";

    public static final int
        VK_STRUCTURE_TYPE_CUDA_MODULE_CREATE_INFO_NV                       = 1000307000,
        VK_STRUCTURE_TYPE_CUDA_FUNCTION_CREATE_INFO_NV                     = 1000307001,
        VK_STRUCTURE_TYPE_CUDA_LAUNCH_INFO_NV                              = 1000307002,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CUDA_KERNEL_LAUNCH_FEATURES_NV   = 1000307003,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CUDA_KERNEL_LAUNCH_PROPERTIES_NV = 1000307004;

    public static final int
        VK_OBJECT_TYPE_CUDA_MODULE_NV   = 1000307000,
        VK_OBJECT_TYPE_CUDA_FUNCTION_NV = 1000307001;

    public static final int
        VK_DEBUG_REPORT_OBJECT_TYPE_CUDA_MODULE_NV_EXT   = 1000307000,
        VK_DEBUG_REPORT_OBJECT_TYPE_CUDA_FUNCTION_NV_EXT = 1000307001;

    protected NVCudaKernelLaunch() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateCudaModuleNV ] ---

    /** {@code VkResult vkCreateCudaModuleNV(VkDevice device, VkCudaModuleCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCudaModuleNV * pModule)} */
    public static int nvkCreateCudaModuleNV(VkDevice device, long pCreateInfo, long pAllocator, long pModule) {
        var __functionAddress = device.capabilities().vkCreateCudaModuleNV;
        if (CHECKS) {
            VkCudaModuleCreateInfoNV.validate(pCreateInfo);
        }
        return $.CreateCudaModuleNV(__functionAddress, device.address(), pCreateInfo, pAllocator, pModule);
    }

    /** {@code VkResult vkCreateCudaModuleNV(VkDevice device, VkCudaModuleCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCudaModuleNV * pModule)} */
    public static @NativeType("VkResult") int vkCreateCudaModuleNV(VkDevice device, @NativeType("VkCudaModuleCreateInfoNV const *") VkCudaModuleCreateInfoNV pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkCudaModuleNV *") LongBuffer pModule) {
        if (CHECKS) {
            check(pModule, 1);
        }
        return nvkCreateCudaModuleNV(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pModule));
    }

    // --- [ vkGetCudaModuleCacheNV ] ---

    /** {@code VkResult vkGetCudaModuleCacheNV(VkDevice device, VkCudaModuleNV module, size_t * pCacheSize, void * pCacheData)} */
    public static int nvkGetCudaModuleCacheNV(VkDevice device, long module, long pCacheSize, long pCacheData) {
        var __functionAddress = device.capabilities().vkGetCudaModuleCacheNV;
        return $.GetCudaModuleCacheNV(__functionAddress, device.address(), module, pCacheSize, pCacheData);
    }

    /** {@code VkResult vkGetCudaModuleCacheNV(VkDevice device, VkCudaModuleNV module, size_t * pCacheSize, void * pCacheData)} */
    public static @NativeType("VkResult") int vkGetCudaModuleCacheNV(VkDevice device, @NativeType("VkCudaModuleNV") long module, @NativeType("size_t *") PointerBuffer pCacheSize, @Nullable @NativeType("void *") ByteBuffer pCacheData) {
        if (CHECKS) {
            check(pCacheSize, 1);
            checkSafe(pCacheData, pCacheSize.get(pCacheSize.position()));
        }
        return nvkGetCudaModuleCacheNV(device, module, memAddress(pCacheSize), memAddressSafe(pCacheData));
    }

    // --- [ vkCreateCudaFunctionNV ] ---

    /** {@code VkResult vkCreateCudaFunctionNV(VkDevice device, VkCudaFunctionCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCudaFunctionNV * pFunction)} */
    public static int nvkCreateCudaFunctionNV(VkDevice device, long pCreateInfo, long pAllocator, long pFunction) {
        var __functionAddress = device.capabilities().vkCreateCudaFunctionNV;
        if (CHECKS) {
            VkCudaFunctionCreateInfoNV.validate(pCreateInfo);
        }
        return $.CreateCudaFunctionNV(__functionAddress, device.address(), pCreateInfo, pAllocator, pFunction);
    }

    /** {@code VkResult vkCreateCudaFunctionNV(VkDevice device, VkCudaFunctionCreateInfoNV const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCudaFunctionNV * pFunction)} */
    public static @NativeType("VkResult") int vkCreateCudaFunctionNV(VkDevice device, @NativeType("VkCudaFunctionCreateInfoNV const *") VkCudaFunctionCreateInfoNV pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkCudaFunctionNV *") LongBuffer pFunction) {
        if (CHECKS) {
            check(pFunction, 1);
        }
        return nvkCreateCudaFunctionNV(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pFunction));
    }

    // --- [ vkDestroyCudaModuleNV ] ---

    /** {@code void vkDestroyCudaModuleNV(VkDevice device, VkCudaModuleNV module, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyCudaModuleNV(VkDevice device, long module, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyCudaModuleNV;
        $.DestroyCudaModuleNV(__functionAddress, device.address(), module, pAllocator);
    }

    /** {@code void vkDestroyCudaModuleNV(VkDevice device, VkCudaModuleNV module, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyCudaModuleNV(VkDevice device, @NativeType("VkCudaModuleNV") long module, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyCudaModuleNV(device, module, memAddressSafe(pAllocator));
    }

    // --- [ vkDestroyCudaFunctionNV ] ---

    /** {@code void vkDestroyCudaFunctionNV(VkDevice device, VkCudaFunctionNV function, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyCudaFunctionNV(VkDevice device, long function, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyCudaFunctionNV;
        $.DestroyCudaFunctionNV(__functionAddress, device.address(), function, pAllocator);
    }

    /** {@code void vkDestroyCudaFunctionNV(VkDevice device, VkCudaFunctionNV function, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyCudaFunctionNV(VkDevice device, @NativeType("VkCudaFunctionNV") long function, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyCudaFunctionNV(device, function, memAddressSafe(pAllocator));
    }

    // --- [ vkCmdCudaLaunchKernelNV ] ---

    /** {@code void vkCmdCudaLaunchKernelNV(VkCommandBuffer commandBuffer, VkCudaLaunchInfoNV const * pLaunchInfo)} */
    public static void nvkCmdCudaLaunchKernelNV(VkCommandBuffer commandBuffer, long pLaunchInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCudaLaunchKernelNV;
        $.CmdCudaLaunchKernelNV(__functionAddress, commandBuffer.address(), pLaunchInfo);
    }

    /** {@code void vkCmdCudaLaunchKernelNV(VkCommandBuffer commandBuffer, VkCudaLaunchInfoNV const * pLaunchInfo)} */
    public static void vkCmdCudaLaunchKernelNV(VkCommandBuffer commandBuffer, @NativeType("VkCudaLaunchInfoNV const *") VkCudaLaunchInfoNV pLaunchInfo) {
        nvkCmdCudaLaunchKernelNV(commandBuffer, pLaunchInfo.address());
    }

}