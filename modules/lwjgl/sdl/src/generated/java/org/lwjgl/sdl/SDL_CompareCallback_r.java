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

/** Callback function: {@link #invoke SDL_CompareCallback_r} */
@FunctionalInterface
@NativeType("SDL_CompareCallback_r")
public interface SDL_CompareCallback_r extends Callback {

    UpcallBinder<SDL_CompareCallback_r> $ = ffmUpcall(SDL_CompareCallback_r.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_CompareCallback_r> binder() { return $; }

    /** Creates a {@code SDL_CompareCallback_r} instance from the specified function pointer. */
    static SDL_CompareCallback_r create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_CompareCallback_r createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_CompareCallback_r} instance that delegates to the specified callback. */
    static SDL_CompareCallback_r create(SDL_CompareCallback_r instance) { return $.container(instance, instance.address()); }

    /** {@code int (* SDL_CompareCallback_r) (void * userdata, void const * a, void const * b)} */
    int invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("void const *") long a, @FFMPointer @NativeType("void const *") long b);

}