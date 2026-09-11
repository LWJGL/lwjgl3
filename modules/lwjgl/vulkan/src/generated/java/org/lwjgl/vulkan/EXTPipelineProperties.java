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

public class EXTPipelineProperties {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetPipelinePropertiesEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pPipelineInfo, @FFMNullable @FFMPointer long pPipelineProperties);
    }

    public static final int VK_EXT_PIPELINE_PROPERTIES_SPEC_VERSION = 1;

    public static final String VK_EXT_PIPELINE_PROPERTIES_EXTENSION_NAME = "VK_EXT_pipeline_properties";

    public static final int
        VK_STRUCTURE_TYPE_PIPELINE_PROPERTIES_IDENTIFIER_EXT               = 1000372000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_PIPELINE_PROPERTIES_FEATURES_EXT = 1000372001,
        VK_STRUCTURE_TYPE_PIPELINE_INFO_EXT                                = 1000372001;

    protected EXTPipelineProperties() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetPipelinePropertiesEXT ] ---

    /** {@code VkResult vkGetPipelinePropertiesEXT(VkDevice device, VkPipelineInfoKHR const * pPipelineInfo, VkBaseOutStructure * pPipelineProperties)} */
    public static int nvkGetPipelinePropertiesEXT(VkDevice device, long pPipelineInfo, long pPipelineProperties) {
        var __functionAddress = device.capabilities().vkGetPipelinePropertiesEXT;
        return $.GetPipelinePropertiesEXT(__functionAddress, device.address(), pPipelineInfo, pPipelineProperties);
    }

    /** {@code VkResult vkGetPipelinePropertiesEXT(VkDevice device, VkPipelineInfoKHR const * pPipelineInfo, VkBaseOutStructure * pPipelineProperties)} */
    public static @NativeType("VkResult") int vkGetPipelinePropertiesEXT(VkDevice device, @NativeType("VkPipelineInfoKHR const *") VkPipelineInfoKHR pPipelineInfo, @Nullable @NativeType("VkBaseOutStructure *") VkBaseOutStructure pPipelineProperties) {
        return nvkGetPipelinePropertiesEXT(device, pPipelineInfo.address(), memAddressSafe(pPipelineProperties));
    }

}