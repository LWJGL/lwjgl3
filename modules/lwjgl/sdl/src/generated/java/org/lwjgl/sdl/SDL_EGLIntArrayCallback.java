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

/** Callback function: {@link #invoke SDL_EGLIntArrayCallback} */
@FunctionalInterface
@NativeType("SDL_EGLIntArrayCallback")
public interface SDL_EGLIntArrayCallback extends Callback {

    UpcallBinder<SDL_EGLIntArrayCallback> $ = ffmUpcall(SDL_EGLIntArrayCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_EGLIntArrayCallback> binder() { return $; }

    /** Creates a {@code SDL_EGLIntArrayCallback} instance from the specified function pointer. */
    static SDL_EGLIntArrayCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_EGLIntArrayCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_EGLIntArrayCallback} instance that delegates to the specified callback. */
    static SDL_EGLIntArrayCallback create(SDL_EGLIntArrayCallback instance) { return $.container(instance, instance.address()); }

    /** {@code SDL_EGLint * (* SDL_EGLIntArrayCallback) (void * userdata, SDL_EGLDisplay display, SDL_EGLConfig config)} */
    @FFMPointer @NativeType("SDL_EGLint *") long invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("SDL_EGLDisplay") long display, @FFMPointer @NativeType("SDL_EGLConfig") long config);

}