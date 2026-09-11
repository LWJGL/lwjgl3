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

/** Callback function: {@link #invoke ALEVENTPROCSOFT} */
@FunctionalInterface
@NativeType("ALEVENTPROCSOFT")
public interface SOFTEventProc extends Callback {

    UpcallBinder<SOFTEventProc> $ = ffmUpcall(SOFTEventProc.class, ALC.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SOFTEventProc> binder() { return $; }

    /** Creates a {@code SOFTEventProc} instance from the specified function pointer. */
    static SOFTEventProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SOFTEventProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SOFTEventProc} instance that delegates to the specified callback. */
    static SOFTEventProc create(SOFTEventProc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ALEVENTPROCSOFT) (ALenum eventType, ALuint object, ALuint param, ALsizei length, ALchar const * message, ALvoid * userParam)} */
    void invoke(@NativeType("ALenum") int eventType, @NativeType("ALuint") int object, @NativeType("ALuint") int param, @NativeType("ALsizei") int length, @FFMPointer @NativeType("ALchar const *") long message, @FFMPointer @NativeType("ALvoid *") long userParam);

}