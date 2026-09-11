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

/** Callback function: {@link #invoke SDL_WindowsMessageHook} */
@FunctionalInterface
@NativeType("SDL_WindowsMessageHook")
public interface SDL_WindowsMessageHook extends Callback {

    UpcallBinder<SDL_WindowsMessageHook> $ = ffmUpcall(SDL_WindowsMessageHook.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_WindowsMessageHook> binder() { return $; }

    /** Creates a {@code SDL_WindowsMessageHook} instance from the specified function pointer. */
    static SDL_WindowsMessageHook create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_WindowsMessageHook createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_WindowsMessageHook} instance that delegates to the specified callback. */
    static SDL_WindowsMessageHook create(SDL_WindowsMessageHook instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* SDL_WindowsMessageHook) (void * userdata, MSG * msg)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("MSG *") long msg);

}