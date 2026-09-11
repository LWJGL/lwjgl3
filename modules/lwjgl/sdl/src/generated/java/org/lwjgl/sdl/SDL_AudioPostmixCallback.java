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

/** Callback function: {@link #invoke SDL_AudioPostmixCallback} */
@FunctionalInterface
@NativeType("SDL_AudioPostmixCallback")
public interface SDL_AudioPostmixCallback extends Callback {

    UpcallBinder<SDL_AudioPostmixCallback> $ = ffmUpcall(SDL_AudioPostmixCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_AudioPostmixCallback> binder() { return $; }

    /** Creates a {@code SDL_AudioPostmixCallback} instance from the specified function pointer. */
    static SDL_AudioPostmixCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_AudioPostmixCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_AudioPostmixCallback} instance that delegates to the specified callback. */
    static SDL_AudioPostmixCallback create(SDL_AudioPostmixCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_AudioPostmixCallback) (void * userdata, SDL_AudioSpec const * spec, float * buffer, int buflen)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("SDL_AudioSpec const *") long spec, @FFMPointer @NativeType("float *") long buffer, int buflen);

}