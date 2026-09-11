/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class QCOMTileProperties {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetFramebufferTilePropertiesQCOM(MemorySegment __functionAddress, @FFMPointer long device, long framebuffer, @FFMPointer long pPropertiesCount, @FFMNullable @FFMPointer long pProperties);
        int GetDynamicRenderingTilePropertiesQCOM(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pRenderingInfo, @FFMPointer long pProperties);
    }

    public static final int VK_QCOM_TILE_PROPERTIES_SPEC_VERSION = 1;

    public static final String VK_QCOM_TILE_PROPERTIES_EXTENSION_NAME = "VK_QCOM_tile_properties";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_TILE_PROPERTIES_FEATURES_QCOM = 1000484000,
        VK_STRUCTURE_TYPE_TILE_PROPERTIES_QCOM                          = 1000484001;

    protected QCOMTileProperties() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetFramebufferTilePropertiesQCOM ] ---

    /** {@code VkResult vkGetFramebufferTilePropertiesQCOM(VkDevice device, VkFramebuffer framebuffer, uint32_t * pPropertiesCount, VkTilePropertiesQCOM * pProperties)} */
    public static int nvkGetFramebufferTilePropertiesQCOM(VkDevice device, long framebuffer, long pPropertiesCount, long pProperties) {
        var __functionAddress = device.capabilities().vkGetFramebufferTilePropertiesQCOM;
        return $.GetFramebufferTilePropertiesQCOM(__functionAddress, device.address(), framebuffer, pPropertiesCount, pProperties);
    }

    /** {@code VkResult vkGetFramebufferTilePropertiesQCOM(VkDevice device, VkFramebuffer framebuffer, uint32_t * pPropertiesCount, VkTilePropertiesQCOM * pProperties)} */
    public static @NativeType("VkResult") int vkGetFramebufferTilePropertiesQCOM(VkDevice device, @NativeType("VkFramebuffer") long framebuffer, @NativeType("uint32_t *") IntBuffer pPropertiesCount, @NativeType("VkTilePropertiesQCOM *") VkTilePropertiesQCOM.@Nullable Buffer pProperties) {
        if (CHECKS) {
            check(pPropertiesCount, 1);
            checkSafe(pProperties, pPropertiesCount.get(pPropertiesCount.position()));
        }
        return nvkGetFramebufferTilePropertiesQCOM(device, framebuffer, memAddress(pPropertiesCount), memAddressSafe(pProperties));
    }

    // --- [ vkGetDynamicRenderingTilePropertiesQCOM ] ---

    /** {@code VkResult vkGetDynamicRenderingTilePropertiesQCOM(VkDevice device, VkRenderingInfo const * pRenderingInfo, VkTilePropertiesQCOM * pProperties)} */
    public static int nvkGetDynamicRenderingTilePropertiesQCOM(VkDevice device, long pRenderingInfo, long pProperties) {
        var __functionAddress = device.capabilities().vkGetDynamicRenderingTilePropertiesQCOM;
        if (CHECKS) {
            VkRenderingInfo.validate(pRenderingInfo);
        }
        return $.GetDynamicRenderingTilePropertiesQCOM(__functionAddress, device.address(), pRenderingInfo, pProperties);
    }

    /** {@code VkResult vkGetDynamicRenderingTilePropertiesQCOM(VkDevice device, VkRenderingInfo const * pRenderingInfo, VkTilePropertiesQCOM * pProperties)} */
    public static @NativeType("VkResult") int vkGetDynamicRenderingTilePropertiesQCOM(VkDevice device, @NativeType("VkRenderingInfo const *") VkRenderingInfo pRenderingInfo, @NativeType("VkTilePropertiesQCOM *") VkTilePropertiesQCOM pProperties) {
        return nvkGetDynamicRenderingTilePropertiesQCOM(device, pRenderingInfo.address(), pProperties.address());
    }

}