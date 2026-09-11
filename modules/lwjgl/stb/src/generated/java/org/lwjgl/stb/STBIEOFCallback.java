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

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("int (*) (void *)")
public interface STBIEOFCallback extends Callback {

    UpcallBinder<STBIEOFCallback> $ = ffmUpcall(STBIEOFCallback.class, STB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<STBIEOFCallback> binder() { return $; }

    /** Creates a {@code STBIEOFCallback} instance from the specified function pointer. */
    static STBIEOFCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable STBIEOFCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code STBIEOFCallback} instance that delegates to the specified callback. */
    static STBIEOFCallback create(STBIEOFCallback instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * user)} */
    int invoke(@FFMPointer @NativeType("void *") long user);

}