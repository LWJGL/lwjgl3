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

public class NVApplicationDriverState {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetApplicationDriverStateDataNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pDataSize, @FFMNullable @FFMPointer long pData);
        int RestoreApplicationDriverStateNV(MemorySegment __functionAddress, @FFMPointer long physicalDevice, @FFMPointer long pRestoreInfo);
    }

    public static final int VK_NV_APPLICATION_DRIVER_STATE_SPEC_VERSION = 1;

    public static final String VK_NV_APPLICATION_DRIVER_STATE_EXTENSION_NAME = "VK_NV_application_driver_state";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_FEATURES_NV   = 1000432000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_APPLICATION_DRIVER_STATE_PROPERTIES_NV = 1000432001,
        VK_STRUCTURE_TYPE_APPLICATION_DRIVER_STATE_RESTORE_INFO_NV               = 1000432002;

    public static final int VK_ERROR_INCOMPATIBLE_APPLICATION_DRIVER_STATE_NV = -1000432000;

    protected NVApplicationDriverState() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetApplicationDriverStateDataNV ] ---

    /** {@code VkResult vkGetApplicationDriverStateDataNV(VkPhysicalDevice physicalDevice, size_t * pDataSize, void * pData)} */
    public static int nvkGetApplicationDriverStateDataNV(VkPhysicalDevice physicalDevice, long pDataSize, long pData) {
        var __functionAddress = physicalDevice.capabilities().vkGetApplicationDriverStateDataNV;
        return $.GetApplicationDriverStateDataNV(__functionAddress, physicalDevice.address(), pDataSize, pData);
    }

    /** {@code VkResult vkGetApplicationDriverStateDataNV(VkPhysicalDevice physicalDevice, size_t * pDataSize, void * pData)} */
    public static @NativeType("VkResult") int vkGetApplicationDriverStateDataNV(VkPhysicalDevice physicalDevice, @NativeType("size_t *") PointerBuffer pDataSize, @Nullable @NativeType("void *") ByteBuffer pData) {
        if (CHECKS) {
            check(pDataSize, 1);
            checkSafe(pData, pDataSize.get(pDataSize.position()));
        }
        return nvkGetApplicationDriverStateDataNV(physicalDevice, memAddress(pDataSize), memAddressSafe(pData));
    }

    // --- [ vkRestoreApplicationDriverStateNV ] ---

    /** {@code VkResult vkRestoreApplicationDriverStateNV(VkPhysicalDevice physicalDevice, VkApplicationDriverStateRestoreInfoNV const * pRestoreInfo)} */
    public static int nvkRestoreApplicationDriverStateNV(VkPhysicalDevice physicalDevice, long pRestoreInfo) {
        var __functionAddress = physicalDevice.capabilities().vkRestoreApplicationDriverStateNV;
        return $.RestoreApplicationDriverStateNV(__functionAddress, physicalDevice.address(), pRestoreInfo);
    }

    /** {@code VkResult vkRestoreApplicationDriverStateNV(VkPhysicalDevice physicalDevice, VkApplicationDriverStateRestoreInfoNV const * pRestoreInfo)} */
    public static @NativeType("VkResult") int vkRestoreApplicationDriverStateNV(VkPhysicalDevice physicalDevice, @NativeType("VkApplicationDriverStateRestoreInfoNV const *") VkApplicationDriverStateRestoreInfoNV pRestoreInfo) {
        return nvkRestoreApplicationDriverStateNV(physicalDevice, pRestoreInfo.address());
    }

}