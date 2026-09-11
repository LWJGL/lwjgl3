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

/** Callback function: {@link #invoke SDL_HintCallback} */
@FunctionalInterface
@NativeType("SDL_HintCallback")
public interface SDL_HintCallback extends Callback {

    UpcallBinder<SDL_HintCallback> $ = ffmUpcall(SDL_HintCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_HintCallback> binder() { return $; }

    /** Creates a {@code SDL_HintCallback} instance from the specified function pointer. */
    static SDL_HintCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_HintCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_HintCallback} instance that delegates to the specified callback. */
    static SDL_HintCallback create(SDL_HintCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_HintCallback) (void * userdata, char const * name, char const * oldValue, char const * newValue)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long name, @FFMPointer @NativeType("char const *") long oldValue, @FFMPointer @NativeType("char const *") long newValue);

}