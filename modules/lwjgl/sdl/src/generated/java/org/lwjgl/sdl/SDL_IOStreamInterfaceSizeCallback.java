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
@NativeType("Sint64 (*) (void *)")
public interface SDL_IOStreamInterfaceSizeCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceSizeCallback> $ = ffmUpcall(SDL_IOStreamInterfaceSizeCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceSizeCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceSizeCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceSizeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceSizeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceSizeCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceSizeCallback create(SDL_IOStreamInterfaceSizeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code Sint64 (*) (void * userdata)} */
    @NativeType("Sint64") long invoke(@FFMPointer @NativeType("void *") long userdata);

}