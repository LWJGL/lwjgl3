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

/** Callback function: {@link #invoke ktxStream_setpos} */
@FunctionalInterface
@NativeType("ktxStream_setpos")
public interface ktxStream_setpos extends Callback {

    UpcallBinder<ktxStream_setpos> $ = ffmUpcall(ktxStream_setpos.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_setpos> binder() { return $; }

    /** Creates a {@code ktxStream_setpos} instance from the specified function pointer. */
    static ktxStream_setpos create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_setpos createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_setpos} instance that delegates to the specified callback. */
    static ktxStream_setpos create(ktxStream_setpos instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_setpos) (ktxStream * str, ktx_off_t const offset)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @NativeType("ktx_off_t const") long offset);

}