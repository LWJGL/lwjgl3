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

/** Callback function: {@link #invoke FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC} */
@FunctionalInterface
@NativeType("FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC")
public interface FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC extends Callback {

    UpcallBinder<FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC> $ = ffmUpcall(FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC} instance from the specified function pointer. */
    static FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC} instance that delegates to the specified callback. */
    static FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC create(FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_PAN_SUMSTEREOTOSURROUNDMATRIX_FUNC) (struct FMOD_DSP_STATE * dsp_state, FMOD_SPEAKERMODE targetSpeakerMode, float direction, float extent, float rotation, float lowFrequencyGain, float overallGain, int matrixHop, float * matrix)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, @NativeType("FMOD_SPEAKERMODE") int targetSpeakerMode, float direction, float extent, float rotation, float lowFrequencyGain, float overallGain, int matrixHop, @FFMPointer @NativeType("float *") long matrix);

}