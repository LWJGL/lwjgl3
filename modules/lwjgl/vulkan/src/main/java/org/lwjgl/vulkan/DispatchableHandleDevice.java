/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

import org.lwjgl.system.*;

/** Base interface for Vulkan device dispatchable handles. */
sealed interface DispatchableHandleDevice extends Pointer permits VkDevice, VkQueue, VkCommandBuffer, VkExternalComputeQueueNV {
    /** Returns the {@link VKCapabilitiesDevice} instance associated with this dispatchable handle. */
    VKCapabilitiesDevice capabilities();

    /** Returns the {@link VKCapabilitiesInstance} instance associated with this dispatchable handle. */
    VKCapabilitiesInstance capabilitiesInstance();
}