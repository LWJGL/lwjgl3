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
@NativeType("bool (*) (bgfx_callback_interface_t *, uint64_t, void *, uint32_t)")
public interface BGFXCacheReadCallback extends Callback {

    UpcallBinder<BGFXCacheReadCallback> $ = ffmUpcall(BGFXCacheReadCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXCacheReadCallback> binder() { return $; }

    /** Creates a {@code BGFXCacheReadCallback} instance from the specified function pointer. */
    static BGFXCacheReadCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXCacheReadCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXCacheReadCallback} instance that delegates to the specified callback. */
    static BGFXCacheReadCallback create(BGFXCacheReadCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (bgfx_callback_interface_t * _this, uint64_t _id, void * _data, uint32_t _size)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @NativeType("uint64_t") long _id, @FFMPointer @NativeType("void *") long _data, @NativeType("uint32_t") int _size);

}