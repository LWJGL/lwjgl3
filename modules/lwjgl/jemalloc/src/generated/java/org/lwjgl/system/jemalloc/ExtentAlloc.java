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

/** Callback function: {@link #invoke extent_alloc_t} */
@FunctionalInterface
@NativeType("extent_alloc_t")
public interface ExtentAlloc extends Callback {

    UpcallBinder<ExtentAlloc> $ = ffmUpcall(ExtentAlloc.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ExtentAlloc> binder() { return $; }

    /** Creates a {@code ExtentAlloc} instance from the specified function pointer. */
    static ExtentAlloc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ExtentAlloc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ExtentAlloc} instance that delegates to the specified callback. */
    static ExtentAlloc create(ExtentAlloc instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* extent_alloc_t) (extent_hooks_t * extent_hooks, void * new_addr, size_t size, size_t alignment, bool * zero, bool * commit, unsigned int arena_ind)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("extent_hooks_t *") long extent_hooks, @FFMPointer @NativeType("void *") long new_addr, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long alignment, @FFMPointer @NativeType("bool *") long zero, @FFMPointer @NativeType("bool *") long commit, @NativeType("unsigned int") int arena_ind);

}