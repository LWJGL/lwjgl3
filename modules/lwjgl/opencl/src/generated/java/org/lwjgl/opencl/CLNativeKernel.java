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
@NativeType("void (*) (void *)")
public interface CLNativeKernel extends Callback {

    UpcallBinder<CLNativeKernel> $ = ffmUpcall(CLNativeKernel.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLNativeKernel> binder() { return $; }

    /** Creates a {@code CLNativeKernel} instance from the specified function pointer. */
    static CLNativeKernel create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLNativeKernel createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLNativeKernel} instance that delegates to the specified callback. */
    static CLNativeKernel create(CLNativeKernel instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * args)} */
    void invoke(@FFMPointer @NativeType("void *") long args);

}