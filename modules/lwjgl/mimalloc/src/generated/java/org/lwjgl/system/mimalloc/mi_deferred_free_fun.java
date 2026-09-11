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

/** Callback function: {@link #invoke mi_deferred_free_fun} */
@FunctionalInterface
@NativeType("mi_deferred_free_fun")
public interface mi_deferred_free_fun extends Callback {

    UpcallBinder<mi_deferred_free_fun> $ = ffmUpcall(mi_deferred_free_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_deferred_free_fun> binder() { return $; }

    /** Creates a {@code mi_deferred_free_fun} instance from the specified function pointer. */
    static mi_deferred_free_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_deferred_free_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_deferred_free_fun} instance that delegates to the specified callback. */
    static mi_deferred_free_fun create(mi_deferred_free_fun instance) { return $.container(instance, instance.address()); }

    /** {@code void (* mi_deferred_free_fun) (bool force, unsigned long long heartbeat, void * arg)} */
    void invoke(@NativeType("bool") boolean force, @NativeType("unsigned long long") long heartbeat, @FFMPointer @NativeType("void *") long arg);

}