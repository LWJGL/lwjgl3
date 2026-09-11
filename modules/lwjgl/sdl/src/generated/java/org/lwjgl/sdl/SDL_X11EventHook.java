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

/** Callback function: {@link #invoke SDL_X11EventHook} */
@FunctionalInterface
@NativeType("SDL_X11EventHook")
public interface SDL_X11EventHook extends Callback {

    UpcallBinder<SDL_X11EventHook> $ = ffmUpcall(SDL_X11EventHook.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_X11EventHook> binder() { return $; }

    /** Creates a {@code SDL_X11EventHook} instance from the specified function pointer. */
    static SDL_X11EventHook create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_X11EventHook createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_X11EventHook} instance that delegates to the specified callback. */
    static SDL_X11EventHook create(SDL_X11EventHook instance) { return $.container(instance, instance.address()); }

    /** {@code bool (* SDL_X11EventHook) (void * userdata, XEvent * xevent)} */
    @NativeType("bool") boolean invoke(@FFMPointer @NativeType("void *") long userdata, @FFMPointer @NativeType("XEvent *") long xevent);

}