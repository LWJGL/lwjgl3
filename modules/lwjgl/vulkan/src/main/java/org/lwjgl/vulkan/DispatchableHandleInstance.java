/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 */
package org.lwjgl.vulkan;

import org.lwjgl.system.*;

/** Base interface for Vulkan instance dispatchable handles. */
sealed interface DispatchableHandleInstance extends Pointer permits VkInstance, VkPhysicalDevice {
    /** Returns the {@link VKCapabilitiesInstance} instance associated with this dispatchable handle. */
    VKCapabilitiesInstance capabilities();
}