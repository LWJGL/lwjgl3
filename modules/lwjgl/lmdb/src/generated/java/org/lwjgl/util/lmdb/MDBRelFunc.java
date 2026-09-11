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

/** Callback function: {@link #invoke MDB_rel_func *} */
@FunctionalInterface
@NativeType("MDB_rel_func *")
public interface MDBRelFunc extends Callback {

    UpcallBinder<MDBRelFunc> $ = ffmUpcall(MDBRelFunc.class, LMDB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MDBRelFunc> binder() { return $; }

    /** Creates a {@code MDBRelFunc} instance from the specified function pointer. */
    static MDBRelFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MDBRelFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MDBRelFunc} instance that delegates to the specified callback. */
    static MDBRelFunc create(MDBRelFunc instance) { return $.container(instance, instance.address()); }

    /** {@code void (* MDB_rel_func *) (MDB_val * item, void * oldptr, void * newptr, void * relctx)} */
    void invoke(@FFMPointer @NativeType("MDB_val *") long item, @FFMPointer @NativeType("void *") long oldptr, @FFMPointer @NativeType("void *") long newptr, @FFMPointer @NativeType("void *") long relctx);

}