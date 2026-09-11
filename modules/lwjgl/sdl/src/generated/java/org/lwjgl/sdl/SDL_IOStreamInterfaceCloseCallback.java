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
@NativeType("bool (*) (void *)")
public interface SDL_IOStreamInterfaceCloseCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceCloseCallback> $ = ffmUpcall(SDL_IOStreamInterfaceCloseCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceCloseCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceCloseCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceCloseCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceCloseCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceCloseCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceCloseCallback create(SDL_IOStreamInterfaceCloseCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata);

}