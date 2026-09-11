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

/** Callback function: {@link #invoke SDL_EGLAttribArrayCallback} */
@FunctionalInterface
@NativeType("SDL_EGLAttribArrayCallback")
public interface SDL_EGLAttribArrayCallback extends Callback {

    UpcallBinder<SDL_EGLAttribArrayCallback> $ = ffmUpcall(SDL_EGLAttribArrayCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_EGLAttribArrayCallback> binder() { return $; }

    /** Creates a {@code SDL_EGLAttribArrayCallback} instance from the specified function pointer. */
    static SDL_EGLAttribArrayCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_EGLAttribArrayCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_EGLAttribArrayCallback} instance that delegates to the specified callback. */
    static SDL_EGLAttribArrayCallback create(SDL_EGLAttribArrayCallback instance) { return $.container(instance, instance.address()); }

    /** {@code SDL_EGLAttrib * (* SDL_EGLAttribArrayCallback) (void * userdata)} */
    @FFMPointer @NativeType("SDL_EGLAttrib *") long invoke(@FFMPointer @NativeType("void *") long userdata);

}