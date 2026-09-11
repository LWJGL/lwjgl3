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

/** Callback function: {@link #invoke op_read_func} */
@FunctionalInterface
@NativeType("op_read_func")
public interface OPReadFunc extends Callback {

    UpcallBinder<OPReadFunc> $ = ffmUpcall(OPReadFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPReadFunc> binder() { return $; }

    /** Creates a {@code OPReadFunc} instance from the specified function pointer. */
    static OPReadFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPReadFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPReadFunc} instance that delegates to the specified callback. */
    static OPReadFunc create(OPReadFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* op_read_func) (void * _stream, unsigned char * _ptr, int _nbytes)} */
    int invoke(@FFMPointer @NativeType("void *") long _stream, @FFMPointer @NativeType("unsigned char *") long _ptr, int _nbytes);

}