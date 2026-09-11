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
@NativeType("void (*) (char const *)")
public interface rpmalloc_interface_error_callback extends Callback {

    UpcallBinder<rpmalloc_interface_error_callback> $ = ffmUpcall(rpmalloc_interface_error_callback.class, RPmalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<rpmalloc_interface_error_callback> binder() { return $; }

    /** Creates a {@code rpmalloc_interface_error_callback} instance from the specified function pointer. */
    static rpmalloc_interface_error_callback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable rpmalloc_interface_error_callback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code rpmalloc_interface_error_callback} instance that delegates to the specified callback. */
    static rpmalloc_interface_error_callback create(rpmalloc_interface_error_callback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (char const * message)} */
    void invoke(@FFMPointer @NativeType("char const *") long message);

}