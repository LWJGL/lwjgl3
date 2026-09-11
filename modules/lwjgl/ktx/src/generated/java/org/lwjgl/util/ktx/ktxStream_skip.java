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

/** Callback function: {@link #invoke ktxStream_skip} */
@FunctionalInterface
@NativeType("ktxStream_skip")
public interface ktxStream_skip extends Callback {

    UpcallBinder<ktxStream_skip> $ = ffmUpcall(ktxStream_skip.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_skip> binder() { return $; }

    /** Creates a {@code ktxStream_skip} instance from the specified function pointer. */
    static ktxStream_skip create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_skip createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_skip} instance that delegates to the specified callback. */
    static ktxStream_skip create(ktxStream_skip instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_skip) (ktxStream * str, ktx_size_t const count)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @FFMPointer @NativeType("ktx_size_t const") long count);

}