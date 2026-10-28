/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

/**
 * Wraps a Vulkan external compute queue handle ({@code VK_NV_external_compute_queue}).
 *
 * @param address the native {@code VkExternalComputeQueueNV} handle
 * @param device  the device from which the external compute queue was retrieved
 */
public record VkExternalComputeQueueNV(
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