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

/** Callback function: {@link #invoke SDL_realloc_func} */
@FunctionalInterface
@NativeType("SDL_realloc_func")
public interface SDL_realloc_func extends Callback {

    UpcallBinder<SDL_realloc_func> $ = ffmUpcall(SDL_realloc_func.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_realloc_func> binder() { return $; }

    /** Creates a {@code SDL_realloc_func} instance from the specified function pointer. */
    static SDL_realloc_func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_realloc_func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_realloc_func} instance that delegates to the specified callback. */
    static SDL_realloc_func create(SDL_realloc_func instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* SDL_realloc_func) (void * mem, size_t size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long mem, @FFMPointer @NativeType("size_t") long size);

}