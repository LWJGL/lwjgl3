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

/** Callback function: {@link #invoke SDL_EnumerateDirectoryCallback} */
@FunctionalInterface
@NativeType("SDL_EnumerateDirectoryCallback")
public interface SDL_EnumerateDirectoryCallback extends Callback {

    UpcallBinder<SDL_EnumerateDirectoryCallback> $ = ffmUpcall(SDL_EnumerateDirectoryCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_EnumerateDirectoryCallback> binder() { return $; }

    /** Creates a {@code SDL_EnumerateDirectoryCallback} instance from the specified function pointer. */
    static SDL_EnumerateDirectoryCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_EnumerateDirectoryCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_EnumerateDirectoryCallback} instance that delegates to the specified callback. */
    static SDL_EnumerateDirectoryCallback create(SDL_EnumerateDirectoryCallback instance) { return $.container(instance, instance.address()); }

    /** {@code SDL_EnumerationResult (* SDL_EnumerateDirectoryCallback) (void * userdata, char const * dirname, char const * fname)} */
    @FFMUnsigned @NativeType("SDL_EnumerationResult") int invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("char const *") long dirname, @FFMPointer @NativeType("char const *") long fname);

}