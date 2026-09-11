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
@NativeType("uint32_t (*) (bgfx_callback_interface_t *, uint64_t)")
public interface BGFXCacheReadSizeCallback extends Callback {

    UpcallBinder<BGFXCacheReadSizeCallback> $ = ffmUpcall(BGFXCacheReadSizeCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXCacheReadSizeCallback> binder() { return $; }

    /** Creates a {@code BGFXCacheReadSizeCallback} instance from the specified function pointer. */
    static BGFXCacheReadSizeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXCacheReadSizeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXCacheReadSizeCallback} instance that delegates to the specified callback. */
    static BGFXCacheReadSizeCallback create(BGFXCacheReadSizeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code uint32_t (*) (bgfx_callback_interface_t * _this, uint64_t _id)} */
    @FFMUnsigned @NativeType("uint32_t") int invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @NativeType("uint64_t") long _id);

}