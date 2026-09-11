/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.remotery;

import org.jspecify.annotations.*;

import java.nio.*;

import org.lwjgl.*;
import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.Checks.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

public class RemoteryVulkan {

    public static final Binding $ = ffmGenerate(Binding.class, Remotery.LIBRARY_CONFIG);

    @FFMPrefix("rmt_")
    public interface Binding {
        @FFMName("_rmt_BindVulkan")
        int BindVulkan(@FFMPointer long instance, @FFMPointer long physical_device, @FFMPointer long device, @FFMPointer long queue, @FFMPointer long funcs, @FFMPointer long out_bind);
        @FFMName("_rmt_UnbindVulkan")
        void UnbindVulkan(@FFMPointer long bind);
        @FFMName("_rmt_BeginVulkanSample")
        void BeginVulkanSample(@FFMPointer long bind, @FFMPointer long command_buffer, @FFMPointer long name, @FFMNullable @FFMPointer long hash_cache);
        @FFMName("_rmt_EndVulkanSample")
        void EndVulkanSample();
    }

    protected RemoteryVulkan() {
        throw new UnsupportedOperationException();
    }

    // --- [ rmt_BindVulkan ] ---

    /** {@code rmtError rmt_BindVulkan(VkInstance instance, VkPhysicalDevice physical_device, VkDevice device, VkQueue queue, rmtVulkanFunctions const * funcs, rmtVulkanBind ** out_bind)} */
    public static int nrmt_BindVulkan(long instance, long physical_device, long device, long queue, long funcs, long out_bind) {
        if (CHECKS) {
            RMTVulkanFunctions.validate(funcs);
        }
        return $.BindVulkan(instance, physical_device, device, queue, funcs, out_bind);
    }

    /** {@code rmtError rmt_BindVulkan(VkInstance instance, VkPhysicalDevice physical_device, VkDevice device, VkQueue queue, rmtVulkanFunctions const * funcs, rmtVulkanBind ** out_bind)} */
    public static @NativeType("rmtError") int rmt_BindVulkan(@NativeType("VkInstance") long instance, @NativeType("VkPhysicalDevice") long physical_device, @NativeType("VkDevice") long device, @NativeType("VkQueue") long queue, @NativeType("rmtVulkanFunctions const *") RMTVulkanFunctions funcs, @NativeType("rmtVulkanBind **") PointerBuffer out_bind) {
        if (CHECKS) {
            check(out_bind, 1);
        }
        return nrmt_BindVulkan(instance, physical_device, device, queue, funcs.address(), memAddress(out_bind));
    }

    // --- [ rmt_UnbindVulkan ] ---

    /** {@code void rmt_UnbindVulkan(rmtVulkanBind * bind)} */
    public static void rmt_UnbindVulkan(@NativeType("rmtVulkanBind *") RMTVulkanBind bind) {
        $.UnbindVulkan(bind.address());
    }

    // --- [ rmt_BeginVulkanSample ] ---

    /** {@code void rmt_BeginVulkanSample(rmtVulkanBind * bind, VkCommandBuffer command_buffer, rmtPStr name, rmtU32 * hash_cache)} */
    public static void rmt_BeginVulkanSample(@NativeType("rmtVulkanBind *") RMTVulkanBind bind, @NativeType("VkCommandBuffer") long command_buffer, @NativeType("rmtPStr") ByteBuffer name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkNT1(name);
            checkSafe(hash_cache, 1);
        }
        $.BeginVulkanSample(bind.address(), command_buffer, memAddress(name), memAddressSafe(hash_cache));
    }

    /** {@code void rmt_BeginVulkanSample(rmtVulkanBind * bind, VkCommandBuffer command_buffer, rmtPStr name, rmtU32 * hash_cache)} */
    public static void rmt_BeginVulkanSample(@NativeType("rmtVulkanBind *") RMTVulkanBind bind, @NativeType("VkCommandBuffer") long command_buffer, @NativeType("rmtPStr") CharSequence name, @Nullable @NativeType("rmtU32 *") IntBuffer hash_cache) {
        if (CHECKS) {
            checkSafe(hash_cache, 1);
        }
        var stack = stackGet();
        var stackPointer = stack.getPointer();
        try {
            stack.nUTF8(name, true);
            var nameEncoded = stack.getPointerAddress();
            $.BeginVulkanSample(bind.address(), command_buffer, nameEncoded, memAddressSafe(hash_cache));
        } finally {
            stack.setPointer(stackPointer);
        }
    }

    // --- [ rmt_EndVulkanSample ] ---

    /** {@code void rmt_EndVulkanSample(void)} */
    public static void rmt_EndVulkanSample() {
        $.EndVulkanSample();
    }

}