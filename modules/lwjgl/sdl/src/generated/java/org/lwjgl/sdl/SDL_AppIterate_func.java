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

/** Callback function: {@link #invoke SDL_AppIterate_func} */
@FunctionalInterface
@NativeType("SDL_AppIterate_func")
public interface SDL_AppIterate_func extends Callback {

    UpcallBinder<SDL_AppIterate_func> $ = ffmUpcall(SDL_AppIterate_func.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_AppIterate_func> binder() { return $; }

    /** Creates a {@code SDL_AppIterate_func} instance from the specified function pointer. */
    static SDL_AppIterate_func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_AppIterate_func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_AppIterate_func} instance that delegates to the specified callback. */
    static SDL_AppIterate_func create(SDL_AppIterate_func instance) { return $.container(instance, instance.address()); }

    /** {@code SDL_AppResult (* SDL_AppIterate_func) (void * appstate)} */
    @FFMUnsigned @NativeType("SDL_AppResult") int invoke(@FFMPointer @NativeType("void *") long appstate);

}