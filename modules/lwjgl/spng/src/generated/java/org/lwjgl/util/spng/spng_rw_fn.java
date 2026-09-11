/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.spng;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke spng_rw_fn *} */
@FunctionalInterface
@NativeType("spng_rw_fn *")
public interface spng_rw_fn extends Callback {

    UpcallBinder<spng_rw_fn> $ = ffmUpcall(spng_rw_fn.class, SPNG.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<spng_rw_fn> binder() { return $; }

    /** Creates a {@code spng_rw_fn} instance from the specified function pointer. */
    static spng_rw_fn create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable spng_rw_fn createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code spng_rw_fn} instance that delegates to the specified callback. */
    static spng_rw_fn create(spng_rw_fn instance) { return $.container(instance, instance.address()); }

    /** {@code int (* spng_rw_fn *) (spng_ctx * ctx, void * user, void * dst_src, size_t length)} */
    int invoke(@FFMPointer @NativeType("spng_ctx *") long ctx, @FFMPointer @NativeType("void *") long user, @FFMPointer @NativeType("void *") long dst_src, @FFMPointer @NativeType("size_t") long length);

}