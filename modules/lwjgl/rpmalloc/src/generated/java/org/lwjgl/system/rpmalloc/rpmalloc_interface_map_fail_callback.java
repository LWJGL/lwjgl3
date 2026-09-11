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
@NativeType("int (*) (size_t)")
public interface rpmalloc_interface_map_fail_callback extends Callback {

    UpcallBinder<rpmalloc_interface_map_fail_callback> $ = ffmUpcall(rpmalloc_interface_map_fail_callback.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_map_fail_callback> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_map_fail_callback} instance from the specified function pointer. */
    static rpmalloc_interface_map_fail_callback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_map_fail_callback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_map_fail_callback} instance that delegates to the specified callback. */
    static rpmalloc_interface_map_fail_callback create(rpmalloc_interface_map_fail_callback instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (size_t size)} */
    int invoke(@FFMPointer @NativeType("size_t") long size);

}