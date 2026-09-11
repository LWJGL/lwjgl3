/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.vulkan;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFN_vkDebugUtilsMessengerCallbackEXT} */
@FunctionalInterface
@NativeType("PFN_vkDebugUtilsMessengerCallbackEXT")
public interface VkDebugUtilsMessengerCallbackEXT extends Callback {

    UpcallBinder<VkDebugUtilsMessengerCallbackEXT> $ = ffmUpcall(VkDebugUtilsMessengerCallbackEXT.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkDebugUtilsMessengerCallbackEXT> binder() { return $; }

    /** Creates a {@code VkDebugUtilsMessengerCallbackEXT} instance from the specified function pointer. */
    static VkDebugUtilsMessengerCallbackEXT create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkDebugUtilsMessengerCallbackEXT createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkDebugUtilsMessengerCallbackEXT} instance that delegates to the specified callback. */
    static VkDebugUtilsMessengerCallbackEXT create(VkDebugUtilsMessengerCallbackEXT instance) { return $.container(instance, instance.address()); }

    /** {@code VkBool32 (* PFN_vkDebugUtilsMessengerCallbackEXT) (VkDebugUtilsMessageSeverityFlagBitsEXT messageSeverity, VkDebugUtilsMessageTypeFlagsEXT messageTypes, VkDebugUtilsMessengerCallbackDataEXT const * pCallbackData, void * pUserData)} */
    @NativeType("VkBool32") int invoke(@NativeType("VkDebugUtilsMessageSeverityFlagBitsEXT") int messageSeverity, @NativeType("VkDebugUtilsMessageTypeFlagsEXT") int messageTypes, @FFMPointer @NativeType("VkDebugUtilsMessengerCallbackDataEXT const *") long pCallbackData, @FFMPointer @NativeType("void *") long pUserData);

}