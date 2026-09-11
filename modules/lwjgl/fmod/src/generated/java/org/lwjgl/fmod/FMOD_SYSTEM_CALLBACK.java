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

/** Callback function: {@link #invoke FMOD_SYSTEM_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_SYSTEM_CALLBACK")
public interface FMOD_SYSTEM_CALLBACK extends Callback {

    UpcallBinder<FMOD_SYSTEM_CALLBACK> $ = ffmUpcall(FMOD_SYSTEM_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_SYSTEM_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_SYSTEM_CALLBACK} instance from the specified function pointer. */
    static FMOD_SYSTEM_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_SYSTEM_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_SYSTEM_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_SYSTEM_CALLBACK create(FMOD_SYSTEM_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_SYSTEM_CALLBACK) (FMOD_SYSTEM * system, FMOD_SYSTEM_CALLBACK_TYPE type, void * commanddata1, void * commanddata2, void * userdata)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("FMOD_SYSTEM *") long system, @NativeType("FMOD_SYSTEM_CALLBACK_TYPE") int type, @FFMPointer @NativeType("void *") long commanddata1, @FFMPointer @NativeType("void *") long commanddata2, @FFMPointer @NativeType("void *") long userdata);

}