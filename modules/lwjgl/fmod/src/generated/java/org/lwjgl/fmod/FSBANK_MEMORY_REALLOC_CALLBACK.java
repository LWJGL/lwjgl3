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

/** Callback function: {@link #invoke FSBANK_MEMORY_REALLOC_CALLBACK} */
@FunctionalInterface
@NativeType("FSBANK_MEMORY_REALLOC_CALLBACK")
public interface FSBANK_MEMORY_REALLOC_CALLBACK extends Callback {

    UpcallBinder<FSBANK_MEMORY_REALLOC_CALLBACK> $ = ffmUpcall(FSBANK_MEMORY_REALLOC_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FSBANK_MEMORY_REALLOC_CALLBACK> binder() { return $; }

    /** Creates a {@code FSBANK_MEMORY_REALLOC_CALLBACK} instance from the specified function pointer. */
    static FSBANK_MEMORY_REALLOC_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FSBANK_MEMORY_REALLOC_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FSBANK_MEMORY_REALLOC_CALLBACK} instance that delegates to the specified callback. */
    static FSBANK_MEMORY_REALLOC_CALLBACK create(FSBANK_MEMORY_REALLOC_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code void * (* FSBANK_MEMORY_REALLOC_CALLBACK) (void * ptr, unsigned int size, unsigned int type, char const * sourceStr)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("void *") long ptr, @NativeType("unsigned int") int size, @NativeType("unsigned int") int type, @FFMPointer @NativeType("char const *") long sourceStr);

}