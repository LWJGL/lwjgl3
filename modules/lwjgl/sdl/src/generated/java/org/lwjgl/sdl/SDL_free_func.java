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

/** Callback function: {@link #invoke SDL_free_func} */
@FunctionalInterface
@NativeType("SDL_free_func")
public interface SDL_free_func extends Callback {

    UpcallBinder<SDL_free_func> $ = ffmUpcall(SDL_free_func.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_free_func> binder() { return $; }

    /** Creates a {@code SDL_free_func} instance from the specified function pointer. */
    static SDL_free_func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_free_func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_free_func} instance that delegates to the specified callback. */
    static SDL_free_func create(SDL_free_func instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_free_func) (void * mem)} */
    void invoke(@FFMPointer @NativeType("void *") long mem);

}