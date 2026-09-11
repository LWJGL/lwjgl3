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
@NativeType("void * (*) (bgfx_allocator_interface_t *, void *, size_t, size_t, char *, uint32_t)")
public interface BGFXReallocCallback extends Callback {

    UpcallBinder<BGFXReallocCallback> $ = ffmUpcall(BGFXReallocCallback.class, BGFX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<BGFXReallocCallback> binder() { return $; }

    /** Creates a {@code BGFXReallocCallback} instance from the specified function pointer. */
    static BGFXReallocCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable BGFXReallocCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code BGFXReallocCallback} instance that delegates to the specified callback. */
    static BGFXReallocCallback create(BGFXReallocCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (bgfx_allocator_interface_t * _this, void * _ptr, size_t _size, size_t _align, char * _file, uint32_t _line)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("bgfx_allocator_interface_t *") long _this, @FFMPointer @NativeType("void *") long _ptr, @FFMPointer @NativeType("size_t") long _size, @FFMPointer @NativeType("size_t") long _align, @FFMPointer @NativeType("char *") long _file, @NativeType("uint32_t") int _line);

}