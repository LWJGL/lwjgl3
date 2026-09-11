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

/** Callback function: {@link #invoke SDL_LogOutputFunction} */
@FunctionalInterface
@NativeType("SDL_LogOutputFunction")
public interface SDL_LogOutputFunction extends Callback {

    UpcallBinder<SDL_LogOutputFunction> $ = ffmUpcall(SDL_LogOutputFunction.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_LogOutputFunction> binder() { return $; }

    /** Creates a {@code SDL_LogOutputFunction} instance from the specified function pointer. */
    static SDL_LogOutputFunction create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_LogOutputFunction createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_LogOutputFunction} instance that delegates to the specified callback. */
    static SDL_LogOutputFunction create(SDL_LogOutputFunction instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_LogOutputFunction) (void * userdata, int category, SDL_LogPriority priority, char const * message)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, int category, @NativeType("SDL_LogPriority") int priority, @FFMPointer @NativeType("char const *") long message);

}