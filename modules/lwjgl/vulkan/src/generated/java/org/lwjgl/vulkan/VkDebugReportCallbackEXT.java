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

/** Callback function: {@link #invoke PFN_vkDebugReportCallbackEXT} */
@FunctionalInterface
@NativeType("PFN_vkDebugReportCallbackEXT")
public interface VkDebugReportCallbackEXT extends Callback {

    UpcallBinder<VkDebugReportCallbackEXT> $ = ffmUpcall(VkDebugReportCallbackEXT.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkDebugReportCallbackEXT> binder() { return $; }

    /** Creates a {@code VkDebugReportCallbackEXT} instance from the specified function pointer. */
    static VkDebugReportCallbackEXT create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkDebugReportCallbackEXT createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkDebugReportCallbackEXT} instance that delegates to the specified callback. */
    static VkDebugReportCallbackEXT create(VkDebugReportCallbackEXT instance) { return $.container(instance, instance.address()); }

    /** {@code VkBool32 (* PFN_vkDebugReportCallbackEXT) (VkDebugReportFlagsEXT flags, VkDebugReportObjectTypeEXT objectType, uint64_t object, size_t location, int32_t messageCode, char const * pLayerPrefix, char const * pMessage, void * pUserData)} */
    @NativeType("VkBool32") int invoke(@NativeType("VkDebugReportFlagsEXT") int flags, @NativeType("VkDebugReportObjectTypeEXT") int objectType, @NativeType("uint64_t") long object, @FFMPointer @NativeType("size_t") long location, @NativeType("int32_t") int messageCode, @FFMPointer @NativeType("char const *") long pLayerPrefix, @FFMPointer @NativeType("char const *") long pMessage, @FFMPointer @NativeType("void *") long pUserData);

    /**
     * Converts the specified {@link VkDebugReportCallbackEXT} argument to a String.
     *
     * <p>This method may only be used inside a {@code VkDebugReportCallbackEXT} invocation.</p>
     *
     * @param string the argument to decode
     *
     * @return the message as a String
     */
    public static String getString(long string) {
        return memUTF8(string);
    }

}