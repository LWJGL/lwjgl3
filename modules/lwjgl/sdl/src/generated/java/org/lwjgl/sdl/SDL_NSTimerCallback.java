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

/** Callback function: {@link #invoke SDL_NSTimerCallback} */
@FunctionalInterface
@NativeType("SDL_NSTimerCallback")
public interface SDL_NSTimerCallback extends Callback {

    UpcallBinder<SDL_NSTimerCallback> $ = ffmUpcall(SDL_NSTimerCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_NSTimerCallback> binder() { return $; }

    /** Creates a {@code SDL_NSTimerCallback} instance from the specified function pointer. */
    static SDL_NSTimerCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_NSTimerCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_NSTimerCallback} instance that delegates to the specified callback. */
    static SDL_NSTimerCallback create(SDL_NSTimerCallback instance) { return $.container(instance, instance.address()); }

    /** {@code Uint64 (* SDL_NSTimerCallback) (void * userdata, SDL_TimerID timerID, Uint64 interval)} */
    @NativeType("Uint64") long invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("SDL_TimerID") int timerID, @NativeType("Uint64") long interval);

}