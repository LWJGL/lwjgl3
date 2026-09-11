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

/** Callback function: {@link #invoke SDL_AudioStreamDataCompleteCallback} */
@FunctionalInterface
@NativeType("SDL_AudioStreamDataCompleteCallback")
public interface SDL_AudioStreamDataCompleteCallback extends Callback {

    UpcallBinder<SDL_AudioStreamDataCompleteCallback> $ = ffmUpcall(SDL_AudioStreamDataCompleteCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_AudioStreamDataCompleteCallback> binder() { return $; }

    /** Creates a {@code SDL_AudioStreamDataCompleteCallback} instance from the specified function pointer. */
    static SDL_AudioStreamDataCompleteCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_AudioStreamDataCompleteCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_AudioStreamDataCompleteCallback} instance that delegates to the specified callback. */
    static SDL_AudioStreamDataCompleteCallback create(SDL_AudioStreamDataCompleteCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_AudioStreamDataCompleteCallback) (void * userdata, void const * buf, int buflen)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("void const *") long buf, int buflen);

}