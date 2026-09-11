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
public interface SDL_VirtualJoystickDescCleanupCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescCleanupCallback> $ = ffmUpcall(SDL_VirtualJoystickDescCleanupCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescCleanupCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescCleanupCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescCleanupCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescCleanupCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescCleanupCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescCleanupCallback create(SDL_VirtualJoystickDescCleanupCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * userdata)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata);

}