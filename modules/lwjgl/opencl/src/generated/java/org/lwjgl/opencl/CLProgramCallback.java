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
@NativeType("void (*) (cl_program, void *)")
public interface CLProgramCallback extends Callback {

    UpcallBinder<CLProgramCallback> $ = ffmUpcall(CLProgramCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLProgramCallback> binder() { return $; }

    /** Creates a {@code CLProgramCallback} instance from the specified function pointer. */
    static CLProgramCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLProgramCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLProgramCallback} instance that delegates to the specified callback. */
    static CLProgramCallback create(CLProgramCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_program program, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_program") long program, @FFMPointer @NativeType("void *") long user_data);

}