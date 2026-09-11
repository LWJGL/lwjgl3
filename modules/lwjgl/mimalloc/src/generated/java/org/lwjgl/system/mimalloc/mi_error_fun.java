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

/** Callback function: {@link #invoke mi_error_fun} */
@FunctionalInterface
@NativeType("mi_error_fun")
public interface mi_error_fun extends Callback {

    UpcallBinder<mi_error_fun> $ = ffmUpcall(mi_error_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_error_fun> binder() { return $; }

    /** Creates a {@code mi_error_fun} instance from the specified function pointer. */
    static mi_error_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_error_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_error_fun} instance that delegates to the specified callback. */
    static mi_error_fun create(mi_error_fun instance) { return $.container(instance, instance.address()); }

    /** {@code void (* mi_error_fun) (int err, void * arg)} */
    void invoke(int err, @FFMPointer @NativeType("void *") long arg);

}