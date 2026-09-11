/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.jemalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke extent_merge_t} */
@FunctionalInterface
@NativeType("extent_merge_t")
public interface ExtentMerge extends Callback {

    UpcallBinder<ExtentMerge> $ = ffmUpcall(ExtentMerge.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ExtentMerge> binder() { return $; }

    /** Creates a {@code ExtentMerge} instance from the specified function pointer. */
    static ExtentMerge create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ExtentMerge createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ExtentMerge} instance that delegates to the specified callback. */
    static ExtentMerge create(ExtentMerge instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* extent_merge_t) (extent_hooks_t * extent_hooks, void * addr_a, size_t size_a, void * addr_b, size_t size_b, bool committed, unsigned int arena_ind)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("extent_hooks_t *") long extent_hooks, @FFMPointer @NativeType("void *") long addr_a, @FFMPointer @NativeType("size_t") long size_a, @FFMPointer @NativeType("void *") long addr_b, @FFMPointer @NativeType("size_t") long size_b, @NativeType("bool") boolean committed, @NativeType("unsigned int") int arena_ind);

}