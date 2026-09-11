/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class SDLVulkan {

    public static final Binding $ = ffmGenerate(Binding.class, SDL.LIBRARY_CONFIG);

    @FFMPrefix("SDL_")
    public interface Binding {
        boolean Vulkan_LoadLibrary(@FFMNullable @FFMPointer long path);
        @FFMPointer long Vulkan_GetVkGetInstanceProcAddr();
        void Vulkan_UnloadLibrary();
        @FFMPointer long Vulkan_GetInstanceExtensions(@FFMPointer long count);
        boolean Vulkan_CreateSurface(@FFMPointer long window, @FFMPointer long instance, @FFMNullable @FFMPointer long allocator, @FFMPointer long surface);
        void Vulkan_DestroySurface(@FFMPointer long instance, long surface, @FFMNullable @FFMPointer long allocator);
        boolean Vulkan_GetPresentationSupport(@FFMPointer long instance, @FFMPointer long physicalDevice, @FFMUnsigned int queueFamilyIndex);
    }

    protected SDLVulkan() {
        throw new UnsupportedOperationException();
    }

    // --- [ SDL_Vulkan_LoadLibrary ] ---

    /** {@code bool SDL_Vulkan_LoadLibrary(char const * path)} */
    public static @NativeType("bool") boolean SDL_Vulkan_LoadLibrary(@Nullable @NativeType("char const *") ByteBuffer path) {
        if (CHECKS) {
            checkNT1Safe(path);
        }
        return $.Vulkan_LoadLibrary(memAddressSafe(path));
    }

    /** {@code bool SDL_Vulkan_LoadLibrary(char const * path)} */
    public static @NativeType("bool") boolean SDL_Vulkan_LoadLibrary(@Nullable @NativeType("char const *") CharSequence path) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8Safe(path, true);
            var pathEncoded = path == null ? NULL : stack.getPointerAddress();
            return $.Vulkan_LoadLibrary(pathEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_Vulkan_GetVkGetInstanceProcAddr ] ---

    /** {@code SDL_FunctionPointer SDL_Vulkan_GetVkGetInstanceProcAddr(void)} */
    public static @NativeType("SDL_FunctionPointer") long SDL_Vulkan_GetVkGetInstanceProcAddr() {
        return $.Vulkan_GetVkGetInstanceProcAddr();
    }

    // --- [ SDL_Vulkan_UnloadLibrary ] ---

    /** {@code void SDL_Vulkan_UnloadLibrary(void)} */
    public static void SDL_Vulkan_UnloadLibrary() {
        $.Vulkan_UnloadLibrary();
    }

    // --- [ SDL_Vulkan_GetInstanceExtensions ] ---

    /** {@code char const * const * SDL_Vulkan_GetInstanceExtensions(Uint32 * count)} */
    public static @Nullable @NativeType("char const * const *") PointerBuffer SDL_Vulkan_GetInstanceExtensions() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.Vulkan_GetInstanceExtensions(memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ SDL_Vulkan_CreateSurface ] ---

    /** {@code bool SDL_Vulkan_CreateSurface(SDL_Window * window, VkInstance instance, VkAllocationCallbacks const * allocator, VkSurfaceKHR * surface)} */
    public static @NativeType("bool") boolean SDL_Vulkan_CreateSurface(@NativeType("SDL_Window *") long window, VkInstance instance, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks allocator, @NativeType("VkSurfaceKHR *") LongBuffer surface) {
        if (CHECKS) {
            check(surface, 1);
        }
        return $.Vulkan_CreateSurface(window, instance.address(), memAddressSafe(allocator), memAddress(surface));
    }

    // --- [ SDL_Vulkan_DestroySurface ] ---

    /** {@code void SDL_Vulkan_DestroySurface(VkInstance instance, VkSurfaceKHR surface, VkAllocationCallbacks const * allocator)} */
    public static void SDL_Vulkan_DestroySurface(VkInstance instance, @NativeType("VkSurfaceKHR") long surface, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks allocator) {
        $.Vulkan_DestroySurface(instance.address(), surface, memAddressSafe(allocator));
    }

    // --- [ SDL_Vulkan_GetPresentationSupport ] ---

    /** {@code bool SDL_Vulkan_GetPresentationSupport(VkInstance instance, VkPhysicalDevice physicalDevice, Uint32 queueFamilyIndex)} */
    public static @NativeType("bool") boolean SDL_Vulkan_GetPresentationSupport(VkInstance instance, VkPhysicalDevice physicalDevice, @NativeType("Uint32") int queueFamilyIndex) {
        return $.Vulkan_GetPresentationSupport(instance.address(), physicalDevice.address(), queueFamilyIndex);
    }

}