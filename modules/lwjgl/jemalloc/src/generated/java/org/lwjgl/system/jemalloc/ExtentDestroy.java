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

/** Callback function: {@link #invoke extent_destroy_t} */
@FunctionalInterface
@NativeType("extent_destroy_t")
public interface ExtentDestroy extends Callback {

    UpcallBinder<ExtentDestroy> $ = ffmUpcall(ExtentDestroy.class, JEmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ExtentDestroy> binder() { return $; }

    /** Creates a {@code ExtentDestroy} instance from the specified function pointer. */
    static ExtentDestroy create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ExtentDestroy createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ExtentDestroy} instance that delegates to the specified callback. */
    static ExtentDestroy create(ExtentDestroy instance) { return $.container(instance, instance.address()); }

    /** {@code void (* extent_destroy_t) (extent_hooks_t * extent_hooks, void * addr, size_t size, bool committed, unsigned int arena_ind)} */
    void invoke(@FFMPointer @NativeType("extent_hooks_t *") long extent_hooks, @FFMPointer @NativeType("void *") long addr, @FFMPointer @NativeType("size_t") long size, @NativeType("bool") boolean committed, @NativeType("unsigned int") int arena_ind);

}