/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class KTXVulkan {

    public static final Binding $ = ffmGenerate(Binding.class, KTX.LIBRARY_CONFIG);

    @FFMPrefix("ktx")
    public interface Binding {
        int VulkanTexture_Destruct_WithSuballocator(@FFMPointer long This, @FFMPointer long device, @FFMNullable @FFMPointer long pAllocator, @FFMNullable @FFMPointer long subAllocatorCallbacks);
        void VulkanTexture_Destruct(@FFMPointer long This, @FFMPointer long device, @FFMNullable @FFMPointer long pAllocator);
        @FFMPointer long VulkanDeviceInfo_CreateEx(@FFMPointer long instance, @FFMPointer long physicalDevice, @FFMPointer long device, @FFMPointer long queue, long cmdPool, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pFunctions);
        @FFMPointer long VulkanDeviceInfo_Create(@FFMPointer long physicalDevice, @FFMPointer long device, @FFMPointer long queue, long cmdPool, @FFMNullable @FFMPointer long pAllocator);
        int VulkanDeviceInfo_Construct(@FFMPointer long This, @FFMPointer long physicalDevice, @FFMPointer long device, @FFMPointer long queue, long cmdPool, @FFMNullable @FFMPointer long pAllocator);
        int VulkanDeviceInfo_ConstructEx(@FFMPointer long This, @FFMPointer long instance, @FFMPointer long physicalDevice, @FFMPointer long device, @FFMPointer long queue, long cmdPool, @FFMNullable @FFMPointer long pAllocator, @FFMPointer long pFunctions);
        void VulkanDeviceInfo_Destruct(@FFMPointer long This);
        void VulkanDeviceInfo_Destroy(@FFMPointer long This);
        int Texture_VkUploadEx_WithSuballocator(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout, @FFMNullable @FFMPointer long subAllocatorCallbacks);
        int Texture_VkUploadEx(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout);
        int Texture_VkUpload(@FFMPointer long texture, @FFMPointer long vdi, @FFMPointer long vkTexture);
        int Texture1_VkUploadEx_WithSuballocator(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout, @FFMNullable @FFMPointer long subAllocatorCallbacks);
        int Texture1_VkUploadEx(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout);
        int Texture1_VkUpload(@FFMPointer long texture, @FFMPointer long vdi, @FFMPointer long vkTexture);
        int Texture2_VkUploadEx_WithSuballocator(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout, @FFMNullable @FFMPointer long subAllocatorCallbacks);
        int Texture2_VkUploadEx(@FFMPointer long This, @FFMPointer long vdi, @FFMPointer long vkTexture, @FFMUnsigned int tiling, @FFMUnsigned int usageFlags, @FFMUnsigned int finalLayout);
        int Texture2_VkUpload(@FFMPointer long texture, @FFMPointer long vdi, @FFMPointer long vkTexture);
        int Texture_GetVkFormat(@FFMPointer long This);
        int Texture1_GetVkFormat(@FFMPointer long This);
        int Texture2_GetVkFormat(@FFMPointer long This);
    }

    protected KTXVulkan() {
        throw new UnsupportedOperationException();
    }

    // --- [ ktxVulkanTexture_Destruct_WithSuballocator ] ---

    /** {@code KTX_error_code ktxVulkanTexture_Destruct_WithSuballocator(ktxVulkanTexture * This, VkDevice device, VkAllocationCallbacks const * pAllocator, ktxVulkanTexture_subAllocatorCallbacks * subAllocatorCallbacks)} */
    public static @NativeType("KTX_error_code") int ktxVulkanTexture_Destruct_WithSuballocator(@NativeType("ktxVulkanTexture *") ktxVulkanTexture This, VkDevice device, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @Nullable @NativeType("ktxVulkanTexture_subAllocatorCallbacks *") ktxVulkanTexture_subAllocatorCallbacks subAllocatorCallbacks) {
        return $.VulkanTexture_Destruct_WithSuballocator(This.address(), device.address(), memAddressSafe(pAllocator), memAddressSafe(subAllocatorCallbacks));
    }

    // --- [ ktxVulkanTexture_Destruct ] ---

    /** {@code void ktxVulkanTexture_Destruct(ktxVulkanTexture * This, VkDevice device, VkAllocationCallbacks const * pAllocator)} */
    public static void ktxVulkanTexture_Destruct(@NativeType("ktxVulkanTexture *") ktxVulkanTexture This, VkDevice device, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        $.VulkanTexture_Destruct(This.address(), device.address(), memAddressSafe(pAllocator));
    }

    // --- [ ktxVulkanDeviceInfo_CreateEx ] ---

    /** {@code ktxVulkanDeviceInfo * ktxVulkanDeviceInfo_CreateEx(VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator, ktxVulkanFunctions const * pFunctions)} */
    public static long nktxVulkanDeviceInfo_CreateEx(long instance, long physicalDevice, long device, long queue, long cmdPool, long pAllocator, long pFunctions) {
        if (CHECKS) {
            ktxVulkanFunctions.validate(pFunctions);
        }
        return $.VulkanDeviceInfo_CreateEx(instance, physicalDevice, device, queue, cmdPool, pAllocator, pFunctions);
    }

    /** {@code ktxVulkanDeviceInfo * ktxVulkanDeviceInfo_CreateEx(VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator, ktxVulkanFunctions const * pFunctions)} */
    public static @Nullable @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo ktxVulkanDeviceInfo_CreateEx(VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, @NativeType("VkCommandPool") long cmdPool, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("ktxVulkanFunctions const *") ktxVulkanFunctions pFunctions) {
        var __result = nktxVulkanDeviceInfo_CreateEx(instance.address(), physicalDevice.address(), device.address(), queue.address(), cmdPool, memAddressSafe(pAllocator), pFunctions.address());
        return ktxVulkanDeviceInfo.createSafe(__result);
    }

    // --- [ ktxVulkanDeviceInfo_Create ] ---

    /** {@code ktxVulkanDeviceInfo * ktxVulkanDeviceInfo_Create(VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator)} */
    public static @Nullable @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo ktxVulkanDeviceInfo_Create(VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, @NativeType("VkCommandPool") long cmdPool, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        var __result = $.VulkanDeviceInfo_Create(physicalDevice.address(), device.address(), queue.address(), cmdPool, memAddressSafe(pAllocator));
        return ktxVulkanDeviceInfo.createSafe(__result);
    }

    // --- [ ktxVulkanDeviceInfo_Construct ] ---

    /** {@code KTX_error_code ktxVulkanDeviceInfo_Construct(ktxVulkanDeviceInfo * This, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator)} */
    public static @NativeType("KTX_error_code") int ktxVulkanDeviceInfo_Construct(@NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo This, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, @NativeType("VkCommandPool") long cmdPool, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator) {
        return $.VulkanDeviceInfo_Construct(This.address(), physicalDevice.address(), device.address(), queue.address(), cmdPool, memAddressSafe(pAllocator));
    }

    // --- [ ktxVulkanDeviceInfo_ConstructEx ] ---

    /** {@code KTX_error_code ktxVulkanDeviceInfo_ConstructEx(ktxVulkanDeviceInfo * This, VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator, ktxVulkanFunctions const * pFunctions)} */
    public static int nktxVulkanDeviceInfo_ConstructEx(long This, long instance, long physicalDevice, long device, long queue, long cmdPool, long pAllocator, long pFunctions) {
        if (CHECKS) {
            ktxVulkanFunctions.validate(pFunctions);
        }
        return $.VulkanDeviceInfo_ConstructEx(This, instance, physicalDevice, device, queue, cmdPool, pAllocator, pFunctions);
    }

    /** {@code KTX_error_code ktxVulkanDeviceInfo_ConstructEx(ktxVulkanDeviceInfo * This, VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, VkCommandPool cmdPool, VkAllocationCallbacks const * pAllocator, ktxVulkanFunctions const * pFunctions)} */
    public static @NativeType("KTX_error_code") int ktxVulkanDeviceInfo_ConstructEx(@NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo This, VkInstance instance, VkPhysicalDevice physicalDevice, VkDevice device, VkQueue queue, @NativeType("VkCommandPool") long cmdPool, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks pAllocator, @NativeType("ktxVulkanFunctions const *") ktxVulkanFunctions pFunctions) {
        return nktxVulkanDeviceInfo_ConstructEx(This.address(), instance.address(), physicalDevice.address(), device.address(), queue.address(), cmdPool, memAddressSafe(pAllocator), pFunctions.address());
    }

    // --- [ ktxVulkanDeviceInfo_Destruct ] ---

    /** {@code void ktxVulkanDeviceInfo_Destruct(ktxVulkanDeviceInfo * This)} */
    public static void ktxVulkanDeviceInfo_Destruct(@NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo This) {
        $.VulkanDeviceInfo_Destruct(This.address());
    }

    // --- [ ktxVulkanDeviceInfo_Destroy ] ---

    /** {@code void ktxVulkanDeviceInfo_Destroy(ktxVulkanDeviceInfo * This)} */
    public static void ktxVulkanDeviceInfo_Destroy(@NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo This) {
        $.VulkanDeviceInfo_Destroy(This.address());
    }

    // --- [ ktxTexture_VkUploadEx_WithSuballocator ] ---

    /** {@code KTX_error_code ktxTexture_VkUploadEx_WithSuballocator(ktxTexture * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout, ktxVulkanTexture_subAllocatorCallbacks * subAllocatorCallbacks)} */
    public static @NativeType("KTX_error_code") int ktxTexture_VkUploadEx_WithSuballocator(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout, @Nullable @NativeType("ktxVulkanTexture_subAllocatorCallbacks *") ktxVulkanTexture_subAllocatorCallbacks subAllocatorCallbacks) {
        return $.Texture_VkUploadEx_WithSuballocator(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout, memAddressSafe(subAllocatorCallbacks));
    }

    // --- [ ktxTexture_VkUploadEx ] ---

    /** {@code KTX_error_code ktxTexture_VkUploadEx(ktxTexture * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout)} */
    public static @NativeType("KTX_error_code") int ktxTexture_VkUploadEx(@NativeType("ktxTexture *") ktxTexture This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout) {
        return $.Texture_VkUploadEx(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout);
    }

    // --- [ ktxTexture_VkUpload ] ---

    /** {@code KTX_error_code ktxTexture_VkUpload(ktxTexture * texture, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture)} */
    public static @NativeType("KTX_error_code") int ktxTexture_VkUpload(@NativeType("ktxTexture *") ktxTexture texture, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture) {
        return $.Texture_VkUpload(texture.address(), vdi.address(), vkTexture.address());
    }

    // --- [ ktxTexture1_VkUploadEx_WithSuballocator ] ---

    /** {@code KTX_error_code ktxTexture1_VkUploadEx_WithSuballocator(ktxTexture1 * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout, ktxVulkanTexture_subAllocatorCallbacks * subAllocatorCallbacks)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_VkUploadEx_WithSuballocator(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout, @Nullable @NativeType("ktxVulkanTexture_subAllocatorCallbacks *") ktxVulkanTexture_subAllocatorCallbacks subAllocatorCallbacks) {
        return $.Texture1_VkUploadEx_WithSuballocator(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout, memAddressSafe(subAllocatorCallbacks));
    }

    // --- [ ktxTexture1_VkUploadEx ] ---

    /** {@code KTX_error_code ktxTexture1_VkUploadEx(ktxTexture1 * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_VkUploadEx(@NativeType("ktxTexture1 *") ktxTexture1 This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout) {
        return $.Texture1_VkUploadEx(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout);
    }

    // --- [ ktxTexture1_VkUpload ] ---

    /** {@code KTX_error_code ktxTexture1_VkUpload(ktxTexture1 * texture, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture)} */
    public static @NativeType("KTX_error_code") int ktxTexture1_VkUpload(@NativeType("ktxTexture1 *") ktxTexture1 texture, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture) {
        return $.Texture1_VkUpload(texture.address(), vdi.address(), vkTexture.address());
    }

    // --- [ ktxTexture2_VkUploadEx_WithSuballocator ] ---

    /** {@code KTX_error_code ktxTexture2_VkUploadEx_WithSuballocator(ktxTexture2 * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout, ktxVulkanTexture_subAllocatorCallbacks * subAllocatorCallbacks)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_VkUploadEx_WithSuballocator(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout, @Nullable @NativeType("ktxVulkanTexture_subAllocatorCallbacks *") ktxVulkanTexture_subAllocatorCallbacks subAllocatorCallbacks) {
        return $.Texture2_VkUploadEx_WithSuballocator(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout, memAddressSafe(subAllocatorCallbacks));
    }

    // --- [ ktxTexture2_VkUploadEx ] ---

    /** {@code KTX_error_code ktxTexture2_VkUploadEx(ktxTexture2 * This, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture, VkImageTiling tiling, VkImageUsageFlags usageFlags, VkImageLayout finalLayout)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_VkUploadEx(@NativeType("ktxTexture2 *") ktxTexture2 This, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture, @NativeType("VkImageTiling") int tiling, @NativeType("VkImageUsageFlags") int usageFlags, @NativeType("VkImageLayout") int finalLayout) {
        return $.Texture2_VkUploadEx(This.address(), vdi.address(), vkTexture.address(), tiling, usageFlags, finalLayout);
    }

    // --- [ ktxTexture2_VkUpload ] ---

    /** {@code KTX_error_code ktxTexture2_VkUpload(ktxTexture2 * texture, ktxVulkanDeviceInfo * vdi, ktxVulkanTexture * vkTexture)} */
    public static @NativeType("KTX_error_code") int ktxTexture2_VkUpload(@NativeType("ktxTexture2 *") ktxTexture2 texture, @NativeType("ktxVulkanDeviceInfo *") ktxVulkanDeviceInfo vdi, @NativeType("ktxVulkanTexture *") ktxVulkanTexture vkTexture) {
        return $.Texture2_VkUpload(texture.address(), vdi.address(), vkTexture.address());
    }

    // --- [ ktxTexture_GetVkFormat ] ---

    /** {@code VkFormat ktxTexture_GetVkFormat(ktxTexture * This)} */
    public static @NativeType("VkFormat") int ktxTexture_GetVkFormat(@NativeType("ktxTexture *") ktxTexture This) {
        return $.Texture_GetVkFormat(This.address());
    }

    // --- [ ktxTexture1_GetVkFormat ] ---

    /** {@code VkFormat ktxTexture1_GetVkFormat(ktxTexture1 * This)} */
    public static @NativeType("VkFormat") int ktxTexture1_GetVkFormat(@NativeType("ktxTexture1 *") ktxTexture1 This) {
        return $.Texture1_GetVkFormat(This.address());
    }

    // --- [ ktxTexture2_GetVkFormat ] ---

    /** {@code VkFormat ktxTexture2_GetVkFormat(ktxTexture2 * This)} */
    public static @NativeType("VkFormat") int ktxTexture2_GetVkFormat(@NativeType("ktxTexture2 *") ktxTexture2 This) {
        return $.Texture2_GetVkFormat(This.address());
    }

}