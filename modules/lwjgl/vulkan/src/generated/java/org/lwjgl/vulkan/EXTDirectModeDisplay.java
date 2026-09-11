/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.ffm.FFM.*;

public class EXTDirectModeDisplay {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int ReleaseDisplayEXT(MemorySegment __functionAddress, @FFMPointer long physicalDevice, long display);
    }

    public static final int VK_EXT_DIRECT_MODE_DISPLAY_SPEC_VERSION = 1;

    public static final String VK_EXT_DIRECT_MODE_DISPLAY_EXTENSION_NAME = "VK_EXT_direct_mode_display";

    protected EXTDirectModeDisplay() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkReleaseDisplayEXT ] ---

    /** {@code VkResult vkReleaseDisplayEXT(VkPhysicalDevice physicalDevice, VkDisplayKHR display)} */
    public static @NativeType("VkResult") int vkReleaseDisplayEXT(VkPhysicalDevice physicalDevice, @NativeType("VkDisplayKHR") long display) {
        var __functionAddress = physicalDevice.capabilities().vkReleaseDisplayEXT;
        return $.ReleaseDisplayEXT(__functionAddress, physicalDevice.address(), display);
    }

}