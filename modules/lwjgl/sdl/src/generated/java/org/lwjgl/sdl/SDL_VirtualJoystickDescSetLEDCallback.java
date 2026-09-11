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
@NativeType("bool (*) (void *, Uint8, Uint8, Uint8)")
public interface SDL_VirtualJoystickDescSetLEDCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescSetLEDCallback> $ = ffmUpcall(SDL_VirtualJoystickDescSetLEDCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescSetLEDCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescSetLEDCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescSetLEDCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescSetLEDCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescSetLEDCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescSetLEDCallback create(SDL_VirtualJoystickDescSetLEDCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, Uint8 red, Uint8 green, Uint8 blue)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("Uint8") byte red, @NativeType("Uint8") byte green, @NativeType("Uint8") byte blue);

}