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

/** Callback function: {@link #invoke FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC} */
@FunctionalInterface
@NativeType("FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC")
public interface FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC extends Callback {

    UpcallBinder<FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC> $ = ffmUpcall(FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC} instance from the specified function pointer. */
    static FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC} instance that delegates to the specified callback. */
    static FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC create(FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_PAN_GETROLLOFFGAIN_FUNC) (struct FMOD_DSP_STATE * dsp_state, FMOD_DSP_PAN_3D_ROLLOFF_TYPE rolloff, float distance, float mindistance, float maxdistance, float * gain)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, @NativeType("FMOD_DSP_PAN_3D_ROLLOFF_TYPE") int rolloff, float distance, float mindistance, float maxdistance, @FFMPointer @NativeType("float *") long gain);

}