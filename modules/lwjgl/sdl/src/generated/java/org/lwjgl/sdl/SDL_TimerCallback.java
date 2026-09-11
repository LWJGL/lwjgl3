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

/** Callback function: {@link #invoke SDL_TimerCallback} */
@FunctionalInterface
@NativeType("SDL_TimerCallback")
public interface SDL_TimerCallback extends Callback {

    UpcallBinder<SDL_TimerCallback> $ = ffmUpcall(SDL_TimerCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_TimerCallback> binder() { return $; }

    /** Creates a {@code SDL_TimerCallback} instance from the specified function pointer. */
    static SDL_TimerCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_TimerCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_TimerCallback} instance that delegates to the specified callback. */
    static SDL_TimerCallback create(SDL_TimerCallback instance) { return $.container(instance, instance.address()); }

    /** {@code Uint32 (* SDL_TimerCallback) (void * userdata, SDL_TimerID timerID, Uint32 interval)} */
    @FFMUnsigned @NativeType("Uint32") int invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("SDL_TimerID") int timerID, @NativeType("Uint32") int interval);

}