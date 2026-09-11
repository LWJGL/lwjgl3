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

/** Callback function: {@link #invoke FMOD_DSP_PROCESS_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_DSP_PROCESS_CALLBACK")
public interface FMOD_DSP_PROCESS_CALLBACK extends Callback {

    UpcallBinder<FMOD_DSP_PROCESS_CALLBACK> $ = ffmUpcall(FMOD_DSP_PROCESS_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_PROCESS_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_DSP_PROCESS_CALLBACK} instance from the specified function pointer. */
    static FMOD_DSP_PROCESS_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_PROCESS_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_PROCESS_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_DSP_PROCESS_CALLBACK create(FMOD_DSP_PROCESS_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_PROCESS_CALLBACK) (struct FMOD_DSP_STATE * dsp_state, unsigned int length, struct FMOD_DSP_BUFFER_ARRAY const * inbufferarray, struct FMOD_DSP_BUFFER_ARRAY * outbufferarray, FMOD_BOOL inputsidle, FMOD_DSP_PROCESS_OPERATION op)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, @NativeType("unsigned int") int length, @FFMPointer @NativeType("struct FMOD_DSP_BUFFER_ARRAY const *") long inbufferarray, @FFMPointer @NativeType("struct FMOD_DSP_BUFFER_ARRAY *") long outbufferarray, @NativeType("FMOD_BOOL") int inputsidle, @NativeType("FMOD_DSP_PROCESS_OPERATION") int op);

}