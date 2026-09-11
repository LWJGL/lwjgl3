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

public class NVXBinaryImport {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateCuModuleNVX(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pModule);
        int CreateCuFunctionNVX(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pFunction);
        void DestroyCuModuleNVX(MemorySegment __functionAddress, @FFMPointer long device, long module, @FFMNullable @FFMPointer long pAllocator);
        void DestroyCuFunctionNVX(MemorySegment __functionAddress, @FFMPointer long device, long function, @FFMNullable @FFMPointer long pAllocator);
        void CmdCuLaunchKernelNVX(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMPointer long pLaunchInfo);
    }

    public static final int VK_NVX_BINARY_IMPORT_SPEC_VERSION = 2;

    public static final String VK_NVX_BINARY_IMPORT_EXTENSION_NAME = "VK_NVX_binary_import";

    public static final int
        VK_STRUCTURE_TYPE_CU_MODULE_CREATE_INFO_NVX                = 1000029000,
        VK_STRUCTURE_TYPE_CU_FUNCTION_CREATE_INFO_NVX              = 1000029001,
        VK_STRUCTURE_TYPE_CU_LAUNCH_INFO_NVX                       = 1000029002,
        VK_STRUCTURE_TYPE_CU_MODULE_TEXTURING_MODE_CREATE_INFO_NVX = 1000029004;

    public static final int
        VK_OBJECT_TYPE_CU_MODULE_NVX   = 1000029000,
        VK_OBJECT_TYPE_CU_FUNCTION_NVX = 1000029001;

    public static final int
        VK_DEBUG_REPORT_OBJECT_TYPE_CU_MODULE_NVX_EXT   = 1000029000,
        VK_DEBUG_REPORT_OBJECT_TYPE_CU_FUNCTION_NVX_EXT = 1000029001;

    protected NVXBinaryImport() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateCuModuleNVX ] ---

    /** {@code VkResult vkCreateCuModuleNVX(VkDevice device, VkCuModuleCreateInfoNVX const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCuModuleNVX * pModule)} */
    public static int nvkCreateCuModuleNVX(VkDevice device, long pCreateInfo, long pAllocator, long pModule) {
        var __functionAddress = device.capabilities().vkCreateCuModuleNVX;
        if (CHECKS) {
            VkCuModuleCreateInfoNVX.validate(pCreateInfo);
        }
        return $.CreateCuModuleNVX(__functionAddress, device.address(), pCreateInfo, pAllocator, pModule);
    }

    /** {@code VkResult vkCreateCuModuleNVX(VkDevice device, VkCuModuleCreateInfoNVX const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCuModuleNVX * pModule)} */
    public static @NativeType("VkResult") int vkCreateCuModuleNVX(VkDevice device, @NativeType("VkCuModuleCreateInfoNVX const *") VkCuModuleCreateInfoNVX pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkCuModuleNVX *") LongBuffer pModule) {
        if (CHECKS) {
            check(pModule, 1);
        }
        return nvkCreateCuModuleNVX(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pModule));
    }

    // --- [ vkCreateCuFunctionNVX ] ---

    /** {@code VkResult vkCreateCuFunctionNVX(VkDevice device, VkCuFunctionCreateInfoNVX const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCuFunctionNVX * pFunction)} */
    public static int nvkCreateCuFunctionNVX(VkDevice device, long pCreateInfo, long pAllocator, long pFunction) {
        var __functionAddress = device.capabilities().vkCreateCuFunctionNVX;
        if (CHECKS) {
            VkCuFunctionCreateInfoNVX.validate(pCreateInfo);
        }
        return $.CreateCuFunctionNVX(__functionAddress, device.address(), pCreateInfo, pAllocator, pFunction);
    }

    /** {@code VkResult vkCreateCuFunctionNVX(VkDevice device, VkCuFunctionCreateInfoNVX const * pCreateInfo, VkAllocationCallbacks const * pAllocator, VkCuFunctionNVX * pFunction)} */
    public static @NativeType("VkResult") int vkCreateCuFunctionNVX(VkDevice device, @NativeType("VkCuFunctionCreateInfoNVX const *") VkCuFunctionCreateInfoNVX pCreateInfo, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkCuFunctionNVX *") LongBuffer pFunction) {
        if (CHECKS) {
            check(pFunction, 1);
        }
        return nvkCreateCuFunctionNVX(device, pCreateInfo.address(), memAddressSafe(pAllocator), memAddress(pFunction));
    }

    // --- [ vkDestroyCuModuleNVX ] ---

    /** {@code void vkDestroyCuModuleNVX(VkDevice device, VkCuModuleNVX module, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyCuModuleNVX(VkDevice device, long module, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyCuModuleNVX;
        $.DestroyCuModuleNVX(__functionAddress, device.address(), module, pAllocator);
    }

    /** {@code void vkDestroyCuModuleNVX(VkDevice device, VkCuModuleNVX module, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyCuModuleNVX(VkDevice device, @NativeType("VkCuModuleNVX") long module, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyCuModuleNVX(device, module, memAddressSafe(pAllocator));
    }

    // --- [ vkDestroyCuFunctionNVX ] ---

    /** {@code void vkDestroyCuFunctionNVX(VkDevice device, VkCuFunctionNVX function, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyCuFunctionNVX(VkDevice device, long function, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyCuFunctionNVX;
        $.DestroyCuFunctionNVX(__functionAddress, device.address(), function, pAllocator);
    }

    /** {@code void vkDestroyCuFunctionNVX(VkDevice device, VkCuFunctionNVX function, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyCuFunctionNVX(VkDevice device, @NativeType("VkCuFunctionNVX") long function, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyCuFunctionNVX(device, function, memAddressSafe(pAllocator));
    }

    // --- [ vkCmdCuLaunchKernelNVX ] ---

    /** {@code void vkCmdCuLaunchKernelNVX(VkCommandBuffer commandBuffer, VkCuLaunchInfoNVX const * pLaunchInfo)} */
    public static void nvkCmdCuLaunchKernelNVX(VkCommandBuffer commandBuffer, long pLaunchInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdCuLaunchKernelNVX;
        if (CHECKS) {
            VkCuLaunchInfoNVX.validate(pLaunchInfo);
        }
        $.CmdCuLaunchKernelNVX(__functionAddress, commandBuffer.address(), pLaunchInfo);
    }

    /** {@code void vkCmdCuLaunchKernelNVX(VkCommandBuffer commandBuffer, VkCuLaunchInfoNVX const * pLaunchInfo)} */
    public static void vkCmdCuLaunchKernelNVX(VkCommandBuffer commandBuffer, @NativeType("VkCuLaunchInfoNVX const *") VkCuLaunchInfoNVX pLaunchInfo) {
        nvkCmdCuLaunchKernelNVX(commandBuffer, pLaunchInfo.address());
    }

}