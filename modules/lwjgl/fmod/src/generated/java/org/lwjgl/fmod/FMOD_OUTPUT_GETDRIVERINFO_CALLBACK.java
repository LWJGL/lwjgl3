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

/** Callback function: {@link #invoke FMOD_OUTPUT_GETDRIVERINFO_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_OUTPUT_GETDRIVERINFO_CALLBACK")
public interface FMOD_OUTPUT_GETDRIVERINFO_CALLBACK extends Callback {

    UpcallBinder<FMOD_OUTPUT_GETDRIVERINFO_CALLBACK> $ = ffmUpcall(FMOD_OUTPUT_GETDRIVERINFO_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_OUTPUT_GETDRIVERINFO_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_OUTPUT_GETDRIVERINFO_CALLBACK} instance from the specified function pointer. */
    static FMOD_OUTPUT_GETDRIVERINFO_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_OUTPUT_GETDRIVERINFO_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_OUTPUT_GETDRIVERINFO_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_OUTPUT_GETDRIVERINFO_CALLBACK create(FMOD_OUTPUT_GETDRIVERINFO_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_OUTPUT_GETDRIVERINFO_CALLBACK) (struct FMOD_OUTPUT_STATE * output_state, int id, char * name, int namelen, FMOD_GUID * guid, int * systemrate, FMOD_SPEAKERMODE * speakermode, int * speakermodechannels)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_OUTPUT_STATE *") long output_state, int id, @FFMPointer @NativeType("char *") long name, int namelen, @FFMPointer @NativeType("FMOD_GUID *") long guid, @FFMPointer @NativeType("int *") long systemrate, @FFMPointer @NativeType("FMOD_SPEAKERMODE *") long speakermode, @FFMPointer @NativeType("int *") long speakermodechannels);

}