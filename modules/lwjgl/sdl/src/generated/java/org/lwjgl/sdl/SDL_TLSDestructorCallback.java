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

/** Callback function: {@link #invoke SDL_TLSDestructorCallback} */
@FunctionalInterface
@NativeType("SDL_TLSDestructorCallback")
public interface SDL_TLSDestructorCallback extends Callback {

    UpcallBinder<SDL_TLSDestructorCallback> $ = ffmUpcall(SDL_TLSDestructorCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_TLSDestructorCallback> binder() { return $; }

    /** Creates a {@code SDL_TLSDestructorCallback} instance from the specified function pointer. */
    static SDL_TLSDestructorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_TLSDestructorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_TLSDestructorCallback} instance that delegates to the specified callback. */
    static SDL_TLSDestructorCallback create(SDL_TLSDestructorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_TLSDestructorCallback) (void * value)} */
    void invoke(@FFMPointer @NativeType("void *") long value);

}