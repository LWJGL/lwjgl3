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

/** Callback function: {@link #invoke FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK")
public interface FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK extends Callback {

    UpcallBinder<FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK> $ = ffmUpcall(FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK} instance from the specified function pointer. */
    static FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK create(FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_OUTPUT_OBJECT3DUPDATE_CALLBACK) (struct FMOD_OUTPUT_STATE * output_state, void * object3d, struct FMOD_OUTPUT_OBJECT3DINFO const * info)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("struct FMOD_OUTPUT_STATE *") long output_state, @FFMPointer @NativeType("void *") long object3d, @FFMPointer @NativeType("struct FMOD_OUTPUT_OBJECT3DINFO const *") long info);

}