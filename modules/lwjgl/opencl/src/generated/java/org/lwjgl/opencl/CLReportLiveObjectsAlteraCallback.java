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
@NativeType("void (*) (void *, void *, char const *, cl_uint)")
public interface CLReportLiveObjectsAlteraCallback extends Callback {

    UpcallBinder<CLReportLiveObjectsAlteraCallback> $ = ffmUpcall(CLReportLiveObjectsAlteraCallback.class, CL.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<CLReportLiveObjectsAlteraCallback> binder() { return $; }

    /** Creates a {@code CLReportLiveObjectsAlteraCallback} instance from the specified function pointer. */
    static CLReportLiveObjectsAlteraCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable CLReportLiveObjectsAlteraCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code CLReportLiveObjectsAlteraCallback} instance that delegates to the specified callback. */
    static CLReportLiveObjectsAlteraCallback create(CLReportLiveObjectsAlteraCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * user_data, void * obj_ptr, char const * type_name, cl_uint refcount)} */
    void invoke(@FFMPointer @NativeType("void *") long user_data, @FFMPointer @NativeType("void *") long obj_ptr, @FFMPointer @NativeType("char const *") long type_name, @NativeType("cl_uint") int refcount);

}