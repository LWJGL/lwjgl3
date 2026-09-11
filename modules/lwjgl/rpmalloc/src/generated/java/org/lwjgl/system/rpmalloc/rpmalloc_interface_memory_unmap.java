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
@NativeType("void (*) (void *, size_t, size_t)")
public interface rpmalloc_interface_memory_unmap extends Callback {

    UpcallBinder<rpmalloc_interface_memory_unmap> $ = ffmUpcall(rpmalloc_interface_memory_unmap.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_memory_unmap> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_memory_unmap} instance from the specified function pointer. */
    static rpmalloc_interface_memory_unmap create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_memory_unmap createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_memory_unmap} instance that delegates to the specified callback. */
    static rpmalloc_interface_memory_unmap create(rpmalloc_interface_memory_unmap instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * address, size_t offset, size_t mapped_size)} */
    void invoke(@FFMPointer @NativeType("void *") long address, @FFMPointer @NativeType("size_t") long offset, @FFMPointer @NativeType("size_t") long mapped_size);

}