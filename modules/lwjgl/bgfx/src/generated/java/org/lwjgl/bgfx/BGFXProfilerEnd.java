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
@NativeType("void (*) (bgfx_callback_interface_t *)")
public interface BGFXProfilerEnd extends Callback {

    UpcallBinder<BGFXProfilerEnd> $ = ffmUpcall(BGFXProfilerEnd.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXProfilerEnd> binder() { return $; }

    /** Creates a {@code BGFXProfilerEnd} instance from the specified function pointer. */
    static BGFXProfilerEnd create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXProfilerEnd createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXProfilerEnd} instance that delegates to the specified callback. */
    static BGFXProfilerEnd create(BGFXProfilerEnd instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this);

}