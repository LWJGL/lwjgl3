/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTCustomResolve {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void CmdBeginCustomResolveEXT(MemorySegment __functionAddress, @FFMPointer long commandBuffer, @FFMNullable @FFMPointer long pBeginCustomResolveInfo);
    }

    public static final int VK_EXT_CUSTOM_RESOLVE_SPEC_VERSION = 1;

    public static final String VK_EXT_CUSTOM_RESOLVE_EXTENSION_NAME = "VK_EXT_custom_resolve";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_CUSTOM_RESOLVE_FEATURES_EXT = 1000628000,
        VK_STRUCTURE_TYPE_BEGIN_CUSTOM_RESOLVE_INFO_EXT               = 1000628001,
        VK_STRUCTURE_TYPE_CUSTOM_RESOLVE_CREATE_INFO_EXT              = 1000628002;

    public static final int
        VK_SUBPASS_DESCRIPTION_FRAGMENT_REGION_BIT_EXT = 0x4,
        VK_SUBPASS_DESCRIPTION_CUSTOM_RESOLVE_BIT_EXT  = 0x8;

    public static final int
        VK_RENDERING_FRAGMENT_REGION_BIT_EXT = 0x40,
        VK_RENDERING_CUSTOM_RESOLVE_BIT_EXT  = 0x80;

    public static final int VK_RESOLVE_MODE_CUSTOM_BIT_EXT = 0x20;

    protected EXTCustomResolve() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkCmdBeginCustomResolveEXT ] ---

    /** {@code void vkCmdBeginCustomResolveEXT(VkCommandBuffer commandBuffer, VkBeginCustomResolveInfoEXT const * pBeginCustomResolveInfo)} */
    public static void nvkCmdBeginCustomResolveEXT(VkCommandBuffer commandBuffer, long pBeginCustomResolveInfo) {
        var __functionAddress = commandBuffer.capabilities().vkCmdBeginCustomResolveEXT;
        $.CmdBeginCustomResolveEXT(__functionAddress, commandBuffer.address(), pBeginCustomResolveInfo);
    }

    /** {@code void vkCmdBeginCustomResolveEXT(VkCommandBuffer commandBuffer, VkBeginCustomResolveInfoEXT const * pBeginCustomResolveInfo)} */
    public static void vkCmdBeginCustomResolveEXT(VkCommandBuffer commandBuffer, @Nullable @NativeType("VkBeginCustomResolveInfoEXT const *") VkBeginCustomResolveInfoEXT pBeginCustomResolveInfo) {
        nvkCmdBeginCustomResolveEXT(commandBuffer, memAddressSafe(pBeginCustomResolveInfo));
    }

}