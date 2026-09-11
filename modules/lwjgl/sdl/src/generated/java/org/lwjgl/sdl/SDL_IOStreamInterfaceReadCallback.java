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
@NativeType("size_t (*) (void *, void *, size_t, SDL_IOStatus *)")
public interface SDL_IOStreamInterfaceReadCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceReadCallback> $ = ffmUpcall(SDL_IOStreamInterfaceReadCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceReadCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceReadCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceReadCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceReadCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceReadCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceReadCallback create(SDL_IOStreamInterfaceReadCallback instance) { return $.container(instance, instance.address()); }

    /** {@code size_t (*) (void * userdata, void * ptr, size_t size, SDL_IOStatus * status)} */
    @FFMPointer @NativeType("size_t") long invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("void *") long ptr, @FFMPointer @NativeType("size_t") long size, @FFMPointer @NativeType("SDL_IOStatus *") long status);

}