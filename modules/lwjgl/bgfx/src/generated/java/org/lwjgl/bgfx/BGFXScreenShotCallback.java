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
@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, uint32_t, uint32_t, bgfx_texture_format_t, void const *, uint32_t, bool)")
public interface BGFXScreenShotCallback extends Callback {

    UpcallBinder<BGFXScreenShotCallback> $ = ffmUpcall(BGFXScreenShotCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXScreenShotCallback> binder() { return $; }

    /** Creates a {@code BGFXScreenShotCallback} instance from the specified function pointer. */
    static BGFXScreenShotCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXScreenShotCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXScreenShotCallback} instance that delegates to the specified callback. */
    static BGFXScreenShotCallback create(BGFXScreenShotCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this, char const * _filePath, uint32_t _width, uint32_t _height, uint32_t _pitch, bgfx_texture_format_t _format, void const * _data, uint32_t _size, bool _yflip)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @FFMPointer @NativeType("char const *") long _filePath, @NativeType("uint32_t") int _width, @NativeType("uint32_t") int _height, @NativeType("uint32_t") int _pitch, @NativeType("bgfx_texture_format_t") int _format, @FFMPointer @NativeType("void const *") long _data, @NativeType("uint32_t") int _size, @NativeType("bool") boolean _yflip);

}