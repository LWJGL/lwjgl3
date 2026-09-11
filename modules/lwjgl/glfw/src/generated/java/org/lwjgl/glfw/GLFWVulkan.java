/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.glfw;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;
import org.lwjgl.vulkan.*;

import static org.lwjgl.system.APIUtil.*;
import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class GLFWVulkan {

    public static final Binding $ = ffmGenerate(Binding.class, GLFW.LIBRARY_CONFIG);

    @FFMPrefix("glfw")
    public interface Binding {
        void InitVulkanLoader(@FFMNullable @FFMPointer long loader);
        @FFMBooleanInt boolean VulkanSupported();
        @FFMPointer long GetRequiredInstanceExtensions(@FFMPointer long count);
        @FFMPointer long GetInstanceProcAddress(@FFMNullable @FFMPointer long instance, @FFMPointer long procname);
        @FFMBooleanInt boolean GetPhysicalDevicePresentationSupport(@FFMPointer long instance, @FFMPointer long device, @FFMUnsigned int queuefamily);
        int CreateWindowSurface(@FFMPointer long instance, @FFMPointer long window, @FFMNullable @FFMPointer long allocator, @FFMPointer long surface);
    }

    static {
        if (Platform.get() == Platform.MACOSX) {
            setPath(VK.getFunctionProvider());
        }
    }

    protected GLFWVulkan() {
        throw new UnsupportedOperationException();
    }

    // --- [ glfwInitVulkanLoader ] ---

    /** {@code void glfwInitVulkanLoader(PFN_vkGetInstanceProcAddr loader)} */
    public static void glfwInitVulkanLoader(@NativeType("PFN_vkGetInstanceProcAddr") long loader) {
        $.InitVulkanLoader(loader);
    }

    // --- [ glfwVulkanSupported ] ---

    /** {@code int glfwVulkanSupported(void)} */
    public static @NativeType("int") boolean glfwVulkanSupported() {
        return $.VulkanSupported();
    }

    // --- [ glfwGetRequiredInstanceExtensions ] ---

    /** {@code char const ** glfwGetRequiredInstanceExtensions(uint32_t * count)} */
    public static @Nullable @NativeType("char const **") PointerBuffer glfwGetRequiredInstanceExtensions() {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        var count = stack.callocInt(1);
        try {
            var __result = $.GetRequiredInstanceExtensions(memAddress(count));
            return memPointerBufferSafe(__result, count.get(0));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetInstanceProcAddress ] ---

    /** {@code GLFWvkproc glfwGetInstanceProcAddress(VkInstance instance, char const * procname)} */
    public static @NativeType("GLFWvkproc") long glfwGetInstanceProcAddress(@Nullable VkInstance instance, @NativeType("char const *") ByteBuffer procname) {
        if (CHECKS) {
            checkNT1(procname);
        }
        return $.GetInstanceProcAddress(memAddressSafe(instance), memAddress(procname));
    }

    /** {@code GLFWvkproc glfwGetInstanceProcAddress(VkInstance instance, char const * procname)} */
    public static @NativeType("GLFWvkproc") long glfwGetInstanceProcAddress(@Nullable VkInstance instance, @NativeType("char const *") CharSequence procname) {
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nASCII(procname, true);
            var procnameEncoded = stack.getPointerAddress();
            return $.GetInstanceProcAddress(memAddressSafe(instance), procnameEncoded);
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ glfwGetPhysicalDevicePresentationSupport ] ---

    /** {@code int glfwGetPhysicalDevicePresentationSupport(VkInstance instance, VkPhysicalDevice device, uint32_t queuefamily)} */
    public static @NativeType("int") boolean glfwGetPhysicalDevicePresentationSupport(VkInstance instance, VkPhysicalDevice device, @NativeType("uint32_t") int queuefamily) {
        return $.GetPhysicalDevicePresentationSupport(instance.address(), device.address(), queuefamily);
    }

    // --- [ glfwCreateWindowSurface ] ---

    /** {@code VkResult glfwCreateWindowSurface(VkInstance instance, GLFWwindow * window, VkAllocationCallbacks const * allocator, VkSurfaceKHR * surface)} */
    public static @NativeType("VkResult") int glfwCreateWindowSurface(VkInstance instance, @NativeType("GLFWwindow *") long window, @Nullable @NativeType("VkAllocationCallbacks const *") VkAllocationCallbacks allocator, @NativeType("VkSurfaceKHR *") LongBuffer surface) {
        if (CHECKS) {
            check(surface, 1);
        }
        return $.CreateWindowSurface(instance.address(), window, memAddressSafe(allocator), memAddress(surface));
    }

    /**
     * Calls {@link #setPath(String)} with the path of the specified {@link SharedLibrary}.
     * 
     * <p>Example usage: {@code GLFWVulkan.setPath(VK.getFunctionProvider());}</p> 
     *
     * @param sharedLibrary a {@code FunctionProvider} instance that will be cast to {@code SharedLibrary}
     */
    public static void setPath(FunctionProvider sharedLibrary) {
        if (!(sharedLibrary instanceof SharedLibrary library)) {
            apiLog("GLFW Vulkan path override not set: function provider is not a shared library.");
            return;
        }

        var path = library.getPath();
        if (path == null) {
            apiLog("GLFW Vulkan path override not set: Could not resolve the shared library path.");
            return;
        }

        setPath(path);
    }

    /**
     * Overrides the Vulkan shared library that GLFW loads internally.
     *
     * <p>This is useful when there's a mismatch between the shared libraries loaded by LWJGL and GLFW.</p>
     *
     * <p>This method must be called before GLFW initializes Vulkan. The override is available only in the default GLFW build bundled with LWJGL. Using the
     * override with a custom GLFW build will produce a warning in {@code DEBUG} mode (but not an error).</p>
     *
     * @param path the Vulkan shared library path, or {@code null} to remove the override.
     */
    public static void setPath(@Nullable String path) {
        long override = GLFW.getLibrary().getFunctionAddress("_glfw_vulkan_library");
        if (override == NULL) {
            apiLog("GLFW Vulkan path override not set: Could not resolve override symbol.");
            return;
        }

        long a = memGetAddress(override);
        if (a != NULL) {
            getAllocator().free(a);
            a = NULL;
        }

        if (path != null) {
            int length = memLengthUTF8(path, true);

            a = getAllocator().malloc(length);
            memUTF8(path, true, memByteBuffer(a, length));
        }

        memPutAddress(override, a);
    }

}