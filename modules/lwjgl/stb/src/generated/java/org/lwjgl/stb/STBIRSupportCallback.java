/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.stb;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke stbir__support_callback *} */
@FunctionalInterface
@NativeType("stbir__support_callback *")
public interface STBIRSupportCallback extends Callback {

    UpcallBinder<STBIRSupportCallback> $ = ffmUpcall(STBIRSupportCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIRSupportCallback> binder() { return $; }

    /** Creates a {@code STBIRSupportCallback} instance from the specified function pointer. */
    static STBIRSupportCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIRSupportCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIRSupportCallback} instance that delegates to the specified callback. */
    static STBIRSupportCallback create(STBIRSupportCallback instance) { return $.container(instance, instance.address()); }

    /** {@code float (* stbir__support_callback *) (float scale, void * user_data)} */
    float invoke(float scale, @FFMPointer @NativeType("void *") long user_data);

}