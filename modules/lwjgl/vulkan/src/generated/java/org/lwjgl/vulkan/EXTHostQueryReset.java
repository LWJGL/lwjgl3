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

public class EXTHostQueryReset {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void ResetQueryPoolEXT(MemorySegment __functionAddress, @FFMPointer long device, long queryPool, @FFMUnsigned int firstQuery, @FFMUnsigned int queryCount);
    }

    public static final int VK_EXT_HOST_QUERY_RESET_SPEC_VERSION = 1;

    public static final String VK_EXT_HOST_QUERY_RESET_EXTENSION_NAME = "VK_EXT_host_query_reset";

    public static final int VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_HOST_QUERY_RESET_FEATURES_EXT = 1000261000;

    protected EXTHostQueryReset() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkResetQueryPoolEXT ] ---

    /** {@code void vkResetQueryPoolEXT(VkDevice device, VkQueryPool queryPool, uint32_t firstQuery, uint32_t queryCount)} */
    public static void vkResetQueryPoolEXT(VkDevice device, @NativeType("VkQueryPool") long queryPool, @NativeType("uint32_t") int firstQuery, @NativeType("uint32_t") int queryCount) {
        var __functionAddress = device.capabilities().vkResetQueryPoolEXT;
        $.ResetQueryPoolEXT(__functionAddress, device.address(), queryPool, firstQuery, queryCount);
    }

}