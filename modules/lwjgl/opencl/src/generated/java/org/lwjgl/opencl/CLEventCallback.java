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
@NativeType("void (*) (cl_event, cl_int, void *)")
public interface CLEventCallback extends Callback {

    UpcallBinder<CLEventCallback> $ = ffmUpcall(CLEventCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLEventCallback> binder() { return $; }

    /** Creates a {@code CLEventCallback} instance from the specified function pointer. */
    static CLEventCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLEventCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLEventCallback} instance that delegates to the specified callback. */
    static CLEventCallback create(CLEventCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_event event, cl_int event_command_exec_status, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_event") long event, @NativeType("cl_int") int event_command_exec_status, @FFMPointer @NativeType("void *") long user_data);

}