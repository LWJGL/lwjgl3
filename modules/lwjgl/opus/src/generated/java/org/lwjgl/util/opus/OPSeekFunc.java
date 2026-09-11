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

/** Callback function: {@link #invoke op_seek_func} */
@FunctionalInterface
@NativeType("op_seek_func")
public interface OPSeekFunc extends Callback {

    UpcallBinder<OPSeekFunc> $ = ffmUpcall(OPSeekFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPSeekFunc> binder() { return $; }

    /** Creates a {@code OPSeekFunc} instance from the specified function pointer. */
    static OPSeekFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPSeekFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPSeekFunc} instance that delegates to the specified callback. */
    static OPSeekFunc create(OPSeekFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* op_seek_func) (void * _stream, long long _offset, int _whence)} */
    int invoke(@FFMPointer @NativeType("void *") long _stream, @NativeType("long long") long _offset, int _whence);

}