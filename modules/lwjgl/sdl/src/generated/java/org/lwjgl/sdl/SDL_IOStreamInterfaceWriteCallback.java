/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.sdl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("size_t (*) (void *, void const *, size_t, SDL_IOStatus *)")
public interface SDL_IOStreamInterfaceWriteCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceWriteCallback> $ = ffmUpcall(SDL_IOStreamInterfaceWriteCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceWriteCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceWriteCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceWriteCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceWriteCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceWriteCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceWriteCallback create(SDL_IOStreamInterfaceWriteCallback instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (*) (void * userdata, void const * ptr, size_t size, SDL_IOStatus * status)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("void const *") long ptr, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("SDL_IOStatus *") long status);

}