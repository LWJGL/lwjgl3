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
@NativeType("bool (*) (void *, char const *, void const *, Uint64)")
public interface SDL_StorageInterfaceWriteFileCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceWriteFileCallback> $ = ffmUpcall(SDL_StorageInterfaceWriteFileCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceWriteFileCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceWriteFileCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceWriteFileCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceWriteFileCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceWriteFileCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceWriteFileCallback create(SDL_StorageInterfaceWriteFileCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, char const * path, void const * source, Uint64 length)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long path, @FFMPointer @NativeType("void const *") long source, @NativeType("Uint64") long length);

}