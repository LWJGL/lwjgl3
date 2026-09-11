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

/** Callback function: {@link #invoke SDL_DialogFileCallback} */
@FunctionalInterface
@NativeType("SDL_DialogFileCallback")
public interface SDL_DialogFileCallback extends Callback {

    UpcallBinder<SDL_DialogFileCallback> $ = ffmUpcall(SDL_DialogFileCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_DialogFileCallback> binder() { return $; }

    /** Creates a {@code SDL_DialogFileCallback} instance from the specified function pointer. */
    static SDL_DialogFileCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_DialogFileCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_DialogFileCallback} instance that delegates to the specified callback. */
    static SDL_DialogFileCallback create(SDL_DialogFileCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_DialogFileCallback) (void * userdata, char const * const * filelist, int filter)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const * const *") long filelist, int filter);

}