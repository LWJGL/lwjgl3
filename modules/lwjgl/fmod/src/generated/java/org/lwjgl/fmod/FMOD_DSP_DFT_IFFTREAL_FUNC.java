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

/** Callback function: {@link #invoke FMOD_DSP_DFT_IFFTREAL_FUNC} */
@FunctionalInterface
@NativeType("FMOD_DSP_DFT_IFFTREAL_FUNC")
public interface FMOD_DSP_DFT_IFFTREAL_FUNC extends Callback {

    UpcallBinder<FMOD_DSP_DFT_IFFTREAL_FUNC> $ = ffmUpcall(FMOD_DSP_DFT_IFFTREAL_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_DSP_DFT_IFFTREAL_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_DSP_DFT_IFFTREAL_FUNC} instance from the specified function pointer. */
    static FMOD_DSP_DFT_IFFTREAL_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_DSP_DFT_IFFTREAL_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_DSP_DFT_IFFTREAL_FUNC} instance that delegates to the specified callback. */
    static FMOD_DSP_DFT_IFFTREAL_FUNC create(FMOD_DSP_DFT_IFFTREAL_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_DSP_DFT_IFFTREAL_FUNC) (struct FMOD_DSP_STATE * dsp_state, int size, struct FMOD_COMPLEX const * dft, float * signal, float const * window, int signalhop)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_DSP_STATE *") long dsp_state, int size, @FFMPointer @NativeType("struct FMOD_COMPLEX const *") long dft, @FFMPointer @NativeType("float *") long signal, @FFMPointer @NativeType("float const *") long window, int signalhop);

}