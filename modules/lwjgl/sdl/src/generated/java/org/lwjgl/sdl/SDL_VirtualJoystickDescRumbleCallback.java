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
@NativeType("bool (*) (void *, Uint16, Uint16)")
public interface SDL_VirtualJoystickDescRumbleCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescRumbleCallback> $ = ffmUpcall(SDL_VirtualJoystickDescRumbleCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescRumbleCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescRumbleCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescRumbleCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescRumbleCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescRumbleCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescRumbleCallback create(SDL_VirtualJoystickDescRumbleCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, Uint16 low_frequency_rumble, Uint16 high_frequency_rumble)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("Uint16") short low_frequency_rumble, @NativeType("Uint16") short high_frequency_rumble);

}