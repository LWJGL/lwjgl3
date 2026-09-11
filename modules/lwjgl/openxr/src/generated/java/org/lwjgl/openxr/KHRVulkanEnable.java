/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openxr;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KHRVulkanEnable {

    public static final Binding $ = ffmGenerate(Binding.class, XR.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("xr")
    public interface Binding {
        int GetVulkanInstanceExtensionsKHR(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetVulkanDeviceExtensionsKHR(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMUnsigned int bufferCapacityInput, @FFMPointer long bufferCountOutput, @FFMNullable @FFMPointer long buffer);
        int GetVulkanGraphicsDeviceKHR(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMPointer long vkInstance, @FFMPointer long vkPhysicalDevice);
        int GetVulkanGraphicsRequirementsKHR(MemorySegment __functionAddress, @FFMPointer long instance, long systemId, @FFMPointer long graphicsRequirements);
    }

    public static final int XR_KHR_vulkan_enable_SPEC_VERSION = 10;

    public static final String XR_KHR_VULKAN_ENABLE_EXTENSION_NAME = "XR_KHR_vulkan_enable";

    public static final int
        XR_TYPE_GRAPHICS_BINDING_VULKAN_KHR      = 1000025000,
        XR_TYPE_SWAPCHAIN_IMAGE_VULKAN_KHR       = 1000025001,
        XR_TYPE_GRAPHICS_REQUIREMENTS_VULKAN_KHR = 1000025002;

    protected KHRVulkanEnable() {
        throw new UnsupportedOperationException();
    }

    // --- [ xrGetVulkanInstanceExtensionsKHR ] ---

    /** {@code XrResult xrGetVulkanInstanceExtensionsKHR(XrInstance instance, XrSystemId systemId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static int nxrGetVulkanInstanceExtensionsKHR(XrInstance instance, long systemId, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = instance.capabilities().xrGetVulkanInstanceExtensionsKHR;
        return $.GetVulkanInstanceExtensionsKHR(__functionAddress, instance.address(), systemId, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetVulkanInstanceExtensionsKHR(XrInstance instance, XrSystemId systemId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static @NativeType("XrResult") int xrGetVulkanInstanceExtensionsKHR(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetVulkanInstanceExtensionsKHR(instance, systemId, remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetVulkanDeviceExtensionsKHR ] ---

    /** {@code XrResult xrGetVulkanDeviceExtensionsKHR(XrInstance instance, XrSystemId systemId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static int nxrGetVulkanDeviceExtensionsKHR(XrInstance instance, long systemId, int bufferCapacityInput, long bufferCountOutput, long buffer) {
        var __functionAddress = instance.capabilities().xrGetVulkanDeviceExtensionsKHR;
        return $.GetVulkanDeviceExtensionsKHR(__functionAddress, instance.address(), systemId, bufferCapacityInput, bufferCountOutput, buffer);
    }

    /** {@code XrResult xrGetVulkanDeviceExtensionsKHR(XrInstance instance, XrSystemId systemId, uint32_t bufferCapacityInput, uint32_t * bufferCountOutput, char * buffer)} */
    public static @NativeType("XrResult") int xrGetVulkanDeviceExtensionsKHR(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("uint32_t *") IntBuffer bufferCountOutput, @Nullable @NativeType("char *") ByteBuffer buffer) {
        if (CHECKS) {
            check(bufferCountOutput, 1);
        }
        return nxrGetVulkanDeviceExtensionsKHR(instance, systemId, remainingSafe(buffer), memAddress(bufferCountOutput), memAddressSafe(buffer));
    }

    // --- [ xrGetVulkanGraphicsDeviceKHR ] ---

    /** {@code XrResult xrGetVulkanGraphicsDeviceKHR(XrInstance instance, XrSystemId systemId, VkInstance vkInstance, VkPhysicalDevice * vkPhysicalDevice)} */
    public static int nxrGetVulkanGraphicsDeviceKHR(XrInstance instance, long systemId, VkInstance vkInstance, long vkPhysicalDevice) {
        var __functionAddress = instance.capabilities().xrGetVulkanGraphicsDeviceKHR;
        return $.GetVulkanGraphicsDeviceKHR(__functionAddress, instance.address(), systemId, vkInstance.address(), vkPhysicalDevice);
    }

    /** {@code XrResult xrGetVulkanGraphicsDeviceKHR(XrInstance instance, XrSystemId systemId, VkInstance vkInstance, VkPhysicalDevice * vkPhysicalDevice)} */
    public static @NativeType("XrResult") int xrGetVulkanGraphicsDeviceKHR(XrInstance instance, @NativeType("XrSystemId") long systemId, VkInstance vkInstance, @NativeType("VkPhysicalDevice *") PointerBuffer vkPhysicalDevice) {
        if (CHECKS) {
            check(vkPhysicalDevice, 1);
        }
        return nxrGetVulkanGraphicsDeviceKHR(instance, systemId, vkInstance, memAddress(vkPhysicalDevice));
    }

    // --- [ xrGetVulkanGraphicsRequirementsKHR ] ---

    /** {@code XrResult xrGetVulkanGraphicsRequirementsKHR(XrInstance instance, XrSystemId systemId, XrGraphicsRequirementsVulkanKHR * graphicsRequirements)} */
    public static int nxrGetVulkanGraphicsRequirementsKHR(XrInstance instance, long systemId, long graphicsRequirements) {
        var __functionAddress = instance.capabilities().xrGetVulkanGraphicsRequirementsKHR;
        return $.GetVulkanGraphicsRequirementsKHR(__functionAddress, instance.address(), systemId, graphicsRequirements);
    }

    /** {@code XrResult xrGetVulkanGraphicsRequirementsKHR(XrInstance instance, XrSystemId systemId, XrGraphicsRequirementsVulkanKHR * graphicsRequirements)} */
    public static @NativeType("XrResult") int xrGetVulkanGraphicsRequirementsKHR(XrInstance instance, @NativeType("XrSystemId") long systemId, @NativeType("XrGraphicsRequirementsVulkanKHR *") XrGraphicsRequirementsVulkanKHR graphicsRequirements) {
        return nxrGetVulkanGraphicsRequirementsKHR(instance, systemId, graphicsRequirements.address());
    }

}