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

/** Callback function: {@link #invoke extent_split_t} */
@FunctionalInterface
@NativeType("extent_split_t")
public interface ExtentSplit extends Callback {

    UpcallBinder<ExtentSplit> $ = ffmUpcall(ExtentSplit.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ExtentSplit> binder() { return $; }

    /** Creates a {@code ExtentSplit} instance from the specified function pointer. */
    static ExtentSplit create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ExtentSplit createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ExtentSplit} instance that delegates to the specified callback. */
    static ExtentSplit create(ExtentSplit instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* extent_split_t) (extent_hooks_t * extent_hooks, void * addr, size_t size, size_t size_a, size_t size_b, bool committed, unsigned int arena_ind)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("extent_hooks_t *") long extent_hooks, @FFMPointer @NativeType("void *") long addr, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long size_a, @FFMPointer @NativeType("size_t") long size_b, @NativeType("bool") boolean committed, @NativeType("unsigned int") int arena_ind);

}