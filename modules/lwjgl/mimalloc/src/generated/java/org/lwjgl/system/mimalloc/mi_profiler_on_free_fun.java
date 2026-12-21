/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.mimalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke mi_profiler_on_free_fun} */
@FunctionalInterface
@NativeType("mi_profiler_on_free_fun")
public interface mi_profiler_on_free_fun extends Callback {

    UpcallBinder<mi_profiler_on_free_fun> $ = ffmUpcall(mi_profiler_on_free_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_profiler_on_free_fun> binder() { return $; }

    /** Creates a {@code mi_profiler_on_free_fun} instance from the specified function pointer. */
    static mi_profiler_on_free_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_profiler_on_free_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_profiler_on_free_fun} instance that delegates to the specified callback. */
    static mi_profiler_on_free_fun create(mi_profiler_on_free_fun instance) { return $.container(instance, instance.address()); }

    /** {@code void (* mi_profiler_on_free_fun) (mi_profiler_t * profiler, mi_profiler_sample_data_t * profiler_data, void * ptr, mi_heap_t * heap)} */
    void invoke(@FFMPointer @NativeType("mi_profiler_t *") long profiler, @FFMPointer @NativeType("mi_profiler_sample_data_t *") long profiler_data, @FFMPointer @NativeType("void *") long ptr, @FFMPointer @NativeType("mi_heap_t *") long heap);

}