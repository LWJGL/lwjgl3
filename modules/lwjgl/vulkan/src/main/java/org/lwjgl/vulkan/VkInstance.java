/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import java.lang.foreign.*;
import java.util.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;
import static org.lwjgl.vulkan.VK10.*;

/** Wraps a Vulkan instance handle. */
public class VkInstance extends DispatchableHandleInstance {

    public static final Binding BINDING = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {

        @FFMPointer long GetInstanceProcAddr(MemorySegment functionAddress, @FFMNullable @FFMPointer long instance, @FFMNullable @FFMPointer long name);

        int EnumeratePhysicalDevices(MemorySegment functionAddress, @FFMNullable @FFMPointer long instance, @FFMNullable @FFMPointer long count, @FFMNullable @FFMPointer long devices);

        int EnumerateDeviceExtensionProperties(MemorySegment functionAddress, @FFMNullable @FFMPointer long physicalDevice, @FFMNullable @FFMPointer long layerName, @FFMNullable @FFMPointer long count, @FFMNullable @FFMPointer long properties);
    }

    /**
     * Creates a {@code VkInstance} instance for the specified native handle.
     *
     * @param handle the native {@code VkInstance} handle
     * @param ci     the {@link VkInstanceCreateInfo} structured used to create the {@code VkInstance}.
     */
    public VkInstance(long handle, VkInstanceCreateInfo ci) {
        super(handle, getInstanceCapabilities(handle, ci));
    }

    private static VKCapabilitiesInstance getInstanceCapabilities(long handle, VkInstanceCreateInfo ci) {
        var appInfo = ci.pApplicationInfo();

        var apiVersion = appInfo != null && appInfo.apiVersion() != 0
            ? appInfo.apiVersion()
            : VK_API_VERSION_1_0;

        return new VKCapabilitiesInstance(functionName -> {
            var address = BINDING.GetInstanceProcAddr(VK.getGlobalCommands().vkGetInstanceProcAddr, handle, memAddress(functionName));
            if (address == NULL && Checks.DEBUG_FUNCTIONS) {
                apiLogMissing("VK instance", functionName);
            }
            return address;
        }, apiVersion, VK.getEnabledExtensionSet(apiVersion, ci.ppEnabledExtensionNames()), getAvailableDeviceExtensions(handle));
    }

    // Will be used to identify logical device extensions that extend physical device functionality.
    // Such functions can be called on a physical device, before a logical device has been created.
    private static Set<String> getAvailableDeviceExtensions(long instance) {
        var extensions = new HashSet<String>();

        out:
        try (var stack = stackPush()) {
            var ip = stack.callocInt(1);

            var GetInstanceProcAddr                = VK.getGlobalCommands().vkGetInstanceProcAddr;
            var EnumeratePhysicalDevices           = BINDING.GetInstanceProcAddr(GetInstanceProcAddr, instance, memAddress(stack.ASCII("vkEnumeratePhysicalDevices")));
            var EnumerateDeviceExtensionProperties = BINDING.GetInstanceProcAddr(GetInstanceProcAddr, instance, memAddress(stack.ASCII("vkEnumerateDeviceExtensionProperties")));
            if (EnumeratePhysicalDevices == NULL || EnumerateDeviceExtensionProperties == NULL) {
                break out;
            }

            var err = BINDING.EnumeratePhysicalDevices(MemorySegment.ofAddress(EnumeratePhysicalDevices), instance, memAddress(ip), NULL);
            if (err != VK_SUCCESS || ip.get(0) == 0) {
                break out;
            }

            var physicalDevices = stack.mallocPointer(ip.get(0));
            err = BINDING.EnumeratePhysicalDevices(MemorySegment.ofAddress(EnumeratePhysicalDevices), instance, memAddress(ip), memAddress(physicalDevices));
            if (err != VK_SUCCESS) {
                break out;
            }

            for (var i = 0; i < physicalDevices.remaining(); i++) {
                err = BINDING.EnumerateDeviceExtensionProperties(MemorySegment.ofAddress(EnumerateDeviceExtensionProperties), physicalDevices.get(i), NULL, memAddress(ip), NULL);
                if (err != VK_SUCCESS || ip.get(0) == 0) {
                    continue;
                }

                try (var deviceExtensions = VkExtensionProperties.malloc(ip.get(0))) {
                    err = BINDING.EnumerateDeviceExtensionProperties(MemorySegment.ofAddress(EnumerateDeviceExtensionProperties), physicalDevices.get(i), NULL, memAddress(ip), deviceExtensions.address());
                    if (err != VK_SUCCESS) {
                        continue;
                    }

                    for (var j = 0; j < deviceExtensions.remaining(); j++) {
                        extensions.add(deviceExtensions.get(j).extensionNameString());
                    }
                }
            }
        }

        return extensions;
    }

}