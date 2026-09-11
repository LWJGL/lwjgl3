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

/** Callback function: {@link #invoke ALCEVENTPROCTYPESOFT} */
@FunctionalInterface
@NativeType("ALCEVENTPROCTYPESOFT")
public interface SOFTSystemEventProc extends Callback {

    UpcallBinder<SOFTSystemEventProc> $ = ffmUpcall(SOFTSystemEventProc.class, ALC.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SOFTSystemEventProc> binder() { return $; }

    /** Creates a {@code SOFTSystemEventProc} instance from the specified function pointer. */
    static SOFTSystemEventProc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SOFTSystemEventProc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SOFTSystemEventProc} instance that delegates to the specified callback. */
    static SOFTSystemEventProc create(SOFTSystemEventProc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* ALCEVENTPROCTYPESOFT) (ALCenum eventType, ALCenum deviceType, ALCdevice * device, ALCsizei length, ALCchar const * message, ALCvoid * userParam)} */
    void invoke(@NativeType("ALCenum") int eventType, @NativeType("ALCenum") int deviceType, @FFMPointer @NativeType("ALCdevice *") long device, @NativeType("ALCsizei") int length, @FFMPointer @NativeType("ALCchar const *") long message, @FFMPointer @NativeType("ALCvoid *") long userParam);

}