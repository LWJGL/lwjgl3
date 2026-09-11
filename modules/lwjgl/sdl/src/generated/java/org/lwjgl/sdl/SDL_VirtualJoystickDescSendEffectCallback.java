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
@NativeType("bool (*) (void *, void const *, int)")
public interface SDL_VirtualJoystickDescSendEffectCallback extends Callback {

    UpcallBinder<SDL_VirtualJoystickDescSendEffectCallback> $ = ffmUpcall(SDL_VirtualJoystickDescSendEffectCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_VirtualJoystickDescSendEffectCallback> binder() { return $; }

    /** Creates a {@code SDL_VirtualJoystickDescSendEffectCallback} instance from the specified function pointer. */
    static SDL_VirtualJoystickDescSendEffectCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_VirtualJoystickDescSendEffectCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_VirtualJoystickDescSendEffectCallback} instance that delegates to the specified callback. */
    static SDL_VirtualJoystickDescSendEffectCallback create(SDL_VirtualJoystickDescSendEffectCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, void const * data, int size)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("void const *") long data, int size);

}