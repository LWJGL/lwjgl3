/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

/**
 * Wraps a Vulkan queue handle.
 *
 * @param address the native {@code VkQueue} handle
 * @param device  the device from which the queue was retrieved
 */
public record VkQueue(
    long address,
    VkDevice device
) implements DispatchableHandleDevice {

    @Override public VKCapabilitiesDevice capabilities() {
        return device.capabilities();
    }

    @Override
    public VKCapabilitiesInstance capabilitiesInstance() {
        return device.capabilitiesInstance();
    }

}