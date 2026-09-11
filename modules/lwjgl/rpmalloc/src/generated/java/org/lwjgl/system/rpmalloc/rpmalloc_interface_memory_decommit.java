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
public interface rpmalloc_interface_memory_decommit extends Callback {

    UpcallBinder<rpmalloc_interface_memory_decommit> $ = ffmUpcall(rpmalloc_interface_memory_decommit.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_memory_decommit> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_memory_decommit} instance from the specified function pointer. */
    static rpmalloc_interface_memory_decommit create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_memory_decommit createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_memory_decommit} instance that delegates to the specified callback. */
    static rpmalloc_interface_memory_decommit create(rpmalloc_interface_memory_decommit instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * address, size_t size)} */
    int invoke(@FFMPointer @NativeType("void *") long address, @FFMPointer @NativeType("size_t") long size);

}