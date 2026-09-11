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

/** Callback function: {@link #invoke ktxStream_read} */
@FunctionalInterface
@NativeType("ktxStream_read")
public interface ktxStream_read extends Callback {

    UpcallBinder<ktxStream_read> $ = ffmUpcall(ktxStream_read.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ktxStream_read> binder() { return $; }

    /** Creates a {@code ktxStream_read} instance from the specified function pointer. */
    static ktxStream_read create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ktxStream_read createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ktxStream_read} instance that delegates to the specified callback. */
    static ktxStream_read create(ktxStream_read instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* ktxStream_read) (ktxStream * str, void * dst, ktx_size_t const count)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(@FFMPointer @NativeType("ktxStream *") long str, @FFMPointer @NativeType("void *") long dst, @FFMPointer @NativeType("ktx_size_t const") long count);

}