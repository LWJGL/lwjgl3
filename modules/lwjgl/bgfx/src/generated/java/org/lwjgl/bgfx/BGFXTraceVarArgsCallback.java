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
@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint16_t, char const *, va_list)")
public interface BGFXTraceVarArgsCallback extends Callback {

    UpcallBinder<BGFXTraceVarArgsCallback> $ = ffmUpcall(BGFXTraceVarArgsCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXTraceVarArgsCallback> binder() { return $; }

    /** Creates a {@code BGFXTraceVarArgsCallback} instance from the specified function pointer. */
    static BGFXTraceVarArgsCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXTraceVarArgsCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXTraceVarArgsCallback} instance that delegates to the specified callback. */
    static BGFXTraceVarArgsCallback create(BGFXTraceVarArgsCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this, char const * _filePath, uint16_t _line, char const * _format, va_list _argList)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @FFMPointer @NativeType("char const *") long _filePath, @NativeType("uint16_t") short _line, @FFMPointer @NativeType("char const *") long _format, @FFMPointer @NativeType("va_list") long _argList);

}