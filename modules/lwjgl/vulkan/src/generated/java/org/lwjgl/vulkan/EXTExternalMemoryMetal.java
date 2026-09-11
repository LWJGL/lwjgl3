/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTExternalMemoryMetal {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetMemoryMetalHandleEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pGetMetalHandleInfo, @FFMPointer long pHandle);
        int GetMemoryMetalHandlePropertiesEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMUnsigned int handleType, @FFMPointer long pHandle, @FFMPointer long pMemoryMetalHandleProperties);
    }

    public static final int VK_EXT_EXTERNAL_MEMORY_METAL_SPEC_VERSION = 1;

    public static final String VK_EXT_EXTERNAL_MEMORY_METAL_EXTENSION_NAME = "VK_EXT_external_memory_metal";

    public static final int
        VK_STRUCTURE_TYPE_IMPORT_MEMORY_METAL_HANDLE_INFO_EXT = 1000602000,
        VK_STRUCTURE_TYPE_MEMORY_METAL_HANDLE_PROPERTIES_EXT  = 1000602001,
        VK_STRUCTURE_TYPE_MEMORY_GET_METAL_HANDLE_INFO_EXT    = 1000602002;

    public static final int
        VK_EXTERNAL_MEMORY_HANDLE_TYPE_MTLBUFFER_BIT_EXT  = 0x10000,
        VK_EXTERNAL_MEMORY_HANDLE_TYPE_MTLTEXTURE_BIT_EXT = 0x20000,
        VK_EXTERNAL_MEMORY_HANDLE_TYPE_MTLHEAP_BIT_EXT    = 0x40000;

    protected EXTExternalMemoryMetal() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetMemoryMetalHandleEXT ] ---

    /** {@code VkResult vkGetMemoryMetalHandleEXT(VkDevice device, VkMemoryGetMetalHandleInfoEXT const * pGetMetalHandleInfo, void ** pHandle)} */
    public static int nvkGetMemoryMetalHandleEXT(VkDevice device, long pGetMetalHandleInfo, long pHandle) {
        var __functionAddress = device.capabilities().vkGetMemoryMetalHandleEXT;
        return $.GetMemoryMetalHandleEXT(__functionAddress, device.address(), pGetMetalHandleInfo, pHandle);
    }

    /** {@code VkResult vkGetMemoryMetalHandleEXT(VkDevice device, VkMemoryGetMetalHandleInfoEXT const * pGetMetalHandleInfo, void ** pHandle)} */
    public static @NativeType("VkResult") int vkGetMemoryMetalHandleEXT(VkDevice device, @NativeType("VkMemoryGetMetalHandleInfoEXT const *") VkMemoryGetMetalHandleInfoEXT pGetMetalHandleInfo, @NativeType("void **") PointerBuffer pHandle) {
        if (CHECKS) {
            check(pHandle, 1);
        }
        return nvkGetMemoryMetalHandleEXT(device, pGetMetalHandleInfo.address(), memAddress(pHandle));
    }

    // --- [ vkGetMemoryMetalHandlePropertiesEXT ] ---

    /** {@code VkResult vkGetMemoryMetalHandlePropertiesEXT(VkDevice device, VkExternalMemoryHandleTypeFlagBits handleType, void const * pHandle, VkMemoryMetalHandlePropertiesEXT * pMemoryMetalHandleProperties)} */
    public static int nvkGetMemoryMetalHandlePropertiesEXT(VkDevice device, int handleType, long pHandle, long pMemoryMetalHandleProperties) {
        var __functionAddress = device.capabilities().vkGetMemoryMetalHandlePropertiesEXT;
        return $.GetMemoryMetalHandlePropertiesEXT(__functionAddress, device.address(), handleType, pHandle, pMemoryMetalHandleProperties);
    }

    /** {@code VkResult vkGetMemoryMetalHandlePropertiesEXT(VkDevice device, VkExternalMemoryHandleTypeFlagBits handleType, void const * pHandle, VkMemoryMetalHandlePropertiesEXT * pMemoryMetalHandleProperties)} */
    public static @NativeType("VkResult") int vkGetMemoryMetalHandlePropertiesEXT(VkDevice device, @NativeType("VkExternalMemoryHandleTypeFlagBits") int handleType, @NativeType("void const *") long pHandle, @NativeType("VkMemoryMetalHandlePropertiesEXT *") VkMemoryMetalHandlePropertiesEXT pMemoryMetalHandleProperties) {
        return nvkGetMemoryMetalHandlePropertiesEXT(device, handleType, pHandle, pMemoryMetalHandleProperties.address());
    }

}