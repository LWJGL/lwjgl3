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

/** Callback function: {@link #invoke FMOD_CHANNELCONTROL_CALLBACK} */
@FunctionalInterface
@NativeType("FMOD_CHANNELCONTROL_CALLBACK")
public interface FMOD_CHANNELCONTROL_CALLBACK extends Callback {

    UpcallBinder<FMOD_CHANNELCONTROL_CALLBACK> $ = ffmUpcall(FMOD_CHANNELCONTROL_CALLBACK.class, FMODStudio.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<FMOD_CHANNELCONTROL_CALLBACK> binder() { return $; }

    /** Creates a {@code FMOD_CHANNELCONTROL_CALLBACK} instance from the specified function pointer. */
    static FMOD_CHANNELCONTROL_CALLBACK create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable FMOD_CHANNELCONTROL_CALLBACK createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code FMOD_CHANNELCONTROL_CALLBACK} instance that delegates to the specified callback. */
    static FMOD_CHANNELCONTROL_CALLBACK create(FMOD_CHANNELCONTROL_CALLBACK instance) { return $.container(instance, instance.address()); }

    /** {@code FMOD_RESULT (* FMOD_CHANNELCONTROL_CALLBACK) (FMOD_CHANNELCONTROL * channelcontrol, FMOD_CHANNELCONTROL_TYPE controltype, FMOD_CHANNELCONTROL_CALLBACK_TYPE callbacktype, void * commanddata1, void * commanddata2)} */
    @FFMUnsigned @NativeType("FMOD_RESULT") int invoke(@FFMPointer @NativeType("FMOD_CHANNELCONTROL *") long channelcontrol, @NativeType("FMOD_CHANNELCONTROL_TYPE") int controltype, @NativeType("FMOD_CHANNELCONTROL_CALLBACK_TYPE") int callbacktype, @FFMPointer @NativeType("void *") long commanddata1, @FFMPointer @NativeType("void *") long commanddata2);

}