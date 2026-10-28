/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;

import static java.lang.Math.*;
import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.vulkan.VK10.*;

/** Wraps a Vulkan device dispatchable handle. */
public record VkDevice(
    long address,
    VkPhysicalDevice physicalDevice,
    VKCapabilitiesDevice capabilities
) implements DispatchableHandleDevice {

    public static final Binding BINDING = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        @FFMPointer long GetDeviceProcAddr(MemorySegment functionAddress, @FFMNullable @FFMPointer long device, @FFMNullable @FFMPointer long name);
    }

    /**
     * Creates a {@code VkDevice} instance for the specified native handle.
     *
     * <p>The Vulkan version supported by the {@code VkDevice} will be determined by querying the {@link VkPhysicalDeviceProperties} of the specified physical
     * device.</p>
     *
     * @param address        the native {@code VkDevice} handle
     * @param physicalDevice the physical device used to create the {@code VkDevice}
     * @param ci             the {@link VkDeviceCreateInfo} structure used to create the {@code VkDevice}
     */
    public VkDevice(long address, VkPhysicalDevice physicalDevice, VkDeviceCreateInfo ci) {
        this(address, physicalDevice, ci, 0);
    }

    /**
     * Creates a {@code VkDevice} instance for the specified native handle.
     *
     * <p>If {@code apiVersion} is 0, the Vulkan version supported by the {@code VkDevice} will be determined by querying the
     * {@link VkPhysicalDeviceProperties} of the specified physical device. Otherwise, the specified {@code apiVersion} will be used.</p>
     *
     * @param address        the native {@code VkDevice} handle
     * @param physicalDevice the physical device used to create the {@code VkDevice}
     * @param ci             the {@link VkDeviceCreateInfo} structure used to create the {@code VkDevice}
     * @param apiVersion     if not 0, overrides the API version supported by the device.
     */
    public VkDevice(long address, VkPhysicalDevice physicalDevice, VkDeviceCreateInfo ci, int apiVersion) {
        long GetDeviceProcAddr;
        try (var stack = stackPush()) {
            if (apiVersion == 0) {
                var props = VkPhysicalDeviceProperties.calloc(stack);
                vkGetPhysicalDeviceProperties(physicalDevice, props);
                apiVersion = min(
                    props.apiVersion(),
                    physicalDevice.instance().capabilities().apiVersion
                ) & 0xFFFFF_000; // mask the patch version
            }

            GetDeviceProcAddr = vkGetInstanceProcAddr(physicalDevice.instance(), "vkGetDeviceProcAddr");
        }

        var capabilities = new VKCapabilitiesDevice(functionName -> {
            var function = BINDING.GetDeviceProcAddr(MemorySegment.ofAddress(GetDeviceProcAddr), address, memAddress(functionName));
            if (function == NULL && Checks.DEBUG_FUNCTIONS) {
                apiLogMissing("VK device", functionName);
            }
            return function;
        }, physicalDevice.capabilities(), apiVersion, VK.getEnabledExtensionSet(apiVersion, ci.ppEnabledExtensionNames()));

        this(address, physicalDevice, capabilities);
    }

    @Override
    public VKCapabilitiesInstance capabilitiesInstance() {
        return physicalDevice.capabilities();
    }

}