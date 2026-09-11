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

/** Callback function: {@link #invoke FMOD_FILE_ASYNCDONE_FUNC} */
@FunctionalInterface
@NativeType("FMOD_FILE_ASYNCDONE_FUNC")
public interface FMOD_FILE_ASYNCDONE_FUNC extends Callback {

    UpcallBinder<FMOD_FILE_ASYNCDONE_FUNC> $ = ffmUpcall(FMOD_FILE_ASYNCDONE_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_FILE_ASYNCDONE_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_FILE_ASYNCDONE_FUNC} instance from the specified function pointer. */
    static FMOD_FILE_ASYNCDONE_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_FILE_ASYNCDONE_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_FILE_ASYNCDONE_FUNC} instance that delegates to the specified callback. */
    static FMOD_FILE_ASYNCDONE_FUNC create(FMOD_FILE_ASYNCDONE_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FMOD_FILE_ASYNCDONE_FUNC) (struct FMOD_ASYNCREADINFO * info, FMOD_RESULT result)} */
    void invoke(@FFMPointer @NativeType("struct FMOD_ASYNCREADINFO *") long info, @NativeType("FMOD_RESULT") int result);

}