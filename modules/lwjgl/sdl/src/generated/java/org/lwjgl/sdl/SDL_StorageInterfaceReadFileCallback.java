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
@NativeType("bool (*) (void *, char const *, void *, Uint64)")
public interface SDL_StorageInterfaceReadFileCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceReadFileCallback> $ = ffmUpcall(SDL_StorageInterfaceReadFileCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceReadFileCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceReadFileCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceReadFileCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceReadFileCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceReadFileCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceReadFileCallback create(SDL_StorageInterfaceReadFileCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, char const * path, void * destination, Uint64 length)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long path, @FFMPointer @NativeType("void *") long destination, @NativeType("Uint64") long length);

}