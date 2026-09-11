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
@NativeType("bool (*) (void *)")
public interface SDL_StorageInterfaceCloseCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceCloseCallback> $ = ffmUpcall(SDL_StorageInterfaceCloseCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceCloseCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceCloseCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceCloseCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceCloseCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceCloseCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceCloseCallback create(SDL_StorageInterfaceCloseCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata);

}