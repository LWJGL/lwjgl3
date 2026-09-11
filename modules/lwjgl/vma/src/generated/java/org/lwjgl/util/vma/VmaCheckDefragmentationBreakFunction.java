/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.vma;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFN_vmaCheckDefragmentationBreakFunction} */
@FunctionalInterface
@NativeType("PFN_vmaCheckDefragmentationBreakFunction")
public interface VmaCheckDefragmentationBreakFunction extends Callback {

    UpcallBinder<VmaCheckDefragmentationBreakFunction> $ = ffmUpcall(VmaCheckDefragmentationBreakFunction.class, Vma.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<VmaCheckDefragmentationBreakFunction> binder() { return $; }

    /** Creates a {@code VmaCheckDefragmentationBreakFunction} instance from the specified function pointer. */
    static VmaCheckDefragmentationBreakFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable VmaCheckDefragmentationBreakFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code VmaCheckDefragmentationBreakFunction} instance that delegates to the specified callback. */
    static VmaCheckDefragmentationBreakFunction create(VmaCheckDefragmentationBreakFunction instance) { return $.container(instance, instance.address()); }

    /** {@code VkBool32 (* PFN_vmaCheckDefragmentationBreakFunction) (void * pUserData)} */
    @NativeType("VkBool32") int invoke(@FFMPointer @NativeType("void *") long pUserData);

}