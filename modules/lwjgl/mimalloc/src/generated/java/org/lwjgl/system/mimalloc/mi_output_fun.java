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

/** Callback function: {@link #invoke mi_output_fun} */
@FunctionalInterface
@NativeType("mi_output_fun")
public interface mi_output_fun extends Callback {

    UpcallBinder<mi_output_fun> $ = ffmUpcall(mi_output_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_output_fun> binder() { return $; }

    /** Creates a {@code mi_output_fun} instance from the specified function pointer. */
    static mi_output_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_output_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_output_fun} instance that delegates to the specified callback. */
    static mi_output_fun create(mi_output_fun instance) { return $.container(instance, instance.address()); }

    /** {@code void (* mi_output_fun) (char const * msg, void * arg)} */
    void invoke(@FFMPointer @NativeType("char const *") long msg, @FFMPointer @NativeType("void *") long arg);

}