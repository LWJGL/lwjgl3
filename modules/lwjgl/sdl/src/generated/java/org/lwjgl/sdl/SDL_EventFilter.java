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

/** Callback function: {@link #invoke SDL_EventFilter} */
@FunctionalInterface
@NativeType("SDL_EventFilter")
public interface SDL_EventFilter extends Callback {

    UpcallBinder<SDL_EventFilter> $ = ffmUpcall(SDL_EventFilter.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_EventFilter> binder() { return $; }

    /** Creates a {@code SDL_EventFilter} instance from the specified function pointer. */
    static SDL_EventFilter create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_EventFilter createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_EventFilter} instance that delegates to the specified callback. */
    static SDL_EventFilter create(SDL_EventFilter instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* SDL_EventFilter) (void * userdata, SDL_Event * event)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("SDL_Event *") long event);

}