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

/** Callback function: {@link #invoke MDB_enc_func *} */
@FunctionalInterface
@NativeType("MDB_enc_func *")
public interface MDBEncFunc extends Callback {

    UpcallBinder<MDBEncFunc> $ = ffmUpcall(MDBEncFunc.class, LMDB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MDBEncFunc> binder() { return $; }

    /** Creates a {@code MDBEncFunc} instance from the specified function pointer. */
    static MDBEncFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MDBEncFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MDBEncFunc} instance that delegates to the specified callback. */
    static MDBEncFunc create(MDBEncFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* MDB_enc_func *) (MDB_val const * src, MDB_val * dst, MDB_val const * key, int encdec)} */
    int invoke(@FFMPointer @NativeType("MDB_val const *") long src, @FFMPointer @NativeType("MDB_val *") long dst, @FFMPointer @NativeType("MDB_val const *") long key, @FFMBooleanInt @NativeType("int") boolean encdec);

}