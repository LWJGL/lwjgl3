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

/** Callback function: {@link #invoke PFN_vkFreeFunction} */
@FunctionalInterface
@NativeType("PFN_vkFreeFunction")
public interface VkFreeFunction extends Callback {

    UpcallBinder<VkFreeFunction> $ = ffmUpcall(VkFreeFunction.class, VK.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VkFreeFunction> binder() { return $; }

    /** Creates a {@code VkFreeFunction} instance from the specified function pointer. */
    static VkFreeFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VkFreeFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VkFreeFunction} instance that delegates to the specified callback. */
    static VkFreeFunction create(VkFreeFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* PFN_vkFreeFunction) (void * pUserData, void * pMemory)} */
    void invoke(@FFMPointer @NativeType("void *") long pUserData, @FFMPointer @NativeType("void *") long pMemory);

}