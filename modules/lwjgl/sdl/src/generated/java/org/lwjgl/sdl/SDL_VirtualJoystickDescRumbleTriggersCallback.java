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
public interface SDL_VirtualJoystickDescRumbleTriggersCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescRumbleTriggersCallback> $ = ffmUpcall(SDL_VirtualJoystickDescRumbleTriggersCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescRumbleTriggersCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescRumbleTriggersCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescRumbleTriggersCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescRumbleTriggersCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescRumbleTriggersCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescRumbleTriggersCallback create(SDL_VirtualJoystickDescRumbleTriggersCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, Uint16 left_rumble, Uint16 right_rumble)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("Uint16") short left_rumble, @NativeType("Uint16") short right_rumble);

}