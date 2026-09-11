/*
 * Copyright LWJGL. All rights reserved.
 * License terms: https://www.lwjgl.org/license
 * MACHINE GENERATED FILE, DO NOT EDIT
 */
package org.lwjgl.util.msdfgen;

import org.jspecify.annotations.*;

import org.lwjgl.system.*;
import org.lwjgl.system.ffm.*;

import static org.lwjgl.system.MemoryUtil.*;
import static org.lwjgl.system.ffm.FFM.*;

/** Callback function: {@link #invoke (* anonymous)} */
@FunctionalInterface
@NativeType("void * (*) (char const *)")
public interface MSDFGenFTLoadCallback extends Callback {

    UpcallBinder<MSDFGenFTLoadCallback> $ = ffmUpcall(MSDFGenFTLoadCallback.class, MSDFGen.LazyInit.BINDER_CONFIG);

    @Override
    default UpcallBinder<MSDFGenFTLoadCallback> binder() { return $; }

    /** Creates a {@code MSDFGenFTLoadCallback} instance from the specified function pointer. */
    static MSDFGenFTLoadCallback create(long functionPointer) { return $.container(Upcalls.get(functionPointer), functionPointer); }

    /** Like {@link #create(long) create}, but returns {@code null} if {@code functionPointer} is {@code NULL}. */
    static @Nullable MSDFGenFTLoadCallback createSafe(long functionPointer) { return functionPointer == NULL ? null : create(functionPointer); }

    /** Creates a {@code MSDFGenFTLoadCallback} instance that delegates to the specified callback. */
    static MSDFGenFTLoadCallback create(MSDFGenFTLoadCallback instance) { return $.container(instance, instance.address()); }

    /** {@code void * (*) (char const * name)} */
    @FFMPointer @NativeType("void *") long invoke(@FFMPointer @NativeType("char const *") long name);

}