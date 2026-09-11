/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import java.lang.foreign.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class VALVEDescriptorSetHostMapping {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        void GetDescriptorSetLayoutHostMappingInfoVALVE(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pBindingReference, @FFMPointer long pHostMapping);
        void GetDescriptorSetHostMappingVALVE(MemorySegment __functionAddress, @FFMPointer long device, long descriptorSet, @FFMPointer long ppData);
    }

    public static final int VK_VALVE_DESCRIPTOR_SET_HOST_MAPPING_SPEC_VERSION = 1;

    public static final String VK_VALVE_DESCRIPTOR_SET_HOST_MAPPING_EXTENSION_NAME = "VK_VALVE_descriptor_set_host_mapping";

    public static final int
        VK_STRUCTURE_TYPE_PHYSICAL_DEVICE_DESCRIPTOR_SET_HOST_MAPPING_FEATURES_VALVE = 1000420000,
        VK_STRUCTURE_TYPE_DESCRIPTOR_SET_BINDING_REFERENCE_VALVE                     = 1000420001,
        VK_STRUCTURE_TYPE_DESCRIPTOR_SET_LAYOUT_HOST_MAPPING_INFO_VALVE              = 1000420002;

    protected VALVEDescriptorSetHostMapping() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetDescriptorSetLayoutHostMappingInfoVALVE ] ---

    /** {@code void vkGetDescriptorSetLayoutHostMappingInfoVALVE(VkDevice device, VkDescriptorSetBindingReferenceVALVE const * pBindingReference, VkDescriptorSetLayoutHostMappingInfoVALVE * pHostMapping)} */
    public static void nvkGetDescriptorSetLayoutHostMappingInfoVALVE(VkDevice device, long pBindingReference, long pHostMapping) {
        var __functionAddress = device.capabilities().vkGetDescriptorSetLayoutHostMappingInfoVALVE;
        $.GetDescriptorSetLayoutHostMappingInfoVALVE(__functionAddress, device.address(), pBindingReference, pHostMapping);
    }

    /** {@code void vkGetDescriptorSetLayoutHostMappingInfoVALVE(VkDevice device, VkDescriptorSetBindingReferenceVALVE const * pBindingReference, VkDescriptorSetLayoutHostMappingInfoVALVE * pHostMapping)} */
    public static void vkGetDescriptorSetLayoutHostMappingInfoVALVE(VkDevice device, @NativeType("VkDescriptorSetBindingReferenceVALVE const *") VkDescriptorSetBindingReferenceVALVE pBindingReference, @NativeType("VkDescriptorSetLayoutHostMappingInfoVALVE *") VkDescriptorSetLayoutHostMappingInfoVALVE pHostMapping) {
        nvkGetDescriptorSetLayoutHostMappingInfoVALVE(device, pBindingReference.address(), pHostMapping.address());
    }

    // --- [ vkGetDescriptorSetHostMappingVALVE ] ---

    /** {@code void vkGetDescriptorSetHostMappingVALVE(VkDevice device, VkDescriptorSet descriptorSet, void ** ppData)} */
    public static void nvkGetDescriptorSetHostMappingVALVE(VkDevice device, long descriptorSet, long ppData) {
        var __functionAddress = device.capabilities().vkGetDescriptorSetHostMappingVALVE;
        $.GetDescriptorSetHostMappingVALVE(__functionAddress, device.address(), descriptorSet, ppData);
    }

    /** {@code void vkGetDescriptorSetHostMappingVALVE(VkDevice device, VkDescriptorSet descriptorSet, void ** ppData)} */
    public static void vkGetDescriptorSetHostMappingVALVE(VkDevice device, @NativeType("VkDescriptorSet") long descriptorSet, @NativeType("void **") PointerBuffer ppData) {
        if (CHECKS) {
            check(ppData, 1);
        }
        nvkGetDescriptorSetHostMappingVALVE(device, descriptorSet, memAddress(ppData));
    }

}