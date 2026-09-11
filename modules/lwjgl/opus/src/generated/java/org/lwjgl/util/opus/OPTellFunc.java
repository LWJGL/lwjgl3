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

/** Callback function: {@link #invoke op_tell_func} */
@FunctionalInterface
@NativeType("op_tell_func")
public interface OPTellFunc extends Callback {

    UpcallBinder<OPTellFunc> $ = ffmUpcall(OPTellFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPTellFunc> binder() { return $; }

    /** Creates a {@code OPTellFunc} instance from the specified function pointer. */
    static OPTellFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPTellFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPTellFunc} instance that delegates to the specified callback. */
    static OPTellFunc create(OPTellFunc instance) { return $.container(instance, instance.address()); }

    /** {@code long long (* op_tell_func) (void * _stream)} */
    @NativeType("long long") long invoke(@FFMPointer @NativeType("void *") long _stream);

}