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

/** Callback function: {@link #invoke FMOD_CODEC_FILE_READ_FUNC} */
@FunctionalInterface
@NativeType("FMOD_CODEC_FILE_READ_FUNC")
public interface FMOD_CODEC_FILE_READ_FUNC extends Callback {

    UpcallBinder<FMOD_CODEC_FILE_READ_FUNC> $ = ffmUpcall(FMOD_CODEC_FILE_READ_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_CODEC_FILE_READ_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_CODEC_FILE_READ_FUNC} instance from the specified function pointer. */
    static FMOD_CODEC_FILE_READ_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_CODEC_FILE_READ_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_CODEC_FILE_READ_FUNC} instance that delegates to the specified callback. */
    static FMOD_CODEC_FILE_READ_FUNC create(FMOD_CODEC_FILE_READ_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_CODEC_FILE_READ_FUNC) (struct FMOD_CODEC_STATE * codec_state, void * buffer, unsigned int sizebytes, unsigned int * bytesread)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_CODEC_STATE *") long codec_state, @FFMPointer @NativeType("void *") long buffer, @NativeType("unsigned int") int sizebytes, @FFMPointer @NativeType("unsigned int *") long bytesread);

}