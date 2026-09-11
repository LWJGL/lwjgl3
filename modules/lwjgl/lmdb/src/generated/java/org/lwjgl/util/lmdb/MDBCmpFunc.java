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

/** Callback function: {@link #invoke MDB_cmp_func *} */
@FunctionalInterface
@NativeType("MDB_cmp_func *")
public interface MDBCmpFunc extends Callback {

    UpcallBinder<MDBCmpFunc> $ = ffmUpcall(MDBCmpFunc.class, LMDB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MDBCmpFunc> binder() { return $; }

    /** Creates a {@code MDBCmpFunc} instance from the specified function pointer. */
    static MDBCmpFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MDBCmpFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MDBCmpFunc} instance that delegates to the specified callback. */
    static MDBCmpFunc create(MDBCmpFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* MDB_cmp_func *) (MDB_val const * a, MDB_val const * b)} */
    int invoke(@FFMPointer @NativeType("MDB_val const *") long a, @FFMPointer @NativeType("MDB_val const *") long b);

}