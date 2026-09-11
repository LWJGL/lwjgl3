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

/** Callback function: {@link #invoke FMOD_OUTPUT_LOG_FUNC} */
@FunctionalInterface
@NativeType("FMOD_OUTPUT_LOG_FUNC")
public interface FMOD_OUTPUT_LOG_FUNC extends Callback {

    UpcallBinder<FMOD_OUTPUT_LOG_FUNC> $ = ffmUpcall(FMOD_OUTPUT_LOG_FUNC.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_OUTPUT_LOG_FUNC> binder() { return $; }

    /** Creates a {@code FMOD_OUTPUT_LOG_FUNC} instance from the specified function pointer. */
    static FMOD_OUTPUT_LOG_FUNC create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_OUTPUT_LOG_FUNC createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_OUTPUT_LOG_FUNC} instance that delegates to the specified callback. */
    static FMOD_OUTPUT_LOG_FUNC create(FMOD_OUTPUT_LOG_FUNC instance) { return $.container(instance, instance.address()); }

    /** {@code void (* FMOD_OUTPUT_LOG_FUNC) (FMOD_DEBUG_FLAGS level, char const * file, int line, char const * function, char const * string)} */
    void invoke(@NativeType("FMOD_DEBUG_FLAGS") int level, @FFMPointer @NativeType("char const *") long file, int line, @FFMPointer @NativeType("char const *") long function, @FFMPointer @NativeType("char const *") long string);

}