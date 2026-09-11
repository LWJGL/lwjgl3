/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRExternalFenceFd {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int ImportFenceFdKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pImportFenceFdInfo);
        int GetFenceFdKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pGetFdInfo, @FFMPointer long pFd);
    }

    public static final int VK_KHR_EXTERNAL_FENCE_FD_SPEC_VERSION = 1;

    public static final String VK_KHR_EXTERNAL_FENCE_FD_EXTENSION_NAME = "VK_KHR_external_fence_fd";

    public static final int
        VK_STRUCTURE_TYPE_IMPORT_FENCE_FD_INFO_KHR = 1000115000,
        VK_STRUCTURE_TYPE_FENCE_GET_FD_INFO_KHR    = 1000115001;

    protected KHRExternalFenceFd() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkImportFenceFdKHR ] ---

    /** {@code VkResult vkImportFenceFdKHR(VkDevice device, VkImportFenceFdInfoKHR const * pImportFenceFdInfo)} */
    public static int nvkImportFenceFdKHR(VkDevice device, long pImportFenceFdInfo) {
        var __functionAddress = device.capabilities().vkImportFenceFdKHR;
        return $.ImportFenceFdKHR(__functionAddress, device.address(), pImportFenceFdInfo);
    }

    /** {@code VkResult vkImportFenceFdKHR(VkDevice device, VkImportFenceFdInfoKHR const * pImportFenceFdInfo)} */
    public static @NativeType("VkResult") int vkImportFenceFdKHR(VkDevice device, @NativeType("VkImportFenceFdInfoKHR const *") VkImportFenceFdInfoKHR pImportFenceFdInfo) {
        return nvkImportFenceFdKHR(device, pImportFenceFdInfo.address());
    }

    // --- [ vkGetFenceFdKHR ] ---

    /** {@code VkResult vkGetFenceFdKHR(VkDevice device, VkFenceGetFdInfoKHR const * pGetFdInfo, int * pFd)} */
    public static int nvkGetFenceFdKHR(VkDevice device, long pGetFdInfo, long pFd) {
        var __functionAddress = device.capabilities().vkGetFenceFdKHR;
        return $.GetFenceFdKHR(__functionAddress, device.address(), pGetFdInfo, pFd);
    }

    /** {@code VkResult vkGetFenceFdKHR(VkDevice device, VkFenceGetFdInfoKHR const * pGetFdInfo, int * pFd)} */
    public static @NativeType("VkResult") int vkGetFenceFdKHR(VkDevice device, @NativeType("VkFenceGetFdInfoKHR const *") VkFenceGetFdInfoKHR pGetFdInfo, @NativeType("int *") IntBuffer pFd) {
        if (CHECKS) {
            check(pFd, 1);
        }
        return nvkGetFenceFdKHR(device, pGetFdInfo.address(), memAddress(pFd));
    }

}