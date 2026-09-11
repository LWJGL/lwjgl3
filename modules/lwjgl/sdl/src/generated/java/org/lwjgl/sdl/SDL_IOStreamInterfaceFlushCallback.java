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
@NativeType("bool (*) (void *, SDL_IOStatus *)")
public interface SDL_IOStreamInterfaceFlushCallback extends Callback {

    UpcallBinder<SDL_IOStreamInterfaceFlushCallback> $ = ffmUpcall(SDL_IOStreamInterfaceFlushCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_IOStreamInterfaceFlushCallback> binder() { return $; }

    /** Creates a {@code SDL_IOStreamInterfaceFlushCallback} instance from the specified function pointer. */
    static SDL_IOStreamInterfaceFlushCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_IOStreamInterfaceFlushCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_IOStreamInterfaceFlushCallback} instance that delegates to the specified callback. */
    static SDL_IOStreamInterfaceFlushCallback create(SDL_IOStreamInterfaceFlushCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, SDL_IOStatus * status)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("SDL_IOStatus *") long status);

}