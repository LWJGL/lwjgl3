/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.fmod;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke FMOD_DEBUG_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_DEBUG_CALLBACK")
public interface FMOD_DEBUG_CALLBACK extends Callback {

    UpcallBinder<FMOD_DEBUG_CALLBACK> $ = ffmUpcall(FMOD_DEBUG_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DEBUG_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_DEBUG_CALLBACK} instance from the specified function pointer. */
    static FMOD_DEBUG_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DEBUG_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DEBUG_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_DEBUG_CALLBACK create(FMOD_DEBUG_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DEBUG_CALLBACK) (FMOD_DEBUG_FLAGS flags, char const * file, int line, char const * func, char const * message)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@NativeType("FMOD_DEBUG_FLAGS") int flags, @FFMPointer @NativeType("char const *") long file, int line, @FFMPointer @NativeType("char const *") long func, @FFMPointer @NativeType("char const *") long message);

}