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

/** Callback function: {@link #invoke SDL_AppQuit_func} */
@FunctionalInterface
@NativeType("SDL_AppQuit_func")
public interface SDL_AppQuit_func extends Callback {

    UpcallBinder<SDL_AppQuit_func> $ = ffmUpcall(SDL_AppQuit_func.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_AppQuit_func> binder() { return $; }

    /** Creates a {@code SDL_AppQuit_func} instance from the specified function pointer. */
    static SDL_AppQuit_func create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_AppQuit_func createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_AppQuit_func} instance that delegates to the specified callback. */
    static SDL_AppQuit_func create(SDL_AppQuit_func instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_AppQuit_func) (void * appstate, SDL_AppResult result)} */
    void invoke(@FFMPointer @NativeType("void *") long appstate, @NativeType("SDL_AppResult") int result);

}