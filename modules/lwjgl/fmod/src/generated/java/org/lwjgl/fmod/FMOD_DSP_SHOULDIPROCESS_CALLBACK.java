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

/** Callback function: {@link #invoke FMOD_DSP_SHOULDIPROCESS_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_DSP_SHOULDIPROCESS_CALLBACK")
public interface FMOD_DSP_SHOULDIPROCESS_CALLBACK extends Callback {

    UpcallBinder<FMOD_DSP_SHOULDIPROCESS_CALLBACK> $ = ffmUpcall(FMOD_DSP_SHOULDIPROCESS_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_SHOULDIPROCESS_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_DSP_SHOULDIPROCESS_CALLBACK} instance from the specified function pointer. */
    static FMOD_DSP_SHOULDIPROCESS_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_SHOULDIPROCESS_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_SHOULDIPROCESS_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_DSP_SHOULDIPROCESS_CALLBACK create(FMOD_DSP_SHOULDIPROCESS_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_SHOULDIPROCESS_CALLBACK) (struct FMOD_DSP_STATE * dsp_state, FMOD_BOOL inputsidle, unsigned int length, FMOD_CHANNELMASK inmask, int inchannels, FMOD_SPEAKERMODE speakermode)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, @NativeType("FMOD_BOOL") int inputsidle, @NativeType("unsigned int") int length, @NativeType("FMOD_CHANNELMASK") int inmask, int inchannels, @NativeType("FMOD_SPEAKERMODE") int speakermode);

}