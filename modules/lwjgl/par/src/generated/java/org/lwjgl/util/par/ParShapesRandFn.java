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

/** Callback function: {@link #invoke par_shapes_rand_fn} */
@FunctionalInterface
@NativeType("par_shapes_rand_fn")
public interface ParShapesRandFn extends Callback {

    UpcallBinder<ParShapesRandFn> $ = ffmUpcall(ParShapesRandFn.class, ParShapes.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<ParShapesRandFn> binder() { return $; }

    /** Creates a {@code ParShapesRandFn} instance from the specified function pointer. */
    static ParShapesRandFn create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable ParShapesRandFn createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code ParShapesRandFn} instance that delegates to the specified callback. */
    static ParShapesRandFn create(ParShapesRandFn instance) { return $.container(instance, instance.address()); }

    /** {@code float (* par_shapes_rand_fn) (void * context)} */
    float invoke(@FFMPointer @NativeType("void *") long context);

}