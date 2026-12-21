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

/** Callback function: {@link #invoke mi_profiler_on_snapshot_fun} */
@FunctionalInterface
@NativeType("mi_profiler_on_snapshot_fun")
public interface mi_profiler_on_snapshot_fun extends Callback {

    UpcallBinder<mi_profiler_on_snapshot_fun> $ = ffmUpcall(mi_profiler_on_snapshot_fun.class, mimalloc.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<mi_profiler_on_snapshot_fun> binder() { return $; }

    /** Creates a {@code mi_profiler_on_snapshot_fun} instance from the specified function pointer. */
    static mi_profiler_on_snapshot_fun create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable mi_profiler_on_snapshot_fun createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code mi_profiler_on_snapshot_fun} instance that delegates to the specified callback. */
    static mi_profiler_on_snapshot_fun create(mi_profiler_on_snapshot_fun instance) { return $.container(instance, instance.address()); }

    /** {@code void (* mi_profiler_on_snapshot_fun) (mi_profiler_t * profiler)} */
    void invoke(@FFMPointer @NativeType("mi_profiler_t *") long profiler);

}