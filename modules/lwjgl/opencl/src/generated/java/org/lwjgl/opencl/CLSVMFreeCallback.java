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
@NativeType("void (*) (cl_command_queue, cl_uint, void **, void *)")
public interface CLSVMFreeCallback extends Callback {

    UpcallBinder<CLSVMFreeCallback> $ = ffmUpcall(CLSVMFreeCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLSVMFreeCallback> binder() { return $; }

    /** Creates a {@code CLSVMFreeCallback} instance from the specified function pointer. */
    static CLSVMFreeCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLSVMFreeCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLSVMFreeCallback} instance that delegates to the specified callback. */
    static CLSVMFreeCallback create(CLSVMFreeCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (cl_command_queue queue, cl_uint num_svm_pointers, void ** svm_pointers, void * user_data)} */
    void invoke(@FFMPointer @NativeType("cl_command_queue") long queue, @NativeType("cl_uint") int num_svm_pointers, @FFMPointer @NativeType("void **") long svm_pointers, @FFMPointer @NativeType("void *") long user_data);

}