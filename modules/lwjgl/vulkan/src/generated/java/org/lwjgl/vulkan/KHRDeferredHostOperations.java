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

public class KHRDeferredHostOperations {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int CreateDeferredOperationKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pDeferredOperation);
        void DestroyDeferredOperationKHR(MemorySegment __functionAddress, @FFMPointer long device, long operation, @FFMNullable @FFMPointer long pAllocator);
        int GetDeferredOperationMaxConcurrencyKHR(MemorySegment __functionAddress, @FFMPointer long device, long operation);
        int GetDeferredOperationResultKHR(MemorySegment __functionAddress, @FFMPointer long device, long operation);
        int DeferredOperationJoinKHR(MemorySegment __functionAddress, @FFMPointer long device, long operation);
    }

    public static final int VK_KHR_DEFERRED_HOST_OPERATIONS_SPEC_VERSION = 4;

    public static final String VK_KHR_DEFERRED_HOST_OPERATIONS_EXTENSION_NAME = "VK_KHR_deferred_host_operations";

    public static final int VK_OBJECT_TYPE_DEFERRED_OPERATION_KHR = 1000268000;

    public static final int
        VK_THREAD_IDLE_KHR            = 1000268000,
        VK_THREAD_DONE_KHR            = 1000268001,
        VK_OPERATION_DEFERRED_KHR     = 1000268002,
        VK_OPERATION_NOT_DEFERRED_KHR = 1000268003;

    protected KHRDeferredHostOperations() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCreateDeferredOperationKHR ] ---

    /** {@code VkResult vkCreateDeferredOperationKHR(VkDevice device, VkAllocationCallbacks const * pAllocator, VkDeferredOperationKHR * pDeferredOperation)} */
    public static int nvkCreateDeferredOperationKHR(VkDevice device, long pAllocator, long pDeferredOperation) {
        var __functionAddress = device.capabilities().vkCreateDeferredOperationKHR;
        return $.CreateDeferredOperationKHR(__functionAddress, device.address(), pAllocator, pDeferredOperation);
    }

    /** {@code VkResult vkCreateDeferredOperationKHR(VkDevice device, VkAllocationCallbacks const * pAllocator, VkDeferredOperationKHR * pDeferredOperation)} */
    public static @NativeType("VkResult") int vkCreateDeferredOperationKHR(VkDevice device, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("VkDeferredOperationKHR *") LongBuffer pDeferredOperation) {
        if (CHECKS) {
            check(pDeferredOperation, 1);
        }
        return nvkCreateDeferredOperationKHR(device, memAddressSafe(pAllocator), memAddress(pDeferredOperation));
    }

    // --- [ vkDestroyDeferredOperationKHR ] ---

    /** {@code void vkDestroyDeferredOperationKHR(VkDevice device, VkDeferredOperationKHR operation, VkAllocationCallbacks const * pAllocator)} */
    public static void nvkDestroyDeferredOperationKHR(VkDevice device, long operation, long pAllocator) {
        var __functionAddress = device.capabilities().vkDestroyDeferredOperationKHR;
        $.DestroyDeferredOperationKHR(__functionAddress, device.address(), operation, pAllocator);
    }

    /** {@code void vkDestroyDeferredOperationKHR(VkDevice device, VkDeferredOperationKHR operation, VkAllocationCallbacks const * pAllocator)} */
    public static void vkDestroyDeferredOperationKHR(VkDevice device, @NativeType("VkDeferredOperationKHR") long operation, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        nvkDestroyDeferredOperationKHR(device, operation, memAddressSafe(pAllocator));
    }

    // --- [ vkGetDeferredOperationMaxConcurrencyKHR ] ---

    /** {@code uint32_t vkGetDeferredOperationMaxConcurrencyKHR(VkDevice device, VkDeferredOperationKHR operation)} */
    public static @NativeType("uint32_t") int vkGetDeferredOperationMaxConcurrencyKHR(VkDevice device, @NativeType("VkDeferredOperationKHR") long operation) {
        var __functionAddress = device.capabilities().vkGetDeferredOperationMaxConcurrencyKHR;
        return $.GetDeferredOperationMaxConcurrencyKHR(__functionAddress, device.address(), operation);
    }

    // --- [ vkGetDeferredOperationResultKHR ] ---

    /** {@code VkResult vkGetDeferredOperationResultKHR(VkDevice device, VkDeferredOperationKHR operation)} */
    public static @NativeType("VkResult") int vkGetDeferredOperationResultKHR(VkDevice device, @NativeType("VkDeferredOperationKHR") long operation) {
        var __functionAddress = device.capabilities().vkGetDeferredOperationResultKHR;
        return $.GetDeferredOperationResultKHR(__functionAddress, device.address(), operation);
    }

    // --- [ vkDeferredOperationJoinKHR ] ---

    /** {@code VkResult vkDeferredOperationJoinKHR(VkDevice device, VkDeferredOperationKHR operation)} */
    public static @NativeType("VkResult") int vkDeferredOperationJoinKHR(VkDevice device, @NativeType("VkDeferredOperationKHR") long operation) {
        var __functionAddress = device.capabilities().vkDeferredOperationJoinKHR;
        return $.DeferredOperationJoinKHR(__functionAddress, device.address(), operation);
    }

}