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
@NativeType("void (*) (bgfx_callback_interface_t *, void const *, uint32_t)")
public interface BGFXCaptureFrameCallback extends Callback {

    UpcallBinder<BGFXCaptureFrameCallback> $ = ffmUpcall(BGFXCaptureFrameCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXCaptureFrameCallback> binder() { return $; }

    /** Creates a {@code BGFXCaptureFrameCallback} instance from the specified function pointer. */
    static BGFXCaptureFrameCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXCaptureFrameCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXCaptureFrameCallback} instance that delegates to the specified callback. */
    static BGFXCaptureFrameCallback create(BGFXCaptureFrameCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this, void const * _data, uint32_t _size)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @FFMPointer @NativeType("void const *") long _data, @NativeType("uint32_t") int _size);

}