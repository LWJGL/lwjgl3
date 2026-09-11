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

/** Callback function: {@link #invoke SDL_MouseMotionTransformCallback} */
@FunctionalInterface
@NativeType("SDL_MouseMotionTransformCallback")
public interface SDL_MouseMotionTransformCallback extends Callback {

    UpcallBinder<SDL_MouseMotionTransformCallback> $ = ffmUpcall(SDL_MouseMotionTransformCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_MouseMotionTransformCallback> binder() { return $; }

    /** Creates a {@code SDL_MouseMotionTransformCallback} instance from the specified function pointer. */
    static SDL_MouseMotionTransformCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_MouseMotionTransformCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_MouseMotionTransformCallback} instance that delegates to the specified callback. */
    static SDL_MouseMotionTransformCallback create(SDL_MouseMotionTransformCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_MouseMotionTransformCallback) (void * userdata, Uint64 timestamp, SDL_Window * window, SDL_MouseID mouseID, float * x, float * y)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("Uint64") long timestamp, @FFMPointer @NativeType("SDL_Window *") long window, @NativeType("SDL_MouseID") int mouseID, @FFMPointer @NativeType("float *") long x, @FFMPointer @NativeType("float *") long y);

}