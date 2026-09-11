/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.ktx;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke PFNKTXITERCB} */
@FunctionalInterface
@NativeType("PFNKTXITERCB")
public interface PFNKTXITERCB extends Callback {

    UpcallBinder<PFNKTXITERCB> $ = ffmUpcall(PFNKTXITERCB.class, KTX.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<PFNKTXITERCB> binder() { return $; }

    /** Creates a {@code PFNKTXITERCB} instance from the specified function pointer. */
    static PFNKTXITERCB create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable PFNKTXITERCB createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code PFNKTXITERCB} instance that delegates to the specified callback. */
    static PFNKTXITERCB create(PFNKTXITERCB instance) { return $.container(instance, instance.address()); }

    /** {@code KTX_error_code (* PFNKTXITERCB) (int miplevel, int face, int width, int height, int depth, ktx_uint64_t faceLodSize, void * pixels, void * userdata)} */
    @FFMUnsigned @NativeType("KTX_error_code") int invoke(int miplevel, int face, int width, int height, int depth, @NativeType("ktx_uint64_t") long faceLodSize, @FFMPointer @NativeType("void *") long pixels, @FFMPointer @NativeType("void *") long userdata);

}