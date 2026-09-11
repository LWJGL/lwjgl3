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

/** Callback function: {@link #invoke MDB_msg_func *} */
@FunctionalInterface
@NativeType("MDB_msg_func *")
public interface MDBMsgFunc extends Callback {

    UpcallBinder<MDBMsgFunc> $ = ffmUpcall(MDBMsgFunc.class, LMDB.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MDBMsgFunc> binder() { return $; }

    /** Creates a {@code MDBMsgFunc} instance from the specified function pointer. */
    static MDBMsgFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MDBMsgFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MDBMsgFunc} instance that delegates to the specified callback. */
    static MDBMsgFunc create(MDBMsgFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* MDB_msg_func *) (char const * msg, void * ctx)} */
    int invoke(@FFMPointer @NativeType("char const *") long msg, @FFMPointer @NativeType("void *") long ctx);

}