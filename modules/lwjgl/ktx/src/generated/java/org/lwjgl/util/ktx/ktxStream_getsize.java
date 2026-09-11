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

/** Callback function: {@link #invoke ktxStream_getsize} */
@FunctionalInterface
@NativeType("ktxStream_getsize")
public interface ktxStream_getsize extends Callback {

    UpcallBinder<ktxStream_getsize> $ = ffmUpcall(ktxStream_getsize.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_getsize> binder() { return $; }

    /** Creates a {@code ktxStream_getsize} instance from the specified function pointer. */
    static ktxStream_getsize create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_getsize createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_getsize} instance that delegates to the specified callback. */
    static ktxStream_getsize create(ktxStream_getsize instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_getsize) (ktxStream * str, ktx_size_t * const size)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @FFMPointer @NativeType("ktx_size_t * const") long size);

}