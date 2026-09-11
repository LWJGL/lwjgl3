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

/** Callback function: {@link #invoke SDL_calloc_func} */
@FunctionalInterface
@NativeType("SDL_calloc_func")
public interface SDL_calloc_func extends Callback {

    UpcallBinder<SDL_calloc_func> $ = ffmUpcall(SDL_calloc_func.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_calloc_func> binder() { return $; }

    /** Creates a {@code SDL_calloc_func} instance from the specified function pointer. */
    static SDL_calloc_func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_calloc_func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_calloc_func} instance that delegates to the specified callback. */
    static SDL_calloc_func create(SDL_calloc_func instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* SDL_calloc_func) (size_t nmemb, size_t size)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("size_t") long nmemb, @FFMPointer @NativeType("size_t") long size);

}