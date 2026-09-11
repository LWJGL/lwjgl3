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

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (void *)")
public interface SDL_VirtualJoystickDescUpdateCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescUpdateCallback> $ = ffmUpcall(SDL_VirtualJoystickDescUpdateCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescUpdateCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescUpdateCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescUpdateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescUpdateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescUpdateCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescUpdateCallback create(SDL_VirtualJoystickDescUpdateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * userdata)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata);

}