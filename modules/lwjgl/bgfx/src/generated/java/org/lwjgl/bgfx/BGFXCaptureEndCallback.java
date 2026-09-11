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
public interface BGFXCaptureEndCallback extends Callback {

    UpcallBinder<BGFXCaptureEndCallback> $ = ffmUpcall(BGFXCaptureEndCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXCaptureEndCallback> binder() { return $; }

    /** Creates a {@code BGFXCaptureEndCallback} instance from the specified function pointer. */
    static BGFXCaptureEndCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXCaptureEndCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXCaptureEndCallback} instance that delegates to the specified callback. */
    static BGFXCaptureEndCallback create(BGFXCaptureEndCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this);

}