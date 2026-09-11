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

/** Callback function: {@link #invoke FMOD_DSP_READ_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_DSP_READ_CALLBACK")
public interface FMOD_DSP_READ_CALLBACK extends Callback {

    UpcallBinder<FMOD_DSP_READ_CALLBACK> $ = ffmUpcall(FMOD_DSP_READ_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_READ_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_DSP_READ_CALLBACK} instance from the specified function pointer. */
    static FMOD_DSP_READ_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_READ_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_READ_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_DSP_READ_CALLBACK create(FMOD_DSP_READ_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_READ_CALLBACK) (struct FMOD_DSP_STATE * dsp_state, float * inbuffer, float * outbuffer, unsigned int length, int inchannels, int * outchannels)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, @FFMPointer @NativeType("float *") long inbuffer, @FFMPointer @NativeType("float *") long outbuffer, @NativeType("unsigned int") int length, int inchannels, @FFMPointer @NativeType("int *") long outchannels);

}