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

/** Callback function: {@link #invoke SDL_MainThreadCallback} */
@FunctionalInterface
@NativeType("SDL_MainThreadCallback")
public interface SDL_MainThreadCallback extends Callback {

    UpcallBinder<SDL_MainThreadCallback> $ = ffmUpcall(SDL_MainThreadCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_MainThreadCallback> binder() { return $; }

    /** Creates a {@code SDL_MainThreadCallback} instance from the specified function pointer. */
    static SDL_MainThreadCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_MainThreadCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_MainThreadCallback} instance that delegates to the specified callback. */
    static SDL_MainThreadCallback create(SDL_MainThreadCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_MainThreadCallback) (void * userdata)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata);

}