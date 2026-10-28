/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

/**
 * Wraps a Vulkan command buffer handle.
 *
 * @param address the native {@code VkCommandBuffer} handle
 * @param device  the device on which the command buffer was created
 */
public record VkCommandBuffer(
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