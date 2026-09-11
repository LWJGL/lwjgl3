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
@NativeType("void (*) (cl_mem, void *)")
public interface CLMemObjectDestructorCallback extends Callback {

    UpcallBinder<CLMemObjectDestructorCallback> $ = ffmUpcall(CLMemObjectDestructorCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLMemObjectDestructorCallback> binder() { return $; }

    /** Creates a {@code CLMemObjectDestructorCallback} instance from the specified function pointer. */
    static CLMemObjectDestructorCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLMemObjectDestructorCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLMemObjectDestructorCallback} instance that delegates to the specified callback. */
    static CLMemObjectDestructorCallback create(CLMemObjectDestructorCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_mem memobj, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_mem") long memobj, @FFMPointer @NativeType("void *") long user_data);

}