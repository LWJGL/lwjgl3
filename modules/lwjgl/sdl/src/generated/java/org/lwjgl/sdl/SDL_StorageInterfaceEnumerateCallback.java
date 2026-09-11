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
@NativeType("bool (*) (void *, char const *, SDL_EnumerateDirectoryCallback, void *)")
public interface SDL_StorageInterfaceEnumerateCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceEnumerateCallback> $ = ffmUpcall(SDL_StorageInterfaceEnumerateCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceEnumerateCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceEnumerateCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceEnumerateCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceEnumerateCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceEnumerateCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceEnumerateCallback create(SDL_StorageInterfaceEnumerateCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, char const * path, SDL_EnumerateDirectoryCallback callback, void * callback_userdata)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long path, @FFMPointer @NativeType("SDL_EnumerateDirectoryCallback") long callback, @FFMPointer @NativeType("void *") long callback_userdata);

}