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
@NativeType("int (*) (void *, size_t)")
public interface rpmalloc_interface_memory_commit extends Callback {

    UpcallBinder<rpmalloc_interface_memory_commit> $ = ffmUpcall(rpmalloc_interface_memory_commit.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_memory_commit> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_memory_commit} instance from the specified function pointer. */
    static rpmalloc_interface_memory_commit create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_memory_commit createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_memory_commit} instance that delegates to the specified callback. */
    static rpmalloc_interface_memory_commit create(rpmalloc_interface_memory_commit instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * address, size_t size)} */
    int invoke(@FFMPointer @NativeType("void *") long address, @FFMPointer @NativeType("size_t") long size);

}