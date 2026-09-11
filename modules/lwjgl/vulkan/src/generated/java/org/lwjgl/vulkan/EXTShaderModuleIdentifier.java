/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.ffm.FFM.*;

public class EXTShaderModuleIdentifier {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void GetShaderModuleIdentifierEXT(MemorySegment __functionAddress, @FFMPointer long device, long shaderModule, @FFMPointer long pIdentifier);
        void GetShaderModuleCreateInfoIdentifierEXT(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pCreateInfo, @FFMPointer long pIdentifier);
    }

    public static final int VK_EXT_SHADER_MODULE_IDENTIFIER_SPEC_VERSION = 1;

    public static final String VK_EXT_SHADER_MODULE_IDENTIFIER_EXTENSION_NAME = "VK_EXT_shader_module_identifier";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_MODULE_IDENTIFIER_FEATURES_EXT   = 1000462000,
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_SHADER_MODULE_IDENTIFIER_PROPERTIES_EXT = 1000462001,
        VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_MODULE_IDENTIFIER_CREATE_INFO_EXT = 1000462002,
        VK_STRUCTURE_TYPE_SHADER_MODULE_IDENTIFIER_EXT                            = 1000462003;

    public static final int VK_MAX_SHADER_MODULE_IDENTIFIER_SIZE_EXT = 32;

    protected EXTShaderModuleIdentifier() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetShaderModuleIdentifierEXT ] ---

    /** {@code void vkGetShaderModuleIdentifierEXT(VkDevice device, VkShaderModule shaderModule, VkShaderModuleIdentifierEXT * pIdentifier)} */
    public static void nvkGetShaderModuleIdentifierEXT(VkDevice device, long shaderModule, long pIdentifier) {
        var __functionAddress = device.capabilities().vkGetShaderModuleIdentifierEXT;
        $.GetShaderModuleIdentifierEXT(__functionAddress, device.address(), shaderModule, pIdentifier);
    }

    /** {@code void vkGetShaderModuleIdentifierEXT(VkDevice device, VkShaderModule shaderModule, VkShaderModuleIdentifierEXT * pIdentifier)} */
    public static void vkGetShaderModuleIdentifierEXT(VkDevice device, @NativeType("VkShaderModule") long shaderModule, @NativeType("VkShaderModuleIdentifierEXT *") VkShaderModuleIdentifierEXT pIdentifier) {
        nvkGetShaderModuleIdentifierEXT(device, shaderModule, pIdentifier.address());
    }

    // --- [ vkGetShaderModuleCreateInfoIdentifierEXT ] ---

    /** {@code void vkGetShaderModuleCreateInfoIdentifierEXT(VkDevice device, VkShaderModuleCreateInfo const * pCreateInfo, VkShaderModuleIdentifierEXT * pIdentifier)} */
    public static void nvkGetShaderModuleCreateInfoIdentifierEXT(VkDevice device, long pCreateInfo, long pIdentifier) {
        var __functionAddress = device.capabilities().vkGetShaderModuleCreateInfoIdentifierEXT;
        if (CHECKS) {
            VkShaderModuleCreateInfo.validate(pCreateInfo);
        }
        $.GetShaderModuleCreateInfoIdentifierEXT(__functionAddress, device.address(), pCreateInfo, pIdentifier);
    }

    /** {@code void vkGetShaderModuleCreateInfoIdentifierEXT(VkDevice device, VkShaderModuleCreateInfo const * pCreateInfo, VkShaderModuleIdentifierEXT * pIdentifier)} */
    public static void vkGetShaderModuleCreateInfoIdentifierEXT(VkDevice device, @NativeType("VkShaderModuleCreateInfo const *") VkShaderModuleCreateInfo pCreateInfo, @NativeType("VkShaderModuleIdentifierEXT *") VkShaderModuleIdentifierEXT pIdentifier) {
        nvkGetShaderModuleCreateInfoIdentifierEXT(device, pCreateInfo.address(), pIdentifier.address());
    }

}