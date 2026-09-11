/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.system.rpmalloc;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void * (*) (size_t, size_t, size_t *, size_t *)")
public interface rpmalloc_interface_memory_map extends Callback {

    UpcallBinder<rpmalloc_interface_memory_map> $ = ffmUpcall(rpmalloc_interface_memory_map.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_memory_map> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_memory_map} instance from the specified function pointer. */
    static rpmalloc_interface_memory_map create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_memory_map createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_memory_map} instance that delegates to the specified callback. */
    static rpmalloc_interface_memory_map create(rpmalloc_interface_memory_map instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (size_t size, size_t alignment, size_t * offset, size_t * mapped_size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("size_t") long alignment, @FFMPointer @NativeType("size_t *") long offset, @FFMPointer @NativeType("size_t *") long mapped_size);

}