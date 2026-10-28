/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

/**
 * Wraps a Vulkan physical device handle.
 *
 * @param address  the native {@code VkDevice} handle
 * @param instance the Vulkan instance from which the physical device was enumerated
 */
public record VkPhysicalDevice(
    long address,
    VkInstance instance
) implements DispatchableHandleInstance {

    @Override public VKCapabilitiesInstance capabilities() {
        return instance.capabilities();
    }

}