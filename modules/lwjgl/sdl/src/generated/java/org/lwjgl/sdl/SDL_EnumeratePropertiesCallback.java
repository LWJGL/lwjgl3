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

/** Callback function: {@link #invoke SDL_EnumeratePropertiesCallback} */
@FunctionalInterface
@NativeType("SDL_EnumeratePropertiesCallback")
public interface SDL_EnumeratePropertiesCallback extends Callback {

    UpcallBinder<SDL_EnumeratePropertiesCallback> $ = ffmUpcall(SDL_EnumeratePropertiesCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_EnumeratePropertiesCallback> binder() { return $; }

    /** Creates a {@code SDL_EnumeratePropertiesCallback} instance from the specified function pointer. */
    static SDL_EnumeratePropertiesCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_EnumeratePropertiesCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_EnumeratePropertiesCallback} instance that delegates to the specified callback. */
    static SDL_EnumeratePropertiesCallback create(SDL_EnumeratePropertiesCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_EnumeratePropertiesCallback) (void * userdata, SDL_PropertiesID props, char const * name)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata, @NativeType("SDL_PropertiesID") int props, @FFMPointer @NativeType("char const *") long name);

}