/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.par;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke parsl_advection_callback} */
@FunctionalInterface
@NativeType("parsl_advection_callback")
public interface ParSLAdvectionCallback extends Callback {

    UpcallBinder<ParSLAdvectionCallback> $ = ffmUpcall(ParSLAdvectionCallback.class, ParShapes.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ParSLAdvectionCallback> binder() { return $; }

    /** Creates a {@code ParSLAdvectionCallback} instance from the specified function pointer. */
    static ParSLAdvectionCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ParSLAdvectionCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ParSLAdvectionCallback} instance that delegates to the specified callback. */
    static ParSLAdvectionCallback create(ParSLAdvectionCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void (* parsl_advection_callback) (parsl_position * point, void * userdata)} */
    void invoke(@FFMPointer @NativeType("parsl_position *") long point, @FFMPointer @NativeType("void *") long userdata);

}