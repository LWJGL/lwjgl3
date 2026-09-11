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
@NativeType("Sint64 (*) (void *, Sint64, SDL_IOWhence)")
public interface SDL_IOStreamInterfaceSeekCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceSeekCallback> $ = ffmUpcall(SDL_IOStreamInterfaceSeekCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceSeekCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceSeekCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceSeekCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceSeekCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceSeekCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceSeekCallback create(SDL_IOStreamInterfaceSeekCallback instance) { return $.container(instance, instance.address()); }

    /** {@code Sint64 (*) (void * userdata, Sint64 offset, SDL_IOWhence whence)} */
    @NativeType("Sint64") long invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("Sint64") long offset, @NativeType("SDL_IOWhence") int whence);

}