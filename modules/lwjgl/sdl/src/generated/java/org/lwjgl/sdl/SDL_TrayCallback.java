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

/** Callback function: {@link #invoke SDL_TrayCallback} */
@FunctionalInterface
@NativeType("SDL_TrayCallback")
public interface SDL_TrayCallback extends Callback {

    UpcallBinder<SDL_TrayCallback> $ = ffmUpcall(SDL_TrayCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_TrayCallback> binder() { return $; }

    /** Creates a {@code SDL_TrayCallback} instance from the specified function pointer. */
    static SDL_TrayCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_TrayCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_TrayCallback} instance that delegates to the specified callback. */
    static SDL_TrayCallback create(SDL_TrayCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_TrayCallback) (void * userdata, SDL_TrayEntry * entry)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("SDL_TrayEntry *") long entry);

}