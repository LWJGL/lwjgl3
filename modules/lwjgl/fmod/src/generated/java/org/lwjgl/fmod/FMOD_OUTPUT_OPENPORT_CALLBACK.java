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

/** Callback function: {@link #invoke FMOD_OUTPUT_OPENPORT_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_OUTPUT_OPENPORT_CALLBACK")
public interface FMOD_OUTPUT_OPENPORT_CALLBACK extends Callback {

    UpcallBinder<FMOD_OUTPUT_OPENPORT_CALLBACK> $ = ffmUpcall(FMOD_OUTPUT_OPENPORT_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_OUTPUT_OPENPORT_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_OUTPUT_OPENPORT_CALLBACK} instance from the specified function pointer. */
    static FMOD_OUTPUT_OPENPORT_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_OUTPUT_OPENPORT_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_OUTPUT_OPENPORT_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_OUTPUT_OPENPORT_CALLBACK create(FMOD_OUTPUT_OPENPORT_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_OUTPUT_OPENPORT_CALLBACK) (struct FMOD_OUTPUT_STATE * output_state, FMOD_PORT_TYPE portType, FMOD_PORT_INDEX portIndex, int * portId, int * portRate, int * portChannels, FMOD_SOUND_FORMAT * portFormat)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_OUTPUT_STATE *") long output_state, @NativeType("FMOD_PORT_TYPE") int portType, @NativeType("FMOD_PORT_INDEX") long portIndex, @FFMPointer @NativeType("int *") long portId, @FFMPointer @NativeType("int *") long portRate, @FFMPointer @NativeType("int *") long portChannels, @FFMPointer @NativeType("FMOD_SOUND_FORMAT *") long portFormat);

}