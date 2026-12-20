/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.bgfx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (bgfx_callback_interface_t *, uint32_t, uint32_t, bgfx_job_fn_t, void *)")
public interface BGFXParallelForCallback extends Callback {

    UpcallBinder<BGFXParallelForCallback> $ = ffmUpcall(BGFXParallelForCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXParallelForCallback> binder() { return $; }

    /** Creates a {@code BGFXParallelForCallback} instance from the specified function pointer. */
    static BGFXParallelForCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXParallelForCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXParallelForCallback} instance that delegates to the specified callback. */
    static BGFXParallelForCallback create(BGFXParallelForCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this, uint32_t _num, uint32_t _grain, bgfx_job_fn_t _fn, void * _userData)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @NativeType("uint32_t") int _num, @NativeType("uint32_t") int _grain, @FFMPointer @NativeType("bgfx_job_fn_t") long _fn, @FFMPointer @NativeType("void *") long _userData);

}