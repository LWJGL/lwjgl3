/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.meshoptimizer;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void (*) (void *)")
public interface MeshoptDeallocate extends Callback {

    UpcallBinder<MeshoptDeallocate> $ = ffmUpcall(MeshoptDeallocate.class, MeshOptimizer.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MeshoptDeallocate> binder() { return $; }

    /** Creates a {@code MeshoptDeallocate} instance from the specified function pointer. */
    static MeshoptDeallocate create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MeshoptDeallocate createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MeshoptDeallocate} instance that delegates to the specified callback. */
    static MeshoptDeallocate create(MeshoptDeallocate instance) { return $.container(instance, instance.address()); }

    /** {@code void (*) (void * ptr)} */
    void invoke(@FFMPointer @NativeType("void *") long ptr);

}