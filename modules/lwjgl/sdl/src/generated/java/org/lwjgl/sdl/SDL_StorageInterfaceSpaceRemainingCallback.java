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
@NativeType("Uint64 (*) (void *)")
public interface SDL_StorageInterfaceSpaceRemainingCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceSpaceRemainingCallback> $ = ffmUpcall(SDL_StorageInterfaceSpaceRemainingCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceSpaceRemainingCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceSpaceRemainingCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceSpaceRemainingCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceSpaceRemainingCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceSpaceRemainingCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceSpaceRemainingCallback create(SDL_StorageInterfaceSpaceRemainingCallback instance) { return $.container(instance, instance.address()); }

    /** {@code Uint64 (*) (void * userdata)} */
    @NativeType("Uint64") long invoke(@FFMPointer @NativeType("void *") long userdata);

}