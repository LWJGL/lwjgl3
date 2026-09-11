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

/** Callback function: {@link #invoke ope_close_func} */
@FunctionalInterface
@NativeType("ope_close_func")
public interface OPECloseFunc extends Callback {

    UpcallBinder<OPECloseFunc> $ = ffmUpcall(OPECloseFunc.class, Opus.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<OPECloseFunc> binder() { return $; }

    /** Creates a {@code OPECloseFunc} instance from the specified function pointer. */
    static OPECloseFunc create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable OPECloseFunc createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code OPECloseFunc} instance that delegates to the specified callback. */
    static OPECloseFunc create(OPECloseFunc instance) { return $.container(instance, instance.address()); }

    /** {@code int (* ope_close_func) (void * user_data)} */
    int invoke(@FFMPointer @NativeType("void *") long user_data);

}