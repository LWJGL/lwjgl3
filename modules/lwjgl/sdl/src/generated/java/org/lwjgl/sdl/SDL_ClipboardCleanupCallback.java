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

/** Callback function: {@link #invoke SDL_ClipboardCleanupCallback} */
@FunctionalInterface
@NativeType("SDL_ClipboardCleanupCallback")
public interface SDL_ClipboardCleanupCallback extends Callback {

    UpcallBinder<SDL_ClipboardCleanupCallback> $ = ffmUpcall(SDL_ClipboardCleanupCallback.class, SDL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SDL_ClipboardCleanupCallback> binder() { return $; }

    /** Creates a {@code SDL_ClipboardCleanupCallback} instance from the specified function pointer. */
    static SDL_ClipboardCleanupCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SDL_ClipboardCleanupCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SDL_ClipboardCleanupCallback} instance that delegates to the specified callback. */
    static SDL_ClipboardCleanupCallback create(SDL_ClipboardCleanupCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* SDL_ClipboardCleanupCallback) (void * userdata)} */
    void invoke(@FFMPointer @NativeType("void *") long userdata);

}