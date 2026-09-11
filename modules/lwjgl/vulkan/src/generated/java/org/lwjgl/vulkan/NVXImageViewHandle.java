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

public class NVXImageViewHandle {

    public static final Binding $ = ffmGenerate(Binding.class, VK.LIBRARY_CONFIG);

    @FFMFunctionAddress
    @FFMPrefix("vk")
    public interface Binding {
        int GetImageViewHandleNVX(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        long GetImageViewHandle64NVX(MemorySegment __functionAddress, @FFMPointer long device, @FFMPointer long pInfo);
        int GetImageViewAddressNVX(MemorySegment __functionAddress, @FFMPointer long device, long imageView, @FFMPointer long pProperties);
        long GetDeviceCombinedImageSamplerIndexNVX(MemorySegment __functionAddress, @FFMPointer long device, long imageViewIndex, long samplerIndex);
    }

    public static final int VK_NVX_IMAGE_VIEW_HANDLE_SPEC_VERSION = 4;

    public static final String VK_NVX_IMAGE_VIEW_HANDLE_EXTENSION_NAME = "VK_NVX_image_view_handle";

    public static final int
        VK_STRUCTURE_TYPE_IMAGE_VIEW_HANDLE_INFO_NVX        = 1000030000,
        VK_STRUCTURE_TYPE_IMAGE_VIEW_ADDRESS_PROPERTIES_NVX = 1000030001;

    protected NVXImageViewHandle() {
        throw new UnsupportedOperationException();
    }

    // --- [ vkGetImageViewHandleNVX ] ---

    /** {@code uint32_t vkGetImageViewHandleNVX(VkDevice device, VkImageViewHandleInfoNVX const * pInfo)} */
    public static int nvkGetImageViewHandleNVX(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkGetImageViewHandleNVX;
        return $.GetImageViewHandleNVX(__functionAddress, device.address(), pInfo);
    }

    /** {@code uint32_t vkGetImageViewHandleNVX(VkDevice device, VkImageViewHandleInfoNVX const * pInfo)} */
    public static @NativeType("uint32_t") int vkGetImageViewHandleNVX(VkDevice device, @NativeType("VkImageViewHandleInfoNVX const *") VkImageViewHandleInfoNVX pInfo) {
        return nvkGetImageViewHandleNVX(device, pInfo.address());
    }

    // --- [ vkGetImageViewHandle64NVX ] ---

    /** {@code uint64_t vkGetImageViewHandle64NVX(VkDevice device, VkImageViewHandleInfoNVX const * pInfo)} */
    public static long nvkGetImageViewHandle64NVX(VkDevice device, long pInfo) {
        var __functionAddress = device.capabilities().vkGetImageViewHandle64NVX;
        return $.GetImageViewHandle64NVX(__functionAddress, device.address(), pInfo);
    }

    /** {@code uint64_t vkGetImageViewHandle64NVX(VkDevice device, VkImageViewHandleInfoNVX const * pInfo)} */
    public static @NativeType("uint64_t") long vkGetImageViewHandle64NVX(VkDevice device, @NativeType("VkImageViewHandleInfoNVX const *") VkImageViewHandleInfoNVX pInfo) {
        return nvkGetImageViewHandle64NVX(device, pInfo.address());
    }

    // --- [ vkGetImageViewAddressNVX ] ---

    /** {@code VkResult vkGetImageViewAddressNVX(VkDevice device, VkImageView imageView, VkImageViewAddressPropertiesNVX * pProperties)} */
    public static int nvkGetImageViewAddressNVX(VkDevice device, long imageView, long pProperties) {
        var __functionAddress = device.capabilities().vkGetImageViewAddressNVX;
        return $.GetImageViewAddressNVX(__functionAddress, device.address(), imageView, pProperties);
    }

    /** {@code VkResult vkGetImageViewAddressNVX(VkDevice device, VkImageView imageView, VkImageViewAddressPropertiesNVX * pProperties)} */
    public static @NativeType("VkResult") int vkGetImageViewAddressNVX(VkDevice device, @NativeType("VkImageView") long imageView, @NativeType("VkImageViewAddressPropertiesNVX *") VkImageViewAddressPropertiesNVX pProperties) {
        return nvkGetImageViewAddressNVX(device, imageView, pProperties.address());
    }

    // --- [ vkGetDeviceCombinedImageSamplerIndexNVX ] ---

    /** {@code uint64_t vkGetDeviceCombinedImageSamplerIndexNVX(VkDevice device, uint64_t imageViewIndex, uint64_t samplerIndex)} */
    public static @NativeType("uint64_t") long vkGetDeviceCombinedImageSamplerIndexNVX(VkDevice device, @NativeType("uint64_t") long imageViewIndex, @NativeType("uint64_t") long samplerIndex) {
        var __functionAddress = device.capabilities().vkGetDeviceCombinedImageSamplerIndexNVX;
        return $.GetDeviceCombinedImageSamplerIndexNVX(__functionAddress, device.address(), imageViewIndex, samplerIndex);
    }

}