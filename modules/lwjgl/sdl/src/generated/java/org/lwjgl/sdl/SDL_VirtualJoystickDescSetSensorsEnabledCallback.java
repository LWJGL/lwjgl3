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
@NativeType("bool (*) (void *, bool)")
public interface SDL_VirtualJoystickDescSetSensorsEnabledCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescSetSensorsEnabledCallback> $ = ffmUpcall(SDL_VirtualJoystickDescSetSensorsEnabledCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescSetSensorsEnabledCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescSetSensorsEnabledCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescSetSensorsEnabledCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescSetSensorsEnabledCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescSetSensorsEnabledCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescSetSensorsEnabledCallback create(SDL_VirtualJoystickDescSetSensorsEnabledCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, bool enabled)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("bool") boolean enabled);

}