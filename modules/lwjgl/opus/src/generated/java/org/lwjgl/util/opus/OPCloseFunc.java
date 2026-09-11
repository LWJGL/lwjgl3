/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.opus;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke op_close_func} */
@FunctionalInterface
@NativeType("op_close_func")
public interface OPCloseFunc extends Callback {

    UpcallBinder<OPCloseFunc> $ = ffmUpcall(OPCloseFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPCloseFunc> binder() { return $; }

    /** Creates a {@code OPCloseFunc} instance from the specified function pointer. */
    static OPCloseFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPCloseFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPCloseFunc} instance that delegates to the specified callback. */
    static OPCloseFunc create(OPCloseFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* op_close_func) (void * _stream)} */
    int invoke(@FFMPointer @NativeType("void *") long _stream);

}