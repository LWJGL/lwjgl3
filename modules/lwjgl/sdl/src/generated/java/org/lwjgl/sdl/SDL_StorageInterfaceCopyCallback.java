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
@NativeType("bool (*) (void *, char const *, char const *)")
public interface SDL_StorageInterfaceCopyCallback extends Callback {

    UpcallBinder<SDL_StorageInterfaceCopyCallback> $ = ffmUpcall(SDL_StorageInterfaceCopyCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_StorageInterfaceCopyCallback> binder() { return $; }

    /** Creates a {@code SDL_StorageInterfaceCopyCallback} instance from the specified function pointer. */
    static SDL_StorageInterfaceCopyCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_StorageInterfaceCopyCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_StorageInterfaceCopyCallback} instance that delegates to the specified callback. */
    static SDL_StorageInterfaceCopyCallback create(SDL_StorageInterfaceCopyCallback instance) { return $.container(instance, instance.address()); }

    /** {@code bool (*) (void * userdata, char const * oldpath, char const * newpath)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long oldpath, @FFMPointer @NativeType("char const *") long newpath);

}