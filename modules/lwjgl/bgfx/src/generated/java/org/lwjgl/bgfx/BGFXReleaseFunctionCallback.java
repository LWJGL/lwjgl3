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

/** Callback function: {@link #invoke bgfx_release_fn_t} */
@FunctionalInterface
@NativeType("bgfx_release_fn_t")
public interface BGFXReleaseFunctionCallback extends Callback {

    UpcallBinder<BGFXReleaseFunctionCallback> $ = ffmUpcall(BGFXReleaseFunctionCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXReleaseFunctionCallback> binder() { return $; }

    /** Creates a {@code BGFXReleaseFunctionCallback} instance from the specified function pointer. */
    static BGFXReleaseFunctionCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXReleaseFunctionCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXReleaseFunctionCallback} instance that delegates to the specified callback. */
    static BGFXReleaseFunctionCallback create(BGFXReleaseFunctionCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* bgfx_release_fn_t) (void * _ptr, void * _userData)} */
    void invoke(@FFMPointer @NativeType("void *") long _ptr, @FFMPointer @NativeType("void *") long _userData);

}