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

/** Callback function: {@link #invoke ktxStream_write} */
@FunctionalInterface
@NativeType("ktxStream_write")
public interface ktxStream_write extends Callback {

    UpcallBinder<ktxStream_write> $ = ffmUpcall(ktxStream_write.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_write> binder() { return $; }

    /** Creates a {@code ktxStream_write} instance from the specified function pointer. */
    static ktxStream_write create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_write createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_write} instance that delegates to the specified callback. */
    static ktxStream_write create(ktxStream_write instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_write) (ktxStream * str, void const * src, ktx_size_t const size, ktx_size_t const count)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @FFMPointer @NativeType("void const *") long src, @FFMPointer @NativeType("ktx_size_t const") long size, @FFMPointer @NativeType("ktx_size_t const") long count);

}