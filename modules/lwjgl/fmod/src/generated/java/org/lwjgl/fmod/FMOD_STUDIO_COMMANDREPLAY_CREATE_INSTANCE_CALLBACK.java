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

/** Callback function: {@link #invoke FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK")
public interface FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK extends Callback {

    UpcallBinder<FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK> $ = ffmUpcall(FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK} instance from the specified function pointer. */
    static FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK create(FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_STUDIO_COMMANDREPLAY_CREATE_INSTANCE_CALLBACK) (FMOD_STUDIO_COMMANDREPLAY * replay, int commandindex, FMOD_STUDIO_EVENTDESCRIPTION * eventdescription, FMOD_STUDIO_EVENTINSTANCE ** instance, void * userdata)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("FMOD_STUDIO_COMMANDREPLAY *") long replay, int commandindex, @FFMPointer @NativeType("FMOD_STUDIO_EVENTDESCRIPTION *") long eventdescription, @FFMPointer @NativeType("FMOD_STUDIO_EVENTINSTANCE **") long instance, @FFMPointer @NativeType("void *") long userdata);

}