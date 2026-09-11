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

/** Callback function: {@link #invoke ALBUFFERCALLBACKTYPESOFT} */
@FunctionalInterface
@NativeType("ALBUFFERCALLBACKTYPESOFT")
public interface SOFTCallbackBufferType extends Callback {

    UpcallBinder<SOFTCallbackBufferType> $ = ffmUpcall(SOFTCallbackBufferType.class, ALC.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<SOFTCallbackBufferType> binder() { return $; }

    /** Creates a {@code SOFTCallbackBufferType} instance from the specified function pointer. */
    static SOFTCallbackBufferType create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable SOFTCallbackBufferType createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code SOFTCallbackBufferType} instance that delegates to the specified callback. */
    static SOFTCallbackBufferType create(SOFTCallbackBufferType instance) { return $.container(instance, instance.address()); }

    /** {@code ALsizei (* ALBUFFERCALLBACKTYPESOFT) (ALvoid * userptr, ALvoid * sampledata, ALsizei numbytes)} */
    @NativeType("ALsizei") int invoke(@FFMPointer @NativeType("ALvoid *") long userptr, @FFMPointer @NativeType("ALvoid *") long sampledata, @NativeType("ALsizei") int numbytes);

}