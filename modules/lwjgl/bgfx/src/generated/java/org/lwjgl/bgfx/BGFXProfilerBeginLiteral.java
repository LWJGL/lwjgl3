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
@NativeType("void (*) (bgfx_callback_interface_t *, char const *, uint32_t, char const *, uint16_t)")
public interface BGFXProfilerBeginLiteral extends Callback {

    UpcallBinder<BGFXProfilerBeginLiteral> $ = ffmUpcall(BGFXProfilerBeginLiteral.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXProfilerBeginLiteral> binder() { return $; }

    /** Creates a {@code BGFXProfilerBeginLiteral} instance from the specified function pointer. */
    static BGFXProfilerBeginLiteral create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXProfilerBeginLiteral createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXProfilerBeginLiteral} instance that delegates to the specified callback. */
    static BGFXProfilerBeginLiteral create(BGFXProfilerBeginLiteral instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (bgfx_callback_interface_t * _this, char const * _name, uint32_t _abgr, char const * _filePath, uint16_t _line)} */
    void invoke(@FFMPointer @NativeType("bgfx_callback_interface_t *") long _this, @FFMPointer @NativeType("char const *") long _name, @NativeType("uint32_t") int _abgr, @FFMPointer @NativeType("char const *") long _filePath, @NativeType("uint16_t") short _line);

}