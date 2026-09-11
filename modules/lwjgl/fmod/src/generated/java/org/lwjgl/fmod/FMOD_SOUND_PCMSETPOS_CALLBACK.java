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

/** Callback function: {@link #invoke FMOD_SOUND_PCMSETPOS_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_SOUND_PCMSETPOS_CALLBACK")
public interface FMOD_SOUND_PCMSETPOS_CALLBACK extends Callback {

    UpcallBinder<FMOD_SOUND_PCMSETPOS_CALLBACK> $ = ffmUpcall(FMOD_SOUND_PCMSETPOS_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_SOUND_PCMSETPOS_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_SOUND_PCMSETPOS_CALLBACK} instance from the specified function pointer. */
    static FMOD_SOUND_PCMSETPOS_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_SOUND_PCMSETPOS_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_SOUND_PCMSETPOS_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_SOUND_PCMSETPOS_CALLBACK create(FMOD_SOUND_PCMSETPOS_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_SOUND_PCMSETPOS_CALLBACK) (FMOD_SOUND * sound, int subsound, unsigned int position, FMOD_TIMEUNIT postype)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("FMOD_SOUND *") long sound, int subsound, @NativeType("unsigned int") int position, @NativeType("FMOD_TIMEUNIT") int postype);

}