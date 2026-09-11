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

/** Callback function: {@link #invoke SDL_HitTest} */
@FunctionalInterface
@NativeType("SDL_HitTest")
public interface SDL_HitTest extends Callback {

    UpcallBinder<SDL_HitTest> $ = ffmUpcall(SDL_HitTest.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_HitTest> binder() { return $; }

    /** Creates a {@code SDL_HitTest} instance from the specified function pointer. */
    static SDL_HitTest create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_HitTest createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_HitTest} instance that delegates to the specified callback. */
    static SDL_HitTest create(SDL_HitTest instance) { return $.container(instance, instance.address()); }

    /** {@code SDL_HitTestResult (* SDL_HitTest) (SDL_Window * win, SDL_Point const * area, void * data)} */
    @FFMUnsigned @NativeType("SDL_HitTestResult") int invoke(@FFMPointer @NativeType("SDL_Window *") long win, @FFMPointer @NativeType("SDL_Point const *") long area, @FFMPointer @NativeType("void *") long data);

}