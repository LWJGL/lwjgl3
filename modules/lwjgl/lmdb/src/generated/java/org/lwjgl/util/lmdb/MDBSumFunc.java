/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.lmdb;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke MDB_sum_func *} */
@FunctionalInterface
@NativeType("MDB_sum_func *")
public interface MDBSumFunc extends Callback {

    UpcallBinder<MDBSumFunc> $ = ffmUpcall(MDBSumFunc.class, LMDB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MDBSumFunc> binder() { return $; }

    /** Creates a {@code MDBSumFunc} instance from the specified function pointer. */
    static MDBSumFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MDBSumFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MDBSumFunc} instance that delegates to the specified callback. */
    static MDBSumFunc create(MDBSumFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* MDB_sum_func *) (MDB_val const * src, MDB_val * dst, MDB_val const * key)} */
    void invoke(@FFMPointer @NativeType("MDB_val const *") long src, @FFMPointer @NativeType("MDB_val *") long dst, @FFMPointer @NativeType("MDB_val const *") long key);

}