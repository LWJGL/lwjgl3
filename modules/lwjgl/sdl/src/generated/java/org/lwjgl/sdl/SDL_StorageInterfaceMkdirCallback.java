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
@NativeType("bool (*) (void *, char const *)")
public interface SDL_StorageInterfaceMkdirCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceMkdirCallback> $ = ffmUpcall(SDL_StorageInterfaceMkdirCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceMkdirCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceMkdirCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceMkdirCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceMkdirCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceMkdirCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceMkdirCallback create(SDL_StorageInterfaceMkdirCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, char const * path)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long path);

}