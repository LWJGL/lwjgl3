/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.openal;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ALDEBUGPROCEXT} */
@FunctionalInterface
@NativeType("ALDEBUGPROCEXT")
public interface EXTDebugProc extends Callback {

    UpcallBinder<EXTDebugProc> $ = ffmUpcall(EXTDebugProc.class, ALC.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<EXTDebugProc> binder() { return $; }

    /** Creates a {@code EXTDebugProc} instance from the specified function pointer. */
    static EXTDebugProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable EXTDebugProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code EXTDebugProc} instance that delegates to the specified callback. */
    static EXTDebugProc create(EXTDebugProc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ALDEBUGPROCEXT) (ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, ALchar const * message, ALvoid * userParam)} */
    void invoke(@NativeType("ALenum") int source, @NativeType("ALenum") int type, @NativeType("ALuint") int id, @NativeType("ALenum") int severity, @NativeType("ALsizei") int length, @FFMPointer @NativeType("ALchar const *") long message, @FFMPointer @NativeType("ALvoid *") long userParam);

}