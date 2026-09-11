/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import java.lang.foreign.*;
import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class AMDShaderInfo {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetShaderInfoAMD(MemorySegment __functionAddress, @FFMPointer long device, long pipeline, @FFMUnsigned int shaderStage, @FFMUnsigned int infoType, @FFMPointer long pInfoSize, @FFMNullable @FFMPointer long pInfo);
    }

    public static final int VK_AMD_SHADER_INFO_SPEC_VERSION = 1;

    public static final String VK_AMD_SHADER_INFO_EXTENSION_NAME = "VK_AMD_shader_info";

    public static final int
        VK_SHADER_INFO_TYPE_STATISTICS_AMD  = 0,
        VK_SHADER_INFO_TYPE_BINARY_AMD      = 1,
        VK_SHADER_INFO_TYPE_DISASSEMBLY_AMD = 2;

    protected AMDShaderInfo() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetShaderInfoAMD ] ---

    /** {@code VkResult vkGetShaderInfoAMD(VkDevice device, VkPipeline pipeline, VkShaderStageFlagBits shaderStage, VkShaderInfoTypeAMD infoType, size_t * pInfoSize, void * pInfo)} */
    public static int nvkGetShaderInfoAMD(VkDevice device, long pipeline, int shaderStage, int infoType, long pInfoSize, long pInfo) {
        var __functionAddress = device.capabilities().vkGetShaderInfoAMD;
        return $.GetShaderInfoAMD(__functionAddress, device.address(), pipeline, shaderStage, infoType, pInfoSize, pInfo);
    }

    /** {@code VkResult vkGetShaderInfoAMD(VkDevice device, VkPipeline pipeline, VkShaderStageFlagBits shaderStage, VkShaderInfoTypeAMD infoType, size_t * pInfoSize, void * pInfo)} */
    public static @NativeType("VkResult") int vkGetShaderInfoAMD(VkDevice device, @NativeType("VkPipeline") long pipeline, @NativeType("VkShaderStageFlagBits") int shaderStage, @NativeType("VkShaderInfoTypeAMD") int infoType, @NativeType("size_t *") PointerBuffer pInfoSize, @Nullable @NativeType("void *") ByteBuffer pInfo) {
        if (CHECKS) {
            check(pInfoSize, 1);
            checkSafe(pInfo, pInfoSize.get(pInfoSize.position()));
        }
        return nvkGetShaderInfoAMD(device, pipeline, shaderStage, infoType, memAddress(pInfoSize), memAddressSafe(pInfo));
    }

}