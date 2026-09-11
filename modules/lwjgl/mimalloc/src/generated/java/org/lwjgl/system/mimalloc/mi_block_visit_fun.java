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

/** Callback function: {@link #invoke mi_block_visit_fun} */
@FunctionalInterface
@NativeType("mi_block_visit_fun")
public interface mi_block_visit_fun extends Callback {

    UpcallBinder<mi_block_visit_fun> $ = ffmUpcall(mi_block_visit_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_block_visit_fun> binder() { return $; }

    /** Creates a {@code mi_block_visit_fun} instance from the specified function pointer. */
    static mi_block_visit_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_block_visit_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_block_visit_fun} instance that delegates to the specified callback. */
    static mi_block_visit_fun create(mi_block_visit_fun instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* mi_block_visit_fun) (mi_heap_t const * heap, mi_heap_area_t const * area, void * block, size_t block_size, void * arg)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("mi_heap_t const *") long heap, @FFMPointer @NativeType("mi_heap_area_t const *") long area, @FFMPointer @NativeType("void *") long block, @FFMPointer @NativeType("size_t") long block_size, @FFMPointer @NativeType("void *") long arg);

}