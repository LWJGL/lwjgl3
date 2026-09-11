/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.spng;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke spng_malloc_fn} */
@FunctionalInterface
@NativeType("spng_malloc_fn")
public interface spng_malloc_fn extends Callback {

    UpcallBinder<spng_malloc_fn> $ = ffmUpcall(spng_malloc_fn.class, SPNG.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<spng_malloc_fn> binder() { return $; }

    /** Creates a {@code spng_malloc_fn} instance from the specified function pointer. */
    static spng_malloc_fn create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable spng_malloc_fn createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code spng_malloc_fn} instance that delegates to the specified callback. */
    static spng_malloc_fn create(spng_malloc_fn instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* spng_malloc_fn) (size_t size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("size_t") long size);

}