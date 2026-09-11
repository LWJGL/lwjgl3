/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.opencl;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (cl_char const *, void const *, size_t, void *)")
public interface CLContextCallback extends Callback {

    UpcallBinder<CLContextCallback> $ = ffmUpcall(CLContextCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLContextCallback> binder() { return $; }

    /** Creates a {@code CLContextCallback} instance from the specified function pointer. */
    static CLContextCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLContextCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLContextCallback} instance that delegates to the specified callback. */
    static CLContextCallback create(CLContextCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_char const * errinfo, void const * private_info, size_t cb, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_char const *") long errinfo, @FFMPointer @NativeType("void const *") long private_info, @FFMPointer @NativeType("size_t") long cb, @FFMPointer @NativeType("void *") long user_data);

}