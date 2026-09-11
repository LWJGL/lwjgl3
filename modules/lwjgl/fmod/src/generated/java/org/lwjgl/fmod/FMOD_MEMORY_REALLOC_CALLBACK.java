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

/** Callback function: {@link #invoke FMOD_MEMORY_REALLOC_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_MEMORY_REALLOC_CALLBACK")
public interface FMOD_MEMORY_REALLOC_CALLBACK extends Callback {

    UpcallBinder<FMOD_MEMORY_REALLOC_CALLBACK> $ = ffmUpcall(FMOD_MEMORY_REALLOC_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_MEMORY_REALLOC_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_MEMORY_REALLOC_CALLBACK} instance from the specified function pointer. */
    static FMOD_MEMORY_REALLOC_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_MEMORY_REALLOC_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_MEMORY_REALLOC_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_MEMORY_REALLOC_CALLBACK create(FMOD_MEMORY_REALLOC_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* FMOD_MEMORY_REALLOC_CALLBACK) (void * ptr, unsigned int size, FMOD_MEMORY_TYPE type, char const * sourcestr)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long ptr, @NativeType("unsigned int") int size, @NativeType("FMOD_MEMORY_TYPE") int type, @FFMPointer @NativeType("char const *") long sourcestr);

}