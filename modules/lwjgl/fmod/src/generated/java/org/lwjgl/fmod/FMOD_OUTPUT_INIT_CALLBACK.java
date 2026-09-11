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

/** Callback function: {@link #invoke FMOD_OUTPUT_INIT_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_OUTPUT_INIT_CALLBACK")
public interface FMOD_OUTPUT_INIT_CALLBACK extends Callback {

    UpcallBinder<FMOD_OUTPUT_INIT_CALLBACK> $ = ffmUpcall(FMOD_OUTPUT_INIT_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_OUTPUT_INIT_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_OUTPUT_INIT_CALLBACK} instance from the specified function pointer. */
    static FMOD_OUTPUT_INIT_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_OUTPUT_INIT_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_OUTPUT_INIT_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_OUTPUT_INIT_CALLBACK create(FMOD_OUTPUT_INIT_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_OUTPUT_INIT_CALLBACK) (struct FMOD_OUTPUT_STATE * output_state, int selecteddriver, FMOD_INITFLAGS flags, int * outputrate, FMOD_SPEAKERMODE * speakermode, int * speakermodechannels, FMOD_SOUND_FORMAT * outputformat, int dspbufferlength, int * dspnumbuffers, int * dspnumadditionalbuffers, void * extradriverdata)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_OUTPUT_STATE *") long output_state, int selecteddriver, @NativeType("FMOD_INITFLAGS") int flags, @FFMPointer @NativeType("int *") long outputrate, @FFMPointer @NativeType("FMOD_SPEAKERMODE *") long speakermode, @FFMPointer @NativeType("int *") long speakermodechannels, @FFMPointer @NativeType("FMOD_SOUND_FORMAT *") long outputformat, int dspbufferlength, @FFMPointer @NativeType("int *") long dspnumbuffers, @FFMPointer @NativeType("int *") long dspnumadditionalbuffers, @FFMPointer @NativeType("void *") long extradriverdata);

}