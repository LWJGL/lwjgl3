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
@NativeType("int (*) (void *, unsigned int, unsigned int)")
public interface MeshoptEquals extends Callback {

    UpcallBinder<MeshoptEquals> $ = ffmUpcall(MeshoptEquals.class, MeshOptimizer.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MeshoptEquals> binder() { return $; }

    /** Creates a {@code MeshoptEquals} instance from the specified function pointer. */
    static MeshoptEquals create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MeshoptEquals createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MeshoptEquals} instance that delegates to the specified callback. */
    static MeshoptEquals create(MeshoptEquals instance) { return $.container(instance, instance.address()); }

    /** {@code int (*) (void * context, unsigned int index_a, unsigned int index_b)} */
    int invoke(@FFMPointer @NativeType("void *") long context, @NativeType("unsigned int") int index_a, @NativeType("unsigned int") int index_b);

}