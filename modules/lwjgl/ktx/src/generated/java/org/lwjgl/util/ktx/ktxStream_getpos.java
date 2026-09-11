/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke ktxStream_getpos} */
@FunctionalInterface
@NativeType("ktxStream_getpos")
public interface ktxStream_getpos extends Callback {

    UpcallBinder<ktxStream_getpos> $ = ffmUpcall(ktxStream_getpos.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_getpos> binder() { return $; }

    /** Creates a {@code ktxStream_getpos} instance from the specified function pointer. */
    static ktxStream_getpos create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_getpos createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_getpos} instance that delegates to the specified callback. */
    static ktxStream_getpos create(ktxStream_getpos instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_getpos) (ktxStream * str, ktx_off_t * const offset)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @FFMPointer @NativeType("ktx_off_t * const") long offset);

}