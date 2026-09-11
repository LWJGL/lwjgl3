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
@NativeType("void (*) (cl_context, void *)")
public interface CLContextDestructorCallback extends Callback {

    UpcallBinder<CLContextDestructorCallback> $ = ffmUpcall(CLContextDestructorCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLContextDestructorCallback> binder() { return $; }

    /** Creates a {@code CLContextDestructorCallback} instance from the specified function pointer. */
    static CLContextDestructorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLContextDestructorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLContextDestructorCallback} instance that delegates to the specified callback. */
    static CLContextDestructorCallback create(CLContextDestructorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_context context, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_context") long context, @FFMPointer @NativeType("void *") long user_data);

}