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

public class KHRExternalMemoryFd {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetMemoryFdKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pGetFdInfo, @FFMPointer long pFd);
        int GetMemoryFdPropertiesKHR(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int handleType, int fd, @FFMPointer long pMemoryFdProperties);
    }

    public static final int VK_KHR_EXTERNAL_MEMORY_FD_SPEC_VERSION = 1;

    public static final String VK_KHR_EXTERNAL_MEMORY_FD_EXTENSION_NAME = "VK_KHR_external_memory_fd";

    public static final int
        VK_STRUCTURE_TYPE_IMPORT_MEMORY_FD_INFO_KHR = 1000074000,
        VK_STRUCTURE_TYPE_MEMORY_FD_PROPERTIES_KHR  = 1000074001,
        VK_STRUCTURE_TYPE_MEMORY_GET_FD_INFO_KHR    = 1000074002;

    protected KHRExternalMemoryFd() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetMemoryFdKHR ] ---

    /** {@code VkResult vkGetMemoryFdKHR(VkDevice device, VkMemoryGetFdInfoKHR const * pGetFdInfo, int * pFd)} */
    public static int nvkGetMemoryFdKHR(VkDevice device, long pGetFdInfo, long pFd) {
        var __functionAddress = device.capabilities().vkGetMemoryFdKHR;
        return $.GetMemoryFdKHR(__functionAddress, device.address(), pGetFdInfo, pFd);
    }

    /** {@code VkResult vkGetMemoryFdKHR(VkDevice device, VkMemoryGetFdInfoKHR const * pGetFdInfo, int * pFd)} */
    public static @NativeType("VkResult") int vkGetMemoryFdKHR(VkDevice device, @NativeType("VkMemoryGetFdInfoKHR const *") VkMemoryGetFdInfoKHR pGetFdInfo, @NativeType("int *") IntBuffer pFd) {
        if (CHECKS) {
            check(pFd, 1);
        }
        return nvkGetMemoryFdKHR(device, pGetFdInfo.address(), memAddress(pFd));
    }

    // --- [ vkGetMemoryFdPropertiesKHR ] ---

    /** {@code VkResult vkGetMemoryFdPropertiesKHR(VkDevice device, VkExternalMemoryHandleTypeFlagBits handleType, int fd, VkMemoryFdPropertiesKHR * pMemoryFdProperties)} */
    public static int nvkGetMemoryFdPropertiesKHR(VkDevice device, int handleType, int fd, long pMemoryFdProperties) {
        var __functionAddress = device.capabilities().vkGetMemoryFdPropertiesKHR;
        return $.GetMemoryFdPropertiesKHR(__functionAddress, device.address(), handleType, fd, pMemoryFdProperties);
    }

    /** {@code VkResult vkGetMemoryFdPropertiesKHR(VkDevice device, VkExternalMemoryHandleTypeFlagBits handleType, int fd, VkMemoryFdPropertiesKHR * pMemoryFdProperties)} */
    public static @NativeType("VkResult") int vkGetMemoryFdPropertiesKHR(VkDevice device, @NativeType("VkExternalMemoryHandleTypeFlagBits") int handleType, int fd, @NativeType("VkMemoryFdPropertiesKHR *") VkMemoryFdPropertiesKHR pMemoryFdProperties) {
        return nvkGetMemoryFdPropertiesKHR(device, handleType, fd, pMemoryFdProperties.address());
    }

}